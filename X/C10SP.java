package X;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;

/* renamed from: X.10SP, reason: invalid class name */
/* loaded from: classes33.dex */
public class C10SP implements DmtTabLayout.OnTabSelectedListener {
    public final ViewPager a;

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabReselected(DmtTabLayout.Tab tab) {
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabUnselected(DmtTabLayout.Tab tab) {
    }

    public C10SP(ViewPager viewPager) {
        this.a = viewPager;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
    public final void onTabSelected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
        this.a.setCurrentItem(tab.getPosition());
    }
}
