package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8178031h {
    public final Aweme LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8178031h) && Intrinsics.areEqual(this.LIZ, ((C8178031h) obj).LIZ);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendsMomentPhotosParams(aweme=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8178031h() {
        this(null);
    }

    public C8178031h(Aweme aweme) {
        this.LIZ = aweme;
    }
}
