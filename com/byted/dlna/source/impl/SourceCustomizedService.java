package com.byted.dlna.source.impl;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.IGetDeviceInfoListener;
import com.byted.cast.common.bean.DanmakuBean;
import com.byted.cast.common.bean.DeviceInfo;
import com.byted.cast.common.bean.MediaAssetBean;
import com.byted.cast.common.bean.Resolution;
import com.byted.cast.common.bean.Speed;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.ISendResultListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.utils.DLNAOptionUtils;
import com.byted.cast.linkcommon.cybergarage.upnp.Device;
import com.byted.cast.linkcommon.cybergarage.upnp.event.CustomizedEventListener;
import com.byted.cast.linkcommon.cybergarage.upnp.event.NotifyRequest;
import com.byted.cast.linkcommon.cybergarage.upnp.event.Property;
import com.byted.cast.linkcommon.cybergarage.upnp.event.PropertyList;
import com.byted.cast.linkcommon.security.SecurityUtil;
import com.byted.dlna.source.action.SendMessage;
import com.byted.dlna.source.api.DLNAPlayerInfo;
import com.byted.dlna.source.api.DLNAServiceInfo;
import com.byted.dlna.source.api.IDLNAPlayerListener;
import com.byted.dlna.source.bean.GetStatusInfo;
import com.byted.dlna.source.utils.Utils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class SourceCustomizedService implements CustomizedEventListener {
    public static final String TAG = "SourceCustomizedService";
    public ContextManager.CastContext mCastContext;
    public DLNASourceImpl mDLNASourceImpl;
    public Device mDevice;
    public IDLNAPlayerListener mListener;
    public CastLogger mLogger;
    public IMessageListener mMessageListener;
    public CastMonitor mMonitor;
    public DLNAPlayerInfo mPlayerInfo;
    public SourceMonitor mSourceMonitor;
    public float mSpeed;
    public TeaEventTrack mTeaEventTrack;

    public static String com_byted_dlna_source_impl_SourceCustomizedService_1407678544_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1407678544);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    public void addVolume() {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " addVolume device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "AddVolume");
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "AddVolume").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " addVolume response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " addVolume body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " addVolume success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" addVolume error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" addVolume response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" addVolume JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void pause() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Pause");
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Pause").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " pause response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " pause body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " pause success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" pause error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" pause response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" pause JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void resume() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Resume");
            jSONObject2.put("speed", this.mSpeed);
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Resume").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " resume response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " resume body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " resume success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" resume error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" resume response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" resume JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void stop() {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " stop device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Stop");
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Stop").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " stop response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " stop body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " stop success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" stop error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" stop response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" stop JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void subVolume() {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " addVolume device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "SubVolume");
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "SubVolume").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " subVolume response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " subVolume body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " subVolume success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" subVolume error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" subVolume response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" subVolume JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public GetStatusInfo getStatusInfo() {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " getStatusInfo device is null");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "GetStatusInfo");
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "GetStatusInfo").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " getStatusInfo response is null");
                return null;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " getStatusInfo body is null");
                    return null;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    GetStatusInfo getStatusInfo = new GetStatusInfo();
                    getStatusInfo.setStatus(jSONObjectOptJSONObject.optString("status", ""));
                    getStatusInfo.setPosition(jSONObjectOptJSONObject.optLong("position", 0L));
                    getStatusInfo.setDuration(jSONObjectOptJSONObject.optLong("duration", 0L));
                    getStatusInfo.setMediaInfo(jSONObjectOptJSONObject.optString("mediaInfo", ""));
                    return getStatusInfo;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" getStatusInfo error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
                return null;
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" getStatusInfo response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
                return null;
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" getStatusInfo JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
            return null;
        }
    }

    public void setMessageListener(IMessageListener iMessageListener) {
        this.mMessageListener = iMessageListener;
    }

    public void setPlayerListener(IDLNAPlayerListener iDLNAPlayerListener) {
        this.mListener = iDLNAPlayerListener;
    }

    private void trackPlaySuccessEvent(String str) throws JSONException {
        this.mMonitor.sendSourceEvent("BDDLNA_Play_Cmd_Success", "", str);
        TeaEventTrack teaEventTrack = this.mTeaEventTrack;
        if (teaEventTrack != null) {
            teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BDDLNA_PLAY, new HashMap<String, String>(str) { // from class: com.byted.dlna.source.impl.SourceCustomizedService.1
                public final /* synthetic */ String val$connectId;

                {
                    this.val$connectId = str;
                    put("state", "success");
                    put("connect_id", str);
                    Device device = SourceCustomizedService.this.mDevice;
                    if (device != null) {
                        putAll(device.getDeviceMap());
                    } else {
                        DLNAPlayerInfo dLNAPlayerInfo = SourceCustomizedService.this.mPlayerInfo;
                        if (dLNAPlayerInfo != null && dLNAPlayerInfo.getDevice() != null) {
                            putAll(SourceCustomizedService.this.mPlayerInfo.getDevice().getDeviceMap());
                        }
                    }
                    DLNAPlayerInfo dLNAPlayerInfo2 = SourceCustomizedService.this.mPlayerInfo;
                    if (dLNAPlayerInfo2 != null) {
                        putAll(dLNAPlayerInfo2.getPlayerInfoMap());
                    }
                }
            });
        }
    }

    public boolean isSupportCustomizedService(Device device) {
        if (!DLNAOptionUtils.isEnableDlnaSourceCustomizedService(this.mCastContext)) {
            this.mLogger.d(TAG, " isSupportCustomizedService is false");
            return false;
        }
        if (device == null) {
            this.mLogger.d(TAG, " isSupportCustomizedService device is null,return false");
            return false;
        }
        if (device.getAddDeviceMode() == 2) {
            this.mLogger.d(TAG, " isSupportCustomizedService device is add by ip connect,return true");
            return true;
        }
        if (device.getSSDPPacket() != null) {
            String customizedService = device.getSSDPPacket().getCustomizedService();
            if (TextUtils.isEmpty(customizedService)) {
                this.mLogger.d(TAG, " isSupportCustomizedService version is null");
                return false;
            }
            try {
                if (Integer.parseInt(customizedService) >= 1) {
                    return true;
                }
            } catch (NumberFormatException e) {
                this.mLogger.e(TAG, " isSupportCustomizedService ", e);
            }
        }
        return false;
    }

    @Override // com.byted.cast.linkcommon.cybergarage.upnp.event.CustomizedEventListener
    public void NotifyReceived(NotifyRequest notifyRequest) {
        CastLogger castLogger = this.mLogger;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" NotifyReceived request :");
        sb.append(notifyRequest);
        castLogger.d(str, StringBuilderCache.release(sb));
        if (notifyRequest == null) {
            return;
        }
        PropertyList propertyList = notifyRequest.getPropertyList();
        int size = propertyList.size();
        for (int i = 0; i < size; i++) {
            Property property = propertyList.getProperty(i);
            String name = property.getName();
            if (!TextUtils.isEmpty(name) && TextUtils.equals("sendMessage", name)) {
                String value = property.getValue();
                if (notifyRequest.getPrivateService() >= 4) {
                    if (notifyRequest.getEncrypt() == 1) {
                        value = SecurityUtil.decode(value, "AES/GCM/NoPadding");
                    }
                } else if (notifyRequest.getPrivateService() == 3) {
                    value = SecurityUtil.decode(value, "AES/GCM/NoPadding");
                    if (TextUtils.isEmpty(value)) {
                        value = property.getValue();
                    }
                }
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(value).optJSONObject("body");
                    if (jSONObjectOptJSONObject == null) {
                        return;
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("cmd", "");
                    if (TextUtils.isEmpty(strOptString)) {
                        return;
                    }
                    if (TextUtils.equals("Message", strOptString)) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("message", "");
                        if (TextUtils.isEmpty(strOptString2) || this.mMessageListener == null) {
                            return;
                        }
                        ServiceInfo serviceInfo = new ServiceInfo();
                        serviceInfo.name = jSONObjectOptJSONObject.optString("deviceName", "");
                        serviceInfo.port = jSONObjectOptJSONObject.optInt("port", 0);
                        if (notifyRequest.getSocket() != null && notifyRequest.getSocket().getSocket() != null) {
                            serviceInfo.ip = com_byted_dlna_source_impl_SourceCustomizedService_1407678544_java_net_InetAddress_getHostAddress(notifyRequest.getSocket().getSocket().getInetAddress());
                        }
                        this.mMessageListener.onMessage(serviceInfo, strOptString2);
                    } else {
                        continue;
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                    return;
                }
            }
        }
    }

    public void changeResolution(Resolution resolution) {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " changeResolution device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Resolution");
            jSONObject2.put("resolution", resolution.getResolution());
            jSONObject2.put("url", resolution.getUrl());
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Resolution").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " changeResolution response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " changeResolution body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " changeResolution success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" changeResolution error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" changeResolution response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" changeResolution JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void changeSpeed(Speed speed) {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " changeSpeed device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Speed");
            jSONObject2.put("speed", speed.getSpeed());
            jSONObject2.put(MiPushMessage.KEY_EXTRA, speed.getExtra());
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Speed").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " changeSpeed response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " changeSpeed body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " changeSpeed success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" changeSpeed error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" changeSpeed response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" changeSpeed JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void changeDanmukuSetting(DanmakuBean danmakuBean) {
        if (this.mDevice == null) {
            this.mLogger.i(TAG, " changeDanmukuSetting device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "DanmakuSetting");
            jSONObject2.put("switchState", danmakuBean.getSwitchState());
            jSONObject2.put("area", danmakuBean.getArea());
            jSONObject2.put("fontSize", danmakuBean.getFontSize());
            jSONObject2.put("alpha", danmakuBean.getAlpha());
            jSONObject2.put(MiPushMessage.KEY_EXTRA, danmakuBean.getExtra());
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "DanmakuSetting").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " changeDanmukuSetting response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " changeDanmukuSetting body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " changeDanmukuSetting success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" changeDanmukuSetting error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" changeDanmukuSetting response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" changeDanmukuSetting JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public DeviceInfo getDeviceInfo(Device device) throws JSONException {
        if (!isSupportCustomizedService(device)) {
            this.mLogger.i(TAG, " getDeviceInfo is not support customized service");
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "GetDeviceInfo");
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(device, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "GetDeviceInfo").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " getDeviceInfo response is null");
                return null;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " getDeviceInfo body is null");
                    return null;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " getDeviceInfo success");
                    DeviceInfo deviceInfo = new DeviceInfo();
                    deviceInfo.version = jSONObjectOptJSONObject.optString("sinkVersion", "");
                    deviceInfo.data = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_EXTRA, "");
                    deviceInfo.isSupportSubscriber = jSONObjectOptJSONObject.optBoolean("supportSubscriber", false);
                    return deviceInfo;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" getDeviceInfo error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
                return null;
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" getDeviceInfo response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
                return null;
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" getDeviceInfo JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
            return null;
        }
    }

    private void notifyError(int i, String str) {
        IDLNAPlayerListener iDLNAPlayerListener = this.mListener;
        if (iDLNAPlayerListener != null) {
            iDLNAPlayerListener.onError(i, str);
        }
    }

    private void notifyError(int i, int i2) {
        IDLNAPlayerListener iDLNAPlayerListener = this.mListener;
        if (iDLNAPlayerListener != null) {
            iDLNAPlayerListener.onError(i, i2);
        }
    }

    public void getDeviceInfo(DLNAServiceInfo dLNAServiceInfo, IGetDeviceInfoListener iGetDeviceInfoListener) {
        DeviceInfo deviceInfo = getDeviceInfo(this.mDLNASourceImpl.getDevice(dLNAServiceInfo));
        if (deviceInfo != null) {
            iGetDeviceInfoListener.onSuccess(deviceInfo);
        } else {
            iGetDeviceInfoListener.onFail(22569999, "device is null");
        }
    }

    public SourceCustomizedService(ContextManager.CastContext castContext, DLNASourceImpl dLNASourceImpl) {
        this.mCastContext = castContext;
        this.mMonitor = ContextManager.getMonitor(castContext);
        this.mLogger = ContextManager.getLogger(castContext);
        this.mTeaEventTrack = ContextManager.getTeaEventTrack(this.mCastContext);
        this.mSourceMonitor = SourceMonitor.getSourceMonitor(castContext);
        this.mDLNASourceImpl = dLNASourceImpl;
    }

    public void seekTo(long j, int i) {
        if (this.mDevice == null) {
            this.mLogger.e(TAG, " seekTo device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Seek");
            jSONObject2.put("position", j);
            jSONObject2.put("tag", i);
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(this.mDevice, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Seek").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " seekTo response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " seekTo body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " seek success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" seekTo error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" seekTo response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" seekTo JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void setVolume(Device device, int i) {
        if (device == null) {
            this.mLogger.i(TAG, " setVolume device is null");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "SetVolume");
            jSONObject2.put("volume", i);
            jSONObject.put("body", jSONObject2);
            String str = (String) new SendMessage(device, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "SetVolume").execute();
            if (TextUtils.isEmpty(str)) {
                this.mLogger.i(TAG, " setVolume response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " setVolume body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " setVolume success");
                    return;
                }
                CastLogger castLogger = this.mLogger;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" setVolume error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str2, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str3 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" setVolume response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str3, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str4 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" setVolume JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str4, StringBuilderCache.release(sb3));
        }
    }

    public void play(Device device, DLNAPlayerInfo dLNAPlayerInfo, String str) {
        boolean z;
        if (dLNAPlayerInfo != null && device != null) {
            this.mDevice = device;
            this.mPlayerInfo = dLNAPlayerInfo;
            this.mSpeed = dLNAPlayerInfo.getSpeed();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("version", 4);
                jSONObject.put(UserBox.TYPE, UUID.randomUUID());
                jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("cmd", "Play");
                jSONObject2.put("mimeType", dLNAPlayerInfo.getType());
                jSONObject2.put("url", dLNAPlayerInfo.getUrl());
                jSONObject2.put("localPath", dLNAPlayerInfo.getLocalPath());
                jSONObject2.put("startPosition", dLNAPlayerInfo.getStartPosition());
                jSONObject2.put("loopMode", dLNAPlayerInfo.getLoopMode());
                jSONObject2.put("aesKey", dLNAPlayerInfo.getAesKey());
                jSONObject2.put("aesIV", dLNAPlayerInfo.getAesIV());
                jSONObject2.put("speed", dLNAPlayerInfo.getSpeed());
                jSONObject2.put("header", dLNAPlayerInfo.getHeader());
                jSONObject2.put(MiPushMessage.KEY_EXTRA, dLNAPlayerInfo.getExtra());
                jSONObject2.put("connectId", str);
                MediaAssetBean dlnaMediaAssetBean = dLNAPlayerInfo.getDlnaMediaAssetBean();
                if (dlnaMediaAssetBean != null) {
                    jSONObject2.put("mediaTitle", dlnaMediaAssetBean.getTitle());
                    jSONObject2.put("mediaArtist", dlnaMediaAssetBean.getArtist());
                    jSONObject2.put("mediaAlbum", dlnaMediaAssetBean.getAlbum());
                    jSONObject2.put("mediaAlbumUrl", dlnaMediaAssetBean.getAlbumArtUrl());
                }
                jSONObject.put("body", jSONObject2);
                String str2 = (String) new SendMessage(device, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Play").execute();
                if (TextUtils.isEmpty(str2)) {
                    this.mLogger.i(TAG, " play response is null");
                    notifyError(22200000, 22210005);
                    notifyError(22560003, "BDDLNA customized, failed due to empty reponse or empty body");
                    trackPlayFailureEvent(22560003, "BDDLNA customized, failed due to empty reponse or empty body", str, null);
                    return;
                }
                try {
                    JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("body");
                    if (jSONObjectOptJSONObject == null) {
                        notifyError(22200000, 22210003);
                        notifyError(22560003, "BDDLNA customized, failed due to empty reponse or empty body");
                        trackPlayFailureEvent(22560003, "BDDLNA customized, failed due to empty reponse or empty body", str, null);
                        return;
                    }
                    int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                    if (iOptInt == 0) {
                        trackPlaySuccessEvent(str);
                        IDLNAPlayerListener iDLNAPlayerListener = this.mListener;
                        if (iDLNAPlayerListener != null) {
                            iDLNAPlayerListener.onLoading();
                            this.mListener.onPlayCommandSuccess();
                            return;
                        }
                        return;
                    }
                    notifyError(22200000, 22210004);
                    int i = 22560000 + iOptInt;
                    notifyError(i, "play sink error");
                    String strOptString = jSONObjectOptJSONObject.optString("errorDesc", "");
                    CastLogger castLogger = this.mLogger;
                    String str3 = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("play error code is ");
                    sb.append(iOptInt);
                    sb.append(" error message is ");
                    sb.append(strOptString);
                    castLogger.i(str3, StringBuilderCache.release(sb));
                    trackPlayFailureEvent(i, strOptString, str, null);
                    return;
                } catch (JSONException e) {
                    CastLogger castLogger2 = this.mLogger;
                    String str4 = TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(" play response JSONException is ");
                    sb2.append(e.getLocalizedMessage());
                    castLogger2.e(str4, StringBuilderCache.release(sb2));
                    notifyError(22200000, 22210002);
                    notifyError(22560004, "BDDLNA customized, failed due to exception occurs while parse response body");
                    trackPlayFailureEvent(22560004, "BDDLNA customized, failed due to exception occurs while parse response body", str, null);
                    return;
                }
            } catch (JSONException e2) {
                CastLogger castLogger3 = this.mLogger;
                String str5 = TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" play JSONException is ");
                sb3.append(e2.getLocalizedMessage());
                castLogger3.e(str5, StringBuilderCache.release(sb3));
                notifyError(22200000, 22210002);
                notifyError(22560002, "BDDLNA customized, failed due to construct json");
                trackPlayFailureEvent(22560002, "BDDLNA customized, failed due to construct json", str, null);
                return;
            }
        }
        CastLogger castLogger4 = this.mLogger;
        String str6 = TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(" play playerInfo is null, ");
        boolean z2 = true;
        if (dLNAPlayerInfo == null) {
            z = true;
        } else {
            z = false;
        }
        sb4.append(z);
        sb4.append(" device is null, ");
        if (device != null) {
            z2 = false;
        }
        sb4.append(z2);
        castLogger4.i(str6, StringBuilderCache.release(sb4));
        notifyError(22200000, 22210001);
        notifyError(22560000, "BDDLNA customized, failed due to no device");
        if (device == null) {
            trackPlayFailureEvent(22560000, "BDDLNA customized, failed due to no device", str, null);
        } else {
            trackPlayFailureEvent(22560001, "BDDLNA customized, failed due to non playerInfo", str, null);
        }
    }

    public void sendMessage(DLNAServiceInfo dLNAServiceInfo, String str, ISendResultListener iSendResultListener) {
        Device device = this.mDLNASourceImpl.getDevice(dLNAServiceInfo);
        if (device == null) {
            this.mLogger.i(TAG, " sendMessage device is null");
            iSendResultListener.onError(Utils.generateServiceInfo(dLNAServiceInfo), 22568601, "device is null");
            return;
        }
        if (!isSupportCustomizedService(device)) {
            this.mLogger.i(TAG, " sendMessage is not support customized service");
            iSendResultListener.onError(Utils.generateServiceInfo(dLNAServiceInfo), 22568602, "device is not support customized service");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version", 4);
            jSONObject.put(UserBox.TYPE, UUID.randomUUID());
            jSONObject.put(MiPushMessage.KEY_MESSAGE_TYPE, SyncSampleEntry.TYPE);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("cmd", "Message");
            jSONObject2.put("message", str);
            jSONObject.put("body", jSONObject2);
            String str2 = (String) new SendMessage(device, this.mCastContext, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "Message").execute();
            if (TextUtils.isEmpty(str2)) {
                this.mLogger.i(TAG, " sendMessage response is null");
                iSendResultListener.onError(Utils.generateServiceInfo(dLNAServiceInfo), 22568604, "response is null");
                return;
            }
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str2).optJSONObject("body");
                if (jSONObjectOptJSONObject == null) {
                    this.mLogger.i(TAG, " sendMessage body is null");
                    iSendResultListener.onError(Utils.generateServiceInfo(dLNAServiceInfo), 22568605, "body is null");
                    return;
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("code", -1);
                if (iOptInt == 0) {
                    this.mLogger.d(TAG, " sendMessage success");
                    iSendResultListener.onSuccess();
                    iSendResultListener.onReceive(jSONObjectOptJSONObject.optString("message", ""));
                    return;
                }
                iSendResultListener.onError(Utils.generateServiceInfo(dLNAServiceInfo), 22568606, "sink error");
                CastLogger castLogger = this.mLogger;
                String str3 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" sendMessage error code is ");
                sb.append(iOptInt);
                sb.append(" error message is ");
                sb.append(jSONObjectOptJSONObject.optString("errorDesc", ""));
                castLogger.i(str3, StringBuilderCache.release(sb));
            } catch (JSONException e) {
                CastLogger castLogger2 = this.mLogger;
                String str4 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" sendMessage response JSONException is ");
                sb2.append(e.getLocalizedMessage());
                castLogger2.e(str4, StringBuilderCache.release(sb2));
            }
        } catch (JSONException e2) {
            CastLogger castLogger3 = this.mLogger;
            String str5 = TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" sendMessage JSONException is ");
            sb3.append(e2.getLocalizedMessage());
            castLogger3.e(str5, StringBuilderCache.release(sb3));
            iSendResultListener.onError(Utils.generateServiceInfo(dLNAServiceInfo), 22568603, "json exception");
        }
    }

    private void trackPlayFailureEvent(int i, String str, String str2, HashMap<String, String> map) throws JSONException {
        this.mSourceMonitor.LIZLLL(map, str, i, str2, false);
        this.mSourceMonitor.LIZLLL(map, str, i, str2, true);
    }
}
