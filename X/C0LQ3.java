package X;

import com.bytedance.creativex.mediaimport.view.internal.MultiSelectStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LQ3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LQ3 {
    public final MultiSelectStrategy LIZ;
    public final C0LQ2 LIZIZ;
    public final C0LQ4 LIZJ;

    public C0LQ3() {
        MultiSelectStrategy multiSelectStrategy = MultiSelectStrategy.ALL;
        C0LQ2 c0lq2 = new C0LQ2();
        C0LQ5 singleSelectBehavior = new C0LQ4() { // from class: X.0LQ5
        };
        Intrinsics.checkNotNullParameter(multiSelectStrategy, "multiSelectStrategy");
        Intrinsics.checkNotNullParameter(singleSelectBehavior, "singleSelectBehavior");
        this.LIZ = multiSelectStrategy;
        this.LIZIZ = c0lq2;
        this.LIZJ = singleSelectBehavior;
    }
}
