package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.phone.maillogin.forcebind.EmailSmsForceBindFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C794920V0d {
    public final String LIZ;
    public final Scene LIZIZ;
    public final BaseAccountFlowFragment LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final int LJII;
    public final Bundle LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C794920V0d)) {
            return false;
        }
        C794920V0d c794920V0d = (C794920V0d) obj;
        return Intrinsics.areEqual(this.LIZ, c794920V0d.LIZ) && this.LIZIZ == c794920V0d.LIZIZ && Intrinsics.areEqual(this.LIZJ, c794920V0d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c794920V0d.LIZLLL) && Intrinsics.areEqual(this.LJ, c794920V0d.LJ) && Intrinsics.areEqual(this.LJFF, c794920V0d.LJFF) && Intrinsics.areEqual(this.LJI, c794920V0d.LJI) && this.LJII == c794920V0d.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c794920V0d.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII) * 31;
        Bundle bundle = this.LJIIIIZZ;
        return iHashCode + (bundle == null ? 0 : bundle.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(email=");
        sb.append(this.LIZ);
        sb.append(", scene=");
        sb.append(this.LIZIZ);
        sb.append(", fragment=");
        sb.append(this.LIZJ);
        sb.append(", mobile=");
        sb.append(this.LIZLLL);
        sb.append(", code=");
        sb.append(this.LJ);
        sb.append(", notLoginTicket=");
        sb.append(this.LJFF);
        sb.append(", verifyTicket=");
        sb.append(this.LJI);
        sb.append(", type=");
        sb.append(this.LJII);
        sb.append(", extra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C794920V0d(String email, Scene scene, EmailSmsForceBindFragment fragment, String mobile, String code, String notLoginTicket, String verifyTicket, Bundle bundle) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(notLoginTicket, "notLoginTicket");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        this.LIZ = email;
        this.LIZIZ = scene;
        this.LIZJ = fragment;
        this.LIZLLL = mobile;
        this.LJ = code;
        this.LJFF = notLoginTicket;
        this.LJI = verifyTicket;
        this.LJII = 8;
        this.LJIIIIZZ = bundle;
    }
}
