package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.livepullstream.api.apm.EnterRoomErrorResult;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.live.room.apm.IRoomEnterExtensionMonitor;
import com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.room.core.config.LiveStartRoomOptUtils;
import com.bytedance.android.livesdk.chatroom.room.core.task.EnterRoomTaskV1;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919670Zvm implements IEnterRoomController.EnterListener {
    public final /* synthetic */ EnterRoomTaskV1 LIZ;
    public final /* synthetic */ long LIZIZ;
    public final /* synthetic */ String LIZJ;

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
    public final void onEnterRoomInfo(Object obj) {
        if (!(obj instanceof EnterRoomInfoResult)) {
            return;
        }
        this.LIZ.b.LJ.getEnterRoomInfo().setValue(obj);
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
    public final void onEnterSucceed(final Object obj) {
        if (!(obj instanceof C919820Zw1)) {
            return;
        }
        if (LiveStartRoomOptUtils.enablePreEnterRoom() && LiveStartRoomOptUtils.delayEnterRoom() > 0) {
            GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LIZ.b.LJI), new Runnable() { // from class: X.0Zw0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ((C919820Zw1) obj);
                }
            }, LiveStartRoomOptUtils.delayEnterRoom());
        } else {
            LIZ((C919820Zw1) obj);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
    public final void onSplitEnterRoom(Room room) {
        EnterRoomTaskV1 enterRoomTaskV1 = this.LIZ;
        if (room == null) {
            enterRoomTaskV1.getClass();
            return;
        }
        AbstractC904960ZVj abstractC904960ZVj = enterRoomTaskV1.b;
        if (abstractC904960ZVj == null || LiveSplitEnterRoomUtils.LIZJ(room, abstractC904960ZVj)) {
            return;
        }
        LiveSplitEnterRoomUtils liveSplitEnterRoomUtils = LiveSplitEnterRoomUtils.LIZ;
        LiveSplitEnterRoomUtils.LIZIZ(room, abstractC904960ZVj);
        RxBus.LIZJ().LIZ(new ApmTraceEvent("preload_enter", "invoke inner preload"));
        enterRoomTaskV1.c.onRoomPreloadV2(room);
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x02fe, code lost:
    
        r0 = r19.LIZ.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0304, code lost:
    
        if (r0 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0306, code lost:
    
        r1 = r0.LJJIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0308, code lost:
    
        if (r1 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x030a, code lost:
    
        r1.addInfo(204, "pull url is invalid", "0");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x030f, code lost:
    
        X.C919790Zvy.LIZ.logRoomTask(r19.LIZ, kotlin.collections.MapsKt__MapsJVMKt.mapOf(kotlin.TuplesKt.to("error_return_status", "pullurl unvalid")), r19.LIZJ);
        r2 = r19.LIZ.getTaskGraphV2();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0328, code lost:
    
        if (r2 == null) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x032a, code lost:
    
        r2.LIZ(X.C919460ZvR.class, kotlin.collections.MapsKt__MapsJVMKt.mapOf(kotlin.TuplesKt.to("key_end_reason", new com.bytedance.android.livesdk.room.data.EndReason.FETCH_FAILED(204))));
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x033c, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C919820Zw1 r20) {
        /*
            Method dump skipped, instructions count: 1323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919670Zvm.LIZ(X.0Zw1):void");
    }

    public C919670Zvm(EnterRoomTaskV1 enterRoomTaskV1, long j, String str) {
        this.LIZ = enterRoomTaskV1;
        this.LIZIZ = j;
        this.LIZJ = str;
    }

    @Override // com.bytedance.android.livesdk.chatroom.detail.IEnterRoomController.EnterListener
    public final void onEnterFailed(int i, String str, String str2, String str3) {
        String str4;
        String str5;
        String str6;
        String str7;
        C919790Zvy c919790Zvy = C919790Zvy.LIZ;
        EnterRoomTaskV1 enterRoomTaskV1 = this.LIZ;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("error_return_status", "enter failed");
        pairArr[1] = TuplesKt.to("error_code", Integer.valueOf(i));
        if (str == null) {
            str4 = "";
        } else {
            str4 = str;
        }
        pairArr[2] = TuplesKt.to("error_msg", str4);
        if (str3 == null) {
            str5 = "";
        } else {
            str5 = str3;
        }
        pairArr[3] = TuplesKt.to("log_id", str5);
        c919790Zvy.logRoomTask(enterRoomTaskV1, MapsKt__MapsKt.mapOf(pairArr), this.LIZJ);
        InterfaceC919800Zvz taskGraphV2 = this.LIZ.getTaskGraphV2();
        if (taskGraphV2 != null && taskGraphV2.isDestroyed()) {
            c919790Zvy.logRoomTask(this.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_return_status", "task_graph destroyed")), this.LIZJ);
            return;
        }
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter room failed ");
        sb.append(this.LIZ.b.LJIIL);
        sb.append(" error code ");
        sb.append(i);
        sb.append(", error msg ");
        sb.append(str);
        sb.append(", logID=");
        sb.append(str3);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LIZ("ttlive_room", strRelease);
        MutableLiveData<EnterRoomErrorResult> enterFailed = this.LIZ.b.LJ.getEnterFailed();
        EnterRoomErrorResult enterRoomErrorResult = new EnterRoomErrorResult();
        enterRoomErrorResult.setErrorCode(i);
        if (str == null) {
            str6 = "";
        } else {
            str6 = str;
        }
        enterRoomErrorResult.setErrorDesc(str6);
        if (str3 == null) {
            str7 = "";
        } else {
            str7 = str3;
        }
        enterRoomErrorResult.setLogId(str7);
        enterFailed.setValue(enterRoomErrorResult);
        IRoomEnterExtensionMonitor iRoomEnterExtensionMonitor = this.LIZ.b.LJJIZ;
        if (iRoomEnterExtensionMonitor != null) {
            iRoomEnterExtensionMonitor.addInfo(i, str, str3);
        }
        InterfaceC919800Zvz taskGraphV22 = this.LIZ.getTaskGraphV2();
        if (taskGraphV22 != null) {
            RoomError roomError = new RoomError(i);
            roomError.LIZIZ = 205;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enter room request failure, errMsg = ");
            sb2.append(str);
            String strRelease2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
            roomError.LIZJ = strRelease2;
            if (str2 == null) {
                str2 = "";
            }
            roomError.LIZLLL = str2;
            taskGraphV22.LIZ(C919700Zvp.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
        }
    }
}
