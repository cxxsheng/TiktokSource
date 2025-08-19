package X;

import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.commerce.sdk.gallery.view.indicator.TitleIndicator;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0BNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291310BNe implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ TitleIndicator a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C291310BNe(TitleIndicator titleIndicator) {
        this.a = titleIndicator;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int i2;
        C1025700cgn transferConfig;
        String str;
        C1025700cgn transferConfig2;
        InterfaceC291300BNd interfaceC291300BNd = this.a.a;
        if (interfaceC291300BNd != null && (transferConfig2 = ((C1HE2) interfaceC291300BNd).getTransferConfig()) != null) {
            i2 = transferConfig2.LJIJJ;
        } else {
            i2 = UserPublishActiveness.INVALID_VALUE;
        }
        InterfaceC291300BNd interfaceC291300BNd2 = this.a.a;
        if (interfaceC291300BNd2 != null && (transferConfig = ((C1HE2) interfaceC291300BNd2).getTransferConfig()) != null) {
            int i3 = i % i2;
            if (!CollectionUtils.isEmpty(transferConfig.LJIIIZ) && i3 >= 0 && i3 < transferConfig.LJIIIZ.size()) {
                str = transferConfig.LJIIIZ.get(i3);
                if (str != null) {
                }
            } else {
                str = "";
            }
            if (str.length() > 0) {
                this.a.setText(str);
                return;
            }
        }
        this.a.setVisibility(8);
    }
}
