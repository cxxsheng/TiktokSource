package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791450UuS {
    public static final C791450UuS LIZIZ = new C791450UuS(null);
    public final VideoItemParams LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C791450UuS) && Intrinsics.areEqual(this.LIZ, ((C791450UuS) obj).LIZ);
    }

    public final int hashCode() {
        VideoItemParams videoItemParams = this.LIZ;
        if (videoItemParams == null) {
            return 0;
        }
        return videoItemParams.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FluxItemParams(vip=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C791450UuS(VideoItemParams videoItemParams) {
        this.LIZ = videoItemParams;
    }
}
