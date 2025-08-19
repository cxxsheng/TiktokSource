package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963790b4w {
    public final String LIZ;
    public final List<BrowseItem> LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963790b4w)) {
            return false;
        }
        C963790b4w c963790b4w = (C963790b4w) obj;
        return Intrinsics.areEqual(this.LIZ, c963790b4w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963790b4w.LIZIZ) && this.LIZJ == c963790b4w.LIZJ && this.LIZLLL == c963790b4w.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<BrowseItem> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return ((iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentBrowseRecordUpdateEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", playUvList=");
        sb.append(this.LIZIZ);
        sb.append(", playUvCount=");
        sb.append(this.LIZJ);
        sb.append(", isExpire=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C963790b4w(String str, boolean z, long j, List list) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = j;
        this.LIZLLL = z;
    }
}
