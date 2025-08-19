package X;

import android.view.View;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756120TeZ {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function1<View, Unit> LIZLLL;
    public final Function1<Function0<Pair<Pair<Integer, Integer>, Pair<Integer, Integer>>>, Unit> LJ;

    public C756120TeZ(Function0 nextClick, Function1 quickPublishIconReady, Function1 quickPublishLocationAndSize, Function0 quickPublishClick, Function0 nextText) {
        Intrinsics.checkNotNullParameter(nextClick, "nextClick");
        Intrinsics.checkNotNullParameter(quickPublishClick, "quickPublishClick");
        Intrinsics.checkNotNullParameter(nextText, "nextText");
        Intrinsics.checkNotNullParameter(quickPublishIconReady, "quickPublishIconReady");
        Intrinsics.checkNotNullParameter(quickPublishLocationAndSize, "quickPublishLocationAndSize");
        this.LIZ = nextClick;
        this.LIZIZ = quickPublishClick;
        this.LIZJ = nextText;
        this.LIZLLL = quickPublishIconReady;
        this.LJ = quickPublishLocationAndSize;
    }
}
