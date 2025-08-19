package com.bytedance.android.livesdk.chatroom.newcontainer.business.common.logger.absevent;

import X.C910520Zh1;
import X.C920930Zxo;
import X.InterfaceC1616790s4A;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.room.RoomSession;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class AbsLiveRoomLoggerEvent {
    public final C920930Zxo LIZ;
    public final RoomSession LIZIZ;
    public final Disposable LIZJ;

    public void LJFF(boolean z, boolean z2, boolean z3) {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public void LJIIL() {
    }

    public final Bundle LIZ() {
        Bundle bundle = this.LIZ.LIZ;
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }

    public final String LIZJ() {
        String enterMerge = this.LIZIZ.LJFF.getEnterMerge();
        if (enterMerge == null) {
            return "";
        }
        return enterMerge;
    }

    public final String LIZLLL() {
        String enterType = this.LIZIZ.LJFF.getEnterType();
        Intrinsics.checkNotNullExpressionValue(enterType, "<get-enterType>(...)");
        return enterType;
    }

    public final Bundle LIZIZ() {
        Bundle enterLiveExtra;
        Bundle bundle = this.LIZ.LIZ;
        if (bundle == null || (enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle)) == null) {
            return new Bundle();
        }
        return enterLiveExtra;
    }

    public final boolean LJ() {
        Room room = this.LIZ.LJ;
        if (room != null) {
            return room.isThirdParty;
        }
        return LIZ().getBoolean("live.intent.extra.IS_THIRD_PARTY", false);
    }

    public AbsLiveRoomLoggerEvent(C920930Zxo liveRoomLoggerV2, RoomSession session) {
        Intrinsics.checkNotNullParameter(liveRoomLoggerV2, "liveRoomLoggerV2");
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = liveRoomLoggerV2;
        this.LIZIZ = session;
        C910520Zh1 c910520Zh1 = liveRoomLoggerV2.LJIIJJI;
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) c910520Zh1.b.LIZ(c910520Zh1, C910520Zh1.c[0])).onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 156), 57));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.LIZJ = disposableSubscribe;
    }
}
