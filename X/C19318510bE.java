package X;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10bE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19318510bE {
    public final Context LIZ;
    public final FollowUserButton LIZIZ;
    public final TextView LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final InterfaceC19317610b5 LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19318510bE)) {
            return false;
        }
        C19318510bE c19318510bE = (C19318510bE) obj;
        return Intrinsics.areEqual(this.LIZ, c19318510bE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19318510bE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19318510bE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19318510bE.LIZLLL) && Intrinsics.areEqual(this.LJ, c19318510bE.LJ) && Intrinsics.areEqual(this.LJFF, c19318510bE.LJFF);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactCellRightBtnModuleParam(context=");
        sb.append(this.LIZ);
        sb.append(", followBtn=");
        sb.append(this.LIZIZ);
        sb.append(", mateBtn=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", previousPage=");
        sb.append(this.LJ);
        sb.append(", itemUpdater=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19318510bE(Context context, FollowUserButton followBtn, TextView mateBtn, String str, String str2, InterfaceC19317610b5 itemUpdater) {
        Intrinsics.checkNotNullParameter(followBtn, "followBtn");
        Intrinsics.checkNotNullParameter(mateBtn, "mateBtn");
        Intrinsics.checkNotNullParameter(itemUpdater, "itemUpdater");
        this.LIZ = context;
        this.LIZIZ = followBtn;
        this.LIZJ = mateBtn;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = itemUpdater;
    }
}
