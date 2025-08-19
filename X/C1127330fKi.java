package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127330fKi {
    public static final C1127330fKi LJ = new C1127330fKi(new C1127350fKk(C1135130fXI.LJII, new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("登录赚钱", "#701400", true, null, 11.0f, null)), null, null, null, null, false, null, null, 254), null, null, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0, null, null, 16380), "not_active", 0, 12);
    public final C1127350fKk LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public Map<String, String> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C1127330fKi() {
        this((C1127350fKk) null, (String) (0 == true ? 1 : 0), 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1127330fKi)) {
            return false;
        }
        C1127330fKi c1127330fKi = (C1127330fKi) obj;
        return Intrinsics.areEqual(this.LIZ, c1127330fKi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1127330fKi.LIZIZ) && this.LIZJ == c1127330fKi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1127330fKi.LIZLLL);
    }

    public final int hashCode() {
        C1127350fKk c1127350fKk = this.LIZ;
        int iHashCode = (((((c1127350fKk == null ? 0 : c1127350fKk.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalizedCapsuleData(pendantCapsuleData=");
        sb.append(this.LIZ);
        sb.append(", bizType=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ(String str, String str2, String str3) {
        C1127350fKk c1127350fKk;
        C1132900fTh c1132900fTh;
        if (str != null && str.length() != 0 && Intrinsics.areEqual(str, this.LIZIZ) && (c1127350fKk = this.LIZ) != null && (c1132900fTh = c1127350fKk.LIZIZ) != null && c1132900fTh.LIZJ(str2, str3)) {
            return true;
        }
        return false;
    }

    public C1127330fKi(C1127350fKk c1127350fKk, String bizType, int i, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.LIZ = c1127350fKk;
        this.LIZIZ = bizType;
        this.LIZJ = i;
        this.LIZLLL = map;
    }

    public /* synthetic */ C1127330fKi(C1127350fKk c1127350fKk, String str, int i, int i2) {
        this((i2 & 1) != 0 ? null : c1127350fKk, (i2 & 2) != 0 ? "default" : str, (i2 & 4) != 0 ? 0 : i, (Map<String, String>) null);
    }
}
