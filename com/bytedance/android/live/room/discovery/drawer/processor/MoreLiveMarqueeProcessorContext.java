package com.bytedance.android.live.room.discovery.drawer.processor;

import O.O;
import X.C1E2R;
import X.C950490ajU;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC1702506eq;
import android.os.SystemClock;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MoreLiveMarqueeProcessorContext {
    public final RoomContext LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final long LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final long LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public int LJIIL;
    public C950490ajU LJIILIIL;
    public LiveEntranceStatus LJIILJJIL;
    public Function1<? super C950490ajU, Unit> LJIILL;
    public Function0<Unit> LJIILLIIL;

    public final boolean LIZ() {
        return ((Boolean) this.LJIIJ.getValue()).booleanValue();
    }

    public MoreLiveMarqueeProcessorContext(RoomContext roomContext, DataCenter dataCenter) {
        Integer numValueOf;
        String value;
        String value2;
        boolean zBooleanValue;
        long roomId;
        InterfaceC1702506eq interfaceC1702506eq;
        InterfaceC1162204Zt<Room> room;
        Room value3;
        String anchorId;
        InterfaceC1162204Zt<Room> room2;
        Room value4;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIo1;
        InterfaceC1162704Zy<String> interfaceC1162704ZyZo1;
        InterfaceC1162704Zy<String> interfaceC1162704ZyYo1;
        this.LIZ = roomContext;
        String str = "";
        this.LJII = "";
        Object obj = null;
        if (roomContext != null) {
            numValueOf = Integer.valueOf(roomContext.hashCode());
        } else {
            numValueOf = null;
        }
        this.LJIIIIZZ = numValueOf;
        this.LJIIIZ = SystemClock.elapsedRealtime();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(46));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(11));
        this.LJIILJJIL = LiveEntranceStatus.NOT_DISPLAYED;
        if (roomContext != null && (interfaceC1162704ZyYo1 = roomContext.yo1()) != null) {
            value = interfaceC1162704ZyYo1.getValue();
        } else {
            value = null;
        }
        this.LIZIZ = value;
        if (roomContext != null && (interfaceC1162704ZyZo1 = roomContext.zo1()) != null) {
            value2 = interfaceC1162704ZyZo1.getValue();
        } else {
            value2 = null;
        }
        this.LIZJ = value2;
        boolean zBooleanValue2 = false;
        if (roomContext != null && (interfaceC1702306eoIo1 = roomContext.Io1()) != null) {
            zBooleanValue = interfaceC1702306eoIo1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LIZLLL = zBooleanValue;
        if (roomContext != null && (room2 = roomContext.getRoom()) != null && (value4 = room2.getValue()) != null) {
            roomId = value4.getRoomId();
        } else {
            roomId = 0;
        }
        this.LJI = roomId;
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value3 = room.getValue()) != null && (anchorId = value3.getAnchorId()) != null) {
            str = anchorId;
        }
        this.LJII = str;
        if (roomContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) roomContext.Z8.LIZ(roomContext, RoomContext.S9[25])) != null) {
            zBooleanValue2 = ((Boolean) interfaceC1702506eq.getValue()).booleanValue();
        }
        this.LJ = zBooleanValue2;
        if (dataCenter != null) {
            try {
                HashMap map = (HashMap) dataCenter.get("data_room_business_extra", (String) null);
                if (map != null) {
                    obj = map.get("float_view_enter_room_business_tag");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.dra6.pro13.MoreLiveMarqueeProcessorContext", "getBusinessExtraMap", "java/lang/Exception", ProfileManager.VERSION);
                C1E2R.LIZ(O.C("getBusinessExtraMap error", e.getMessage()));
            }
        }
        if (Intrinsics.areEqual(obj, "more_live")) {
            this.LJFF = true;
        }
    }
}
