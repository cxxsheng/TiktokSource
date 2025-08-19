package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584910rEk extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int s = 0;
    public final InterfaceC286940B6j a;
    public final int b;
    public final int c;
    public final boolean d;
    public final SmartCircleImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final FrameLayout i;
    public final ViewGroup j;
    public final ImageView k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewGroup f3462m;
    public final HSImageView n;
    public C1584950rEo o;
    public int p;
    public int q;
    public IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView r;

    public final void h2(boolean z) {
        int childCount;
        Object obj;
        IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView;
        View viewAsView;
        long jLongValue;
        C1584960rEp c1584960rEp;
        Long lLJ;
        FrameLayout frameLayout = this.i;
        if (frameLayout != null) {
            childCount = frameLayout.getChildCount();
        } else {
            childCount = 0;
        }
        if (this.r != null && childCount > 0) {
            InterfaceC286940B6j interfaceC286940B6j = this.a;
            C1584950rEo c1584950rEo = this.o;
            if (c1584950rEo != null && (c1584960rEp = c1584950rEo.LIZ) != null && (lLJ = c1584960rEp.LJ()) != null) {
                jLongValue = lLJ.longValue();
            } else {
                jLongValue = 0;
            }
            if (interfaceC286940B6j.checkViewHolderVideoPlaying(jLongValue) && !z) {
                IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView2 = this.r;
                if (awemeCustomPureVideoPlayerView2 != null) {
                    awemeCustomPureVideoPlayerView2.resumeVideoPlayer();
                    return;
                }
                return;
            }
        }
        if (this.r == null) {
            this.r = C1584970rEq.LIZ().LIZ;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.i);
        IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView awemeCustomPureVideoPlayerView3 = this.r;
        if (awemeCustomPureVideoPlayerView3 != null && (viewAsView = awemeCustomPureVideoPlayerView3.asView()) != null) {
            if (viewAsView.getParent() != null) {
                ViewParent parent = viewAsView.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewAsView);
            }
            this.i.addView(viewAsView);
        }
        long jVideoPlayerPointer = this.a.videoPlayerPointer();
        C1584950rEo c1584950rEo2 = this.o;
        if (c1584950rEo2 != null && (obj = c1584950rEo2.LIZJ) != null && (awemeCustomPureVideoPlayerView = this.r) != null) {
            awemeCustomPureVideoPlayerView.startVideoPlayer(obj, this.p, this.q, jVideoPlayerPointer);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1584910rEk(View itemView, InterfaceC286940B6j callback, int i, int i2, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = i;
        this.c = i2;
        this.d = z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fr_res_0x7f0ac590);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SmartCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fw_res_0x7f0ac595);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fu_res_0x7f0ac593);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fv_res_0x7f0ac594);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fy_res_0x7f0ac597);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4g5_res_0x7f0ac5c8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fz_res_0x7f0ac598);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.l = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fo_res_0x7f0ac58d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.f3462m = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4ft_res_0x7f0ac592);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.n = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
    }
}
