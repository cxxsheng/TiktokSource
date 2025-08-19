package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.scroll_prerender.FeedPrerenderManager;
import com.bytedance.locallife.aweme.groupon.guesslike.view.component.LynxComponentView;
import com.bytedance.locallife.aweme.groupon.guesslike.view.feedlist.GuessLikeAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985280bdb implements InterfaceC991690bnw {
    public final C991430bnW LIZ;
    public final RecyclerView LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final List<String> LJ;
    public final List<String> LJFF;
    public List<? extends RecyclerView.ViewHolder> LJI;
    public boolean LJII;
    public FeedPrerenderManager LJIIIIZZ;

    @Override // X.InterfaceC991690bnw
    public final void LIZ(AbstractC991550bni vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
    }

    @Override // X.InterfaceC991690bnw
    public final void LIZIZ(AbstractC991550bni vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
    }

    @Override // X.InterfaceC991690bnw
    public final void LJ(AbstractC991550bni vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC985370bdk LJFF() {
        /*
            r6 = this;
            r5 = 0
            androidx.recyclerview.widget.RecyclerView r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L13
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r1 = r0.getRecycledViewPool()     // Catch: java.lang.Throwable -> L15
            boolean r0 = r1 instanceof X.InterfaceC985370bdk     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L13
            X.0bdk r1 = (X.InterfaceC985370bdk) r1     // Catch: java.lang.Throwable -> L15
        Lf:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L15
            goto L28
        L13:
            r1 = r5
            goto Lf
        L15:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.gue.per1.mem.saa2"
            java.lang.String r0 = "gcusrec7vpoo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L28:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L2f
            r5 = r1
        L2f:
            X.0bdk r5 = (X.InterfaceC985370bdk) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C985280bdb.LJFF():X.0bdk");
    }

    @Override // X.InterfaceC991690bnw
    public final void LIZLLL(AbstractC991550bni vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        this.LIZJ++;
    }

    public C985280bdb(RecyclerView recyclerView, C991430bnW guesslikeContext) {
        GuessLikeAdapter guessLikeAdapter;
        Intrinsics.checkNotNullParameter(guesslikeContext, "guesslikeContext");
        this.LIZ = guesslikeContext;
        this.LIZIZ = recyclerView;
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        RecyclerView.Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if ((adapter instanceof GuessLikeAdapter) && (guessLikeAdapter = (GuessLikeAdapter) adapter) != null) {
            ArrayList<InterfaceC991690bnw> arrayList = guessLikeAdapter.l;
            if (!arrayList.contains(this)) {
                Intrinsics.checkNotNull(this);
                arrayList.add(this);
            }
        }
    }

    @Override // X.InterfaceC991690bnw
    public final void LIZJ(AbstractC991550bni vh, C992170boi c992170boi) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        String strLJJIFFI = c992170boi.LJJIFFI();
        if (strLJJIFFI != null && !((ArrayList) this.LJ).contains(strLJJIFFI)) {
            ((ArrayList) this.LJ).add(strLJJIFFI);
        }
        if (vh.d instanceof LynxComponentView) {
            if (!vh.e) {
                vh.e = true;
                this.LIZLLL++;
            }
            if (strLJJIFFI != null && !((ArrayList) this.LJFF).contains(strLJJIFFI)) {
                ((ArrayList) this.LJFF).add(strLJJIFFI);
            }
        }
    }
}
