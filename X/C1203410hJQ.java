package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hJQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1203410hJQ extends C1207320hPj {
    public final String a;
    public final UrlModel b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1203410hJQ)) {
            return false;
        }
        C1203410hJQ c1203410hJQ = (C1203410hJQ) obj;
        return Intrinsics.areEqual(this.a, c1203410hJQ.a) && Intrinsics.areEqual(this.b, c1203410hJQ.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        UrlModel urlModel = this.b;
        return iHashCode + (urlModel == null ? 0 : urlModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiVideoCoverCardData(videoId=");
        sb.append(this.a);
        sb.append(", videoCoverInfo=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1203410hJQ(String videoId, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        this.a = videoId;
        this.b = urlModel;
    }
}
