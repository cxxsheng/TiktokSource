package com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class InteractGameItemIntensifyConfig {
    public int alreadyShowCount;
    public boolean isClicked;
    public long lastShowTime;
    public String validTime;

    private Object[] getObjects() {
        return new Object[]{this.validTime, Boolean.valueOf(this.isClicked), Long.valueOf(this.lastShowTime), Integer.valueOf(this.alreadyShowCount)};
    }

    public final InteractGameItemIntensifyConfig copy(String validTime, boolean z, long j, int i) {
        Intrinsics.checkNotNullParameter(validTime, "validTime");
        return new InteractGameItemIntensifyConfig(validTime, z, j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InteractGameItemIntensifyConfig) {
            return CheckNpe.checkEqual(((InteractGameItemIntensifyConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("InteractGameItemIntensifyConfig:%s,%s,%s,%s", getObjects());
    }

    public final int getAlreadyShowCount() {
        return this.alreadyShowCount;
    }

    public final long getLastShowTime() {
        return this.lastShowTime;
    }

    public final String getValidTime() {
        return this.validTime;
    }

    public final boolean isClicked() {
        return this.isClicked;
    }

    public InteractGameItemIntensifyConfig() {
        this("", false, 0L, 0);
    }

    public final void setAlreadyShowCount(int i) {
        this.alreadyShowCount = i;
    }

    public final void setClicked(boolean z) {
        this.isClicked = z;
    }

    public final void setLastShowTime(long j) {
        this.lastShowTime = j;
    }

    public final void setValidTime(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.validTime = str;
    }

    public InteractGameItemIntensifyConfig(String validTime, boolean z, long j, int i) {
        Intrinsics.checkNotNullParameter(validTime, "validTime");
        this.validTime = validTime;
        this.isClicked = z;
        this.lastShowTime = j;
        this.alreadyShowCount = i;
    }
}
