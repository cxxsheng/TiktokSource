package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087O, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087O {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("rits")
    public final Integer[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087O)) {
            return false;
        }
        C087O c087o = (C087O) obj;
        return this.LIZ == c087o.LIZ && Intrinsics.areEqual(this.LIZIZ, c087o.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer[] numArr = this.LIZIZ;
        return i + (numArr == null ? 0 : Arrays.hashCode(numArr));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendTrackUnifyOptConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", rits=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Integer[] LIZIZ() {
        return this.LIZIZ;
    }

    public C087O() {
        this(true, new Integer[0]);
    }

    public C087O(boolean z, Integer[] numArr) {
        this.LIZ = z;
        this.LIZIZ = numArr;
    }
}
