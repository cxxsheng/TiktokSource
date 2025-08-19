package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.commentv3.data.interfaces.CommentSliceComponent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Rh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20562215Rh {
    public final IAction LIZ;
    public final View LIZIZ;
    public final Map<String, ? extends C15SU> LIZJ;
    public final CommentSliceComponent LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20562215Rh)) {
            return false;
        }
        C20562215Rh c20562215Rh = (C20562215Rh) obj;
        return Intrinsics.areEqual(this.LIZ, c20562215Rh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20562215Rh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20562215Rh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20562215Rh.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        Map<String, ? extends C15SU> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        CommentSliceComponent commentSliceComponent = this.LIZLLL;
        return iHashCode3 + (commentSliceComponent != null ? commentSliceComponent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandleActionParams(action=");
        sb.append(this.LIZ);
        sb.append(", targetView=");
        sb.append(this.LIZIZ);
        sb.append(", actionParams=");
        sb.append(this.LIZJ);
        sb.append(", component=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C20562215Rh LIZ(C20562215Rh c20562215Rh, IAction action) {
        View view = c20562215Rh.LIZIZ;
        Map<String, ? extends C15SU> map = c20562215Rh.LIZJ;
        CommentSliceComponent commentSliceComponent = c20562215Rh.LIZLLL;
        c20562215Rh.getClass();
        Intrinsics.checkNotNullParameter(action, "action");
        return new C20562215Rh(action, view, map, commentSliceComponent);
    }

    public /* synthetic */ C20562215Rh(SlcCommonAction slcCommonAction, View view, int i) {
        this(slcCommonAction, (i & 2) != 0 ? null : view, null, null);
    }

    public C20562215Rh(IAction action, View view, Map<String, ? extends C15SU> map, CommentSliceComponent commentSliceComponent) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = view;
        this.LIZJ = map;
        this.LIZLLL = commentSliceComponent;
    }
}
