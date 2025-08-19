package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864380Xon {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final SearchTouchDelegate LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C864380Xon)) {
            return false;
        }
        C864380Xon c864380Xon = (C864380Xon) obj;
        return Intrinsics.areEqual(this.LIZ, c864380Xon.LIZ) && this.LIZIZ == c864380Xon.LIZIZ && Intrinsics.areEqual(this.LIZJ, c864380Xon.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c864380Xon.LIZLLL) && Intrinsics.areEqual(this.LJ, c864380Xon.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedbackData(feedbackUrl=");
        sb.append(this.LIZ);
        sb.append(", showDarkInLightTheme=");
        sb.append(this.LIZIZ);
        sb.append(", tokenType=");
        sb.append(this.LIZJ);
        sb.append(", searchResultId=");
        sb.append(this.LIZLLL);
        sb.append(", touchDelegate=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C864380Xon(String str, boolean z, String str2, String str3) {
        SearchTouchDelegate searchTouchDelegate = new SearchTouchDelegate();
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = searchTouchDelegate;
    }
}
