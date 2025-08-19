package X;

import android.animation.TypeEvaluator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import com.ss.android.ugc.aweme.widget.SearchCommodityAccessibleTabTextView;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177050gcu implements InterfaceC1177200gd9<ColorStateList> {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final C1185720gqt LJ = new C1185720gqt();

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0gd3] */
    @Override // X.InterfaceC1177200gd9
    public final InterfaceC1177720gdz<ColorStateList> LIZ(C1177230gdC buildParams) {
        final DmtTabLayout dmtTabLayout;
        int i;
        Intrinsics.checkNotNullParameter(buildParams, "buildParams");
        Context context = buildParams.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        View viewLJ = C893090Yu0.LIZ(fragmentActivity).ul1().LJ(PropertyHolderViewTag.TAB_LAYOUT);
        if (viewLJ instanceof DmtTabLayout) {
            dmtTabLayout = (DmtTabLayout) viewLJ;
        } else {
            dmtTabLayout = null;
        }
        this.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0616ee);
        Integer numLIZJ = C1170870gSw.LIZJ(fragmentActivity, R.color.TextPrimary);
        if (numLIZJ != null) {
            this.LIZIZ = numLIZJ.intValue();
        }
        boolean zLIZ = C860140Xhx.LIZ();
        int i2 = R.color.TextSecondary;
        if (zLIZ) {
            i = R.color.TextSecondary;
        } else {
            i = R.color.__res_0x7f060198;
        }
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, i);
        if (!C860140Xhx.LIZ()) {
            i2 = R.color.__res_0x7f060198;
        }
        Integer numLIZJ2 = C1170870gSw.LIZJ(fragmentActivity, i2);
        if (numLIZJ2 != null) {
            this.LIZLLL = numLIZJ2.intValue();
        }
        final ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{this.LIZ, this.LIZJ});
        final ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{android.R.attr.state_selected}, new int[0]}, new int[]{this.LIZIZ, this.LIZLLL});
        final ?? r11 = new TypeEvaluator<ColorStateList>() { // from class: X.0gd3
            public final int[][] LIZ = {new int[]{android.R.attr.state_selected}, new int[0]};

            @Override // android.animation.TypeEvaluator
            public final ColorStateList evaluate(float f, ColorStateList colorStateList3, ColorStateList colorStateList4) {
                ColorStateList colorStateList5 = colorStateList3;
                ColorStateList colorStateList6 = colorStateList4;
                if (colorStateList5 != null && colorStateList6 != null) {
                    return new ColorStateList(this.LIZ, new int[]{this.LIZIZ.LJ.evaluate(f, Integer.valueOf(colorStateList5.getColorForState(this.LIZ[0], colorStateList5.getDefaultColor())), Integer.valueOf(colorStateList6.getColorForState(this.LIZ[0], colorStateList6.getDefaultColor()))).intValue(), this.LIZIZ.LJ.evaluate(f, Integer.valueOf(colorStateList5.getColorForState(this.LIZ[1], colorStateList5.getDefaultColor())), Integer.valueOf(colorStateList6.getColorForState(this.LIZ[1], colorStateList6.getDefaultColor()))).intValue()});
                }
                return colorStateList5;
            }
        };
        return new PropertyHolder<ColorStateList>(colorStateList, colorStateList2, r11) { // from class: X.0gcz
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(ColorStateList colorStateList3) {
                SearchTabWithTagView searchTabWithTagView;
                ColorStateList property = colorStateList3;
                Intrinsics.checkNotNullParameter(property, "property");
                C1177050gcu c1177050gcu = this.LJII;
                DmtTabLayout dmtTabLayout2 = dmtTabLayout;
                c1177050gcu.getClass();
                if (dmtTabLayout2 != null) {
                    int tabCount = dmtTabLayout2.getTabCount();
                    for (int i3 = 0; i3 < tabCount; i3++) {
                        DmtTabLayout.Tab tabAt = dmtTabLayout2.getTabAt(i3);
                        if (tabAt != null) {
                            View customView = tabAt.getCustomView();
                            if (customView instanceof SearchTabTextView) {
                                ((TextView) customView).setTextColor(property);
                            } else {
                                View viewLIZIZ = null;
                                if ((customView instanceof SearchTabWithTagView) && (searchTabWithTagView = (SearchTabWithTagView) customView) != null) {
                                    viewLIZIZ = searchTabWithTagView.LIZIZ();
                                }
                                if (viewLIZIZ instanceof SearchTabTextView) {
                                    ((TextView) viewLIZIZ).setTextColor(property);
                                }
                                if (viewLIZIZ instanceof SearchCommodityAccessibleTabTextView) {
                                    ((TextView) viewLIZIZ).setTextColor(property);
                                }
                            }
                        }
                    }
                }
            }
        };
    }
}
