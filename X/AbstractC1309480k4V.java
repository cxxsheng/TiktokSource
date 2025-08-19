package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309480k4V extends AbstractC1309890k5A<Aweme> {
    public Aweme d;

    public abstract TextView LJIIIIZZ();

    public abstract ImageView LJIIIZ();

    public abstract LottieAnimationView LJIIJ();

    public abstract View LJIIJJI();

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZ() {
        super.LIZ();
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZJ() {
        super.LIZJ();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1309480k4V(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1309890k5A
    public final Aweme LJII(Object parentInput) {
        Intrinsics.checkNotNullParameter(parentInput, "parentInput");
        if (!(parentInput instanceof Aweme)) {
            return null;
        }
        return parentInput;
    }
}
