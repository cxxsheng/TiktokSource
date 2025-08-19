package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117770f5I {

    @SerializedName("bg_img")
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1117770f5I) && Intrinsics.areEqual(this.LIZ, ((C1117770f5I) obj).LIZ);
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
        sb.append("ButtonData(bgImg=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1117770f5I() {
        this(null);
    }

    public C1117770f5I(String str) {
        this.LIZ = str;
    }
}
