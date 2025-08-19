package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.115t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194870115t {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final User LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C194870115t)) {
            return false;
        }
        C194870115t c194870115t = (C194870115t) obj;
        return Intrinsics.areEqual(this.LIZ, c194870115t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c194870115t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c194870115t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c194870115t.LIZLLL) && this.LJ == c194870115t.LJ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreateQRCodeCardViewParam(context=");
        sb.append(this.LIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZIZ);
        sb.append(", user=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", enablePullExitActivity=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C194870115t(Context context, FragmentActivity lifecycleOwner, User user, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = user;
        this.LIZLLL = "find_friends";
        this.LJ = z;
    }
}
