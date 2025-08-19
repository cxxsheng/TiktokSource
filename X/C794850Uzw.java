package X;

import com.aweme.account.thirdauthapi.bean.ThirdPartyAuthInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794850Uzw {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final ThirdPartyAuthInfo LJI;
    public final Function1<C810080VjP, Unit> LJII;
    public final Function1<Throwable, Unit> LJIIIIZZ;
    public final Function1<String, Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794850Uzw)) {
            return false;
        }
        C794850Uzw c794850Uzw = (C794850Uzw) obj;
        return Intrinsics.areEqual(this.LIZ, c794850Uzw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c794850Uzw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c794850Uzw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c794850Uzw.LIZLLL) && Intrinsics.areEqual(this.LJ, c794850Uzw.LJ) && Intrinsics.areEqual(this.LJFF, c794850Uzw.LJFF) && Intrinsics.areEqual(this.LJI, c794850Uzw.LJI) && Intrinsics.areEqual(this.LJII, c794850Uzw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c794850Uzw.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c794850Uzw.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c794850Uzw.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Function1<C810080VjP, Unit> function1 = this.LJII;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1<Throwable, Unit> function12 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (function12 == null ? 0 : function12.hashCode())) * 31;
        Function1<String, Unit> function13 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (function13 == null ? 0 : function13.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIJ;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        return "Params(mobile=" + this.LIZ + ", code=" + this.LIZIZ + ", notLoginTicket=" + this.LIZJ + ", verifyTicket=" + this.LIZLLL + ", platform=" + this.LJ + ", profileKey=" + this.LJFF + ", info=" + this.LJI + ", onLoginSuccess=" + this.LJII + ", onLoginFailure=" + this.LJIIIIZZ + ", onBindError=" + this.LJIIIZ + ", onComplete=" + this.LJIIJ + ')';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C794850Uzw(String mobile, String code, String notLoginTicket, String verifyTicket, String platform, String profileKey, ThirdPartyAuthInfo info, Function1<? super C810080VjP, Unit> function1, Function1<? super Throwable, Unit> function12, Function1<? super String, Unit> function13, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(notLoginTicket, "notLoginTicket");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = mobile;
        this.LIZIZ = code;
        this.LIZJ = notLoginTicket;
        this.LIZLLL = verifyTicket;
        this.LJ = platform;
        this.LJFF = profileKey;
        this.LJI = info;
        this.LJII = function1;
        this.LJIIIIZZ = function12;
        this.LJIIIZ = function13;
        this.LJIIJ = function0;
    }
}
