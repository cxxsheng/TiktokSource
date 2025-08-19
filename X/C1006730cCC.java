package X;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.bizmodule.c2feed.dislike.NearbyC2LPPanel;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2FeedbackPresent$initNearbyC2LongPressPresenter$1;
import com.ss.android.ugc.aweme.bizmodule.common.tabmenu.base.NearbyTabPopupMenuManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0cCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006730cCC {
    public final InterfaceC1006750cCE LIZ;
    public final View LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public NearbyC2LPPanel LJFF;
    public Observer<BreakPointUpdate> LJI;

    public final Point LIZ() {
        return (Point) this.LIZLLL.getValue();
    }

    public C1006730cCC(NearbyC2FeedbackPresent$initNearbyC2LongPressPresenter$1 dislikeContext, View itemView) {
        Intrinsics.checkNotNullParameter(dislikeContext, "dislikeContext");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = dislikeContext;
        this.LIZIZ = itemView;
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(233));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(234));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS321S0000000_23.get$arr$(235));
    }

    public final void LIZIZ(float f, float f2, NearbyC2CardData nearbyC2CardData) {
        if (nearbyC2CardData == null) {
            return;
        }
        C972830bJW<NearbyTabPopupMenuManager> c972830bJW = NearbyTabPopupMenuManager.LJIJI;
        NearbyPageType nearbyPageType = NearbyPageType.TAB_NEARBY;
        NearbyTabPopupMenuManager nearbyTabPopupMenuManagerLIZ = C985030bdC.LIZ(nearbyPageType);
        if (nearbyTabPopupMenuManagerLIZ != null && nearbyTabPopupMenuManagerLIZ.LJFF()) {
            LIZ().x = (int) f;
            LIZ().y = (int) f2;
            Aweme aweme = nearbyC2CardData.getAweme();
            nearbyC2CardData.getPositionInModule(nearbyPageType);
            View view = this.LIZIZ;
            if (aweme != null) {
                view.getLocalVisibleRect((Rect) this.LJ.getValue());
                C1006740cCD c1006740cCD = new C1006740cCD(aweme, (Rect) this.LIZJ.getValue(), LIZ(), new ALambdaS563S0200000_38(view, this, 9));
                this.LIZ.LIZIZ().invoke(c1006740cCD.LIZIZ);
                Rect rect = c1006740cCD.LIZIZ;
                if (LIZ().y > rect.bottom) {
                    LIZ().y = rect.bottom - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                if (LIZ().y < rect.top) {
                    LIZ().y = rect.top + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                if (LIZ().x > rect.right) {
                    LIZ().x = rect.right - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                if (LIZ().x < rect.left) {
                    LIZ().x = rect.left + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                aweme.getAwemeType();
                NearbyC2LPPanel nearbyC2LPPanel = this.LJFF;
                if (nearbyC2LPPanel == null) {
                    nearbyC2LPPanel = new NearbyC2LPPanel(this.LIZ, ((Rect) this.LIZJ.getValue()).width());
                    this.LJFF = nearbyC2LPPanel;
                }
                nearbyC2LPPanel.LIZJ(c1006740cCD);
            }
        }
    }
}
