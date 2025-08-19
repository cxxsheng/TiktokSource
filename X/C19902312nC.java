package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19902312nC {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19902312nC)) {
            return false;
        }
        C19902312nC c19902312nC = (C19902312nC) obj;
        return Intrinsics.areEqual(this.LIZ, c19902312nC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19902312nC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19902312nC.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(playlistId=");
        sb.append(this.LIZ);
        sb.append(", miniPage=");
        sb.append(this.LIZIZ);
        sb.append(", miniSubPage=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19902312nC(String playlistId, String str, String str2) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        this.LIZ = playlistId;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
