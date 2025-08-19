package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02A1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A1 {

    @SerializedName("id_black_list")
    public final HashSet<String> LIZ;

    @SerializedName("context_black_list")
    public final HashSet<String> LIZIZ;

    @SerializedName("view_black_list")
    public final HashSet<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02A1)) {
            return false;
        }
        C02A1 c02a1 = (C02A1) obj;
        return Intrinsics.areEqual(this.LIZ, c02a1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02a1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c02a1.LIZJ);
    }

    public final int hashCode() {
        HashSet<String> hashSet = this.LIZ;
        int iHashCode = (hashSet == null ? 0 : hashSet.hashCode()) * 31;
        HashSet<String> hashSet2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (hashSet2 == null ? 0 : hashSet2.hashCode())) * 31;
        HashSet<String> hashSet3 = this.LIZJ;
        return iHashCode2 + (hashSet3 != null ? hashSet3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieBlackList(idBlackList=");
        sb.append(this.LIZ);
        sb.append(", contextBlackList=");
        sb.append(this.LIZIZ);
        sb.append(", viewBlackList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashSet<String> LIZ() {
        return this.LIZIZ;
    }

    public final HashSet<String> LIZIZ() {
        return this.LIZ;
    }

    public final HashSet<String> LIZJ() {
        return this.LIZJ;
    }

    public C02A1() {
        this(null, null, null);
    }

    public C02A1(HashSet<String> hashSet, HashSet<String> hashSet2, HashSet<String> hashSet3) {
        this.LIZ = hashSet;
        this.LIZIZ = hashSet2;
        this.LIZJ = hashSet3;
    }
}
