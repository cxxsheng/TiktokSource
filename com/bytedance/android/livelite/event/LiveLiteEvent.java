package com.bytedance.android.livelite.event;

import X.AbstractC280210Aro;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveLiteEvent extends AbstractC280210Aro {
    public static final LiveLiteEvent LIZ = new LiveLiteEvent();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(205));

    public static AbstractC280210Aro LJIIIIZZ() {
        return (AbstractC280210Aro) LIZIZ.getValue();
    }

    @Override // X.AbstractC280210Aro
    public final void LIZ(long j) {
        LJIIIIZZ().LIZ(j);
    }

    @Override // X.AbstractC280210Aro
    public final void LIZJ(int i, long j) {
        LJIIIIZZ().LIZJ(i, j);
    }

    @Override // X.AbstractC280210Aro
    public final void LJ(Bundle args, Room room, Pair enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(args, "args");
        LJIIIIZZ().LJ(args, room, enterParam);
    }

    @Override // X.AbstractC280210Aro
    public final void LJFF(Bundle args, Room room, Pair enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(args, "args");
        LJIIIIZZ().LJFF(args, room, enterParam);
    }

    @Override // X.AbstractC280210Aro
    public final void LJI(Bundle args, Room room, Pair enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(args, "args");
        LJIIIIZZ().LJI(args, room, enterParam);
    }

    @Override // X.AbstractC280210Aro
    public final void LJII(Bundle args, Room room, Pair enterParam) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(args, "args");
        LJIIIIZZ().LJII(args, room, enterParam);
    }

    @Override // X.AbstractC280210Aro
    public final void LIZLLL(Pair<String, String> enterParam, Room room, Bundle args, long j) {
        Intrinsics.checkNotNullParameter(enterParam, "enterParam");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(args, "args");
        LJIIIIZZ().LIZLLL(enterParam, room, args, j);
    }
}
