package X;

import com.bytedance.android.xr.business.guarantee.XrGuaranteeService;
import com.bytedance.android.xr.business.sync.XrSyncInfoCenter;
import com.bytedance.android.xr.business.sync.model.SyncInfoContent;
import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager;
import com.bytedance.android.xr.group.room.VoipRoomInfoManager$cmdListener$1;
import com.bytedance.android.xr.impl.VoipServiceImp;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import com.bytedance.android.xr.interaction.chain.OperationManager;
import com.bytedance.android.xr.interaction.constants.XROpPullReason;
import com.bytedance.android.xr.interaction.model.Operation;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.business.IXrRtcSdkAbility;
import com.bytedance.android.xr.xrsdk_api.business.IXrRtcServiceUtils;
import com.bytedance.android.xr.xrsdk_api.model.ItemSharing;
import com.bytedance.android.xrsdk.api.host.monitor.IXrMonitorApi;
import com.bytedance.android.xrsdk.api.model.InitScene;
import com.bytedance.android.xrtc.host.monitor.XrMonitorImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xI1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1817580xI1 implements IXrRtcSdkAbility {
    public final C1815700xEz LIZ = new C1815700xEz();
    public final VoipServiceImp LIZIZ = new VoipServiceImp();

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcSdkAbility
    public final IXrRtcServiceUtils getIXrRtcInfoUtils() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcSdkAbility
    public final IVoipService getIXrRtcService() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.xr.xrsdk_api.business.IXrRtcSdkAbility
    public final void init(InitScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrServiceImpl", "XrServiceImpl init", 1);
        this.LIZIZ.getClass();
        C1817510xHu c1817510xHu = C1817510xHu.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init. this: ");
        sb.append(c1817510xHu.hashCode());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrtcRoomCore", StringBuilderCache.release(sb), 1);
        OperationManager operationManager = OperationManager.LIZ;
        operationManager.LIZ(4, new C1817590xI2());
        operationManager.LIZ(6, new InterfaceC1822700xQH() { // from class: X.0xI8
            @Override // X.InterfaceC1822700xQH
            public final boolean LIZ(XROpPullReason xROpPullReason) {
                return false;
            }

            @Override // X.InterfaceC1822700xQH
            public final void LJ(C1823060xQr c1823060xQr) {
            }

            @Override // X.InterfaceC1822700xQH
            public final void LJFF() {
            }

            @Override // X.InterfaceC1822700xQH
            public final void LIZIZ(C1822970xQi operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
            }

            @Override // X.InterfaceC1822700xQH
            public final void LIZJ(Reply replyNotify) {
                Intrinsics.checkNotNullParameter(replyNotify, "replyNotify");
            }

            @Override // X.InterfaceC1822700xQH
            public final void LIZLLL(C1822940xQf operator) {
                Intrinsics.checkNotNullParameter(operator, "operator");
            }

            @Override // X.InterfaceC1822700xQH
            public final void LJI(Operation operationNotify) {
                Intrinsics.checkNotNullParameter(operationNotify, "operationNotify");
                String roomId = String.valueOf(operationNotify.getRoomId());
                if (operationNotify.getBusinessMethod() == 1) {
                    ItemSharing pushData = (ItemSharing) GsonProtectorUtils.fromJson(new Gson(), operationNotify.getData(), ItemSharing.class);
                    XrSyncInfoCenter xrSyncInfoCenter = XrSyncInfoCenter.LIZ;
                    Intrinsics.checkNotNull(pushData);
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    Intrinsics.checkNotNullParameter(pushData, "pushData");
                    try {
                        SyncInfoContent syncInfoContent = (SyncInfoContent) GsonUtil.fromJson(pushData.getItem_data(), SyncInfoContent.class);
                        Intrinsics.checkNotNull(syncInfoContent);
                        xrSyncInfoCenter.LIZIZ(roomId, syncInfoContent);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.x.bu.sy.xrs2", "hwsms", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
        VoipRoomCore voipRoomCore = C1817510xHu.LIZLLL;
        voipRoomCore.getClass();
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", "init.", 1);
        if (!voipRoomCore.LIZLLL) {
            voipRoomCore.LJIILLIIL();
            VoipRoomInfoManager voipRoomInfoManager = C1817110xHG.LIZIZ;
            voipRoomInfoManager.getClass();
            C1817060xHB c1817060xHB = C1817060xHB.LIZ;
            VoipRoomInfoManager$cmdListener$1 listener = voipRoomInfoManager.LJII;
            c1817060xHB.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            C1817060xHB.LIZJ.add(listener);
            voipRoomCore.LIZLLL = true;
        }
        XrGuaranteeService.LIZIZ.getValue().LIZ(scene);
        XrtcPreloadHelper.LIZ();
        IXrMonitorApi iXrMonitorApiLIZ = XrMonitorImpl.LIZ();
        if (iXrMonitorApiLIZ != null) {
            iXrMonitorApiLIZ.addNpthTags(MapsKt__MapsJVMKt.mapOf(new Pair("xrtc_type", "0")));
        }
        IXrMonitorApi iXrMonitorApiLIZ2 = XrMonitorImpl.LIZ();
        if (iXrMonitorApiLIZ2 != null) {
            iXrMonitorApiLIZ2.addNpthTags(MapsKt__MapsJVMKt.mapOf(new Pair("xrtc_activity", "0")));
        }
    }
}
