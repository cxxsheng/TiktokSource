package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14R0, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R0 {
    public final Aweme LIZ;
    public final C1038190d0w LIZIZ;
    public final Function1<? super Integer, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public C14R0(Aweme aweme, C1038190d0w partSeeExtra, Function1<? super Integer, Unit> function1, Function0<Unit> nextAction) {
        Intrinsics.checkNotNullParameter(partSeeExtra, "partSeeExtra");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        this.LIZ = aweme;
        this.LIZIZ = partSeeExtra;
        this.LIZJ = function1;
        this.LIZLLL = nextAction;
    }
}
