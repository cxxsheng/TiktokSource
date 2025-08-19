package X;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.dux.tabs.DuxTabLayout;

/* renamed from: X.0S0M, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S0M implements C1CUO {
    public final ViewPager LIZ;

    @Override // X.C1CUO
    public final void LIZ(DuxTabLayout.Tab tab) {
    }

    @Override // X.C1CUO
    public final void LIZIZ(DuxTabLayout.Tab tab) {
    }

    public C0S0M(ViewPager viewPager) {
        this.LIZ = viewPager;
    }

    @Override // X.C1CUO
    public void LIZJ(DuxTabLayout.Tab tab) throws Resources.NotFoundException {
        this.LIZ.setCurrentItem(tab.getPosition());
    }
}
