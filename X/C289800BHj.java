package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289800BHj extends RecyclerView.ViewHolder {
    public final View a;
    public final OpenAnnounceChooseConfig b;
    public final View c;
    public final ImageView d;
    public final View e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public ImageView i;
    public TextView j;
    public ConstraintLayout k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f1389m;
    public final TextView n;
    public final LinearLayout o;
    public final TextView p;
    public final TextView q;
    public final View r;
    public final View s;

    /* renamed from: t, reason: collision with root package name */
    public final View f1390t;
    public final View u;
    public View v;
    public AnnounceChooseViewModel w;

    public final void h2(C289810BHk data) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(data, "data");
        ImageView imageView2 = this.d;
        if (imageView2 != null) {
            imageView2.setVisibility(data.LIZJ);
        }
        ImageView imageView3 = this.d;
        if (imageView3 != null && imageView3.getVisibility() == 0) {
            int i = data.LIZLLL;
            if (i == 1) {
                ImageView imageView4 = this.d;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.__res_0x7f085fb3);
                }
            } else if (i == 0) {
                ImageView imageView5 = this.d;
                if (imageView5 != null) {
                    imageView5.setImageResource(R.drawable.__res_0x7f085fb5);
                }
            } else if ((i == -1 || i == -2) && (imageView = this.d) != null) {
                imageView.setImageResource(R.drawable.__res_0x7f085fb4);
            }
            View view = this.c;
            if (view != null) {
                LayoutParamExtensionsKt.LJIIL(view, C1621630sBy.LIZJ(12.0f));
                return;
            }
            return;
        }
        View view2 = this.c;
        if (view2 == null) {
            return;
        }
        LayoutParamExtensionsKt.LJIIL(view2, C1621630sBy.LIZJ(10.0f));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C289800BHj(View itemRootView, OpenAnnounceChooseConfig openAnnounceChooseConfig) {
        super(itemRootView);
        Intrinsics.checkNotNullParameter(itemRootView, "itemRootView");
        this.a = itemRootView;
        this.b = openAnnounceChooseConfig;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.r5__res_0x7f0a77b1);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.az2);
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._1_n_res_0x7f0ab782);
        this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.n_d_res_0x7f0a5f81);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.k___res_0x7f0a4cb5);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._1ol_res_0x7f0ab40e);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._1og_res_0x7f0ab409);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._1of_res_0x7f0ab408);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.m___res_0x7f0a590d);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.blb);
        this.k = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.ohj);
        this.l = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.cn__res_0x7f0a15cb);
        this.f1389m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.cn_);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.vrx);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._1py_res_0x7f0ab443);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._1px_res_0x7f0ab442);
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.h6c);
        this.f1390t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.f_u);
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.d_p_res_0x7f0a2033);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.f_4);
    }
}
