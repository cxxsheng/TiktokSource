package com.bytedance.android.ad.sheo.animation;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SHAnimation {
    public final Long delay;
    public final long duration;
    public final List<Float> keyTimes;
    public final List<Object> keyValues;
    public String property;
    public final int repeatCount;
    public final Integer timing;

    public final SHAnimation copy(String property, List<? extends Object> keyValues, List<Float> keyTimes, int i, long j, Integer num, Long l) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        Intrinsics.checkNotNullParameter(keyTimes, "keyTimes");
        return new SHAnimation(property, keyValues, keyTimes, i, j, num, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SHAnimation)) {
            return false;
        }
        SHAnimation sHAnimation = (SHAnimation) obj;
        return Intrinsics.areEqual(this.property, sHAnimation.property) && Intrinsics.areEqual(this.keyValues, sHAnimation.keyValues) && Intrinsics.areEqual(this.keyTimes, sHAnimation.keyTimes) && this.repeatCount == sHAnimation.repeatCount && this.duration == sHAnimation.duration && Intrinsics.areEqual(this.timing, sHAnimation.timing) && Intrinsics.areEqual(this.delay, sHAnimation.delay);
    }

    public int hashCode() {
        int iHashCode = ((((((this.property.hashCode() * 31) + this.keyValues.hashCode()) * 31) + this.keyTimes.hashCode()) * 31) + this.repeatCount) * 31;
        long j = this.duration;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.timing;
        int iHashCode2 = (i + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.delay;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SHAnimation(property=");
        sb.append(this.property);
        sb.append(", keyValues=");
        sb.append(this.keyValues);
        sb.append(", keyTimes=");
        sb.append(this.keyTimes);
        sb.append(", repeatCount=");
        sb.append(this.repeatCount);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", timing=");
        sb.append(this.timing);
        sb.append(", delay=");
        sb.append(this.delay);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getDelay() {
        return this.delay;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final List<Float> getKeyTimes() {
        return this.keyTimes;
    }

    public final List<Object> getKeyValues() {
        return this.keyValues;
    }

    public final String getProperty() {
        return this.property;
    }

    public final int getRepeatCount() {
        return this.repeatCount;
    }

    public final Integer getTiming() {
        return this.timing;
    }

    public final void setProperty(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.property = str;
    }

    public SHAnimation(String property, List<? extends Object> keyValues, List<Float> keyTimes, int i, long j, Integer num, Long l) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        Intrinsics.checkNotNullParameter(keyTimes, "keyTimes");
        this.property = property;
        this.keyValues = keyValues;
        this.keyTimes = keyTimes;
        this.repeatCount = i;
        this.duration = j;
        this.timing = num;
        this.delay = l;
    }
}
