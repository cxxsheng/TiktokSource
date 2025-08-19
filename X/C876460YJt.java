package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876460YJt {
    public final ViewGroup LIZ;
    public final RecommendListener LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final DmtTextView LIZ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView LIZIZ() {
        Object value = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final View LIZJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public C876460YJt(ViewGroup container, CommodityContentRecommendListener host, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = container;
        this.LIZIZ = host;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 256));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 252));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 257));
        this.LJ = lazy;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 254));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 255));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 253));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 251));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 250));
        this.LJIIIZ = lazy2;
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 249));
        this.LJIIJ = lazy3;
        if (num != null) {
            int iIntValue = num.intValue();
            try {
                Object value = lazy2.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ((View) value).setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.__res_0x7f0600f2, iIntValue, false));
                Object value2 = lazy.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                Context context2 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                ((DmtTextView) value2).setTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060198, iIntValue, false));
                DmtTextView dmtTextViewLIZIZ = LIZIZ();
                Context context3 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                dmtTextViewLIZIZ.setTextColor(C1184560gp1.LIZIZ(context3, R.color.__res_0x7f060198, iIntValue, false));
                Object value3 = lazy3.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                Context context4 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                ((View) value3).setBackgroundColor(C1184560gp1.LIZIZ(context4, R.color.__res_0x7f0600f2, iIntValue, false));
                DmtTextView dmtTextViewLIZ = LIZ();
                Context context5 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                dmtTextViewLIZ.setTextColor(C1184560gp1.LIZIZ(context5, R.color.__res_0x7f060198, iIntValue, false));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.mar10.rec2.sea343", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C10838045p c10838045p = new C10838045p((int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 6.0f));
        Object value4 = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((View) value4).setOutlineProvider(c10838045p);
        Object value5 = this.LJIIIIZZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        ((View) value5).setClipToOutline(true);
    }
}
