package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind.EmailOneKeyForceBindFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uzy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794870Uzy {
    public final BaseAccountFlowFragment LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Function1<String, Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794870Uzy)) {
            return false;
        }
        C794870Uzy c794870Uzy = (C794870Uzy) obj;
        return Intrinsics.areEqual(this.LIZ, c794870Uzy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c794870Uzy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c794870Uzy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c794870Uzy.LIZLLL) && Intrinsics.areEqual(this.LJ, c794870Uzy.LJ) && Intrinsics.areEqual(this.LJFF, c794870Uzy.LJFF) && Intrinsics.areEqual(this.LJI, c794870Uzy.LJI) && Intrinsics.areEqual(this.LJII, c794870Uzy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c794870Uzy.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        Function1<String, Unit> function1 = this.LJII;
        int iHashCode2 = (iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIIIZZ;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmailLoginOneKeyForceBindParams(fragment=");
        sb.append(this.LIZ);
        sb.append(", platform=");
        sb.append(this.LIZIZ);
        sb.append(", profileKey=");
        sb.append(this.LIZJ);
        sb.append(", notLoginTicket=");
        sb.append(this.LIZLLL);
        sb.append(", verifyTicket=");
        sb.append(this.LJ);
        sb.append(", email=");
        sb.append(this.LJFF);
        sb.append(", password=");
        sb.append(this.LJI);
        sb.append(", onBindError=");
        sb.append(this.LJII);
        sb.append(", onComplete=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C794870Uzy(EmailOneKeyForceBindFragment fragment, String platform, String profileKey, String notLoginTicket, String verifyTicket, String email, String password, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        Intrinsics.checkNotNullParameter(notLoginTicket, "notLoginTicket");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        this.LIZ = fragment;
        this.LIZIZ = platform;
        this.LIZJ = profileKey;
        this.LIZLLL = notLoginTicket;
        this.LJ = verifyTicket;
        this.LJFF = email;
        this.LJI = password;
        this.LJII = function1;
        this.LJIIIIZZ = function0;
    }
}
