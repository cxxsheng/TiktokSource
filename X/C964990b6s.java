package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.service.models.CommerceUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964990b6s {
    public final Activity LIZ;
    public final CommerceUser LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964990b6s)) {
            return false;
        }
        C964990b6s c964990b6s = (C964990b6s) obj;
        return Intrinsics.areEqual(this.LIZ, c964990b6s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964990b6s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964990b6s.LIZJ) && this.LIZLLL == c964990b6s.LIZLLL && Intrinsics.areEqual(this.LJ, c964990b6s.LJ);
    }

    public final int hashCode() {
        Activity activity = this.LIZ;
        int iHashCode = (activity == null ? 0 : activity.hashCode()) * 31;
        CommerceUser commerceUser = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (commerceUser == null ? 0 : commerceUser.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str = this.LJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PortfolioParams(activity=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", referFrom=");
        sb.append(this.LIZJ);
        sb.append(", isManager=");
        sb.append(this.LIZLLL);
        sb.append(", triggerAwemeId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C964990b6s(Activity activity, CommerceUser commerceUser, String referFrom, boolean z, String str) {
        Intrinsics.checkNotNullParameter(referFrom, "referFrom");
        this.LIZ = activity;
        this.LIZIZ = commerceUser;
        this.LIZJ = referFrom;
        this.LIZLLL = z;
        this.LJ = str;
    }
}
