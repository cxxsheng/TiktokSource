package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01YE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01YE {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01YE)) {
            return false;
        }
        C01YE c01ye = (C01YE) obj;
        return Intrinsics.areEqual(this.LIZ, c01ye.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01ye.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomGuide(text=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01YE() {
        this(null, null);
    }

    public C01YE(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
