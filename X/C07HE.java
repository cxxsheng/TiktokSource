package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07HE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07HE {
    public final C07HG LIZ;
    public final C2517009mv LIZIZ;
    public Integer LIZJ;

    public C07HE() {
        this(null, null, 3);
    }

    public final int hashCode() {
        int iHashCode;
        C07HG c07hg = this.LIZ;
        int iHashCode2 = 0;
        if (c07hg != null) {
            iHashCode = c07hg.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        C2517009mv c2517009mv = this.LIZIZ;
        if (c2517009mv != null) {
            iHashCode2 = c2517009mv.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        C07HG c07hg;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C07HE.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.castscreen.padandpc.model.PadAndPcDeviceItemModel");
        C07HE c07he = (C07HE) obj;
        C07HG c07hg2 = this.LIZ;
        if (c07hg2 != null && (c07hg = c07he.LIZ) != null && c07hg2.LIZ(c07hg) && Intrinsics.areEqual(this.LIZIZ, c07he.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C07HE(C07HG c07hg, C2517009mv c2517009mv, int i) {
        c07hg = (i & 1) != 0 ? null : c07hg;
        c2517009mv = (i & 2) != 0 ? null : c2517009mv;
        this.LIZ = c07hg;
        this.LIZIZ = c2517009mv;
    }
}
