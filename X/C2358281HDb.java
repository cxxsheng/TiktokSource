package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.gamecp.business.gallery.view.indicator.TitleIndicator;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.1HDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358281HDb implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ TitleIndicator a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C2358281HDb(TitleIndicator titleIndicator) {
        this.a = titleIndicator;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int i2;
        C1HDW transferConfig;
        C1HDW transferConfig2;
        InterfaceC291290BNc interfaceC291290BNc = this.a.a;
        if (interfaceC291290BNc != null && (transferConfig2 = ((C1HDQ) interfaceC291290BNc).getTransferConfig()) != null) {
            i2 = transferConfig2.LJIJI;
        } else {
            i2 = UserPublishActiveness.INVALID_VALUE;
        }
        InterfaceC291290BNc interfaceC291290BNc2 = this.a.a;
        String str = null;
        if (interfaceC291290BNc2 != null && (transferConfig = ((C1HDQ) interfaceC291290BNc2).getTransferConfig()) != null) {
            int i3 = i % i2;
            str = (CollectionUtils.isEmpty(transferConfig.LJIIIZ) || i3 < 0 || i3 >= transferConfig.LJIIIZ.size()) ? "" : transferConfig.LJIIIZ.get(i3);
        }
        if (str != null && str.length() > 0) {
            this.a.setText(str);
        } else {
            this.a.setVisibility(8);
        }
        this.a.scrollTo(0, 0);
    }
}
