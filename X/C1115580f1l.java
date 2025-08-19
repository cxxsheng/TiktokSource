package X;

import android.os.SystemClock;
import com.bytedance.android.ug.legacy.material.model.MaterialSchemaConfigManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115580f1l {
    public final MaterialSchemaConfigManager.RequestMode LIZ;
    public final InterfaceC1115620f1p<Object> LIZIZ;
    public final InterfaceC1115610f1o<Object> LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public Runnable LJFF;

    public C1115580f1l() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1115580f1l)) {
            return false;
        }
        C1115580f1l c1115580f1l = (C1115580f1l) obj;
        return this.LIZ == c1115580f1l.LIZ && Intrinsics.areEqual(this.LIZIZ, c1115580f1l.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1115580f1l.LIZJ) && this.LIZLLL == c1115580f1l.LIZLLL && this.LJ == c1115580f1l.LJ && Intrinsics.areEqual(this.LJFF, c1115580f1l.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        long j = this.LIZLLL;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        Runnable runnable = this.LJFF;
        return i2 + (runnable == null ? 0 : runnable.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetworkRequestRecord(mode=");
        sb.append(this.LIZ);
        sb.append(", callback=");
        sb.append(this.LIZIZ);
        sb.append(", dataFilter=");
        sb.append(this.LIZJ);
        sb.append(", timeBegin=");
        sb.append(this.LIZLLL);
        sb.append(", timeout=");
        sb.append(this.LJ);
        sb.append(", timeoutTask=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1115580f1l(MaterialSchemaConfigManager.RequestMode mode, InterfaceC1115620f1p callback, InterfaceC1115610f1o dataFilter, long j) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(dataFilter, "dataFilter");
        this.LIZ = mode;
        this.LIZIZ = callback;
        this.LIZJ = dataFilter;
        this.LIZLLL = jElapsedRealtime;
        this.LJ = j;
        this.LJFF = null;
    }
}
