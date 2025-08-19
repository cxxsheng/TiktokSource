package X;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.commodity.helper.CapsuleTextAmbientHelper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.widget.SearchTabWithTagView;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0gYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174520gYp {
    public FrameLayout LIZ;
    public FrameLayout LIZIZ;
    public DmtTabLayout LIZLLL;
    public ViewGroup LJ;
    public FrameLayout LJFF;
    public View LJI;
    public C1174620gYz LJII;
    public ViewGroup LJIIIIZZ;
    public AppBarLayout LJIIIZ;
    public boolean LJIIJJI;
    public ColorStateList LJIIL;
    public ColorStateList LJIILIIL;
    public boolean LJIILJJIL;
    public CapsuleTextAmbientHelper LJIILL;
    public DoubleBallSwipeRefreshLayout LJIILLIIL;
    public final Map<String, FrameLayout> LIZJ = new LinkedHashMap();
    public final Map<String, AppBarLayout> LJIIJ = new LinkedHashMap();

    public final void LIZ(ColorStateList colorStateList) {
        SearchTabWithTagView searchTabWithTagView;
        DmtTabLayout dmtTabLayout = this.LIZLLL;
        if (dmtTabLayout != null) {
            int tabCount = dmtTabLayout.getTabCount();
            for (int i = 0; i < tabCount; i++) {
                DmtTabLayout.Tab tabAt = dmtTabLayout.getTabAt(i);
                if (tabAt != null) {
                    View customView = tabAt.getCustomView();
                    View viewLIZIZ = null;
                    if ((customView instanceof SearchTabWithTagView) && (searchTabWithTagView = (SearchTabWithTagView) customView) != null) {
                        viewLIZIZ = searchTabWithTagView.LIZIZ();
                    }
                    if (viewLIZIZ instanceof DmtTextView) {
                        ((TextView) viewLIZIZ).setTextColor(colorStateList);
                    }
                }
            }
        }
    }
}
