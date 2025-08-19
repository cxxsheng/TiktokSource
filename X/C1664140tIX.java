package X;

import X.AbstractC1664180tIb;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0tIX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664140tIX<VH extends AbstractC1664180tIb> {
    public final BreakUpPagerAdapter<VH> LIZ;
    public final ViewGroup LIZIZ;
    public final int LIZJ;
    public VH LIZLLL;
    public Runnable LJ;

    /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final VH LIZIZ() {
        /*
            r5 = this;
            com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter<VH extends X.0tIb> r4 = r5.LIZ
            int r3 = r5.LIZJ
            X.0tHR r4 = (X.C1663460tHR) r4
            int r0 = r4.LJJI()
            if (r0 <= 0) goto L11
            int r0 = r4.LJJI()
            int r3 = r3 % r0
        L11:
            java.util.List<com.ss.ugc.aweme.PhotoModel> r0 = r4.h
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r3)
            com.ss.ugc.aweme.PhotoModel r0 = (com.ss.ugc.aweme.PhotoModel) r0
            r2 = 1
            r1 = 2
            if (r0 == 0) goto L64
            com.ss.ugc.aweme.ImageUrlStruct r0 = r0.getUrlStruct()
            if (r0 == 0) goto L64
            int r0 = r0.imageType
            if (r0 != r1) goto L64
            r2 = 6666(0x1a0a, float:9.341E-42)
        L29:
            com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter<VH extends X.0tIb> r0 = r5.LIZ
            android.util.SparseArray<java.util.LinkedList<VH extends X.0tIb>> r0 = r0.c
            java.lang.Object r0 = r0.get(r2)
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            r3 = 2131370581(0x7f0a2255, float:1.8361173E38)
            if (r0 != 0) goto L4c
            android.view.ViewGroup r1 = r5.LIZIZ
            com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter<VH extends X.0tIb> r0 = r5.LIZ
            X.0tIb r1 = r0.LJJIII(r2, r1)
            r1.b = r2
            android.view.View r0 = r1.a
            r0.setTag(r3, r1)
        L47:
            int r0 = r5.LIZJ
            r1.c = r0
            return r1
        L4c:
            java.lang.Object r1 = r0.pollLast()
            X.0tIb r1 = (X.AbstractC1664180tIb) r1
            if (r1 != 0) goto L47
            android.view.ViewGroup r1 = r5.LIZIZ
            com.bytedance.ies.ugc.aweme.category.view.vp.BreakUpPagerAdapter<VH extends X.0tIb> r0 = r5.LIZ
            X.0tIb r1 = r0.LJJIII(r2, r1)
            r1.b = r2
            android.view.View r0 = r1.a
            r0.setTag(r3, r1)
            goto L47
        L64:
            X.0tDr r0 = r4.f
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LIZLLL
            boolean r0 = X.C1660490tCe.LJIIJJI(r0)
            if (r0 == 0) goto L81
            java.util.List<com.ss.ugc.aweme.PhotoModel> r0 = r4.h
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r3)
            com.ss.ugc.aweme.PhotoModel r0 = (com.ss.ugc.aweme.PhotoModel) r0
            if (r0 == 0) goto L9f
            com.ss.ugc.aweme.ImageUrlStruct r0 = r0.getUrlStruct()
            if (r0 == 0) goto L9f
            int r2 = r0.clipType
            goto L29
        L81:
            java.util.List<com.ss.ugc.aweme.PhotoModel> r0 = r4.h
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r3)
            com.ss.ugc.aweme.PhotoModel r0 = (com.ss.ugc.aweme.PhotoModel) r0
            r1 = 0
            if (r0 == 0) goto L98
            com.ss.ugc.aweme.ImageUrlStruct r0 = r0.getUrlStruct()
            if (r0 == 0) goto L98
            int r0 = r0.clipType
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L98:
            boolean r0 = X.C1660490tCe.LJIILJJIL(r1)
            if (r0 == 0) goto L9f
            goto L29
        L9f:
            r2 = 2
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1664140tIX.LIZIZ():X.0tIb");
    }

    public final void LIZ(VH vh) {
        int i = this.LIZJ;
        vh.c = i;
        this.LIZ.LJJII(vh, i);
        View view = vh.a;
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BreakUpPagerAdapter:");
            sb.append("the specified child already has a parent");
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
            CrashlyticsWrapper.log(4, "BreakUpPagerAdapter", "the specified child already has a parent");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
        }
        this.LIZIZ.addView(view);
    }

    public C1664140tIX(BreakUpPagerAdapter<VH> adapter, ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = adapter;
        this.LIZIZ = container;
        this.LIZJ = i;
        if (adapter.a && adapter.b) {
            Runnable runnable = new Runnable(this) { // from class: X.0tIZ
                public CallbackRunnable _d_p;
                public final /* synthetic */ C1664140tIX<VH> a;

                {
                    this.a = this;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [VH extends X.0tIb, X.0tIb] */
                @Override // java.lang.Runnable
                public final void run() {
                    C1664140tIX<VH> c1664140tIX = this.a;
                    if (c1664140tIX.LIZLLL == 0) {
                        c1664140tIX.LIZLLL = c1664140tIX.LIZIZ();
                        final C1664140tIX<VH> c1664140tIX2 = this.a;
                        Runnable runnable2 = new Runnable() { // from class: X.0tIa
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1664140tIX<VH> c1664140tIX3 = c1664140tIX2;
                                VH vh = c1664140tIX3.LIZLLL;
                                if (vh != 0) {
                                    c1664140tIX3.LIZ(vh);
                                }
                                C1664140tIX<VH> c1664140tIX4 = c1664140tIX2;
                                LinkedList<Runnable> linkedList = c1664140tIX4.LIZ.d;
                                TypeIntrinsics.asMutableCollection(linkedList).remove(c1664140tIX4.LJ);
                                c1664140tIX2.LJ = null;
                            }
                        };
                        LinkedList<Runnable> linkedList = c1664140tIX2.LIZ.d;
                        TypeIntrinsics.asMutableCollection(linkedList).remove(c1664140tIX2.LJ);
                        C1664140tIX<VH> c1664140tIX3 = this.a;
                        c1664140tIX3.LJ = runnable2;
                        ((Handler) c1664140tIX3.LIZ.e.getValue()).post(runnable2);
                        c1664140tIX3.LIZ.d.add(runnable2);
                    }
                }
            };
            this.LJ = runnable;
            ((Handler) adapter.e.getValue()).post(runnable);
            adapter.d.add(runnable);
            return;
        }
        VH vh = (VH) LIZIZ();
        LIZ(vh);
        adapter.b = true;
        this.LIZLLL = vh;
    }
}
