package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SA2, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SA2 extends RecyclerView.ViewHolder {
    public final SimpleDraweeView a;
    public final StyleTextView b;
    public final ImageView c;
    public C05C1 d;
    public final ObjectAnimator e;

    public final void h2() {
        this.c.setVisibility(4);
        if (this.e.isRunning()) {
            this.e.cancel();
        }
        this.c.setRotation(0.0f);
    }

    public final void i2() {
        RoundingParams roundingParams = this.a.getHierarchy().getRoundingParams();
        if (roundingParams != null) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            roundingParams.setBorderWidth(UIUtils.dip2Px(context, 0.0f));
            roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f061bc7));
        } else {
            roundingParams = null;
        }
        this.a.getHierarchy().setRoundingParams(roundingParams);
        this.b.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f061be9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0SA2(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nf5);
        this.b = (StyleTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._26o_res_0x7f0abd31);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nf4);
        this.c = imageView;
        this.e = ObjectAnimator.ofFloat(imageView, "rotation", 0.0f, 360.0f);
    }
}
