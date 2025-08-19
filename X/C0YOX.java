package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YOX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YOX {
    public final View LIZ;
    public final C960403iR LIZIZ;
    public final C0YO6 LIZJ;
    public final ICommercializeFlowFeedCallback LIZLLL;
    public C0YOR LJ;
    public InterfaceC215114190j LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YOX)) {
            return false;
        }
        C0YOX c0yox = (C0YOX) obj;
        return Intrinsics.areEqual(this.LIZ, c0yox.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0yox.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0yox.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0yox.LIZLLL) && Intrinsics.areEqual(this.LJ, c0yox.LJ) && Intrinsics.areEqual(this.LJFF, c0yox.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C960403iR c960403iR = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (c960403iR == null ? 0 : c960403iR.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        C0YOR c0yor = this.LJ;
        int iHashCode3 = (iHashCode2 + (c0yor == null ? 0 : c0yor.hashCode())) * 31;
        InterfaceC215114190j interfaceC215114190j = this.LJFF;
        return iHashCode3 + (interfaceC215114190j != null ? interfaceC215114190j.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAdElementParam(itemView=");
        sb.append(this.LIZ);
        sb.append(", searchAdElementContact=");
        sb.append(this.LIZIZ);
        sb.append(", playTaskHelper=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(", searchAdModule=");
        sb.append(this.LJ);
        sb.append(", mannorManager=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0YOX(View itemView, C960403iR c960403iR, C0YO6 playTaskHelper, ICommercializeFlowFeedCallback callback) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(playTaskHelper, "playTaskHelper");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = itemView;
        this.LIZIZ = c960403iR;
        this.LIZJ = playTaskHelper;
        this.LIZLLL = callback;
        this.LJ = null;
        this.LJFF = null;
    }
}
