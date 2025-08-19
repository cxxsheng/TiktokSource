package X;

import com.bytedance.bpea.basics.Cert;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.utils.AVSecurityMobHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ewq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301971Ewq implements InterfaceC1767010vyS {
    public final String LIZ;
    public final boolean LIZIZ;
    public final EditReportModel LIZJ;
    public final ShortVideoContext LIZLLL;
    public final Function0<Boolean> LJ;
    public boolean LJFF;
    public long LJI;

    @Override // X.InterfaceC1767010vyS
    public final void LJ(InterfaceC1767260vyr callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJI() {
        this.LJFF = true;
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJII() {
    }

    @Override // X.InterfaceC1767010vyS
    public final void LIZ() {
        AVSecurityMobHelper.LJII(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LIZIZ() {
        AVSecurityMobHelper.LJIILLIIL(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LIZJ() {
        AVSecurityMobHelper.LJIILJJIL(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIIIZ() {
        AVSecurityMobHelper.LJIIL(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIIJ() {
        AVSecurityMobHelper.LJIIIZ(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIIJJI() {
        AVSecurityMobHelper.LJIILIIL(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIILIIL() {
        AVSecurityMobHelper.LJIIZILJ(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIILJJIL() {
        AVSecurityMobHelper.LJFF(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIILL() {
        AVSecurityMobHelper.LJ(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIIZILJ() {
        AVSecurityMobHelper.LIZIZ(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIJ() {
        AVSecurityMobHelper.LJIIJJI(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIJI() {
        AVSecurityMobHelper.LJIILL(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIIL() {
        this.LJI = System.currentTimeMillis();
        AVSecurityMobHelper.LIZJ(this.LIZLLL, this.LIZ);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LIZLLL(int i) {
        AVSecurityMobHelper.LJIIIIZZ(this.LIZ, i, this.LIZLLL);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJFF(Cert cert) {
        String strCertToken;
        Boolean boolValueOf;
        Boolean boolInvoke = null;
        if (cert != null) {
            strCertToken = cert.certToken();
        } else {
            strCertToken = null;
        }
        if (Intrinsics.areEqual(strCertToken, "bpea-camera_tools_enter_background_release")) {
            boolValueOf = Boolean.valueOf(this.LJFF);
        } else {
            boolValueOf = null;
        }
        EditReportModel editReportModel = this.LIZJ;
        String str = this.LIZ;
        Function0<Boolean> function0 = this.LJ;
        if (function0 != null) {
            boolInvoke = function0.invoke();
        }
        AVSecurityMobHelper.LJIIJ(editReportModel, str, boolValueOf, boolInvoke, System.currentTimeMillis() - this.LJI, this.LIZIZ, this.LIZLLL);
        this.LJFF = false;
    }

    public /* synthetic */ C2301971Ewq(String str, ShortVideoContext shortVideoContext) {
        this(str, "", false, null, shortVideoContext, null);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIIIIZZ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AVSecurityMobHelper.LJI(this.LIZ, i, msg, this.LIZLLL);
    }

    @Override // X.InterfaceC1767010vyS
    public final void LJIILLIIL(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AVSecurityMobHelper.LIZLLL(this.LIZ, i, msg, this.LIZLLL);
    }

    public C2301971Ewq(String creationId, String shootWay, boolean z, EditReportModel editReportModel, ShortVideoContext shortVideoContext, Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = creationId;
        this.LIZIZ = z;
        this.LIZJ = editReportModel;
        this.LIZLLL = shortVideoContext;
        this.LJ = function0;
        this.LJI = System.currentTimeMillis();
    }
}
