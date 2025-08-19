package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.SearchDoubleLineTextContainer;
import com.ss.android.ugc.aweme.discover.model.CommonInfo;
import com.ss.android.ugc.aweme.discover.model.DoubleCommonInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YMJ extends C0YK5 {
    public final C877050YMa LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YMJ(final ViewGroup recommendContainer, final CommodityContentRecommendListener listener, final Integer num) {
        super(recommendContainer, listener);
        Intrinsics.checkNotNullParameter(recommendContainer, "recommendContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C877050YMa c877050YMa = new C877050YMa(recommendContainer, listener, num);
        this.LIZLLL = c877050YMa;
        ((ArrayList) this.LIZJ).add(c877050YMa);
        ((ArrayList) this.LIZJ).add(new C0YK6(recommendContainer, listener, num) { // from class: X.0YMs
            public final RecommendListener LIZ;
            public final Integer LIZIZ;
            public final Lazy LIZJ;

            @Override // X.C0YK6
            public final View getContainerView() {
                Object value = this.LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return (View) value;
            }

            @Override // X.C0YK6
            public final boolean LIZ(ProductRecommendInfo recommendInfo) {
                Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
                if (recommendInfo.getDoubleCommonInfos() != null) {
                    return true;
                }
                return false;
            }

            @Override // X.C0YK6
            public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
                Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
                DoubleCommonInfo doubleCommonInfos = recommendInfo.getDoubleCommonInfos();
                if (doubleCommonInfos != null) {
                    Object value = this.LIZJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    SearchDoubleLineTextContainer searchDoubleLineTextContainer = (SearchDoubleLineTextContainer) value;
                    Integer num2 = this.LIZIZ;
                    searchDoubleLineTextContainer.getClass();
                    List<CommonInfo> infos = doubleCommonInfos.getInfos();
                    if (infos != null && !infos.isEmpty()) {
                        searchDoubleLineTextContainer.setVisibility(0);
                        if (infos.size() == 1) {
                            searchDoubleLineTextContainer.LIZ(infos.get(0), num2);
                            return;
                        }
                        if (searchDoubleLineTextContainer.f) {
                            Context context = searchDoubleLineTextContainer.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            C290220BIz c290220BIz = new C290220BIz(context);
                            ViewGroup.LayoutParams layoutParams = searchDoubleLineTextContainer.getLayoutParams();
                            layoutParams.height = C0YN2.LJI(c290220BIz).LIZIZ;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchDoubleLineTextContainer, layoutParams);
                            searchDoubleLineTextContainer.f = false;
                        }
                        searchDoubleLineTextContainer.g = new ALambdaS295S0300000_21(searchDoubleLineTextContainer, (SearchDoubleLineTextContainer) infos, (List<CommonInfo>) num2, (Integer) 7);
                        if (searchDoubleLineTextContainer.getMeasuredWidth() <= 0) {
                            return;
                        }
                        Function0<Unit> function0 = searchDoubleLineTextContainer.g;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        searchDoubleLineTextContainer.g = null;
                        return;
                    }
                    searchDoubleLineTextContainer.setVisibility(8);
                }
            }

            {
                Intrinsics.checkNotNullParameter(recommendContainer, "container");
                Intrinsics.checkNotNullParameter(listener, "host");
                this.LIZ = listener;
                this.LIZIZ = num;
                this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(recommendContainer, 264));
            }
        });
    }
}
