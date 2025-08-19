package X;

import androidx.fragment.app.DialogFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsInviteDialogConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117Y, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117Y {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final CloseFriendsInviteDialogConfig LIZLLL;
    public final String LJ;
    public final Function0<DialogFragment> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;

    public C117Y() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C117Y)) {
            return false;
        }
        C117Y c117y = (C117Y) obj;
        return this.LIZ == c117y.LIZ && Intrinsics.areEqual(this.LIZIZ, c117y.LIZIZ) && this.LIZJ == c117y.LIZJ && Intrinsics.areEqual(this.LIZLLL, c117y.LIZLLL) && Intrinsics.areEqual(this.LJ, c117y.LJ) && Intrinsics.areEqual(this.LJFF, c117y.LJFF) && Intrinsics.areEqual(this.LJI, c117y.LJI) && Intrinsics.areEqual(this.LJII, c117y.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (closeFriendsInviteDialogConfig == null ? 0 : closeFriendsInviteDialogConfig.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        Function0<Unit> function0 = this.LJI;
        int iHashCode3 = (iHashCode2 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.LJII;
        return iHashCode3 + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloseFriendSelectPanelParams(maxSelectSize=");
        sb.append(this.LIZ);
        sb.append(", finishBtnText=");
        sb.append(this.LIZIZ);
        sb.append(", shouldBlockFinish=");
        sb.append(this.LIZJ);
        sb.append(", config=");
        sb.append(this.LIZLLL);
        sb.append(", subTitleText=");
        sb.append(this.LJ);
        sb.append(", iconClickCallback=");
        sb.append(this.LJFF);
        sb.append(", successCallBack=");
        sb.append(this.LJI);
        sb.append(", onPublishListener=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C117Y(CloseFriendsInviteDialogConfig closeFriendsInviteDialogConfig, String subTitleText, Function0 iconClickCallback) {
        Intrinsics.checkNotNullParameter(subTitleText, "subTitleText");
        Intrinsics.checkNotNullParameter(iconClickCallback, "iconClickCallback");
        this.LIZ = 99;
        this.LIZIZ = "标记密友 · %d人";
        this.LIZJ = false;
        this.LIZLLL = closeFriendsInviteDialogConfig;
        this.LJ = subTitleText;
        this.LJFF = iconClickCallback;
        this.LJI = null;
        this.LJII = null;
    }
}
