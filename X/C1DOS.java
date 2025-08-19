package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.Banner;
import com.ss.android.ugc.aweme.music.uipack.view.IndicatorView;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOS, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DOS {
    public static final List<Banner> LJIIJ = Arrays.asList(new Banner());
    public final Context LIZ;
    public final View LIZIZ;
    public final C1DP7 LIZJ;
    public final C1774670wAo LIZLLL;
    public final C0RHI LJ;
    public C1DO0 LJFF;
    public final ViewPager LJI;
    public final IndicatorView LJII;
    public final View LJIIIIZZ;
    public final FrameLayout LJIIIZ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1DOy] */
    public C1DOS(Context context, View rootView, C2259461DOz c2259461DOz) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = context;
        this.LIZIZ = rootView;
        this.LIZJ = c2259461DOz;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.viewpager);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJI = viewPager;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.gag);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        IndicatorView indicatorView = (IndicatorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJII = indicatorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.bn__res_0x7f0a0f22);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.LJIIIZ = frameLayout;
        ?? r2 = new C0QPR() { // from class: X.1DOy
            @Override // X.C0QPR
            public final void LIZ(Banner banner, int i) {
                C1DP7 c1dp7;
                Intrinsics.checkNotNullParameter(banner, "banner");
                C1DOS c1dos = this.LIZ;
                C1DO0 c1do0 = c1dos.LJFF;
                if (c1do0 != null && (c1dp7 = c1dos.LIZJ) != null) {
                    c1dp7.LIZ(c1do0, banner, i);
                }
            }

            @Override // X.C0QPR
            public final void LIZIZ(Banner banner, int i) {
                C1DP7 c1dp7;
                Intrinsics.checkNotNullParameter(banner, "banner");
                C1DOS c1dos = this.LIZ;
                C1DO0 c1do0 = c1dos.LJFF;
                if (c1do0 != null && (c1dp7 = c1dos.LIZJ) != null) {
                    c1dp7.LIZIZ(c1do0, banner, i);
                }
            }
        };
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        layoutParams.height = (int) ((UIUtils.getScreenWidth(context) - ((int) (UIUtils.dip2Px(context, 16.0f) * r5))) * 0.26239067f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        final int iDip2Px = (int) UIUtils.dip2Px(context, 2);
        frameLayout.setOutlineProvider(new ViewOutlineProvider(iDip2Px) { // from class: X.08JC
            public final int LIZ;

            {
                this.LIZ = iDip2Px;
            }

            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.LIZ);
            }
        });
        frameLayout.setClipToOutline(true);
        this.LIZLLL = new C1774670wAo(viewPager);
        C0RHI c0rhi = new C0RHI(r2);
        this.LJ = c0rhi;
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        Context context2 = rootView.getContext();
        if (context2 != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context2.getResources(), "status_bar_height", "dimen", "android")) > 0) {
            dimensionPixelSize = context2.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        layoutParams2.height = dimensionPixelSize;
        ViewCompat.setLayoutDirection(indicatorView, 0);
        viewPager.setAdapter(new C1ASG(c0rhi));
        viewPager.setImportantForAccessibility(2);
    }
}
