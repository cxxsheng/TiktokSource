package X;

import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.android.livesdkapi.distribution.LiveExternalType;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0URb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776440URb implements C078C {
    public final String LIZ;
    public String LIZIZ;
    public C776450URc LIZJ;
    public int LIZLLL;

    @Override // X.C078C
    public final String ec() {
        return this.LIZIZ;
    }

    @Override // X.C078C
    public final int getCurIndex() {
        return this.LIZLLL;
    }

    @Override // X.C078C
    public final String mc() {
        return this.LIZ;
    }

    @Override // X.C078C
    public final C0ZP4 H() {
        C776450URc c776450URc = this.LIZJ;
        if (c776450URc != null) {
            return c776450URc.LIZIZ;
        }
        return null;
    }

    @Override // X.C078C
    public final Map<String, String> getCommonParams() {
        C776450URc c776450URc;
        if (!Yb() || (c776450URc = this.LIZJ) == null) {
            return null;
        }
        return c776450URc.LIZJ;
    }

    @Override // X.C078C
    public final LiveExternalScene nc() {
        C776450URc c776450URc = this.LIZJ;
        if (c776450URc != null) {
            return c776450URc.LIZ;
        }
        return null;
    }

    @Override // X.C078C
    public final boolean Yb() {
        C776450URc c776450URc = this.LIZJ;
        if (c776450URc != null) {
            if (c776450URc.LIZLLL != LiveExternalType.Single || c776450URc.LJ == null) {
                if (c776450URc.LIZLLL == LiveExternalType.Multi && c776450URc.LJ != null && c776450URc.LJFF != null) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // X.C078C
    public final boolean ac() {
        if (!Yb()) {
            return false;
        }
        C0UQ9 c0uq9LIZ = LIZ(null);
        if (c0uq9LIZ != null) {
            return c0uq9LIZ.LJFF;
        }
        return true;
    }

    @Override // X.C078C
    public final boolean bc() {
        boolean z;
        C282960AwF c282960AwF;
        if (!Yb()) {
            return false;
        }
        C0UQ9 c0uq9LIZ = LIZ(null);
        if (c0uq9LIZ != null && (c282960AwF = c0uq9LIZ.LJ) != null) {
            z = c282960AwF.LIZ;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.C078C
    public final void cc() {
        if (!Yb() || !C1IRS.LIZIZ().LIZJ()) {
            return;
        }
        LIZ(null);
    }

    @Override // X.C078C
    public final boolean fc() {
        boolean z;
        C282960AwF c282960AwF;
        if (!Yb()) {
            return false;
        }
        C0UQ9 c0uq9LIZ = LIZ(null);
        if (c0uq9LIZ != null && (c282960AwF = c0uq9LIZ.LJ) != null) {
            z = c282960AwF.LIZLLL;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.C078C
    public final List<String> hc() {
        C0UQ9 c0uq9LIZ;
        if (!Yb() || (c0uq9LIZ = LIZ(null)) == null) {
            return null;
        }
        return c0uq9LIZ.LIZJ;
    }

    @Override // X.C078C
    public final boolean ic() {
        C0UQ9 c0uq9LIZ;
        if (!Yb() || (c0uq9LIZ = LIZ(null)) == null) {
            return false;
        }
        return c0uq9LIZ.LJI;
    }

    @Override // X.C078C
    public final C282960AwF lc() {
        C0UQ9 c0uq9LIZ;
        if (!Yb() || (c0uq9LIZ = LIZ(null)) == null) {
            return null;
        }
        return c0uq9LIZ.LJ;
    }

    @Override // X.C078C
    public final void Zb(int i) {
        this.LIZLLL = i;
    }

    @Override // X.C078C
    public final void jc(String str) {
        this.LIZIZ = str;
    }

    @Override // X.C078C
    public final Map<String, C04QR> dc(String str) {
        C0UQ9 c0uq9LIZ;
        if (!Yb() || (c0uq9LIZ = LIZ(str)) == null) {
            return null;
        }
        return c0uq9LIZ.LIZLLL;
    }

    public final C0UQ9 LIZ(String str) {
        if (str == null) {
            str = this.LIZIZ;
        }
        String str2 = this.LIZ;
        boolean z = false;
        if (str2 != null && str2.equals(str)) {
            z = true;
        }
        if (z) {
            C776450URc c776450URc = this.LIZJ;
            if (c776450URc == null) {
                return null;
            }
            return c776450URc.LJ;
        }
        C776450URc c776450URc2 = this.LIZJ;
        if (c776450URc2 == null) {
            return null;
        }
        return c776450URc2.LJFF;
    }

    public C776440URb(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    @Override // X.C078C
    public final C1119704Jk kc(String str, boolean z) {
        C776460URd c776460URd;
        C776460URd c776460URd2;
        if (!Yb()) {
            return null;
        }
        if (z) {
            C0UQ9 c0uq9LIZ = LIZ(str);
            if (c0uq9LIZ == null || (c776460URd2 = c0uq9LIZ.LIZIZ) == null) {
                return null;
            }
            return c776460URd2.LIZ;
        }
        C0UQ9 c0uq9LIZ2 = LIZ(str);
        if (c0uq9LIZ2 == null || (c776460URd = c0uq9LIZ2.LIZIZ) == null) {
            return null;
        }
        return c776460URd.LIZIZ;
    }

    @Override // X.C078C
    public final boolean f6(EXTERNAL_CONFIG_TYPE type, String str) {
        C0UQ9 c0uq9LIZ;
        C0UQ1 c0uq1;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Yb() && C1IRS.LIZ(type, str) && (c0uq9LIZ = LIZ(null)) != null && (c0uq1 = c0uq9LIZ.LIZ.get(type)) != null) {
            if (!c0uq1.LIZ) {
                return true;
            }
            int i = C0UNX.LIZ[c0uq1.LIZIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        List<String> list = c0uq1.LIZJ;
                        if (list == null) {
                            return true;
                        }
                        return true ^ CollectionsKt___CollectionsKt.contains(list, str);
                    }
                    return false;
                }
                List<String> list2 = c0uq1.LIZJ;
                if (list2 != null) {
                    return CollectionsKt___CollectionsKt.contains(list2, str);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.C078C
    public final boolean gc(EXTERNAL_CONFIG_TYPE type, String str, boolean z) {
        C0UQ9 c0uq9LIZ;
        C0UQ1 c0uq1;
        List<String> list;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Yb() && C1IRS.LIZ(type, str) && (c0uq9LIZ = LIZ(null)) != null && (c0uq1 = c0uq9LIZ.LIZ.get(type)) != null) {
            if (c0uq1.LIZ) {
                int i = C0UNX.LIZ[c0uq1.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && ((list = c0uq1.LIZJ) == null || !CollectionsKt___CollectionsKt.contains(list, str))) {
                            return false;
                        }
                    } else {
                        List<String> list2 = c0uq1.LIZJ;
                        if (list2 != null && CollectionsKt___CollectionsKt.contains(list2, str)) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        }
        return z;
    }
}
