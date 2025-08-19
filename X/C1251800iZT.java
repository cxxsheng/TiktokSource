package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.preload.PreloadType;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1251800iZT<T> {
    public final PreloadType LIZ;
    public final Future<T> LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;

    public C1251800iZT() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1251800iZT)) {
            return false;
        }
        C1251800iZT c1251800iZT = (C1251800iZT) obj;
        return this.LIZ == c1251800iZT.LIZ && Intrinsics.areEqual(this.LIZIZ, c1251800iZT.LIZIZ) && this.LIZJ == c1251800iZT.LIZJ && this.LIZLLL == c1251800iZT.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Future<T> future = this.LIZIZ;
        int iHashCode2 = future == null ? 0 : future.hashCode();
        long j = this.LIZJ;
        return ((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadReqInfo(type=");
        sb.append(this.LIZ);
        sb.append(", future=");
        sb.append(this.LIZIZ);
        sb.append(", startReqTime=");
        sb.append(this.LIZJ);
        sb.append(", reqFinished=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1251800iZT(PreloadType type, Future future, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = future;
        this.LIZJ = j;
        this.LIZLLL = false;
    }
}
