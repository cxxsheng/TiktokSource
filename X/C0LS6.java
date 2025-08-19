package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LS6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LS6 {
    public final VideoInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0LS6) && Intrinsics.areEqual(this.LIZ, ((C0LS6) obj).LIZ);
    }

    public final int hashCode() {
        VideoInfo videoInfo = this.LIZ;
        if (videoInfo == null) {
            return 0;
        }
        return videoInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatePlayerRender(videoInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LS6(VideoInfo videoInfo) {
        this.LIZ = videoInfo;
    }
}
