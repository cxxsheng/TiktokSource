package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.argus.repository.ArgusGeckoFetchType;
import com.bytedance.ies.argus.repository.ConfigFrom;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524410pfA {
    public final ConfigFrom LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final ArgusGeckoFetchType LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524410pfA)) {
            return false;
        }
        C1524410pfA c1524410pfA = (C1524410pfA) obj;
        return this.LIZ == c1524410pfA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1524410pfA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524410pfA.LIZJ) && this.LIZLLL == c1524410pfA.LIZLLL && Intrinsics.areEqual(this.LJ, c1524410pfA.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Long l = this.LIZJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        ArgusGeckoFetchType argusGeckoFetchType = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (argusGeckoFetchType == null ? 0 : argusGeckoFetchType.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigInfo(from=");
        sb.append(this.LIZ);
        sb.append(", version=");
        sb.append(this.LIZIZ);
        sb.append(", createTimeStamp=");
        sb.append(this.LIZJ);
        sb.append(", fetchType=");
        sb.append(this.LIZLLL);
        sb.append(", geckoVersion=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524410pfA(ConfigFrom from, String version, Long l, ArgusGeckoFetchType argusGeckoFetchType, String str, int i) {
        version = (i & 2) != 0 ? GeckoXAdapter.INVALID_BUCKET_ID : version;
        argusGeckoFetchType = (i & 8) != 0 ? null : argusGeckoFetchType;
        str = (i & 16) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = from;
        this.LIZIZ = version;
        this.LIZJ = l;
        this.LIZLLL = argusGeckoFetchType;
        this.LJ = str;
    }
}
