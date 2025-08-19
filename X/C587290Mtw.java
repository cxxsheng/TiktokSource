package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.feed.ECMallFeed;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mtw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C587290Mtw {
    public View LIZ;
    public View LIZIZ;
    public View LIZJ;
    public final /* synthetic */ ECMallFeed LIZLLL;

    public final void LIZ(boolean z) {
        List<View> listLIZJ;
        List<View> listLIZJ2;
        View view = this.LIZ;
        if (view == null) {
            return;
        }
        HybridAppInfoService.INSTANCE.getClass();
        boolean zLJIIJJI = HybridAppInfoService.LJIIJJI();
        if (!z) {
            view.setVisibility(8);
            if (zLJIIJJI) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = ECDensityUtil.INSTANCE.getDp(10);
                }
                view.requestLayout();
                return;
            }
            return;
        }
        if (zLJIIJJI) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = -2;
            }
            view.requestLayout();
        }
        if (this.LIZLLL.LJJJIL) {
            view.setVisibility(0);
            View view2 = this.LIZIZ;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.LIZIZ;
            if (view3 != null && (listLIZJ2 = C589700Mxp.LIZJ(view3)) != null) {
                Iterator<T> it = listLIZJ2.iterator();
                while (it.hasNext()) {
                    ((View) it.next()).setVisibility(0);
                }
            }
            View view4 = this.LIZJ;
            if (view4 != null) {
                view4.setVisibility(8);
                return;
            }
            return;
        }
        view.setVisibility(0);
        View view5 = this.LIZIZ;
        if (view5 != null) {
            view5.setVisibility(8);
        }
        View view6 = this.LIZJ;
        if (view6 != null) {
            view6.setVisibility(0);
        }
        View view7 = this.LIZJ;
        if (view7 != null && (listLIZJ = C589700Mxp.LIZJ(view7)) != null) {
            Iterator<T> it2 = listLIZJ.iterator();
            while (it2.hasNext()) {
                ((View) it2.next()).setVisibility(0);
            }
        }
    }

    public C587290Mtw(Context context, ECMallFeed eCMallFeed) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZLLL = eCMallFeed;
        InterfaceC587300Mtx interfaceC587300MtxMB = eCMallFeed.LIZIZ.mB();
        if (interfaceC587300MtxMB == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = interfaceC587300MtxMB.LIZIZ()) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3435, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, ECDensityUtil.INSTANCE.getDp(56)));
            if (eCMallFeed.LIZIZ.isDarkMode()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ft3)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0619e4));
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (interfaceC587300MtxMB == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = interfaceC587300MtxMB.LIZ()) == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3436, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ViewGroup.LayoutParams(-1, ECDensityUtil.INSTANCE.getDp(56)));
            if (eCMallFeed.LIZIZ.isDarkMode()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.fub)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f0619e4));
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3434, null, false);
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 instanceof FrameLayout) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) != null) {
            viewGroup2.addView(this.LIZIZ);
        }
        View view = this.LIZ;
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null) {
            viewGroup.addView(this.LIZJ);
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new ViewGroup.LayoutParams(-1, -2));
        }
        View view3 = this.LIZ;
        if (view3 != null) {
            view3.setVisibility(8);
        }
    }
}
