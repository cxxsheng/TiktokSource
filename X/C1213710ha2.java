package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ha2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213710ha2 {
    public final SearchVTagInfo LIZ;
    public final Bitmap LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1213710ha2)) {
            return false;
        }
        C1213710ha2 c1213710ha2 = (C1213710ha2) obj;
        return Intrinsics.areEqual(this.LIZ, c1213710ha2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1213710ha2.LIZIZ);
    }

    public final int hashCode() {
        SearchVTagInfo searchVTagInfo = this.LIZ;
        int iHashCode = (searchVTagInfo == null ? 0 : searchVTagInfo.hashCode()) * 31;
        Bitmap bitmap = this.LIZIZ;
        return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombinedResult(searchVTagInfo=");
        sb.append(this.LIZ);
        sb.append(", videoFrame=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1213710ha2(SearchVTagInfo searchVTagInfo, Bitmap bitmap) {
        this.LIZ = searchVTagInfo;
        this.LIZIZ = bitmap;
    }
}
