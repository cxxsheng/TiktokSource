package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04uU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1289904uU {

    @SerializedName("initial_value")
    public final String LIZ;

    @SerializedName("amount_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1289904uU)) {
            return false;
        }
        C1289904uU c1289904uU = (C1289904uU) obj;
        return Intrinsics.areEqual(this.LIZ, c1289904uU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1289904uU.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicketPriceMethodParams(initialValue=");
        sb.append(this.LIZ);
        sb.append(", AmountList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1289904uU() {
        this(null, null);
    }

    public C1289904uU(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
