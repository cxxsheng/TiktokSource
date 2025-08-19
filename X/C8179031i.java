package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.031i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8179031i {
    public final Aweme LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8179031i) && Intrinsics.areEqual(this.LIZ, ((C8179031i) obj).LIZ);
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
        sb.append("PlayletPinchModeExitEvent(exitAweme=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8179031i() {
        this(null);
    }

    public C8179031i(Aweme aweme) {
        this.LIZ = aweme;
    }
}
