package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletVideoPlayState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTJ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTJ {
    public final BulletVideoPlayState LIZ;
    public final C1690660tzJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTJ)) {
            return false;
        }
        C0UTJ c0utj = (C0UTJ) obj;
        return this.LIZ == c0utj.LIZ && Intrinsics.areEqual(this.LIZIZ, c0utj.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1690660tzJ c1690660tzJ = this.LIZIZ;
        return iHashCode + (c1690660tzJ == null ? 0 : c1690660tzJ.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BulletVideoPlayStateChangeEvent(state=");
        sb.append(this.LIZ);
        sb.append(", lifecycleParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTJ(BulletVideoPlayState state, C1690660tzJ c1690660tzJ) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = c1690660tzJ;
    }
}
