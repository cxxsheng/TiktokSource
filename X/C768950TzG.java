package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C768950TzG {
    public final Function2<Long, Long, Unit> LIZ;
    public final Function1<Long, Unit> LIZIZ;
    public final Function1<Long, Unit> LIZJ;
    public final Function1<Long, Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final Function1<Long, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C768950TzG(Function2<? super Long, ? super Long, Unit> onSeekTime, Function1<? super Long, Unit> onPlayTimeUpdate, Function1<? super Long, Unit> cancel, Function1<? super Long, Unit> onScrolled, Function0<Unit> confirm, Function1<? super Long, Unit> onPlayEnd) {
        Intrinsics.checkNotNullParameter(onSeekTime, "onSeekTime");
        Intrinsics.checkNotNullParameter(onPlayTimeUpdate, "onPlayTimeUpdate");
        Intrinsics.checkNotNullParameter(cancel, "cancel");
        Intrinsics.checkNotNullParameter(onScrolled, "onScrolled");
        Intrinsics.checkNotNullParameter(confirm, "confirm");
        Intrinsics.checkNotNullParameter(onPlayEnd, "onPlayEnd");
        this.LIZ = onSeekTime;
        this.LIZIZ = onPlayTimeUpdate;
        this.LIZJ = cancel;
        this.LIZLLL = onScrolled;
        this.LJ = confirm;
        this.LJFF = onPlayEnd;
    }
}
