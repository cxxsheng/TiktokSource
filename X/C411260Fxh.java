package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411260Fxh {
    public final long LIZ;
    public final UrlModel LIZIZ;
    public final Aweme LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411260Fxh)) {
            return false;
        }
        C411260Fxh c411260Fxh = (C411260Fxh) obj;
        return this.LIZ == c411260Fxh.LIZ && Intrinsics.areEqual(this.LIZIZ, c411260Fxh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c411260Fxh.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        UrlModel urlModel = this.LIZIZ;
        return ((i + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostItem(diggCount=");
        sb.append(this.LIZ);
        sb.append(", cover=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C411260Fxh(long j, UrlModel urlModel, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = j;
        this.LIZIZ = urlModel;
        this.LIZJ = aweme;
    }
}
