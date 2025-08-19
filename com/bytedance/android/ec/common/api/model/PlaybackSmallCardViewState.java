package com.bytedance.android.ec.common.api.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class PlaybackSmallCardViewState implements Serializable {
    public final int productImageSize;
    public final int smallCardViewHeight;
    public final int smallCardViewWidth;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.smallCardViewWidth), Integer.valueOf(this.smallCardViewHeight), Integer.valueOf(this.productImageSize)};
    }

    public final PlaybackSmallCardViewState copy(int i, int i2, int i3) {
        return new PlaybackSmallCardViewState(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PlaybackSmallCardViewState) {
            return CheckNpe.checkEqual(((PlaybackSmallCardViewState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PlaybackSmallCardViewState:%s,%s,%s", getObjects());
    }

    public final int getProductImageSize() {
        return this.productImageSize;
    }

    public final int getSmallCardViewHeight() {
        return this.smallCardViewHeight;
    }

    public final int getSmallCardViewWidth() {
        return this.smallCardViewWidth;
    }

    public PlaybackSmallCardViewState(int i, int i2, int i3) {
        this.smallCardViewWidth = i;
        this.smallCardViewHeight = i2;
        this.productImageSize = i3;
    }
}
