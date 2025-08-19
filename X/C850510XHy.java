package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850510XHy {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Aweme LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850510XHy)) {
            return false;
        }
        C850510XHy c850510XHy = (C850510XHy) obj;
        return Intrinsics.areEqual(this.LIZ, c850510XHy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c850510XHy.LIZIZ) && this.LIZJ == c850510XHy.LIZJ && Intrinsics.areEqual(this.LIZLLL, c850510XHy.LIZLLL) && Intrinsics.areEqual(this.LJ, c850510XHy.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Aweme aweme = this.LJ;
        return iHashCode + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchVideoReq(albumId=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", target=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C850510XHy(int i, Aweme aweme, String albumId, String aid, String enterFrom) {
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = albumId;
        this.LIZIZ = aid;
        this.LIZJ = i;
        this.LIZLLL = enterFrom;
        this.LJ = aweme;
    }
}
