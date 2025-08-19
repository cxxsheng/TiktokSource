package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pe1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523700pe1 {

    @SerializedName("web_url_list_verify")
    public final C1523840peF LIZ;

    @SerializedName("jsb_auth")
    public final C1522430pby LIZIZ;

    @SerializedName("lynx_sign_verify")
    public final C1524650pfY LIZJ;

    @SerializedName("prefetch_url_list_verify")
    public final C1523630pdu LIZLLL;

    @SerializedName("csrf_protect")
    public final C1523720pe3 LJ;

    @SerializedName("lynx_load_white_list")
    public final C1523710pe2 LJFF;

    @SerializedName("motion_verify")
    public final C1522560pcB LJI;

    @SerializedName("lynx_ssr_url_verify")
    public final C964930b6m LJII;

    @SerializedName("fallback_web_main_frame_intercept")
    public final C1525040pgB LJIIIIZZ;

    @SerializedName("web_main_frame_script_inject")
    public final C1524980pg5 LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1523700pe1)) {
            return false;
        }
        C1523700pe1 c1523700pe1 = (C1523700pe1) obj;
        return Intrinsics.areEqual(this.LIZ, c1523700pe1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1523700pe1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1523700pe1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1523700pe1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1523700pe1.LJ) && Intrinsics.areEqual(this.LJFF, c1523700pe1.LJFF) && Intrinsics.areEqual(this.LJI, c1523700pe1.LJI) && Intrinsics.areEqual(this.LJII, c1523700pe1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1523700pe1.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1523700pe1.LJIIIZ);
    }

    public final int hashCode() {
        C1523840peF c1523840peF = this.LIZ;
        int iHashCode = (c1523840peF == null ? 0 : c1523840peF.hashCode()) * 31;
        C1522430pby c1522430pby = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1522430pby == null ? 0 : c1522430pby.hashCode())) * 31;
        C1524650pfY c1524650pfY = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1524650pfY == null ? 0 : c1524650pfY.hashCode())) * 31;
        C1523630pdu c1523630pdu = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1523630pdu == null ? 0 : c1523630pdu.hashCode())) * 31;
        C1523720pe3 c1523720pe3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1523720pe3 == null ? 0 : c1523720pe3.hashCode())) * 31;
        C1523710pe2 c1523710pe2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c1523710pe2 == null ? 0 : c1523710pe2.hashCode())) * 31;
        C1522560pcB c1522560pcB = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1522560pcB == null ? 0 : c1522560pcB.hashCode())) * 31;
        C964930b6m c964930b6m = this.LJII;
        int iHashCode8 = (iHashCode7 + (c964930b6m == null ? 0 : c964930b6m.hashCode())) * 31;
        C1525040pgB c1525040pgB = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1525040pgB == null ? 0 : c1525040pgB.hashCode())) * 31;
        C1524980pg5 c1524980pg5 = this.LJIIIZ;
        return iHashCode9 + (c1524980pg5 != null ? c1524980pg5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContainerStrategyConfig(webUrlListVerify=");
        sb.append(this.LIZ);
        sb.append(", jsbCall=");
        sb.append(this.LIZIZ);
        sb.append(", lynxSignVerify=");
        sb.append(this.LIZJ);
        sb.append(", prefetch=");
        sb.append(this.LIZLLL);
        sb.append(", csrfProtectConfig=");
        sb.append(this.LJ);
        sb.append(", lynxLoadWhiteList=");
        sb.append(this.LJFF);
        sb.append(", motionVerify=");
        sb.append(this.LJI);
        sb.append(", lynxSSRUrlVerify=");
        sb.append(this.LJII);
        sb.append(", fallbackWebMainFrameInterceptConfig=");
        sb.append(this.LJIIIIZZ);
        sb.append(", webMainFrameScriptInjectConfig=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1523720pe3 LIZ() {
        return this.LJ;
    }

    public final C1525040pgB LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final C1522430pby LIZJ() {
        return this.LIZIZ;
    }

    public final C1523710pe2 LIZLLL() {
        return this.LJFF;
    }

    public final C964930b6m LJ() {
        return this.LJII;
    }

    public final C1524650pfY LJFF() {
        return this.LIZJ;
    }

    public final C1522560pcB LJI() {
        return this.LJI;
    }

    public final C1523630pdu LJII() {
        return this.LIZLLL;
    }

    public final C1524980pg5 LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final C1523840peF LJIIIZ() {
        return this.LIZ;
    }

    public C1523700pe1() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public C1523700pe1(C1523840peF c1523840peF, C1522430pby c1522430pby, C1524650pfY c1524650pfY, C1523630pdu c1523630pdu, C1523720pe3 c1523720pe3, C1523710pe2 c1523710pe2, C1522560pcB c1522560pcB, C964930b6m c964930b6m, C1525040pgB c1525040pgB, C1524980pg5 c1524980pg5) {
        this.LIZ = c1523840peF;
        this.LIZIZ = c1522430pby;
        this.LIZJ = c1524650pfY;
        this.LIZLLL = c1523630pdu;
        this.LJ = c1523720pe3;
        this.LJFF = c1523710pe2;
        this.LJI = c1522560pcB;
        this.LJII = c964930b6m;
        this.LJIIIIZZ = c1525040pgB;
        this.LJIIIZ = c1524980pg5;
    }
}
