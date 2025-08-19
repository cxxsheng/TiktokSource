package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ek1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1104580ek1 {

    @SerializedName("data")
    public final C1104590ek2 LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1104580ek1)) {
            return false;
        }
        C1104580ek1 c1104580ek1 = (C1104580ek1) obj;
        return Intrinsics.areEqual(this.LIZ, c1104580ek1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1104580ek1.LIZIZ);
    }

    public final int hashCode() {
        C1104590ek2 c1104590ek2 = this.LIZ;
        int iHashCode = (c1104590ek2 == null ? 0 : c1104590ek2.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final C1104590ek2 LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C1104580ek1() {
        this(null, null);
    }

    public final String toString() {
        return FormatExtensionKtKt.toJSONString(this);
    }

    public C1104580ek1(C1104590ek2 c1104590ek2, Integer num) {
        this.LIZ = c1104590ek2;
        this.LIZIZ = num;
    }
}
