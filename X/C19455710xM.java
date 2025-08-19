package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionDialog;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19455710xM {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final String LIZJ;
    public final User LIZLLL;
    public final Function0<Unit> LJ;
    public final String LJFF;
    public final int LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19455710xM)) {
            return false;
        }
        C19455710xM c19455710xM = (C19455710xM) obj;
        return Intrinsics.areEqual(this.LIZ, c19455710xM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19455710xM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19455710xM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19455710xM.LIZLLL) && Intrinsics.areEqual(this.LJ, c19455710xM.LJ) && Intrinsics.areEqual(this.LJFF, c19455710xM.LJFF) && this.LJI == c19455710xM.LJI && Intrinsics.areEqual(this.LJII, c19455710xM.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31;
        String str = this.LJII;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptionItemParam(context=");
        sb.append(this.LIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", user=");
        sb.append(this.LIZLLL);
        sb.append(", close=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", isGuide=");
        sb.append(this.LJI);
        sb.append(", previousPage=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19455710xM(Context context, MoreOptionDialog lifecycleOwner, String enterFrom, User user, Function0 close, String enterMethod, int i, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(close, "close");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = enterFrom;
        this.LIZLLL = user;
        this.LJ = close;
        this.LJFF = enterMethod;
        this.LJI = i;
        this.LJII = str;
    }
}
