package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.AlbumInfoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0928, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0928 {
    public final int LIZ;
    public final AlbumInfoStruct LIZIZ;
    public boolean LIZJ;

    public AnonymousClass0928() {
        this(0, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0928)) {
            return false;
        }
        AnonymousClass0928 anonymousClass0928 = (AnonymousClass0928) obj;
        return this.LIZ == anonymousClass0928.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0928.LIZIZ) && this.LIZJ == anonymousClass0928.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        AlbumInfoStruct albumInfoStruct = this.LIZIZ;
        return ((i + (albumInfoStruct == null ? 0 : albumInfoStruct.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SeriesData(viewType=");
        sb.append(this.LIZ);
        sb.append(", albumData=");
        sb.append(this.LIZIZ);
        sb.append(", hasSentMob=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0928(int i, AlbumInfoStruct albumInfoStruct, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        albumInfoStruct = (i2 & 2) != 0 ? null : albumInfoStruct;
        this.LIZ = i;
        this.LIZIZ = albumInfoStruct;
        this.LIZJ = false;
    }
}
