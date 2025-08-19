package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AeR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188641AeR extends RecyclerView.ViewHolder {
    public final RemoteImageView a;
    public final View b;
    public final ImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final LottieAnimationView g;

    public final void i2(C2194521Anv c2194521Anv) {
        this.f.setVisibility(0);
        this.f.setText(C1103804Dh.LIZLLL(c2194521Anv.getDuration()));
    }

    public final void k2(C2194521Anv c2194521Anv) {
        String string = c2194521Anv.LJIIL;
        if (TextUtils.isEmpty(string)) {
            string = this.itemView.getResources().getString(R.string.__res_0x7f1160b0);
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setText(string);
        }
    }

    public final void h2(C2194521Anv c2194521Anv) {
        this.b.setVisibility(8);
        this.a.setVisibility(0);
        if (!TextUtils.isEmpty(c2194521Anv.getCoverUrl())) {
            FrescoHelper.bindImage(this.a, c2194521Anv.getCoverUrl());
        } else {
            FrescoHelper.bindDrawableResource(this.a, R.drawable.__res_0x7f084514);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2188641AeR(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb5);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nb6);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nbs);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xc_res_0x7f0abbb9);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xd_res_0x7f0abbba);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2xb_res_0x7f0abbb8);
        this.g = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.p_3);
    }

    public final void l2(boolean z, boolean z2) {
        int i = R.drawable.__res_0x7f084566;
        if (z) {
            if (z2) {
                i = R.drawable.__res_0x7f084573;
            }
            this.c.setImageResource(i);
            return;
        }
        this.c.setImageResource(R.drawable.__res_0x7f084566);
    }

    public final void j2(int i, int i2, boolean z) {
        boolean z2;
        if (i == i2) {
            z2 = true;
        } else {
            z2 = false;
        }
        l2(z2, z);
        LottieAnimationView lottieAnimationView = this.g;
        String str = C2191131AiS.LIZ;
        lottieAnimationView.setAnimation(C2191131AiS.LIZ);
        LottieAnimationView lottieAnimationView2 = this.g;
        if (i == i2) {
            lottieAnimationView2.setVisibility(0);
            if (z) {
                lottieAnimationView2.resumeAnimation();
                return;
            } else {
                lottieAnimationView2.pauseAnimation();
                return;
            }
        }
        lottieAnimationView2.setVisibility(8);
    }
}
