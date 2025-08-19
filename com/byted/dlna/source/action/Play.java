package com.byted.dlna.source.action;

import android.text.TextUtils;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.CommandExecuteStatus;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.linkcommon.cybergarage.upnp.Action;
import com.byted.cast.linkcommon.cybergarage.upnp.ActionList;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.DeviceList;
import com.byted.cast.linkcommon.cybergarage.upnp.Service;
import com.byted.cast.linkcommon.cybergarage.upnp.ServiceList;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnPStatus;
import com.byted.dlna.source.api.DLNAPlayerInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class Play extends AVTransportAction {
    public final boolean isResume;
    public ContextManager.CastContext mCastContext;
    public String mConnectId;
    public CastLogger mLogger;
    public CastMonitor mMonitor;
    public DLNAPlayerInfo mPlayerInfo;
    public SourceMonitor mSourceMonitor;
    public TeaEventTrack mTeaEventTrack;
    public final float speed;

    private HashMap<String, String> getCurrentDeviceInfo() {
        if (this.device == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("manufacture", this.device.getManufacture());
        map.put("friendlyName", this.device.getFriendlyName());
        map.put("location", this.device.getLocation());
        return map;
    }

    private Boolean executeResume() throws JSONException {
        Service service = this.service;
        if (service == null) {
            this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "play service is null ", this.mConnectId);
            return Boolean.FALSE;
        }
        Action action = service.getAction("Play");
        if (action == null) {
            this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "play action is null ", this.mConnectId);
            return Boolean.FALSE;
        }
        action.setArgumentValue("InstanceID", "0");
        action.setArgumentValue("Speed", String.valueOf(this.speed));
        return Boolean.valueOf(action.postControlAction());
    }

    private Boolean executeStart() throws JSONException {
        if (this.device == null) {
            this.mSourceMonitor.LIZJ(getCurrentDeviceInfo(), "BDDLNA failed due to no device", 22500002, this.mConnectId, false);
            this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(""), "BDDLNA failed due to no device", 22500002, this.mConnectId, true);
            return Boolean.FALSE;
        }
        Service service = this.service;
        if (service == null) {
            this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "play service is null ", this.mConnectId);
            trackServiceIsNull();
            return Boolean.FALSE;
        }
        Action action = service.getAction("Play");
        if (action == null) {
            this.mMonitor.sendSourceEvent("BDDLNA_Play_Failure_Info", "play action is null ", this.mConnectId);
            trackActionIsNull();
            return Boolean.FALSE;
        }
        action.setArgumentValue("InstanceID", "0");
        action.setArgumentValue("Speed", ProfileManager.VERSION);
        boolean zPostControlAction = action.postControlAction();
        if (!zPostControlAction) {
            trackRequestFail(action);
        }
        return Boolean.valueOf(zPostControlAction);
    }

    private void trackActionIsNull() throws JSONException {
        Service service = this.service;
        if (service == null) {
            return;
        }
        ActionList actionList = service.getActionList();
        if (this.service.getSCPDNode() == null) {
            this.mSourceMonitor.LIZJ(getCurrentDeviceInfo(), "BDDLNA failed due to null scpd", 22520000, this.mConnectId, false);
            this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(""), "BDDLNA failed due to null scpd", 22520000, this.mConnectId, true);
            return;
        }
        if (actionList.isEmpty()) {
            this.mSourceMonitor.LIZJ(getCurrentDeviceInfo(), "BDDLNA failed due to null action list", 22520001, this.mConnectId, false);
            this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(""), "BDDLNA failed due to null action list", 22520001, this.mConnectId, true);
            return;
        }
        StringBuilder sb = new StringBuilder("ActionList:[");
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            Action action = actionList.getAction(i);
            if (action != null) {
                sb.append(action.getName());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append("]");
        SourceMonitor sourceMonitor = this.mSourceMonitor;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BDDLNA failed due to null play action");
        sb2.append((Object) sb);
        sourceMonitor.LIZJ(getCurrentDeviceInfo(), StringBuilderCache.release(sb2), 22520003, this.mConnectId, false);
        this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(sb.toString()), "BDDLNA failed due to null play action", 22520003, this.mConnectId, true);
    }

    private void trackServiceIsNull() throws JSONException {
        Device device = this.device;
        if (device == null) {
            return;
        }
        String serviceTypeAndId = device.getServiceTypeAndId();
        ServiceList serviceList = this.device.getServiceList();
        DeviceList deviceList = this.device.getDeviceList();
        if (!serviceList.isEmpty() && !deviceList.isEmpty()) {
            SourceMonitor sourceMonitor = this.mSourceMonitor;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BDDLNA failed due to AVTransport service is not in service and device list");
            sb.append(serviceTypeAndId);
            sourceMonitor.LIZJ(getCurrentDeviceInfo(), StringBuilderCache.release(sb), 22510003, this.mConnectId, false);
            this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(serviceTypeAndId), "BDDLNA failed due to AVTransport service is not in service and device list", 22510003, this.mConnectId, true);
            return;
        }
        if (!serviceList.isEmpty()) {
            SourceMonitor sourceMonitor2 = this.mSourceMonitor;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BDDLNA failed due to AVTransport service is not in service list");
            sb2.append(serviceTypeAndId);
            sourceMonitor2.LIZJ(getCurrentDeviceInfo(), StringBuilderCache.release(sb2), 22510001, this.mConnectId, false);
            this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(serviceTypeAndId), "BDDLNA failed due to AVTransport service is not in service list", 22510001, this.mConnectId, true);
            return;
        }
        if (!deviceList.isEmpty()) {
            SourceMonitor sourceMonitor3 = this.mSourceMonitor;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("BDDLNA failed due to AVTransport service is not in device list");
            sb3.append(serviceTypeAndId);
            sourceMonitor3.LIZJ(getCurrentDeviceInfo(), StringBuilderCache.release(sb3), 22510002, this.mConnectId, false);
            this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(serviceTypeAndId), "BDDLNA failed due to AVTransport service is not in device list", 22510002, this.mConnectId, true);
            return;
        }
        SourceMonitor sourceMonitor4 = this.mSourceMonitor;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("BDDLNA failed due to null AVTransport service");
        sb4.append(serviceTypeAndId);
        sourceMonitor4.LIZJ(getCurrentDeviceInfo(), StringBuilderCache.release(sb4), 22510000, this.mConnectId, false);
        this.mSourceMonitor.LIZJ(getDeviceInfoAndPlayerInfo(serviceTypeAndId), "BDDLNA failed due to null AVTransport service", 22510000, this.mConnectId, true);
    }

    @Override // com.byted.dlna.source.action.BaseAction
    public Boolean execute(Service service) {
        if (this.isResume) {
            return executeResume();
        }
        return executeStart();
    }

    private HashMap<String, String> getDeviceInfoAndPlayerInfo(String str) {
        HashMap<String, String> map = new HashMap<>();
        Device device = this.device;
        if (device != null) {
            map.putAll(device.getDeviceMap());
        } else {
            DLNAPlayerInfo dLNAPlayerInfo = this.mPlayerInfo;
            if (dLNAPlayerInfo != null && dLNAPlayerInfo.getDevice() != null) {
                map.putAll(this.mPlayerInfo.getDevice().getDeviceMap());
            }
        }
        DLNAPlayerInfo dLNAPlayerInfo2 = this.mPlayerInfo;
        if (dLNAPlayerInfo2 != null) {
            map.putAll(dLNAPlayerInfo2.getPlayerInfoMap());
        }
        map.put("err_exception", str);
        return map;
    }

    private void trackRequestFail(Action action) throws JSONException {
        if (action == null) {
            return;
        }
        CommandExecuteStatus commandExecuteStatus = action.getCommandExecuteStatus();
        if (commandExecuteStatus != null && commandExecuteStatus.getPlayErrorCode() != 0 && !TextUtils.isEmpty(commandExecuteStatus.getException())) {
            SourceMonitor sourceMonitor = this.mSourceMonitor;
            int playErrorCode = commandExecuteStatus.getPlayErrorCode();
            sourceMonitor.LIZJ(getCurrentDeviceInfo(), commandExecuteStatus.getException(), playErrorCode, this.mConnectId, false);
            SourceMonitor sourceMonitor2 = this.mSourceMonitor;
            int playErrorCode2 = commandExecuteStatus.getPlayErrorCode();
            sourceMonitor2.LIZJ(getDeviceInfoAndPlayerInfo(commandExecuteStatus.getException()), commandExecuteStatus.getDescription(), playErrorCode2, this.mConnectId, true);
            return;
        }
        UPnPStatus controlStatus = action.getControlStatus();
        if (controlStatus != null && controlStatus.getCode() != 0 && !TextUtils.isEmpty(controlStatus.getDescription())) {
            SourceMonitor sourceMonitor3 = this.mSourceMonitor;
            int code = controlStatus.getCode() + 22550000;
            sourceMonitor3.LIZJ(getCurrentDeviceInfo(), controlStatus.getDescription(), code, this.mConnectId, false);
            SourceMonitor sourceMonitor4 = this.mSourceMonitor;
            int code2 = controlStatus.getCode() + 22550000;
            sourceMonitor4.LIZJ(getDeviceInfoAndPlayerInfo(controlStatus.getDescription()), controlStatus.getDescription(), code2, this.mConnectId, true);
            return;
        }
        UPnPStatus status = action.getStatus();
        if (status != null) {
            SourceMonitor sourceMonitor5 = this.mSourceMonitor;
            int code3 = status.getCode() + 22540000;
            sourceMonitor5.LIZJ(getCurrentDeviceInfo(), status.getDescription(), code3, this.mConnectId, false);
            SourceMonitor sourceMonitor6 = this.mSourceMonitor;
            int code4 = status.getCode() + 22540000;
            sourceMonitor6.LIZJ(getDeviceInfoAndPlayerInfo(status.getDescription()), status.getDescription(), code4, this.mConnectId, true);
        }
    }

    public Play(ContextManager.CastContext castContext, Device device, DLNAPlayerInfo dLNAPlayerInfo, String str, boolean z) {
        float speed;
        super(device);
        if (dLNAPlayerInfo != null) {
            speed = dLNAPlayerInfo.getSpeed();
        } else {
            speed = 1.0f;
        }
        this.speed = speed;
        this.mConnectId = str;
        this.isResume = z;
        this.mCastContext = castContext;
        this.mPlayerInfo = dLNAPlayerInfo;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
    }
}
