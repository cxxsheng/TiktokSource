package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C901703Xo {
    public final boolean LIZ;
    public final InterfaceC904803Yt LIZIZ;
    public final VideoItemParams LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C901703Xo)) {
            return false;
        }
        C901703Xo c901703Xo = (C901703Xo) obj;
        return this.LIZ == c901703Xo.LIZ && Intrinsics.areEqual(this.LIZIZ, c901703Xo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c901703Xo.LIZJ) && this.LIZLLL == c901703Xo.LIZLLL && Intrinsics.areEqual(this.LJ, c901703Xo.LJ);
    }

    public final int hashCode() {
        int iHashCode = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31;
        VideoItemParams videoItemParams = this.LIZJ;
        return ((((iHashCode + (videoItemParams == null ? 0 : videoItemParams.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedPauseModeShowEvent(isShow=");
        sb.append(this.LIZ);
        sb.append(", module=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", withAnimation=");
        sb.append(this.LIZLLL);
        sb.append(", method=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(String str) {
        String aid;
        if (this.LIZJ == null || this.LIZIZ.LJFF()) {
            return false;
        }
        Aweme aweme = this.LIZJ.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            return false;
        }
        return true;
    }

    public C901703Xo(boolean z, C918503bg module, VideoItemParams videoItemParams, boolean z2, String method) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(method, "method");
        this.LIZ = z;
        this.LIZIZ = module;
        this.LIZJ = videoItemParams;
        this.LIZLLL = z2;
        this.LJ = method;
    }
}
