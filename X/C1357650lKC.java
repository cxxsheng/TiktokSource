package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.repository.api.DownloadState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lKC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1357650lKC<KEY, RESULT> {
    public final DownloadState LIZ;
    public final KEY LIZIZ;
    public final RESULT LIZJ;
    public final Exception LIZLLL;
    public final Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1357650lKC)) {
            return false;
        }
        C1357650lKC c1357650lKC = (C1357650lKC) obj;
        return this.LIZ == c1357650lKC.LIZ && Intrinsics.areEqual(this.LIZIZ, c1357650lKC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1357650lKC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1357650lKC.LIZLLL) && Intrinsics.areEqual(this.LJ, c1357650lKC.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        KEY key = this.LIZIZ;
        int iHashCode2 = (iHashCode + (key == null ? 0 : key.hashCode())) * 31;
        RESULT result = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (result == null ? 0 : result.hashCode())) * 31;
        Exception exc = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (exc == null ? 0 : exc.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadEvent(state=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", result=");
        sb.append(this.LIZJ);
        sb.append(", exception=");
        sb.append(this.LIZLLL);
        sb.append(", progress=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1357650lKC(DownloadState downloadState, Object obj, Object obj2, Exception exc) {
        this(downloadState, obj, obj2, exc, null);
    }

    public C1357650lKC(DownloadState state, KEY key, RESULT result, Exception exc, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = key;
        this.LIZJ = result;
        this.LIZLLL = exc;
        this.LJ = num;
    }
}
