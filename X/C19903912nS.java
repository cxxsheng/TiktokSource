package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19903912nS {

    @SerializedName("prefetch_data_max_size")
    public final int LIZ;

    @SerializedName("lru_capacity")
    public final int LIZIZ;

    @SerializedName("demote_config")
    public final C19904012nT LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19903912nS)) {
            return false;
        }
        C19903912nS c19903912nS = (C19903912nS) obj;
        return this.LIZ == c19903912nS.LIZ && this.LIZIZ == c19903912nS.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19903912nS.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C19904012nT c19904012nT = this.LIZJ;
        return i + (c19904012nT == null ? 0 : c19904012nT.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchSettingData(prefetchDataMaxSize=");
        sb.append(this.LIZ);
        sb.append(", prefetchResultMaxSize=");
        sb.append(this.LIZIZ);
        sb.append(", demoteConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19904012nT LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C19903912nS() {
        this(20, 20, new C19904012nT(false, 3, 10));
    }

    public C19903912nS(int i, int i2, C19904012nT c19904012nT) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c19904012nT;
    }
}
