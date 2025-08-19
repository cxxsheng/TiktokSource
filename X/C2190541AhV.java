package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.repo.LunaRepository;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190541AhV {
    public final LunaRepository.PlaylistFetchType LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2190541AhV)) {
            return false;
        }
        C2190541AhV c2190541AhV = (C2190541AhV) obj;
        return this.LIZ == c2190541AhV.LIZ && Intrinsics.areEqual(this.LIZIZ, c2190541AhV.LIZIZ) && this.LIZJ == c2190541AhV.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchParams(fetchType=");
        sb.append(this.LIZ);
        sb.append(", cursor=");
        sb.append(this.LIZIZ);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2190541AhV(LunaRepository.PlaylistFetchType fetchType, String str, int i) {
        Intrinsics.checkNotNullParameter(fetchType, "fetchType");
        this.LIZ = fetchType;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
