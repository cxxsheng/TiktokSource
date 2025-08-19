package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13QM, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QM implements C13QJ {
    public final String LIZ;
    public long LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13QM)) {
            return false;
        }
        C13QM c13qm = (C13QM) obj;
        return Intrinsics.areEqual(this.LIZ, c13qm.LIZ) && this.LIZIZ == c13qm.LIZIZ && this.LIZJ == c13qm.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        long j = this.LIZIZ;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // X.C13QJ
    public final long LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.C13QJ
    public final long LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C13QJ
    public final String key() {
        return this.LIZ;
    }

    @Override // X.C13QJ
    public final float LIZLLL() {
        return C13QP.LIZ(this);
    }

    @Override // X.C13QJ
    public final boolean LJFF() {
        return C13QP.LIZIZ(this);
    }

    @Override // X.C13QJ
    public final List<C13QJ> children() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C13QJ
    public final boolean isCached() {
        return C13QP.LIZJ(this);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleCacheInfo");
        sb.append(C13QP.LIZLLL(this));
        return StringBuilderCache.release(sb);
    }

    @Override // X.C13QJ
    public final C13QJ LJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (Intrinsics.areEqual(this.LIZ, key)) {
            return this;
        }
        return C13QS.LIZ;
    }

    public C13QM(String key, long j, long j2) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
