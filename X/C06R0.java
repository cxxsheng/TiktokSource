package X;

import android.view.View;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06R0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06R0 {
    public static C1873007Fd LIZ;
    public static Disposable LIZIZ;
    public static WeakReference<View> LIZJ;

    public static void LIZIZ(DataCenter dataCenter) {
        Room value;
        boolean z;
        View view;
        RoomAuthStatus roomAuthStatus;
        RoomAuthStatus roomAuthStatus2;
        RoomAuthStatus roomAuthStatus3;
        RoomAuthStatus.RoomAuthSpecialStyle roomAuthSpecialStyle;
        RoomAuthStatus.Style style;
        InterfaceC1162204Zt<Room> room;
        MiddlewareRoomContext.y8.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
        if (middlewareRoomContextLIZ != null && (room = middlewareRoomContextLIZ.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        boolean z2 = true;
        int i = 0;
        if (value != null && (roomAuthStatus2 = value.getRoomAuthStatus()) != null && ((int) roomAuthStatus2.landscape) == 2 && (roomAuthStatus3 = value.getRoomAuthStatus()) != null && (roomAuthSpecialStyle = roomAuthStatus3.roomAuthSpecialStyle) != null && (style = roomAuthSpecialStyle.landscapeStyle) != null && style.unableStyle == 1) {
            z = true;
        } else {
            z = false;
        }
        if (value != null && (roomAuthStatus = value.getRoomAuthStatus()) != null && ((int) roomAuthStatus.landscape) == 1) {
            z = true;
        }
        C1873007Fd c1873007Fd = LIZ;
        if (c1873007Fd == null || !c1873007Fd.LIZ()) {
            z2 = z;
        }
        WeakReference<View> weakReference = LIZJ;
        if (weakReference != null && (view = weakReference.get()) != null) {
            if (!z2) {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static void LIZ(View containerView, DataCenter dataCenter) {
        Disposable disposableLJII;
        Object obj;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        LIZJ = new WeakReference<>(containerView);
        C07GC.B2.getClass();
        LIZ = C07GL.LIZ(dataCenter).Rh0("room_auth_landscape");
        if (C07NN.LIZLLL(dataCenter).mg(PaidSceneEnum.ALL)) {
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            String str = "true";
            if (C07NN.LIZLLL(dataCenter).Hg(PaidSceneEnum.ALL)) {
                obj = "true";
            } else {
                obj = "false";
            }
            pairArr[0] = TuplesKt.to("has_buy_ticket", obj);
            C1873007Fd c1873007Fd = LIZ;
            if (c1873007Fd == null || !c1873007Fd.LIZ()) {
                str = "false";
            }
            pairArr[1] = TuplesKt.to("landscape_auth", str);
            c929640aBr.trace(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_ROOM_AUTH_MONITOR, MapsKt__MapsKt.mutableMapOf(pairArr), new LinkedHashMap(), "IN_ROOM", "ALL");
        }
        Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter).dB("room_auth_landscape");
        if (propertyDB != null) {
            disposableLJII = RxUtilKt.LJII(propertyDB, new ALambdaS887S0100000_3(dataCenter, 541));
        } else {
            disposableLJII = null;
        }
        LIZIZ = disposableLJII;
        LIZIZ(dataCenter);
    }
}
