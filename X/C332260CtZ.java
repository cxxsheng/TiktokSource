package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332260CtZ {
    public final long LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final CompositeDisposable LIZLLL;
    public final Object LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C332260CtZ)) {
            return false;
        }
        C332260CtZ c332260CtZ = (C332260CtZ) obj;
        return this.LIZ == c332260CtZ.LIZ && this.LIZIZ == c332260CtZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c332260CtZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c332260CtZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c332260CtZ.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Object obj = this.LJ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectNativeParam(pageResumeTime=");
        sb.append(this.LIZ);
        sb.append(", expanded=");
        sb.append(this.LIZIZ);
        sb.append(", location=");
        sb.append(this.LIZJ);
        sb.append(", compositeDisposable=");
        sb.append(this.LIZLLL);
        sb.append(", descriptionVO=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C332260CtZ(long j, boolean z, CompositeDisposable compositeDisposable, Object obj) {
        this(j, z, "top", compositeDisposable, obj);
    }

    public C332260CtZ(long j, boolean z, String location, CompositeDisposable compositeDisposable, Object obj) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(compositeDisposable, "compositeDisposable");
        this.LIZ = j;
        this.LIZIZ = z;
        this.LIZJ = location;
        this.LIZLLL = compositeDisposable;
        this.LJ = obj;
    }
}
