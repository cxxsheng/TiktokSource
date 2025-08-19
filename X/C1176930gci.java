package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchInputStyleAB;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import com.ss.android.ugc.aweme.helper.ambient.propertyholder.PropertyHolderViewTag;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.helper.immersive.SearchImmersiveHelper;
import com.ss.android.ugc.aweme.search.ecommerce.api.vision.entrance.SearchScanHelper;
import com.ss.android.ugc.aweme.search.icon.SearchImageHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176930gci implements InterfaceC1177200gd9<Drawable> {
    public Drawable LIZ;
    public Drawable LIZIZ;

    @Override // X.InterfaceC1177200gd9
    public final InterfaceC1177720gdz<Drawable> LIZ(C1177230gdC buildParams) {
        final ImageButton imageButton;
        Intrinsics.checkNotNullParameter(buildParams, "buildParams");
        Context context = buildParams.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final FragmentActivity fragmentActivity = (FragmentActivity) context;
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelperUl1 = C893090Yu0.LIZ(fragmentActivity).ul1();
        View viewLJ = searchBoxHeaderAmbientHelperUl1.LJ(PropertyHolderViewTag.SCAN_BUTTON);
        if (viewLJ instanceof ImageButton) {
            imageButton = (ImageButton) viewLJ;
        } else {
            imageButton = null;
        }
        if (searchBoxHeaderAmbientHelperUl1.LJLJI) {
            this.LIZ = C1166390gLi.LIZIZ(R.drawable.__res_0x7f082a7f, 0, fragmentActivity);
            this.LIZIZ = C1166390gLi.LIZIZ(R.drawable.__res_0x7f082a7f, 3, fragmentActivity);
        } else {
            Drawable drawableLIZLLL = C1166390gLi.LIZLLL(fragmentActivity, 0, SearchImageHelper.LIZIZ(fragmentActivity, "search_scan_icon", false, false, 12));
            if (drawableLIZLLL == null) {
                drawableLIZLLL = C1166390gLi.LIZIZ(C3208016d.LIZ(), 0, fragmentActivity);
            }
            this.LIZ = drawableLIZLLL;
            Drawable drawableLIZLLL2 = C1166390gLi.LIZLLL(fragmentActivity, 0, SearchImageHelper.LIZIZ(fragmentActivity, "search_scan_icon", false, false, 12));
            if (drawableLIZLLL2 == null) {
                drawableLIZLLL2 = C1166390gLi.LIZIZ(C3208016d.LIZ(), 0, fragmentActivity);
            }
            this.LIZIZ = drawableLIZLLL2;
            Drawable drawableLIZLLL3 = C1166390gLi.LIZLLL(fragmentActivity, 3, SearchImageHelper.LIZIZ(fragmentActivity, "search_scan_icon", C0Z8X.LIZ(fragmentActivity), false, 8));
            if (drawableLIZLLL3 == null) {
                drawableLIZLLL3 = C1166390gLi.LIZIZ(C3208016d.LIZ(), 3, fragmentActivity);
            }
            this.LIZIZ = drawableLIZLLL3;
        }
        String str = buildParams.LIZIZ;
        String str2 = buildParams.LIZJ;
        if (SearchScanHelper.INSTANCE.isEcomScan(str) || C389301Wm.LIZ(str, str2) || SearchInputStyleAB.LJFF(str) || SearchInputStyleAB.LJ(str)) {
            this.LIZ = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0855c1);
            this.LIZIZ = ContextCompat.getDrawable(fragmentActivity, R.drawable.__res_0x7f0855c2);
        }
        final Drawable drawable = this.LIZ;
        final Drawable drawable2 = this.LIZIZ;
        return new PropertyHolder<Drawable>(drawable, drawable2) { // from class: X.0gd4
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(Drawable drawable3) {
                Drawable drawable4 = drawable3;
                SearchImmersiveHelper searchImmersiveHelperLIZ = C0YQD.LIZ(fragmentActivity);
                if (searchImmersiveHelperLIZ != null && searchImmersiveHelperLIZ.rl1(this.LJI) && LJIIIZ()) {
                    ImageButton imageButton2 = imageButton;
                    if (imageButton2 != null) {
                        imageButton2.setBackground(this.LIZIZ);
                        return;
                    }
                    return;
                }
                ImageButton imageButton3 = imageButton;
                if (imageButton3 == null) {
                    return;
                }
                imageButton3.setBackground(drawable4);
            }
        };
    }
}
