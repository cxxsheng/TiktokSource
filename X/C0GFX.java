package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GFX implements InterfaceC1389380m9N {
    public final MemoriesEntranceType LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GFX)) {
            return false;
        }
        C0GFX c0gfx = (C0GFX) obj;
        return this.LIZ == c0gfx.LIZ && Intrinsics.areEqual(this.LIZIZ, c0gfx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gfx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0gfx.LIZLLL) && this.LJ == c0gfx.LJ && Intrinsics.areEqual(this.LJFF, c0gfx.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        return ((iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudAlbumEntranceData(type=");
        sb.append(this.LIZ);
        sb.append(", cover=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", coverAssetId=");
        sb.append(this.LIZLLL);
        sb.append(", albumId=");
        sb.append(this.LJ);
        sb.append(", albumName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1389380m9N
    public final MemoriesEntranceType getType() {
        return this.LIZ;
    }

    public C0GFX(MemoriesEntranceType type, String str, String str2, String coverAssetId, long j, String albumName) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(coverAssetId, "coverAssetId");
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = coverAssetId;
        this.LJ = j;
        this.LJFF = albumName;
    }
}
