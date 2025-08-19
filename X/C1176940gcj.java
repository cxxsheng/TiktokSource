package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.discover.ui.SearchTabTextView;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.search.ecommerce.api.vision.entrance.SearchScanHelper;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import com.ss.android.ugc.aweme.search.privacy.PrivacySearchManager;
import com.ss.android.ugc.aweme.widget.SearchCommodityAccessibleTabTextView;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176940gcj implements InterfaceC1177200gd9<Boolean> {
    public TextView LIZ;
    public ImageView LIZIZ;
    public DmtTabLayout LIZJ;
    public ImageView LIZLLL;
    public ImageButton LJ;
    public EditText LJFF;
    public View LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public Drawable LJIILIIL;
    public Drawable LJIILJJIL;
    public Drawable LJIILL;
    public Drawable LJIILLIIL;
    public int LJIIZILJ;

    public final void LIZIZ(ColorStateList colorStateList) {
        SearchTabWithTagView searchTabWithTagView;
        Intrinsics.checkNotNullParameter(colorStateList, "colorStateList");
        DmtTabLayout dmtTabLayout = this.LIZJ;
        if (dmtTabLayout != null) {
            int tabCount = dmtTabLayout.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(i);
                if (tabAt != null) {
                    View customView = tabAt.getCustomView();
                    if (customView instanceof SearchTabTextView) {
                        ((TextView) customView).setTextColor(colorStateList);
                    } else {
                        View viewLIZIZ = null;
                        if ((customView instanceof SearchTabWithTagView) && (searchTabWithTagView = (SearchTabWithTagView) customView) != null) {
                            viewLIZIZ = searchTabWithTagView.LIZIZ();
                        }
                        if (viewLIZIZ instanceof SearchTabTextView) {
                            ((TextView) viewLIZIZ).setTextColor(colorStateList);
                        }
                        if (viewLIZIZ instanceof SearchCommodityAccessibleTabTextView) {
                            ((TextView) viewLIZIZ).setTextColor(colorStateList);
                        }
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1177200gd9
    public final InterfaceC1177720gdz<Boolean> LIZ(final C1177230gdC buildParams) {
        View viewLJ;
        TextView textView;
        View viewLJ2;
        ImageView imageView;
        View viewLJ3;
        DmtTabLayout dmtTabLayout;
        View viewLJ4;
        ImageView imageView2;
        View viewLJ5;
        ImageButton imageButton;
        View viewLJ6;
        EditText editText;
        Drawable drawable;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl1;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl12;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl13;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl14;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl15;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl16;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl17;
        Intrinsics.checkNotNullParameter(buildParams, "buildParams");
        Context context = buildParams.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ = C893090Yu0.LIZ(fragmentActivity);
        View viewLJ7 = null;
        if (ambientBackgroundHelperLIZ != null && (searchBoxHeaderAmbientHelperUl17 = ambientBackgroundHelperLIZ.ul1()) != null) {
            viewLJ = searchBoxHeaderAmbientHelperUl17.LJ(PropertyHolderViewTag.SEARCH_BUTTON);
        } else {
            viewLJ = null;
        }
        if (viewLJ instanceof TextView) {
            textView = (TextView) viewLJ;
        } else {
            textView = null;
        }
        this.LIZ = textView;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ2 = C893090Yu0.LIZ(fragmentActivity);
        if (ambientBackgroundHelperLIZ2 != null && (searchBoxHeaderAmbientHelperUl16 = ambientBackgroundHelperLIZ2.ul1()) != null) {
            viewLJ2 = searchBoxHeaderAmbientHelperUl16.LJ(PropertyHolderViewTag.BACK_ICON);
        } else {
            viewLJ2 = null;
        }
        if (viewLJ2 instanceof ImageView) {
            imageView = (ImageView) viewLJ2;
        } else {
            imageView = null;
        }
        this.LIZIZ = imageView;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ3 = C893090Yu0.LIZ(fragmentActivity);
        if (ambientBackgroundHelperLIZ3 != null && (searchBoxHeaderAmbientHelperUl15 = ambientBackgroundHelperLIZ3.ul1()) != null) {
            viewLJ3 = searchBoxHeaderAmbientHelperUl15.LJ(PropertyHolderViewTag.TAB_LAYOUT);
        } else {
            viewLJ3 = null;
        }
        if (viewLJ3 instanceof DmtTabLayout) {
            dmtTabLayout = (DmtTabLayout) viewLJ3;
        } else {
            dmtTabLayout = null;
        }
        this.LIZJ = dmtTabLayout;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ4 = C893090Yu0.LIZ(fragmentActivity);
        if (ambientBackgroundHelperLIZ4 != null && (searchBoxHeaderAmbientHelperUl14 = ambientBackgroundHelperLIZ4.ul1()) != null) {
            viewLJ4 = searchBoxHeaderAmbientHelperUl14.LJ(PropertyHolderViewTag.SEARCH_ICON);
        } else {
            viewLJ4 = null;
        }
        if (viewLJ4 instanceof ImageView) {
            imageView2 = (ImageView) viewLJ4;
        } else {
            imageView2 = null;
        }
        this.LIZLLL = imageView2;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ5 = C893090Yu0.LIZ(fragmentActivity);
        if (ambientBackgroundHelperLIZ5 != null && (searchBoxHeaderAmbientHelperUl13 = ambientBackgroundHelperLIZ5.ul1()) != null) {
            viewLJ5 = searchBoxHeaderAmbientHelperUl13.LJ(PropertyHolderViewTag.SCAN_BUTTON);
        } else {
            viewLJ5 = null;
        }
        if (viewLJ5 instanceof ImageButton) {
            imageButton = (ImageButton) viewLJ5;
        } else {
            imageButton = null;
        }
        this.LJ = imageButton;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ6 = C893090Yu0.LIZ(fragmentActivity);
        if (ambientBackgroundHelperLIZ6 != null && (searchBoxHeaderAmbientHelperUl12 = ambientBackgroundHelperLIZ6.ul1()) != null) {
            viewLJ6 = searchBoxHeaderAmbientHelperUl12.LJ(PropertyHolderViewTag.INPUT_VIEW);
        } else {
            viewLJ6 = null;
        }
        if (viewLJ6 instanceof EditText) {
            editText = (EditText) viewLJ6;
        } else {
            editText = null;
        }
        this.LJFF = editText;
        AmbientBackgroundHelper ambientBackgroundHelperLIZ7 = C893090Yu0.LIZ(fragmentActivity);
        if (ambientBackgroundHelperLIZ7 != null && (searchBoxHeaderAmbientHelperUl1 = ambientBackgroundHelperLIZ7.ul1()) != null) {
            viewLJ7 = searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.INPUT_CONTAINER);
        }
        this.LJI = viewLJ7;
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0618a2);
        Integer numLIZJ = C1170870gSw.LIZJ(fragmentActivity, R.color.__res_0x7f0618a2);
        if (numLIZJ != null) {
            this.LJIIIIZZ = numLIZJ.intValue();
        }
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0618a5);
        Integer numLIZJ2 = C1170870gSw.LIZJ(fragmentActivity, R.color.__res_0x7f0618a5);
        if (numLIZJ2 != null) {
            this.LJIIJ = numLIZJ2.intValue();
        }
        this.LJIIJJI = C1175970gbA.LIZIZ(fragmentActivity, true);
        Integer numLIZ = C1175970gbA.LIZ(fragmentActivity, true);
        if (numLIZ != null) {
            this.LJIIL = numLIZ.intValue();
        }
        if (PrivacySearchManager.LIZIZ()) {
            drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0855cf);
        } else {
            drawable = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f085653);
        }
        this.LJIILIIL = drawable;
        Drawable drawableLIZLLL = C1166390gLi.LIZLLL(fragmentActivity, 0, SearchImageHelper.LIZIZ(fragmentActivity, "search_scan_icon", false, false, 12));
        if (drawableLIZLLL == null) {
            drawableLIZLLL = C1166390gLi.LIZIZ(C3208016d.LIZ(), 0, fragmentActivity);
        }
        this.LJIILJJIL = drawableLIZLLL;
        this.LJIILL = C1166390gLi.LIZIZ(R.drawable.__res_0x7f0829f6, 0, fragmentActivity);
        this.LJIILLIIL = C1166390gLi.LIZIZ(R.drawable.__res_0x7f0829f6, 3, fragmentActivity);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.TextPrimary);
        String str = buildParams.LIZIZ;
        String str2 = buildParams.LIZJ;
        if (SearchScanHelper.INSTANCE.isEcomScan(str) || C389301Wm.LIZ(str, str2) || SearchInputStyleAB.LJFF(str) || SearchInputStyleAB.LJ(str)) {
            this.LJIILJJIL = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0855c1);
            this.LJIILL = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f085615);
            this.LJIILLIIL = C1170870gSw.LIZLLL(fragmentActivity, R.drawable.__res_0x7f085615);
        }
        return new PropertyHolder<Boolean>() { // from class: X.0gck
            /* JADX WARN: Removed duplicated region for block: B:142:0x026d  */
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIIIIZZ(java.lang.Boolean r16) {
                /*
                    Method dump skipped, instructions count: 633
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1176950gck.LJIIIIZZ(java.lang.Object):void");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(Boolean.FALSE, Boolean.TRUE, null);
            }
        };
    }
}
