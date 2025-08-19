package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout;
import com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N1c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591330N1c extends BaseComponent implements C0N1Q {
    public static final /* synthetic */ int LJIIJ = 0;
    public ECRoundedLinearLayout LJIIIIZZ;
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
        return "Linear";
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
        ECRoundedLinearLayout eCRoundedLinearLayout = this.LJIIIIZZ;
        if (eCRoundedLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("linearLayout");
            return null;
        }
        return eCRoundedLinearLayout;
    }

    @Override // com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponent, X.C0N1O
    public final void updateData(Object obj) {
        super.updateData(obj);
    }

    public C591330N1c(C0N1N c0n1n) {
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

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
    @Override // X.C0N1Q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.ViewGroup LJIIIIZZ(android.view.ViewGroup r7, com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem r8) {
        /*
            r6 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "layoutItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout r4 = new com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout
            android.content.Context r3 = r7.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r2 = 6
            r0 = 0
            r1 = 0
            r4.<init>(r3, r1, r2, r0)
            r6.LJIIIIZZ = r4
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r2 = r8.getParams()
            java.lang.String r0 = r8.getId()
            r6.LJIIIZ(r7, r4, r2, r0)
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.BaseComponentParams r5 = r8.getParams()
            boolean r0 = r5 instanceof com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.LinearComponentParams
            if (r0 == 0) goto Lb6
            com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.LinearComponentParams r5 = (com.bytedance.android.shopping.mall.homepage.card.flexible.component.containers.LinearComponentParams) r5
        L32:
            java.lang.String r4 = "linearLayout"
            if (r5 == 0) goto L7c
            com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout r3 = r6.LJIIIIZZ
            if (r3 != 0) goto L3e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r3 = r1
        L3e:
            java.lang.String r0 = r5.getBackground()
            if (r0 == 0) goto L4b
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r3.setBackgroundColor(r0)
        L4b:
            java.lang.Integer r2 = r5.getCornerRadius()
            if (r2 == 0) goto Lb4
            com.bytedance.android.ec.hybrid.list.util.ECDensityUtil r0 = com.bytedance.android.ec.hybrid.list.util.ECDensityUtil.INSTANCE
            int r0 = r0.getDp(r2)
            float r0 = (float) r0
        L58:
            r3.setRadius(r0)
            java.lang.String r2 = r5.getOrientation()
            java.lang.String r0 = "horizontal"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r0 = r0 ^ 1
            r3.setOrientation(r0)
            java.lang.String r2 = r5.getGravity()
            if (r2 == 0) goto L77
            int r0 = r2.hashCode()
            switch(r0) {
                case -1383228885: goto La9;
                case -1364013995: goto La3;
                case 115029: goto L98;
                case 3317767: goto L8e;
                case 108511772: goto L84;
                default: goto L77;
            }
        L77:
            r0 = 17
        L79:
            r3.setGravity(r0)
        L7c:
            com.bytedance.android.shopping.mall.homepage.card.common.ECRoundedLinearLayout r0 = r6.LJIIIIZZ
            if (r0 != 0) goto Lb9
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            return r1
        L84:
            java.lang.String r0 = "right"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L77
            r0 = 5
            goto L79
        L8e:
            java.lang.String r0 = "left"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L77
            r0 = 3
            goto L79
        L98:
            java.lang.String r0 = "top"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L77
            r0 = 48
            goto L79
        La3:
            java.lang.String r0 = "center"
            r2.equals(r0)
            goto L77
        La9:
            java.lang.String r0 = "bottom"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L77
            r0 = 80
            goto L79
        Lb4:
            r0 = 0
            goto L58
        Lb6:
            r5 = r1
            goto L32
        Lb9:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C591330N1c.LJIIIIZZ(android.view.ViewGroup, com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem):android.view.ViewGroup");
    }
}
