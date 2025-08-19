package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412470Fze {

    @SerializedName("context_trace")
    public final String LIZ;

    @SerializedName("has_more")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412470Fze)) {
            return false;
        }
        C412470Fze c412470Fze = (C412470Fze) obj;
        return Intrinsics.areEqual(this.LIZ, c412470Fze.LIZ) && this.LIZIZ == c412470Fze.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.LIZIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawContextInfo(contextTrace=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C412470Fze() {
        this(null, true);
    }

    public C412470Fze(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
