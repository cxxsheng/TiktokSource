package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C992903ng {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("fe_data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C992903ng)) {
            return false;
        }
        C992903ng c992903ng = (C992903ng) obj;
        return Intrinsics.areEqual(this.LIZ, c992903ng.LIZ) && Intrinsics.areEqual(this.LIZIZ, c992903ng.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FePopup(schema=");
        sb.append(this.LIZ);
        sb.append(", feData=");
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

    public C992903ng() {
        this(null, null);
    }

    public final boolean LIZJ() {
        boolean z;
        String str = this.LIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public C992903ng(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
