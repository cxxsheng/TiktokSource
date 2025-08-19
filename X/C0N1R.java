package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedFrameLayout;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.FrameComponentParams;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1R, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N1R extends BaseComponent implements C0N1Q {
    public static final /* synthetic */ int LJIIJ = 0;
    public ECRoundedFrameLayout LJIIIIZZ;
    public final List<C0N1O> LJIIIZ;

    @Override // X.C0N1O
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C0N1O
    public final boolean LIZLLL(C590980Mzt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // X.C0N1O
    public final void LJFF() {
    }

    @Override // X.C0N1O
    public final String getComponentName() {
        return "Frame";
    }

    @Override // X.C0N1Q
    public final void isContainer() {
    }

    @Override // X.C0N1Q
    public final List<C0N1O> getItems() {
        return this.LJIIIZ;
    }

    @Override // X.C0N1O
    public final View getView() {
        ECRoundedFrameLayout eCRoundedFrameLayout = this.LJIIIIZZ;
        if (eCRoundedFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
            return null;
        }
        return eCRoundedFrameLayout;
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        super.updateData(obj);
    }

    public C0N1R(C0N1N c0n1n) {
        super(c0n1n);
        this.LJIIIZ = new ArrayList();
    }

    @Override // X.C0N1Q
    public final void LIZ(C0N1O component) {
        Intrinsics.checkNotNullParameter(component, "component");
        ((ArrayList) this.LJIIIZ).add(component);
    }

    @Override // X.C0N1O
    public final View LIZJ(ViewGroup parent, LayoutItem layoutItem) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        return LJIIIIZZ(parent, layoutItem);
    }

    @Override // X.C0N1Q
    public final ViewGroup LJIIIIZZ(ViewGroup parent, LayoutItem layoutItem) {
        FrameComponentParams frameComponentParams;
        float dp;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(layoutItem, "layoutItem");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECRoundedFrameLayout eCRoundedFrameLayout = new ECRoundedFrameLayout(context, null, 6);
        this.LJIIIIZZ = eCRoundedFrameLayout;
        LJIIIZ(parent, eCRoundedFrameLayout, layoutItem.getParams(), layoutItem.getId());
        BaseComponentParams params = layoutItem.getParams();
        if (params instanceof FrameComponentParams) {
            frameComponentParams = (FrameComponentParams) params;
        } else {
            frameComponentParams = null;
        }
        if (frameComponentParams != null) {
            ECRoundedFrameLayout eCRoundedFrameLayout2 = this.LJIIIIZZ;
            if (eCRoundedFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
                eCRoundedFrameLayout2 = null;
            }
            eCRoundedFrameLayout2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(frameComponentParams.getBackground()));
            Integer cornerRadius = frameComponentParams.getCornerRadius();
            if (cornerRadius != null) {
                dp = ECDensityUtil.INSTANCE.getDp(cornerRadius);
            } else {
                dp = 0.0f;
            }
            eCRoundedFrameLayout2.setRadius(dp);
        }
        ECRoundedFrameLayout eCRoundedFrameLayout3 = this.LJIIIIZZ;
        if (eCRoundedFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("frameLayout");
            return null;
        }
        return eCRoundedFrameLayout3;
    }
}
