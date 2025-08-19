package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877070YMc implements C0YK6 {
    public final RecommendListener LIZ;
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public ProductRecommendInfo LJI;

    @Override // X.C0YK6
    public final View getContainerView() {
        return LIZJ();
    }

    public final View LIZJ() {
        Object value = this.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getShopInfo() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0YK6
    public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
        String shopName;
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        this.LJI = recommendInfo;
        ShopInfo shopInfo = recommendInfo.getShopInfo();
        if (shopInfo != null) {
            String tag = shopInfo.getTag();
            boolean z = true;
            if ((tag != null && tag.length() != 0) || ((shopName = shopInfo.getShopName()) != null && shopName.length() != 0)) {
                this.LIZ.LJIIIIZZ(shopInfo);
                if (i > 2 && !this.LIZIZ) {
                    LIZJ().setBackgroundResource(R.drawable.__res_0x7f085486);
                } else {
                    LIZJ().setBackground(null);
                }
                LIZJ().setVisibility(0);
                String tag2 = shopInfo.getTag();
                if (tag2 != null && tag2.length() != 0) {
                    z = false;
                }
                if (z) {
                    Object value = this.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((View) value).setVisibility(8);
                    Object value2 = this.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((ImageView) value2).setVisibility(0);
                } else {
                    Object value3 = this.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                    ((View) value3).setVisibility(0);
                    Object value4 = this.LJFF.getValue();
                    Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                    ((ImageView) value4).setVisibility(8);
                    Object value5 = this.LIZLLL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
                    ((TextView) value5).setText(shopInfo.getTag());
                }
                Object value6 = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
                ((TextView) value6).setText(shopInfo.getShopName());
                Object value7 = this.LJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
                ((View) value7).requestLayout();
                return;
            }
        }
        LIZJ().setVisibility(8);
    }

    public C877070YMc(ViewGroup container, RecommendListener host, boolean z) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
        this.LIZIZ = z;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(container, 157));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 274));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 273));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 272));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(), new AbstractViewOnClickListenerC876530YKa() { // from class: X.0YMb
            @Override // X.AbstractViewOnClickListenerC876530YKa
            public final void LIZ() {
                ShopInfo shopInfo;
                ProductRecommendInfo productRecommendInfo = this.b.LJI;
                if (productRecommendInfo != null && (shopInfo = productRecommendInfo.getShopInfo()) != null) {
                    this.b.LIZ.LIZJ(shopInfo);
                }
            }
        });
    }
}
