package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CYx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319840CYx {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319840CYx)) {
            return false;
        }
        C319840CYx c319840CYx = (C319840CYx) obj;
        return this.LIZ == c319840CYx.LIZ && Intrinsics.areEqual(this.LIZIZ, c319840CYx.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C319840CYx() {
        this(false, "点赞{social_brand}仅对共同朋友可见");
    }

    public C319840CYx(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
