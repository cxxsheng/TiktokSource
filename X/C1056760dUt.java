package X;

import androidx.core.util.Consumer;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1056760dUt {
    public final CommentListPageFragment LIZ;

    public C1056760dUt(CommentListPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public final void LIZIZ(final C1055330dSa c1055330dSa) {
        Lifecycle lifecycle = this.LIZ.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        C1058670dXy.LIZ(lifecycle, c1055330dSa);
        C1059960da3.LIZ(this.LIZ, C1058870dYI.class, new ALambdaS497S0200000_24(this, (C1056760dUt) c1055330dSa, (AbstractC1038750d1q<?, ?>) 60));
        C1059960da3.LJFF(this.LIZ, new ALambdaS497S0200000_24(this, (C1056760dUt) c1055330dSa, (AbstractC1038750d1q<?, ?>) 61));
        this.LIZ.d.LIZ(C1058890dYK.class, new Consumer<AbstractC1058070dX0>() { // from class: X.0dUv
            @Override // androidx.core.util.Consumer
            public final void accept(AbstractC1058070dX0 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                C1056760dUt c1056760dUt = this.LIZ;
                AbstractC1038750d1q<?, ?> abstractC1038750d1q = c1055330dSa;
                C1056890dV6 c1056890dV6 = C1056890dV6.LIZ;
                c1056760dUt.getClass();
                C1056760dUt.LIZ(abstractC1038750d1q, c1056890dV6);
                this.LIZ.LIZ.d.LIZIZ(C1058890dYK.class, this);
            }
        });
        C1059960da3.LIZIZ(this.LIZ, C968000bBj.class, new ALambdaS497S0200000_24(this, (C1056760dUt) c1055330dSa, (AbstractC1038750d1q<?, ?>) 62));
    }

    public static void LIZ(AbstractC1038750d1q abstractC1038750d1q, C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (abstractC1038750d1q != null) {
            abstractC1038750d1q.LJFF(event);
        }
    }
}
