package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G2E, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G2E {

    @SerializedName("index")
    public final int LIZ;

    @SerializedName("words")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0G2E)) {
            return false;
        }
        C0G2E c0g2e = (C0G2E) obj;
        return this.LIZ == c0g2e.LIZ && Intrinsics.areEqual(this.LIZIZ, c0g2e.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SuggestionStream(index=");
        sb.append(this.LIZ);
        sb.append(", words=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0G2E() {
        this(0, null);
    }

    public C0G2E(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
