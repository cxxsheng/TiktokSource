package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C387201Vr {

    @SerializedName("home_reject_default_bubble_white_list")
    public final String[] LIZ;

    @SerializedName("home_reject_default_dot_white_list")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C387201Vr)) {
            return false;
        }
        C387201Vr c387201Vr = (C387201Vr) obj;
        return Intrinsics.areEqual(this.LIZ, c387201Vr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c387201Vr.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String[] strArr2 = this.LIZIZ;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DefaultComponentWhiteListConfig(dotTabIdList=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", bubbleTabIdList=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public C387201Vr() {
        this(new String[0], new String[0]);
    }

    public C387201Vr(String[] strArr, String[] strArr2) {
        this.LIZ = strArr;
        this.LIZIZ = strArr2;
    }
}
