package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mLA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396690mLA {
    public final FavoritesFolderInfo LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396690mLA)) {
            return false;
        }
        C1396690mLA c1396690mLA = (C1396690mLA) obj;
        return Intrinsics.areEqual(this.LIZ, c1396690mLA.LIZ) && this.LIZIZ == c1396690mLA.LIZIZ;
    }

    public final int hashCode() {
        FavoritesFolderInfo favoritesFolderInfo = this.LIZ;
        return ((favoritesFolderInfo == null ? 0 : favoritesFolderInfo.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FolderInfoWrapper(folderInfo=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1396690mLA(FavoritesFolderInfo favoritesFolderInfo, int i) {
        this.LIZ = favoritesFolderInfo;
        this.LIZIZ = i;
    }
}
