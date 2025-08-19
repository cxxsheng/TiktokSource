package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19438610ub {
    public final BaseNotice LIZ;
    public final FollowNotice LIZIZ;
    public final int LIZJ;
    public final Function1<Integer, Boolean> LIZLLL;
    public final View LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19438610ub)) {
            return false;
        }
        C19438610ub c19438610ub = (C19438610ub) obj;
        return Intrinsics.areEqual(this.LIZ, c19438610ub.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19438610ub.LIZIZ) && this.LIZJ == c19438610ub.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19438610ub.LIZLLL) && Intrinsics.areEqual(this.LJ, c19438610ub.LJ);
    }

    public final int hashCode() {
        BaseNotice baseNotice = this.LIZ;
        int iHashCode = (baseNotice == null ? 0 : baseNotice.hashCode()) * 31;
        FollowNotice followNotice = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (followNotice == null ? 0 : followNotice.hashCode())) * 31) + this.LIZJ) * 31;
        Function1<Integer, Boolean> function1 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        View view = this.LJ;
        return iHashCode3 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraViewConfig(baseNotice=");
        sb.append(this.LIZ);
        sb.append(", followNotice=");
        sb.append(this.LIZIZ);
        sb.append(", adapterPosition=");
        sb.append(this.LIZJ);
        sb.append(", ignoreDivider=");
        sb.append(this.LIZLLL);
        sb.append(", avatarView=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19438610ub() {
        this(null, null, 0, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19438610ub(BaseNotice baseNotice, FollowNotice followNotice, int i, Function1<? super Integer, Boolean> function1, View view) {
        this.LIZ = baseNotice;
        this.LIZIZ = followNotice;
        this.LIZJ = i;
        this.LIZLLL = function1;
        this.LJ = view;
    }
}
