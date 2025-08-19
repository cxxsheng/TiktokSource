package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07tX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2048407tX {

    @SerializedName("rule_list")
    public final List<C1249730iW8> LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    @SerializedName("local_exp_vid")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2048407tX)) {
            return false;
        }
        C2048407tX c2048407tX = (C2048407tX) obj;
        return Intrinsics.areEqual(this.LIZ, c2048407tX.LIZ) && this.LIZIZ == c2048407tX.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2048407tX.LIZJ);
    }

    public final int hashCode() {
        List<C1249730iW8> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MainActivityCutRulesConfig(ruleLists=");
        sb.append(this.LIZ);
        sb.append(", enable=");
        sb.append(this.LIZIZ);
        sb.append(", localExpVid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<C1249730iW8> LIZJ() {
        return this.LIZ;
    }

    public C2048407tX() {
        this(null, false, null);
    }

    public C2048407tX(List<C1249730iW8> list, boolean z, String str) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
