package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108830eqs {

    @SerializedName("frequency_limit")
    public final C1109480erv LIZ;

    @SerializedName("popups")
    public final C2310931FQy[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108830eqs)) {
            return false;
        }
        C1108830eqs c1108830eqs = (C1108830eqs) obj;
        return Intrinsics.areEqual(this.LIZ, c1108830eqs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108830eqs.LIZIZ);
    }

    public final int hashCode() {
        C1109480erv c1109480erv = this.LIZ;
        int iHashCode = (c1109480erv == null ? 0 : c1109480erv.hashCode()) * 31;
        C2310931FQy[] c2310931FQyArr = this.LIZIZ;
        return iHashCode + (c2310931FQyArr != null ? Arrays.hashCode(c2310931FQyArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupSetting(frequencyLimit=");
        sb.append(this.LIZ);
        sb.append(", popups=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1109480erv LIZ() {
        return this.LIZ;
    }

    public final C2310931FQy[] LIZIZ() {
        return this.LIZIZ;
    }

    public C1108830eqs() {
        this(null, null);
    }

    public C1108830eqs(C1109480erv c1109480erv, C2310931FQy[] c2310931FQyArr) {
        this.LIZ = c1109480erv;
        this.LIZIZ = c2310931FQyArr;
    }
}
