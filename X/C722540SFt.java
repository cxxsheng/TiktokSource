package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722540SFt {
    public static final /* synthetic */ int LIZLLL = 0;
    public final InfiniMusicPreloadApi.LoadState LIZ;
    public final C722550SFu LIZIZ;
    public final Throwable LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C722540SFt)) {
            return false;
        }
        C722540SFt c722540SFt = (C722540SFt) obj;
        return this.LIZ == c722540SFt.LIZ && Intrinsics.areEqual(this.LIZIZ, c722540SFt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c722540SFt.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C722550SFu c722550SFu = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c722550SFu == null ? 0 : c722550SFu.hashCode())) * 31;
        Throwable th = this.LIZJ;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadEvent(state=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", exception=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        if (this.LIZ == InfiniMusicPreloadApi.LoadState.SUCCESS) {
            return true;
        }
        return false;
    }

    public C722540SFt(InfiniMusicPreloadApi.LoadState state, C722550SFu c722550SFu, Throwable th, int i) {
        c722550SFu = (i & 2) != 0 ? null : c722550SFu;
        th = (i & 4) != 0 ? null : th;
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = c722550SFu;
        this.LIZJ = th;
    }
}
