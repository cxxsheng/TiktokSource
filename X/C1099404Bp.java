package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.commerce.sdk.feed.video.product.ECDotLayout;
import com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1099404Bp extends AbstractECVideoViewHolder {
    public final Context LIZIZ;
    public final FrameLayout LIZJ;
    public final FeedParam LIZLLL;
    public final Object LJ;
    public Aweme LJFF;
    public C048M LJI;
    public Function2<? super C1029800cnP, ? super Integer, Unit> LJII;
    public Function2<? super C1029800cnP, ? super Integer, Unit> LJIIIIZZ;

    @Override // X.InterfaceC1668770tQ0
    public final boolean isVisible() {
        C048M c048m;
        FrameLayout frameLayout = this.LIZJ;
        if (frameLayout != null && frameLayout.getVisibility() == 0 && (c048m = this.LJI) != null && c048m.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1668770tQ0
    public final void LJII(Aweme aweme) throws Resources.NotFoundException {
        C1029530cmy c1029530cmy;
        List<C1029800cnP> listLIZLLL;
        ViewGroup.LayoutParams layoutParams;
        this.LJFF = aweme;
        C048M c048m = this.LJI;
        if (c048m != null) {
            c048m.setVisibility(8);
        }
        Object obj = null;
        if (aweme != null) {
            obj = aweme.mallVideoLiveCardData;
        }
        if (!(obj instanceof C1029530cmy) || (c1029530cmy = (C1029530cmy) obj) == null || (listLIZLLL = c1029530cmy.LIZLLL()) == null || listLIZLLL.isEmpty()) {
            return;
        }
        if (this.LJI == null) {
            this.LJI = new C048M(this.LIZIZ);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            FrameLayout frameLayout = this.LIZJ;
            if (frameLayout != null) {
                frameLayout.addView(this.LJI, layoutParams2);
            }
            FrameLayout frameLayout2 = this.LIZJ;
            if (frameLayout2 != null && (layoutParams = frameLayout2.getLayoutParams()) != null) {
                layoutParams.width = -2;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, layoutParams);
            }
            FrameLayout frameLayout3 = this.LIZJ;
            if (frameLayout3 != null) {
                C1214150hak.LJIIIIZZ(frameLayout3, DuxUnitExtensionKt.dp2px(8));
            }
            FrameLayout frameLayout4 = this.LIZJ;
            if (frameLayout4 != null) {
                C1214150hak.LJFF(frameLayout4, DuxUnitExtensionKt.dp2px(4));
            }
        }
        this.LJII = new ALambdaS600S0200000_24(aweme, this, 5);
        ALambdaS961S0100000_24 aLambdaS961S0100000_24 = new ALambdaS961S0100000_24(this, 42);
        this.LJIIIIZZ = aLambdaS961S0100000_24;
        C048M c048m2 = this.LJI;
        if (c048m2 != null) {
            Function2<? super C1029800cnP, ? super Integer, Unit> function2 = this.LJII;
            c048m2.c = aLambdaS961S0100000_24;
            c048m2.d = listLIZLLL;
            c048m2.e = 0;
            Context context = c048m2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1099704Bs c1099704Bs = new C1099704Bs(listLIZLLL, context);
            ViewPager viewPager = c048m2.a;
            if (viewPager != null) {
                viewPager.setAdapter(c1099704Bs);
            }
            c1099704Bs.b = function2;
            ViewPager viewPager2 = c048m2.a;
            if (viewPager2 != null) {
                viewPager2.addOnPageChangeListener(c048m2);
            }
            if (listLIZLLL.size() <= 1) {
                ECDotLayout eCDotLayout = c048m2.b;
                if (eCDotLayout != null) {
                    eCDotLayout.setVisibility(8);
                }
            } else {
                ECDotLayout eCDotLayout2 = c048m2.b;
                if (eCDotLayout2 != null) {
                    eCDotLayout2.setVisibility(0);
                }
                ECDotLayout eCDotLayout3 = c048m2.b;
                if (eCDotLayout3 != null) {
                    eCDotLayout3.setDotNum(listLIZLLL.size());
                }
                ECDotLayout eCDotLayout4 = c048m2.b;
                if (eCDotLayout4 != null) {
                    eCDotLayout4.setDotSelected(0);
                }
            }
        }
        C048M c048m3 = this.LJI;
        if (c048m3 != null) {
            c048m3.setVisibility(0);
        }
        FrameLayout frameLayout5 = this.LIZJ;
        if (frameLayout5 != null) {
            frameLayout5.setVisibility(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.feed.viewholderdecorator.AbstractECVideoViewHolder, X.InterfaceC1668770tQ0
    public final void LIZJ(int i, Aweme aweme) {
        List<C1029800cnP> list;
        Object orNull;
        Function2<? super C1029800cnP, ? super Integer, Unit> function2;
        C048M c048m = this.LJI;
        if (c048m != null && (list = c048m.d) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, c048m.e)) != null && (function2 = c048m.c) != null) {
            function2.invoke(orNull, Integer.valueOf(c048m.e));
        }
    }

    public C1099404Bp(Context context, FrameLayout frameLayout, FeedParam feedParam, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = context;
        this.LIZJ = frameLayout;
        this.LIZLLL = feedParam;
        this.LJ = obj;
    }
}
