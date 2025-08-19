package X;

import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QTZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QTZ {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function1<AVMusic, Unit> LIZJ;
    public final Function1<? super Boolean, Unit> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0QTZ(Function0<Unit> entranceClick, Function0<Unit> closeClick, Function1<? super AVMusic, Unit> function1, Function1<? super Boolean, Unit> function12) {
        Intrinsics.checkNotNullParameter(entranceClick, "entranceClick");
        Intrinsics.checkNotNullParameter(closeClick, "closeClick");
        this.LIZ = entranceClick;
        this.LIZIZ = closeClick;
        this.LIZJ = function1;
        this.LIZLLL = function12;
    }
}
