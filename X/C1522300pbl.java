package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthBridgeAccess;
import com.bytedance.sdk.xbridge.cn.auth.bean.AuthConfigType;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pbl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522300pbl {
    public final AuthConfigType LIZ;
    public final List<String> LIZIZ;
    public final C1522240pbf LIZJ;
    public final AuthBridgeAccess LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public final Map<String, C320100CZx> LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1522300pbl)) {
            return false;
        }
        C1522300pbl c1522300pbl = (C1522300pbl) obj;
        return this.LIZ == c1522300pbl.LIZ && Intrinsics.areEqual(this.LIZIZ, c1522300pbl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1522300pbl.LIZJ) && this.LIZLLL == c1522300pbl.LIZLLL && Intrinsics.areEqual(this.LJ, c1522300pbl.LJ) && Intrinsics.areEqual(this.LJFF, c1522300pbl.LJFF) && Intrinsics.areEqual(this.LJI, c1522300pbl.LJI) && this.LJII == c1522300pbl.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Map<String, C320100CZx> map = this.LJI;
        return ((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthConfigBean(type=");
        sb.append(this.LIZ);
        sb.append(", safe_urls=");
        sb.append(this.LIZIZ);
        sb.append(", public_key=");
        sb.append(this.LIZJ);
        sb.append(", group=");
        sb.append(this.LIZLLL);
        sb.append(", included_methods=");
        sb.append(this.LJ);
        sb.append(", excluded_methods=");
        sb.append(this.LJFF);
        sb.append(", method_call_limits=");
        sb.append(this.LJI);
        sb.append(", fe_secure_auth_version=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1522300pbl(AuthConfigType type, List<String> safe_urls, C1522240pbf public_key, AuthBridgeAccess group, List<String> included_methods, List<String> excluded_methods, Map<String, C320100CZx> map, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(safe_urls, "safe_urls");
        Intrinsics.checkNotNullParameter(public_key, "public_key");
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(included_methods, "included_methods");
        Intrinsics.checkNotNullParameter(excluded_methods, "excluded_methods");
        this.LIZ = type;
        this.LIZIZ = safe_urls;
        this.LIZJ = public_key;
        this.LIZLLL = group;
        this.LJ = included_methods;
        this.LJFF = excluded_methods;
        this.LJI = map;
        this.LJII = i;
    }
}
