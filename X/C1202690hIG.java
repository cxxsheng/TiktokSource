package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202690hIG {
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1202690hIG)) {
            return false;
        }
        C1202690hIG c1202690hIG = (C1202690hIG) obj;
        return Intrinsics.areEqual(this.LIZ, c1202690hIG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1202690hIG.LIZIZ) && this.LIZJ == c1202690hIG.LIZJ && this.LIZLLL == c1202690hIG.LIZLLL && Intrinsics.areEqual(this.LJ, c1202690hIG.LJ) && Intrinsics.areEqual(this.LJFF, c1202690hIG.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        UrlModel urlModel = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchVideoParams(videoId=");
        sb.append(this.LIZ);
        sb.append(", videoCoverInfo=");
        sb.append(this.LIZIZ);
        sb.append(", isVideoQuery=");
        sb.append(this.LIZJ);
        sb.append(", hasSummary=");
        sb.append(this.LIZLLL);
        sb.append(", videoAuthorName=");
        sb.append(this.LJ);
        sb.append(", videoAuthorAvatarUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1202690hIG(String str, UrlModel urlModel) {
        this(str, urlModel, true, false, null, null);
    }

    public C1202690hIG(String videoId, UrlModel urlModel, boolean z, boolean z2, String str, String str2) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.LIZ = videoId;
        this.LIZIZ = urlModel;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str;
        this.LJFF = str2;
    }
}
