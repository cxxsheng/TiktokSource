package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388201Wb {

    @SerializedName("aweType")
    public final Integer LIZ;

    @SerializedName("old_prefix_arr")
    public final String[] LIZIZ;

    @SerializedName("new_prefix")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388201Wb)) {
            return false;
        }
        C388201Wb c388201Wb = (C388201Wb) obj;
        return Intrinsics.areEqual(this.LIZ, c388201Wb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c388201Wb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c388201Wb.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String[] strArr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemePrefix(aweType=");
        sb.append(this.LIZ);
        sb.append(", oldPrefixArr=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", newPrefix=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public C388201Wb() {
        this(0, new String[0], "");
    }

    public C388201Wb(Integer num, String[] strArr, String str) {
        this.LIZ = num;
        this.LIZIZ = strArr;
        this.LIZJ = str;
    }
}
