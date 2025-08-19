package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10l0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19379110l0 {
    public final User LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final RelationItemViewMobParams LJII;
    public final Function0<Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19379110l0)) {
            return false;
        }
        C19379110l0 c19379110l0 = (C19379110l0) obj;
        return Intrinsics.areEqual(this.LIZ, c19379110l0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19379110l0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19379110l0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19379110l0.LIZLLL) && Intrinsics.areEqual(this.LJ, c19379110l0.LJ) && this.LJFF == c19379110l0.LJFF && this.LJI == c19379110l0.LJI && Intrinsics.areEqual(this.LJII, c19379110l0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19379110l0.LJIIIIZZ);
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LIZJ;
        int iHashCode3 = (((((((((((iHashCode2 + (view2 == null ? 0 : view2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII.hashCode()) * 31;
        Function0<Unit> function0 = this.LJIIIIZZ;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InterceptParams(user=");
        sb.append(this.LIZ);
        sb.append(", startView=");
        sb.append(this.LIZIZ);
        sb.append(", endView=");
        sb.append(this.LIZJ);
        sb.append(", enterMethod=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(", action=");
        sb.append(this.LJFF);
        sb.append(", order=");
        sb.append(this.LJI);
        sb.append(", mobParams=");
        sb.append(this.LJII);
        sb.append(", callback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19379110l0(User user, FollowUserButton followUserButton, View view, String enterMethod, String enterFrom, int i, int i2, RelationItemViewMobParams mobParams, Function0 function0) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = user;
        this.LIZIZ = followUserButton;
        this.LIZJ = view;
        this.LIZLLL = enterMethod;
        this.LJ = enterFrom;
        this.LJFF = i;
        this.LJI = i2;
        this.LJII = mobParams;
        this.LJIIIIZZ = function0;
    }
}
