package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967850bBU {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("card_infos")
    public final List<C968020bBl> LIZIZ;

    @SerializedName("card_create_infos")
    public final List<C968020bBl> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967850bBU)) {
            return false;
        }
        C967850bBU c967850bBU = (C967850bBU) obj;
        return this.LIZ == c967850bBU.LIZ && Intrinsics.areEqual(this.LIZIZ, c967850bBU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967850bBU.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<C968020bBl> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C968020bBl> list2 = this.LIZJ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxCardPreloadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", cardInfos=");
        sb.append(this.LIZIZ);
        sb.append(", cardPreCreateInfos=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C968020bBl> LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C967850bBU() {
        this(0, null, null);
    }

    public C967850bBU(int i, List<C968020bBl> list, List<C968020bBl> list2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
