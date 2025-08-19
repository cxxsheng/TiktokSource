package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0voC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760650voC {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("text_color")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1760650voC)) {
            return false;
        }
        C1760650voC c1760650voC = (C1760650voC) obj;
        return Intrinsics.areEqual(this.LIZ, c1760650voC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1760650voC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TotalClick(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1760650voC() {
        this(null, null);
    }

    public C1760650voC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
