package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Cc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20267914Cc {
    public final C20267814Cb LIZ;
    public final C1D7O LIZIZ;
    public final String LIZJ;
    public final Function1<C1D7J, Unit> LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20267914Cc)) {
            return false;
        }
        C20267914Cc c20267914Cc = (C20267914Cc) obj;
        return Intrinsics.areEqual(this.LIZ, c20267914Cc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20267914Cc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20267914Cc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20267914Cc.LIZLLL) && this.LJ == c20267914Cc.LJ;
    }

    public final int hashCode() {
        C20267814Cb c20267814Cb = this.LIZ;
        int iHashCode = (((((c20267814Cb == null ? 0 : c20267814Cb.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Function1<C1D7J, Unit> function1 = this.LIZLLL;
        return ((iHashCode + (function1 != null ? function1.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTabNoticeModelWrapper(dotModel=");
        sb.append(this.LIZ);
        sb.append(", dataForNoticeUI=");
        sb.append(this.LIZIZ);
        sb.append(", noticeName=");
        sb.append(this.LIZJ);
        sb.append(", processCallback=");
        sb.append(this.LIZLLL);
        sb.append(", fromLocal=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20267914Cc(C20267814Cb c20267814Cb, C1D7O dataForNoticeUI, String noticeName, Function1<? super C1D7J, Unit> function1, boolean z) {
        Intrinsics.checkNotNullParameter(dataForNoticeUI, "dataForNoticeUI");
        Intrinsics.checkNotNullParameter(noticeName, "noticeName");
        this.LIZ = c20267814Cb;
        this.LIZIZ = dataForNoticeUI;
        this.LIZJ = noticeName;
        this.LIZLLL = function1;
        this.LJ = z;
    }
}
