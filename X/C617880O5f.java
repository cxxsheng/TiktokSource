package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617880O5f {

    @SerializedName("horizontal")
    public final String LIZ;

    @SerializedName("vertical")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C617880O5f)) {
            return false;
        }
        C617880O5f c617880O5f = (C617880O5f) obj;
        return Intrinsics.areEqual(this.LIZ, c617880O5f.LIZ) && Intrinsics.areEqual(this.LIZIZ, c617880O5f.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaseImage(horizontal=");
        sb.append(this.LIZ);
        sb.append(", vertical=");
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

    public C617880O5f() {
        this(null, null);
    }

    public C617880O5f(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
