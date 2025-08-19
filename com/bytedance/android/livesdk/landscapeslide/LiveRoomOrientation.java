package com.bytedance.android.livesdk.landscapeslide;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveRoomOrientation {
    public Integer LIZ;

    public LiveRoomOrientation() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LiveRoomOrientation) && Intrinsics.areEqual(this.LIZ, ((LiveRoomOrientation) obj).LIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRoomOrientation(value=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getValue() {
        return this.LIZ;
    }

    public final void setValue(Integer num) {
        this.LIZ = num;
    }

    public LiveRoomOrientation(int i) {
        this.LIZ = null;
    }
}
