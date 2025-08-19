package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963780b4v {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final List<BrowseItem> LIZLLL;
    public final String LJ;
    public final Boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963780b4v)) {
            return false;
        }
        C963780b4v c963780b4v = (C963780b4v) obj;
        return Intrinsics.areEqual(this.LIZ, c963780b4v.LIZ) && this.LIZIZ == c963780b4v.LIZIZ && this.LIZJ == c963780b4v.LIZJ && Intrinsics.areEqual(this.LIZLLL, c963780b4v.LIZLLL) && Intrinsics.areEqual(this.LJ, c963780b4v.LJ) && Intrinsics.areEqual(this.LJFF, c963780b4v.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<BrowseItem> list = this.LIZLLL;
        int iHashCode2 = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LJFF;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrowseRecordUpdateEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", playCount=");
        sb.append(this.LIZIZ);
        sb.append(", playUvCount=");
        sb.append(this.LIZJ);
        sb.append(", visibleVisitors=");
        sb.append(this.LIZLLL);
        sb.append(", browseStatus=");
        sb.append(this.LJ);
        sb.append(", isError=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963780b4v(int i, long j, long j2, Boolean bool, String str, String str2, List list) {
        j = (i & 2) != 0 ? 0L : j;
        j2 = (i & 4) != 0 ? 0L : j2;
        list = (i & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list;
        str2 = (i & 16) != 0 ? "" : str2;
        bool = (i & 32) != 0 ? Boolean.FALSE : bool;
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = list;
        this.LJ = str2;
        this.LJFF = bool;
    }
}
