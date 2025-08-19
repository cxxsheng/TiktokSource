package com.bytedance.android.livesdk.chatroom.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class TopRightBannerAdjustEvent {
    public final int newWidth;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.newWidth)};
    }

    public final TopRightBannerAdjustEvent copy(int i) {
        return new TopRightBannerAdjustEvent(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopRightBannerAdjustEvent) {
            return CheckNpe.checkEqual(((TopRightBannerAdjustEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TopRightBannerAdjustEvent:%s", getObjects());
    }

    public final int getNewWidth() {
        return this.newWidth;
    }

    public TopRightBannerAdjustEvent(int i) {
        this.newWidth = i;
    }
}
