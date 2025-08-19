package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967690bBE {

    @SerializedName("channel")
    public final String LIZ;

    @SerializedName("bundle")
    public final String LIZIZ;

    @SerializedName("parameter")
    public final List<C434401fn> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967690bBE)) {
            return false;
        }
        C967690bBE c967690bBE = (C967690bBE) obj;
        return Intrinsics.areEqual(this.LIZ, c967690bBE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967690bBE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967690bBE.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C434401fn> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TargetPageConfig(channel=");
        sb.append(this.LIZ);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append(", parameter=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final List<C434401fn> LIZJ() {
        return this.LIZJ;
    }

    public C967690bBE() {
        this(null, null, null);
    }

    public C967690bBE(String str, String str2, List<C434401fn> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
