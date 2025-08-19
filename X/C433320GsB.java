package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GsB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433320GsB {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("link")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C433320GsB)) {
            return false;
        }
        C433320GsB c433320GsB = (C433320GsB) obj;
        return Intrinsics.areEqual(this.LIZ, c433320GsB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c433320GsB.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComplianceItem(text=");
        sb.append(this.LIZ);
        sb.append(", link=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C433320GsB() {
        this(null, null);
    }

    public C433320GsB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
