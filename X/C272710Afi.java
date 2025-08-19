package X;

import com.bytedance.android.livesdk.chatroom.ViewPagerDelegate;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Afi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C272710Afi implements ViewPagerDelegate {
    public final LiveVerticalViewPager LIZ;

    @Override // com.bytedance.android.livesdk.chatroom.ViewPagerDelegate
    public final int getCurrentItem() {
        return this.LIZ.getCurrentItem();
    }

    @Override // com.bytedance.android.livesdk.chatroom.ViewPagerDelegate
    public final boolean canScrollVertically(int i) {
        return this.LIZ.canScrollVertically(i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ViewPagerDelegate
    public final void setCanScroll(boolean z) {
        this.LIZ.setCanScroll(z);
    }

    public C272710Afi(LiveVerticalViewPager viewPager) {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        this.LIZ = viewPager;
    }

    @Override // com.bytedance.android.livesdk.chatroom.ViewPagerDelegate
    public final void setCurrentItem(int i, boolean z) {
        this.LIZ.LJJII(i, z);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ViewPagerDelegate
    public final void setCurrentItemWithAppointedDuration(int i, int i2) {
        LiveVerticalViewPager liveVerticalViewPager = this.LIZ;
        liveVerticalViewPager.p4 = i2;
        liveVerticalViewPager.LJJII(i, true);
        liveVerticalViewPager.p4 = 0;
    }
}
