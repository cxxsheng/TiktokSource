package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1048400dHP implements InterfaceC374110Ees {
    public final CommentRoot<?> LIZ;
    public final InterfaceC2238708j8<C21629419e5> LIZIZ;
    public final C1063160dfD<Boolean> LIZJ;
    public final C1063160dfD<String> LIZLLL;
    public final C1063160dfD<C1056820dUz> LJ;

    public C1048400dHP() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1048400dHP)) {
            return false;
        }
        C1048400dHP c1048400dHP = (C1048400dHP) obj;
        return Intrinsics.areEqual(this.LIZ, c1048400dHP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1048400dHP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1048400dHP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1048400dHP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1048400dHP.LJ);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC2238708j8 == null ? 0 : interfaceC2238708j8.hashCode())) * 31;
        C1063160dfD<Boolean> c1063160dfD = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1063160dfD == null ? 0 : c1063160dfD.hashCode())) * 31;
        C1063160dfD<String> c1063160dfD2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1063160dfD2 == null ? 0 : c1063160dfD2.hashCode())) * 31;
        C1063160dfD<C1056820dUz> c1063160dfD3 = this.LJ;
        return iHashCode4 + (c1063160dfD3 != null ? c1063160dfD3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPageTabState(commentRoot=");
        sb.append(this.LIZ);
        sb.append(", onInternalEventListener=");
        sb.append(this.LIZIZ);
        sb.append(", exitPanelFullScreen=");
        sb.append(this.LIZJ);
        sb.append(", dismissClickType=");
        sb.append(this.LIZLLL);
        sb.append(", displayTitleChange=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1048400dHP(CommentRoot commentRoot) {
        this.LIZ = commentRoot;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }
}
