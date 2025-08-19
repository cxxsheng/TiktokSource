package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.anchorv4.voavhs.detailimages.LargeImageView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DVI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DVI extends TransitionViewHolder {
    public C0DVN a;
    public final LargeImageView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DVI(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m77);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LargeImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
