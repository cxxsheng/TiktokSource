package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522310pbm {
    public final String LIZ;
    public final AuthBridgeAccess LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522310pbm)) {
            return false;
        }
        C1522310pbm c1522310pbm = (C1522310pbm) obj;
        return Intrinsics.areEqual(this.LIZ, c1522310pbm.LIZ) && this.LIZIZ == c1522310pbm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1522310pbm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1522310pbm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1522310pbm.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Long l = this.LJ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthConfigV1Bean(pattern=");
        sb.append(this.LIZ);
        sb.append(", access=");
        sb.append(this.LIZIZ);
        sb.append(", included_methods=");
        sb.append(this.LIZJ);
        sb.append(", excluded_methods=");
        sb.append(this.LIZLLL);
        sb.append(", feId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1522310pbm(String pattern, AuthBridgeAccess access, List<String> included_methods, List<String> excluded_methods, Long l) {
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        Intrinsics.checkNotNullParameter(access, "access");
        Intrinsics.checkNotNullParameter(included_methods, "included_methods");
        Intrinsics.checkNotNullParameter(excluded_methods, "excluded_methods");
        this.LIZ = pattern;
        this.LIZIZ = access;
        this.LIZJ = included_methods;
        this.LIZLLL = excluded_methods;
        this.LJ = l;
    }
}
