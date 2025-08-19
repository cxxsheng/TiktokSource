package X;

import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388740F5x {
    public final String LIZ;
    public final ServiceAccount LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C2321831Fnm LJ;

    public C388740F5x() {
        this(null, null, false, false, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C388740F5x)) {
            return false;
        }
        C388740F5x c388740F5x = (C388740F5x) obj;
        return Intrinsics.areEqual(this.LIZ, c388740F5x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c388740F5x.LIZIZ) && this.LIZJ == c388740F5x.LIZJ && this.LIZLLL == c388740F5x.LIZLLL && Intrinsics.areEqual(this.LJ, c388740F5x.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ServiceAccount serviceAccount = this.LIZIZ;
        return ((((((iHashCode + (serviceAccount != null ? serviceAccount.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SectionPartItemData(sectionPartTitle=");
        sb.append(this.LIZ);
        sb.append(", serviceAccount=");
        sb.append(this.LIZIZ);
        sb.append(", sectionPartFirstItem=");
        sb.append(this.LIZJ);
        sb.append(", sectionPartLastItem=");
        sb.append(this.LIZLLL);
        sb.append(", hasMobShow=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C388740F5x(String str, ServiceAccount serviceAccount, boolean z, boolean z2, int i) {
        C2321831Fnm hasMobShow = null;
        str = (i & 1) != 0 ? null : str;
        serviceAccount = (i & 2) != 0 ? null : serviceAccount;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 8) != 0 ? false : z2;
        if ((i & 16) != 0) {
            C2321781Fnh trace = C2321781Fnh.LIZ;
            Intrinsics.checkNotNullParameter(trace, "trace");
            hasMobShow = new C2321831Fnm(trace);
        }
        Intrinsics.checkNotNullParameter(hasMobShow, "hasMobShow");
        this.LIZ = str;
        this.LIZIZ = serviceAccount;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = hasMobShow;
    }
}
