package X;

import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.room.engine.RoomEngine$lifecycleObserver$1;
import com.bytedance.android.livesdk.chatroom.room.preload.LiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.room.api.IRoomLifecycleObserver;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919600Zvf extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;
    public final IRoomLifecycleObserver c;
    public Bundle d;
    public String e;
    public final C903570ZQa f;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "InitRoomTaskV1";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("room_id", Long.valueOf(this.b.LJIIL));
        Object obj = this.b.LIZIZ.get("enter_from_merge");
        String str = "";
        if (obj == null) {
            obj = "";
        }
        linkedHashMap.put("enter_from_merge", obj);
        Object obj2 = this.b.LIZIZ.get("enter_method");
        if (obj2 != 0) {
            str = obj2;
        }
        linkedHashMap.put("enter_method", str);
        if (this.e.length() > 0) {
            linkedHashMap.put("error_return_status", this.e);
        }
        return linkedHashMap;
    }

    public final void LIZIZ(Room room) {
        InterfaceC1617040s4Z interfaceC1617040s4Z;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class);
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJ = iRoomContextService.getBottomToolbarService(abstractC904960ZVj.LJI, abstractC904960ZVj.LJIIL).LJ();
        if ((interfaceC1702406epLJ instanceof InterfaceC1617040s4Z) && (interfaceC1617040s4Z = (InterfaceC1617040s4Z) interfaceC1702406epLJ) != null) {
            interfaceC1617040s4Z.Oz0("pre_enter_end");
        }
        if (room == null) {
            return;
        }
        LiveSplitEnterRoomUtils liveSplitEnterRoomUtils = LiveSplitEnterRoomUtils.LIZ;
        RxBus.LIZJ().LIZ(new ApmTraceEvent("preload_enter", "invoke entrance preload"));
        this.c.onRoomPreloadV2(room);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x02e5  */
    @Override // X.AbstractC919760Zvv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r13) {
        /*
            Method dump skipped, instructions count: 960
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919600Zvf.LIZ(java.util.Map):void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZQa] */
    public C919600Zvf(AbstractC904960ZVj session, RoomEngine$lifecycleObserver$1 lifecycleObserver) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(lifecycleObserver, "lifecycleObserver");
        this.b = session;
        this.c = lifecycleObserver;
        this.e = "";
        this.f = new C0ZQO() { // from class: X.0ZQa
            @Override // X.C0ZQO
            public final C0ZQL LIZ() {
                boolean z;
                Room roomLJI = this.LIZ.b.LJI();
                if ((roomLJI == null && (roomLJI = this.LIZ.b.LJJZ) == null) || roomLJI.getExtension() == null) {
                    return null;
                }
                C0ZQL c0zql = new C0ZQL();
                LiveCoreSDKData.Extension extension = roomLJI.getExtension();
                if (extension != null && extension.layout == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c0zql.LIZ = z;
                LiveCoreSDKData.Extension extension2 = roomLJI.getExtension();
                if (extension2 != null) {
                    int i = extension2.displayMode;
                }
                CommentaryRoomInfo commentaryRoomInfo = roomLJI.commentaryRoomInfo;
                if (commentaryRoomInfo != null) {
                    String strValueOf = String.valueOf(commentaryRoomInfo.roomId);
                    Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                    c0zql.LIZJ = strValueOf;
                    String userIdStr = commentaryRoomInfo.getUserIdStr();
                    Intrinsics.checkNotNullExpressionValue(userIdStr, "getUserIdStr(...)");
                    c0zql.LIZIZ = userIdStr;
                    String str = commentaryRoomInfo.title;
                    if (str == null) {
                        str = "";
                    }
                    c0zql.LIZLLL = str;
                }
                return c0zql;
            }
        };
    }
}
