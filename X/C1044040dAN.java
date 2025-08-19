package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.adapter.CommentPreBindWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044040dAN {
    public final InterfaceC1041790d6k LIZ;
    public final CommentPreBindWrapper LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1044040dAN)) {
            return false;
        }
        C1044040dAN c1044040dAN = (C1044040dAN) obj;
        return Intrinsics.areEqual(this.LIZ, c1044040dAN.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1044040dAN.LIZIZ) && this.LIZJ == c1044040dAN.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CommentPreBindWrapper commentPreBindWrapper = this.LIZIZ;
        return ((iHashCode + (commentPreBindWrapper == null ? 0 : commentPreBindWrapper.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAdapterRootParam(adapterContext=");
        sb.append(this.LIZ);
        sb.append(", preBindWrapper=");
        sb.append(this.LIZIZ);
        sb.append(", panelType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1044040dAN(InterfaceC1041790d6k adapterContext, CommentPreBindWrapper commentPreBindWrapper, int i) {
        Intrinsics.checkNotNullParameter(adapterContext, "adapterContext");
        this.LIZ = adapterContext;
        this.LIZIZ = commentPreBindWrapper;
        this.LIZJ = i;
    }
}
