package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b0O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960970b0O {

    @SerializedName("circle_color")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C960970b0O) && Intrinsics.areEqual(this.LIZ, ((C960970b0O) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressCircle(circleColor=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C960970b0O() {
        this(null);
    }

    public C960970b0O(String str) {
        this.LIZ = str;
    }
}
