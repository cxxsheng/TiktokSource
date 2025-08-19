package com.bytedance.android.livesdk.chatroom;

/* loaded from: classes16.dex */
public interface ViewPagerDelegate {
    boolean canScrollVertically(int i);

    int getCurrentItem();

    void setCanScroll(boolean z);

    void setCurrentItem(int i, boolean z);

    void setCurrentItemWithAppointedDuration(int i, int i2);
}
