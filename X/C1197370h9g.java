package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197370h9g {
    public final String LIZ;
    public final UrlModel LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1197370h9g)) {
            return false;
        }
        C1197370h9g c1197370h9g = (C1197370h9g) obj;
        return Intrinsics.areEqual(this.LIZ, c1197370h9g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1197370h9g.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.LIZIZ;
        return iHashCode + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiQueryVideoInfo(videoId=");
        sb.append(this.LIZ);
        sb.append(", videoCoverInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1197370h9g() {
        this(null, null);
    }

    public C1197370h9g(String str, UrlModel urlModel) {
        this.LIZ = str;
        this.LIZIZ = urlModel;
    }
}
