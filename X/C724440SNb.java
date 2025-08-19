package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.components.base.api.AlbumPickType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SNb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724440SNb {
    public final long LIZ;
    public final int LIZIZ;
    public final Long LIZJ;
    public final AlbumPickType LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C724440SNb)) {
            return false;
        }
        C724440SNb c724440SNb = (C724440SNb) obj;
        return this.LIZ == c724440SNb.LIZ && this.LIZIZ == c724440SNb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c724440SNb.LIZJ) && this.LIZLLL == c724440SNb.LIZLLL && this.LJ == c724440SNb.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        Long l = this.LIZJ;
        int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
        AlbumPickType albumPickType = this.LIZLLL;
        return ((iHashCode + (albumPickType != null ? albumPickType.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntentFilterData(maxSize=");
        sb.append(this.LIZ);
        sb.append(", selectCount=");
        sb.append(this.LIZIZ);
        sb.append(", minVideoTimeThreshold=");
        sb.append(this.LIZJ);
        sb.append(", pickerTypeAlbum=");
        sb.append(this.LIZLLL);
        sb.append(", shouldExcludeGif=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C724440SNb(int i, Long l, AlbumPickType albumPickType, int i2) {
        l = (i2 & 4) != 0 ? null : l;
        albumPickType = (i2 & 8) != 0 ? null : albumPickType;
        this.LIZ = 388743680L;
        this.LIZIZ = i;
        this.LIZJ = l;
        this.LIZLLL = albumPickType;
        this.LJ = false;
    }
}
