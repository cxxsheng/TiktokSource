package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSF {
    public final Function0<Unit> LIZ;
    public final Function1<View, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0TSF(Function0<Unit> quickPublishClick, Function1<? super View, Unit> quickPublishIconReady) {
        Intrinsics.checkNotNullParameter(quickPublishClick, "quickPublishClick");
        Intrinsics.checkNotNullParameter(quickPublishIconReady, "quickPublishIconReady");
        this.LIZ = quickPublishClick;
        this.LIZIZ = quickPublishIconReady;
    }
}
