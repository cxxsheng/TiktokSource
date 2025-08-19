package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207760hQR {

    @SerializedName("list_item_id")
    public String LIZ;

    @SerializedName("list_result_type")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207760hQR)) {
            return false;
        }
        C1207760hQR c1207760hQR = (C1207760hQR) obj;
        return Intrinsics.areEqual(this.LIZ, c1207760hQR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1207760hQR.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogData(listItemId=");
        sb.append(this.LIZ);
        sb.append(", listResultType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C1207760hQR() {
        this(null, null);
    }

    public C1207760hQR(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
