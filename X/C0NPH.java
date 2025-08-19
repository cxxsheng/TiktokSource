package X;

import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.TabIcon;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.view.ViewConfigHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0NPH, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NPH {
    public final ImageView LIZ;
    public final int LIZIZ;
    public ValueAnimator LIZJ;
    public MallCategoryTab LIZLLL;
    public boolean LJ;

    public final float LIZ(View view) {
        return ((view.getX() + view.getPaddingLeft()) + ((view.getMeasuredWidth() - r2) / 2)) - (this.LIZIZ / 2);
    }

    public C0NPH(ImageView indicator, C0NPR viewManager) {
        Intrinsics.checkNotNullParameter(indicator, "indicator");
        Intrinsics.checkNotNullParameter(viewManager, "viewManager");
        this.LIZ = indicator;
        this.LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LIZIZ(MallCategoryTab data, boolean z) {
        String tabId;
        int iIntValue;
        String selectedToolbarDarkColor;
        Integer numLIZ;
        String selectedToolbarLightColor;
        Integer numLIZ2;
        Intrinsics.checkNotNullParameter(data, "data");
        String tabId2 = data.getTabId();
        MallCategoryTab mallCategoryTab = this.LIZLLL;
        if (mallCategoryTab != null) {
            tabId = mallCategoryTab.getTabId();
        } else {
            tabId = null;
        }
        if (Intrinsics.areEqual(tabId2, tabId)) {
            return;
        }
        this.LIZLLL = data;
        C0NPL c0nplLIZIZ = ViewConfigHelper.LIZIZ();
        VectorDrawableCompat vectorDrawableCompatCreate = VectorDrawableCompat.create(this.LIZ.getResources(), c0nplLIZIZ.LJIIL, null);
        if (!z) {
            TabIcon iconConf = data.getIconConf();
            if (iconConf != null && (selectedToolbarLightColor = iconConf.getSelectedToolbarLightColor()) != null && selectedToolbarLightColor.length() != 0 && (numLIZ2 = ViewConfigHelper.LIZ(selectedToolbarLightColor)) != null) {
                iIntValue = numLIZ2.intValue();
            } else {
                iIntValue = c0nplLIZIZ.LJIILIIL;
            }
        } else {
            TabIcon iconConf2 = data.getIconConf();
            if (iconConf2 != null && (selectedToolbarDarkColor = iconConf2.getSelectedToolbarDarkColor()) != null && selectedToolbarDarkColor.length() != 0 && (numLIZ = ViewConfigHelper.LIZ(selectedToolbarDarkColor)) != null) {
                iIntValue = numLIZ.intValue();
            } else {
                iIntValue = c0nplLIZIZ.LJIILJJIL;
            }
        }
        if (vectorDrawableCompatCreate != null) {
            vectorDrawableCompatCreate.setTint(iIntValue);
        }
        this.LIZ.setImageDrawable(vectorDrawableCompatCreate);
    }
}
