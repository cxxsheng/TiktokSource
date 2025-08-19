package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10bD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19318410bD {
    public final Context LIZ;
    public final User LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final InterfaceC19317610b5 LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19318410bD)) {
            return false;
        }
        C19318410bD c19318410bD = (C19318410bD) obj;
        return Intrinsics.areEqual(this.LIZ, c19318410bD.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19318410bD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19318410bD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19318410bD.LIZLLL) && Intrinsics.areEqual(this.LJ, c19318410bD.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickRightBtnParam(context=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", previousPage=");
        sb.append(this.LIZLLL);
        sb.append(", itemUpdater=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19318410bD(Context context, User user, String str, String str2, InterfaceC19317610b5 itemUpdater) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemUpdater, "itemUpdater");
        this.LIZ = context;
        this.LIZIZ = user;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = itemUpdater;
    }
}
