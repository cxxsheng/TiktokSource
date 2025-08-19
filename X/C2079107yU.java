package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2079107yU {
    public final Aweme LIZ = null;
    public final int LIZIZ = 0;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2079107yU)) {
            return false;
        }
        C2079107yU c2079107yU = (C2079107yU) obj;
        return Intrinsics.areEqual(this.LIZ, c2079107yU.LIZ) && this.LIZIZ == c2079107yU.LIZIZ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadedEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
