package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0thr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679840thr extends C14CQ {
    public final View h;
    public final LottieAnimationView i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1679840thr(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.em0);
        this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p9o);
    }
}
