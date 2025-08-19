package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03nQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C991303nQ {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("force_insert_type")
    public final int LIZIZ;

    @SerializedName("series_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C991303nQ)) {
            return false;
        }
        C991303nQ c991303nQ = (C991303nQ) obj;
        return Intrinsics.areEqual(this.LIZ, c991303nQ.LIZ) && this.LIZIZ == c991303nQ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c991303nQ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ForceInsertItem(itemId=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", seriesId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C991303nQ() {
        this(null, 0, null);
    }

    public C991303nQ(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
