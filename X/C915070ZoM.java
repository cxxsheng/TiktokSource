package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915070ZoM extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "PreEnterRoomTask";
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(this.b.LJIIL));
        return linkedHashMap;
    }

    public C915070ZoM(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) {
        IEnterRoomController iEnterRoomController;
        Intrinsics.checkNotNullParameter(extra, "extra");
        IEnterRoomController iEnterRoomController2 = this.b.LJIJ;
        if (iEnterRoomController2 != null) {
            iEnterRoomController2.stop();
        }
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        IEnterRoomController iEnterRoomControllerNewEnterRoomController = null;
        abstractC904960ZVj.LJIJ = null;
        final String str = abstractC904960ZVj.LJJIIZI;
        IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
        if (iRoomModuleService != null) {
            IEnterRoomController.EnterListener enterListener = new IEnterRoomController.EnterListener() { // from class: X.0Zvi
                @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                public final void onEnterRoomInfo(Object obj) {
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                public final void onSplitEnterRoom(Room room) {
                    IEnterRoomController.EnterListener enterListener2 = this.LIZ.b.LJJJIL;
                    if (enterListener2 != null) {
                        enterListener2.onSplitEnterRoom(room);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                public final void onEnterSucceed(Object obj) {
                    C284470Ayg.LJI("pre enter room success");
                    C919790Zvy.LIZ.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter", "success")), str);
                    IEnterRoomController.EnterListener enterListener2 = this.LIZ.b.LJJJIL;
                    if (enterListener2 != null) {
                        enterListener2.onEnterSucceed(obj);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
                public final void onEnterFailed(int i, String str2, String str3, String str4) {
                    String str5;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pre enter room failed, logID=");
                    sb.append(str4);
                    C284470Ayg.LJI(StringBuilderCache.release(sb));
                    C919790Zvy c919790Zvy = C919790Zvy.LIZ;
                    C915070ZoM c915070ZoM = this.LIZ;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("error_return_status", "fetch failed");
                    pairArr[1] = TuplesKt.to("error_code", Integer.valueOf(i));
                    String str6 = "";
                    if (str2 == null) {
                        str5 = "";
                    } else {
                        str5 = str2;
                    }
                    pairArr[2] = TuplesKt.to("error_msg", str5);
                    if (str4 != null) {
                        str6 = str4;
                    }
                    pairArr[3] = TuplesKt.to("log_id", str6);
                    c919790Zvy.logRoomTask(c915070ZoM, MapsKt__MapsKt.mapOf(pairArr), str);
                    IEnterRoomController.EnterListener enterListener2 = this.LIZ.b.LJJJIL;
                    if (enterListener2 != null) {
                        enterListener2.onEnterFailed(i, str2, str3, str4);
                    }
                }
            };
            AbstractC904960ZVj abstractC904960ZVj2 = this.b;
            iEnterRoomControllerNewEnterRoomController = iRoomModuleService.newEnterRoomController(enterListener, abstractC904960ZVj2.LJIIL, abstractC904960ZVj2.LJJIJIIJIL, abstractC904960ZVj2.LJFF, abstractC904960ZVj2.LJJZ);
        }
        abstractC904960ZVj.LJIJ = iEnterRoomControllerNewEnterRoomController;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre enter room start, room id: ");
        sb.append(this.b.LJIIL);
        C284470Ayg.LJI(StringBuilderCache.release(sb));
        ALogger.d("BackendTask:", "上下滑预进房任务PreEnterRoomTask");
        AbstractC904960ZVj abstractC904960ZVj3 = this.b;
        IEnterRoomController iEnterRoomController3 = abstractC904960ZVj3.LJIJ;
        if (iEnterRoomController3 != null) {
            iEnterRoomController3.start(abstractC904960ZVj3.LJJIJ);
        }
        if (!this.b.LJJLJLI && !LiveInfraSettingKeys.LIVE_BACKEND_TASK_CONFIG.getValue().LIZJ() && (iEnterRoomController = this.b.LJIJ) != null) {
            iEnterRoomController.LIZ();
        }
    }
}
