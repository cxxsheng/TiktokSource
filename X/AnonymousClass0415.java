package X;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0415, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0415 implements TTCJPayLoadingAdapter<AnonymousClass0414> {
    @Override // com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter
    public final void onHide(AnonymousClass0414 anonymousClass0414) {
        AnonymousClass0414 anonymousClass04142 = anonymousClass0414;
        if (anonymousClass04142 != null) {
            ImageView imageView = anonymousClass04142.b;
            if (imageView != null) {
                imageView.clearAnimation();
            }
            anonymousClass04142.a.setVisibility(8);
        }
    }

    @Override // com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter
    public final void onShow(AnonymousClass0414 anonymousClass0414) {
        AnonymousClass0414 anonymousClass04142 = anonymousClass0414;
        if (anonymousClass04142 != null) {
            anonymousClass04142.a.setVisibility(0);
            ImageView imageView = anonymousClass04142.b;
            if (imageView != null) {
                imageView.clearAnimation();
                ((AnimationDrawable) anonymousClass04142.b.getDrawable()).start();
            }
        }
    }

    @Override // com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter
    public final AnonymousClass0414 initLoadingView(Context p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AnonymousClass0414 anonymousClass0414 = new AnonymousClass0414(p0);
        anonymousClass0414.setMessage(str);
        return anonymousClass0414;
    }

    @Override // com.android.ttcjpaysdk.base.adapter.TTCJPayLoadingAdapter
    public final void textAndBackgroundVisible(AnonymousClass0414 anonymousClass0414, boolean z) {
        AnonymousClass0414 anonymousClass04142 = anonymousClass0414;
        if (anonymousClass04142 != null) {
            if (!z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(anonymousClass04142.a, R.id.f_x_res_0x7f0a2cfc).setBackground(null);
                anonymousClass04142.c.setVisibility(8);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(anonymousClass04142.a, R.id.f_x_res_0x7f0a2cfc).setBackground(anonymousClass04142.getResources().getDrawable(R.drawable.__res_0x7f080b08));
                anonymousClass04142.c.setVisibility(0);
            }
        }
    }
}
