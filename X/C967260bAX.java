package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967260bAX {

    @SerializedName("exp_group")
    public final int LIZ;

    @SerializedName("tag")
    public final C967250bAW LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967260bAX)) {
            return false;
        }
        C967260bAX c967260bAX = (C967260bAX) obj;
        return this.LIZ == c967260bAX.LIZ && Intrinsics.areEqual(this.LIZIZ, c967260bAX.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C967250bAW c967250bAW = this.LIZIZ;
        return i + (c967250bAW == null ? 0 : c967250bAW.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoFromPreferenceConfig(experimentGroup=");
        sb.append(this.LIZ);
        sb.append(", tagConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final C967250bAW LIZIZ() {
        return this.LIZIZ;
    }

    public C967260bAX() {
        this(0, null);
    }

    public C967260bAX(int i, C967250bAW c967250bAW) {
        this.LIZ = i;
        this.LIZIZ = c967250bAW;
    }
}
