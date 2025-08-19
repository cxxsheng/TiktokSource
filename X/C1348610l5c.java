package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0l5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348610l5c extends BaseLottieCollectView {
    public final View LIZ;
    public final DuxTextView LIZIZ;
    public final LottieAnimationView LIZJ;

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseLottieCollectView
    public final LottieAnimationView collectAnimView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1340780ksz
    public final View rootView() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseCollectView
    public final TextView textView() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1340780ksz
    public final Context context() {
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1348610l5c(LottieAnimationView root, DuxTextView text, LottieAnimationView lottie) {
        super("listen_aweme_collect_anim_img_star/", "listen_aweme_collect_anim.json", new IntRange(0, 40), new IntRange(40, 64), new ALambdaS896S0100000_12(root, 507), null);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(lottie, "lottie");
        this.LIZ = root;
        this.LIZIZ = text;
        this.LIZJ = lottie;
    }
}
