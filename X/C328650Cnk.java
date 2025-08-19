package X;

import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328650Cnk {

    @SerializedName("after_render_actions")
    public final IAction LIZ;

    @SerializedName("before_render_actions")
    public final IAction LIZIZ;

    @SerializedName("page_slide_actions")
    public final IAction LIZJ;

    @SerializedName("page_slide_after_comment_actions")
    public final IAction LIZLLL;

    @SerializedName("enter_foreground_actions")
    public final IAction LJ;

    @SerializedName("half_expand_to_full_actions")
    public final IAction LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C328650Cnk)) {
            return false;
        }
        C328650Cnk c328650Cnk = (C328650Cnk) obj;
        return Intrinsics.areEqual(this.LIZ, c328650Cnk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c328650Cnk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c328650Cnk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c328650Cnk.LIZLLL) && Intrinsics.areEqual(this.LJ, c328650Cnk.LJ) && Intrinsics.areEqual(this.LJFF, c328650Cnk.LJFF);
    }

    public final int hashCode() {
        IAction iAction = this.LIZ;
        int iHashCode = (iAction == null ? 0 : iAction.hashCode()) * 31;
        IAction iAction2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iAction2 == null ? 0 : iAction2.hashCode())) * 31;
        IAction iAction3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iAction3 == null ? 0 : iAction3.hashCode())) * 31;
        IAction iAction4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iAction4 == null ? 0 : iAction4.hashCode())) * 31;
        IAction iAction5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (iAction5 == null ? 0 : iAction5.hashCode())) * 31;
        IAction iAction6 = this.LJFF;
        return iHashCode5 + (iAction6 != null ? iAction6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionGroup(afterRenderActions=");
        sb.append(this.LIZ);
        sb.append(", beforeRenderActions=");
        sb.append(this.LIZIZ);
        sb.append(", pageSlideActions=");
        sb.append(this.LIZJ);
        sb.append(", pageSlideAfterCommentActions=");
        sb.append(this.LIZLLL);
        sb.append(", enterForegroundActions=");
        sb.append(this.LJ);
        sb.append(", halfExpandToFullActions=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IAction LIZ() {
        return this.LIZ;
    }

    public final IAction LIZIZ() {
        return this.LIZIZ;
    }

    public final IAction LIZJ() {
        return this.LJ;
    }

    public final IAction LIZLLL() {
        return this.LJFF;
    }

    public final IAction LJ() {
        return this.LIZJ;
    }

    public final IAction LJFF() {
        return this.LIZLLL;
    }

    public C328650Cnk() {
        this(null, null, null, null, null, null);
    }

    public C328650Cnk(IAction iAction, IAction iAction2, IAction iAction3, IAction iAction4, IAction iAction5, IAction iAction6) {
        this.LIZ = iAction;
        this.LIZIZ = iAction2;
        this.LIZJ = iAction3;
        this.LIZLLL = iAction4;
        this.LJ = iAction5;
        this.LJFF = iAction6;
    }
}
