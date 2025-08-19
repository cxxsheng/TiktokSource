package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Adapter;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C985270bda implements C1B85 {
    public final InterfaceC973680bKt LIZ;
    public final C2Feed LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public final List<String> LJ = new ArrayList();
    public final List<String> LJFF = new ArrayList();
    public List<? extends RecyclerView.ViewHolder> LJI;
    public boolean LJII;
    public InterfaceC985130bdM LJIIIIZZ;

    @Override // X.C1B85
    public final void LIZ(RecyclerView.ViewHolder vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
    }

    @Override // X.C1B85
    public final void LIZJ(RecyclerView.ViewHolder vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
    }

    @Override // X.C1B85
    public final void onViewRecycled(RecyclerView.ViewHolder vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC985370bdk LJ() {
        /*
            r6 = this;
            r5 = 0
            com.ss.android.ugc.aweme.o.c2feed.core.C2Feed r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L19
            androidx.recyclerview.widget.RecyclerView r0 = r0.getRecyclerView()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L19
            androidx.recyclerview.widget.RecyclerView$RecycledViewPool r1 = r0.getRecycledViewPool()     // Catch: java.lang.Throwable -> L1b
            boolean r0 = r1 instanceof X.InterfaceC985370bdk     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L19
            X.0bdk r1 = (X.InterfaceC985370bdk) r1     // Catch: java.lang.Throwable -> L1b
        L15:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1b
            goto L2e
        L19:
            r1 = r5
            goto L15
        L1b:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.aw.groupon.bi.f.op.mem.nea17"
            java.lang.String r0 = "gcusrec7vpoo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2e:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L35
            r5 = r1
        L35:
            X.0bdk r5 = (X.InterfaceC985370bdk) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C985270bda.LJ():X.0bdk");
    }

    @Override // X.C1B85
    public final void LIZIZ(C2ItemViewHolder vh) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        this.LIZJ++;
        if (vh instanceof C991940boL) {
            this.LIZLLL++;
        }
    }

    public C985270bda(InterfaceC973680bKt interfaceC973680bKt, C2Feed c2Feed) {
        C2Adapter c2Adapter;
        this.LIZ = interfaceC973680bKt;
        this.LIZIZ = c2Feed;
        if (c2Feed != null && (c2Adapter = c2Feed.n) != null) {
            c2Adapter.LLLLIL(this);
        }
    }

    @Override // X.C1B85
    public final void LIZLLL(RecyclerView.ViewHolder vh, C2Model c2Model) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        if (c2Model instanceof NearbyC2CardData) {
            String uniqueId = ((NearbyC2CardData) c2Model).getUniqueId();
            if (uniqueId != null && !((ArrayList) this.LJ).contains(uniqueId)) {
                ((ArrayList) this.LJ).add(uniqueId);
            }
            if ((vh instanceof C991940boL) && uniqueId != null && !((ArrayList) this.LJFF).contains(uniqueId)) {
                ((ArrayList) this.LJFF).add(uniqueId);
            }
        }
    }
}
