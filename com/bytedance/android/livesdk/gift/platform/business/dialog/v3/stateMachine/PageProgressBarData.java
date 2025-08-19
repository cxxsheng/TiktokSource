package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class PageProgressBarData {
    public final int color;
    public final float percentage;
    public final boolean show;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.show), Float.valueOf(this.percentage), Integer.valueOf(this.color)};
    }

    public final PageProgressBarData copy(boolean z, float f, int i) {
        return new PageProgressBarData(z, f, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageProgressBarData) {
            return CheckNpe.checkEqual(((PageProgressBarData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PageProgressBarData:%s,%s,%s", getObjects());
    }

    public final int getColor() {
        return this.color;
    }

    public final float getPercentage() {
        return this.percentage;
    }

    public final boolean getShow() {
        return this.show;
    }

    public PageProgressBarData() {
        this(false, 0.0f, 0);
    }

    public PageProgressBarData(boolean z, float f, int i) {
        this.show = z;
        this.percentage = f;
        this.color = i;
    }
}
