package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C540900L3d {
    public final ArrayList<C528780Khl> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C540900L3d)) {
            return false;
        }
        C540900L3d c540900L3d = (C540900L3d) obj;
        return Intrinsics.areEqual(this.LIZ, c540900L3d.LIZ) && this.LIZIZ == c540900L3d.LIZIZ && Intrinsics.areEqual(this.LIZJ, c540900L3d.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumAssets(assetList=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", nextCursor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C540900L3d(String str, boolean z, ArrayList assetList) {
        Intrinsics.checkNotNullParameter(assetList, "assetList");
        this.LIZ = assetList;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
