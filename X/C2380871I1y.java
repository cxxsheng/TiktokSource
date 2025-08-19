package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2380871I1y {
    public final Activity LIZ;
    public final Fragment LIZIZ;
    public final Cert LIZJ;
    public final List<List<String>> LIZLLL;
    public final C1I21 LJ;
    public final C1I28 LJFF;
    public final InterfaceC2380881I1z LJI;
    public final C1I20 LJII;
    public final InterfaceC2273541Ds5 LJIIIIZZ;
    public final PermissionOnPermanentDeniedListener LJIIIZ;
    public final InterfaceC1804900wxZ LJIIJ;
    public final PermissionResultListener LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2380871I1y)) {
            return false;
        }
        C2380871I1y c2380871I1y = (C2380871I1y) obj;
        return Intrinsics.areEqual(this.LIZ, c2380871I1y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2380871I1y.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2380871I1y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2380871I1y.LIZLLL) && Intrinsics.areEqual(this.LJ, c2380871I1y.LJ) && Intrinsics.areEqual(this.LJFF, c2380871I1y.LJFF) && Intrinsics.areEqual(this.LJI, c2380871I1y.LJI) && Intrinsics.areEqual(this.LJII, c2380871I1y.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2380871I1y.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2380871I1y.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2380871I1y.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2380871I1y.LJIIJJI) && Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        Activity activity = this.LIZ;
        int iHashCode = (activity == null ? 0 : activity.hashCode()) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragment == null ? 0 : fragment.hashCode())) * 31;
        Cert cert = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (cert == null ? 0 : cert.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        C1I21 c1i21 = this.LJ;
        int iHashCode4 = (iHashCode3 + (c1i21 == null ? 0 : c1i21.hashCode())) * 31;
        C1I28 c1i28 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (c1i28 == null ? 0 : c1i28.hashCode())) * 31;
        InterfaceC2380881I1z interfaceC2380881I1z = this.LJI;
        int iHashCode6 = (iHashCode5 + (interfaceC2380881I1z == null ? 0 : interfaceC2380881I1z.hashCode())) * 31;
        C1I20 c1i20 = this.LJII;
        int iHashCode7 = (iHashCode6 + (c1i20 == null ? 0 : c1i20.hashCode())) * 31;
        InterfaceC2273541Ds5 interfaceC2273541Ds5 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (interfaceC2273541Ds5 == null ? 0 : interfaceC2273541Ds5.hashCode())) * 31;
        PermissionOnPermanentDeniedListener permissionOnPermanentDeniedListener = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (permissionOnPermanentDeniedListener == null ? 0 : permissionOnPermanentDeniedListener.hashCode())) * 31;
        InterfaceC1804900wxZ interfaceC1804900wxZ = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (interfaceC1804900wxZ == null ? 0 : interfaceC1804900wxZ.hashCode())) * 31;
        PermissionResultListener permissionResultListener = this.LJIIJJI;
        return (iHashCode10 + (permissionResultListener == null ? 0 : permissionResultListener.hashCode())) * 31;
    }

    public final String toString() {
        return "EzPermissionRequest(activity=" + this.LIZ + ", fragment=" + this.LIZIZ + ", cert=" + this.LIZJ + ", permissionList=" + this.LIZLLL + ", explainBeforeListener=" + this.LJ + ", explainAfterListener=" + this.LJFF + ", beforeNormalPermissionCallback=" + this.LJI + ", beforeSpecialPermissionCallback=" + this.LJII + ", onRequestListener=" + this.LJIIIIZZ + ", permanentDeniedListener=" + this.LJIIIZ + ", checkCertCallback=" + this.LJIIJ + ", resultListener=" + this.LJIIJJI + ", permissionErrorCallback=null)";
    }

    public C2380871I1y(Activity activity, Fragment fragment, Cert cert, List permissionList, C1I21 c1i21, C1I28 c1i28, InterfaceC2380881I1z interfaceC2380881I1z, C1I20 c1i20, InterfaceC2273541Ds5 interfaceC2273541Ds5, PermissionOnPermanentDeniedListener permissionOnPermanentDeniedListener, InterfaceC1804900wxZ interfaceC1804900wxZ, PermissionResultListener permissionResultListener) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = cert;
        this.LIZLLL = permissionList;
        this.LJ = c1i21;
        this.LJFF = c1i28;
        this.LJI = interfaceC2380881I1z;
        this.LJII = c1i20;
        this.LJIIIIZZ = interfaceC2273541Ds5;
        this.LJIIIZ = permissionOnPermanentDeniedListener;
        this.LJIIJ = interfaceC1804900wxZ;
        this.LJIIJJI = permissionResultListener;
    }
}
