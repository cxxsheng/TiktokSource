package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20817816Rp {

    @SerializedName("bar")
    public final String LIZ;

    @SerializedName("gif_btn")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20817816Rp)) {
            return false;
        }
        C20817816Rp c20817816Rp = (C20817816Rp) obj;
        return Intrinsics.areEqual(this.LIZ, c20817816Rp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20817816Rp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiamondCollectEntryEduSchema(bar=");
        sb.append(this.LIZ);
        sb.append(", gifButton=");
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

    public C20817816Rp() {
        this(null, null);
    }

    public C20817816Rp(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
