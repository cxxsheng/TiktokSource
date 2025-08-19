package X;

import Y.ASListenerS12S0100000_21;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixCachalotExperiment;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoScrollObserver;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalDualAutoPlayExp;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.GeneralSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchTriggerLineConfigSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.VideoSearchColumnAutoPlayCardWhitelist;
import com.ss.android.ugc.aweme.search.components.absettings.MixAutoPlayExperiment;
import com.ss.android.ugc.aweme.search.components.media.SearchHittingArea;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0YeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883280YeB extends SearchHittingArea implements InterfaceC867120XtD, ByteXGenericLifecycleObserver {

    /* renamed from: X, reason: collision with root package name */
    public static final C883390YeM f2618X = new ScrollStateObserver() { // from class: X.0YeM
        public final Rect j = new Rect();

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
        public final void LJ() {
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final String LJIIL() {
            return "pause_all_observer";
        }

        @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
        public final Rect getLocation() {
            return this.j;
        }
    };
    public WeakReference<ScrollStateObserver> A;
    public int B;
    public int C;
    public final C883360YeJ D;
    public final C883360YeJ E;
    public int F;
    public boolean G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final Set<Integer> f2619J;
    public int K;
    public final Rect L;
    public final int M;
    public final int N;

    /* renamed from: O, reason: collision with root package name */
    public int f2620O;
    public int P;
    public int Q;
    public boolean R;
    public int S;
    public int T;
    public int U;
    public int V;
    public int W;
    public final RecyclerView j;
    public final a0 k;
    public final InterfaceC1177480gdb l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2621m;
    public int n;
    public int o;
    public int p;
    public final C881580YbR q;
    public final boolean r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public C874120YAt f2622t;
    public final List<Class<? extends ScrollStateObserver>> u;
    public int v;
    public final ScrollStateObserver[] w;
    public final ArrayList<ScrollStateObserver> x;
    public boolean y;
    public int z;

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIIIIZZ(Rect other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final boolean LJIILIIL(Rect other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final boolean LJIIZILJ() {
        return this.f2621m;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final a0 LJIJ() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea
    public final View LJIJJ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final int getOrientation() {
        return this.n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:230:0x0415, code lost:
    
        r6 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c9, code lost:
    
        r1 = r14.x;
        r3 = new java.util.ArrayList(kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r1, 10));
        r1 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x07cf, code lost:
    
        if (r8 != null) goto L466;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00de, code lost:
    
        if (r1.hasNext() == false) goto L709;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
    
        r3.add(r1.next().LJIIL());
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0416 A[PHI: r6
      0x0416: PHI (r6v4 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) = 
      (r6v3 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r6v5 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r6v5 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r6v7 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r6v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
     binds: [B:27:0x0078, B:152:0x02ac, B:735:0x0416, B:150:0x02a7, B:230:0x0415] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0419 A[EDGE_INSN: B:736:0x0419->B:233:0x0419 BREAK  A[LOOP:21: B:154:0x02b2->B:737:?], PHI: r4
      0x0419: PHI (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) = 
      (r4v6 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v18 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
     binds: [B:232:0x0417, B:736:0x0419] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0526 A[PHI: r4
      0x0526: PHI (r4v7 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) = 
      (r4v6 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
      (r4v8 com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver)
     binds: [B:232:0x0417, B:234:0x041f, B:244:0x043e, B:246:0x0444, B:248:0x044a, B:250:0x0454, B:252:0x045a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x06e3  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x07a7  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x07d8 A[LOOP:6: B:474:0x07d6->B:475:0x07d8, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0877  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x08bb A[LOOP:11: B:541:0x08bb->B:571:0x091f, LOOP_START, PHI: r1 r7
      0x08bb: PHI (r1v89 int) = (r1v88 int), (r1v90 int) binds: [B:540:0x08b9, B:571:0x091f] A[DONT_GENERATE, DONT_INLINE]
      0x08bb: PHI (r7v19 int) = (r7v18 int), (r7v20 int) binds: [B:540:0x08b9, B:571:0x091f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:577:0x0942  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0970  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x0987  */
    /* JADX WARN: Removed duplicated region for block: B:602:0x09a3  */
    /* JADX WARN: Removed duplicated region for block: B:605:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x09b6  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x09c4  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x09e4  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x09f1  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x0a1d  */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0201 A[EDGE_INSN: B:716:0x0201->B:118:0x0201 BREAK  A[LOOP:19: B:79:0x015e->B:723:0x015e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:722:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:726:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:727:0x015e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019a  */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [X.0Y9b] */
    /* JADX WARN: Type inference failed for: r3v31 */
    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver LJIILJJIL(java.util.Set<? extends com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r15) {
        /*
            Method dump skipped, instructions count: 2608
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C883280YeB.LJIILJJIL(java.util.Set):com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver");
    }

    public final void LJJIFFI() {
        this.Q = 0;
        this.T = 0;
        this.U = 0;
        this.V = 0;
        this.W = 0;
        this.B = -1;
        this.C = -1;
        LJJIIJ(null);
        this.S = -1;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        FragmentActivity fragmentActivity;
        Context context = this.j.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C870870XzG.LIZ(fragmentActivity, this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        FragmentActivity fragmentActivity;
        Context context = this.j.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            C870870XzG.LIZIZ(fragmentActivity, this);
        }
    }

    public final boolean LJJII() {
        if (this.x.size() > 0) {
            Iterator<ScrollStateObserver> it = this.x.iterator();
            while (it.hasNext()) {
                if (it.next().i) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.search.components.media.SearchHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final void setOrientation(int i) {
        this.n = i;
    }

    @Override // X.InterfaceC867120XtD
    public final void LJIIJ(int i) {
        this.G = false;
        TimonTransmit.android_view_View_postDelayed(this.j, new Runnable() { // from class: X.0YeN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.G = true;
            }
        }, 800L);
        this.I = this.j.computeVerticalScrollOffset();
        this.H = i;
    }

    public final void LJJIIJZLJL(ScrollStateObserver scrollStateObserver) {
        ScrollStateObserver scrollStateObserver2;
        int iLJIIJJI;
        WeakReference<ScrollStateObserver> weakReference = this.A;
        WeakReference<ScrollStateObserver> weakReference2 = null;
        if (weakReference != null) {
            scrollStateObserver2 = weakReference.get();
        } else {
            scrollStateObserver2 = null;
        }
        if (scrollStateObserver2 == scrollStateObserver) {
            return;
        }
        if (scrollStateObserver2 != null) {
            scrollStateObserver2.LJJIIJ(0);
            scrollStateObserver2.LJIJ();
        }
        if (scrollStateObserver != null) {
            scrollStateObserver.LJJIIJ(16);
            weakReference2 = new WeakReference<>(scrollStateObserver);
        }
        LJJIIJ(weakReference2);
        if (scrollStateObserver != null) {
            iLJIIJJI = scrollStateObserver.LJIIJJI();
        } else {
            iLJIIJJI = -1;
        }
        this.B = iLJIIJJI;
        if (iLJIIJJI >= 0) {
            this.C = iLJIIJJI;
        }
    }

    @Subscribe
    public final void onAutoPlayFinishEvent(C0Y3J event) {
        ScrollStateObserver scrollStateObserver;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.B - this.v;
        if ((i != 0 && i != 1) || (scrollStateObserver = (ScrollStateObserver) ArraysKt___ArraysKt.getOrNull(this.w, i ^ 1)) == null) {
            return;
        }
        LJJIIJZLJL(scrollStateObserver);
        scrollStateObserver.LJIJJLI(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(java.lang.ref.WeakReference<com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver> r9) {
        /*
            r8 = this;
            if (r9 == 0) goto L7e
            java.lang.Object r6 = r9.get()
            com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver r6 = (com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver) r6
            if (r6 == 0) goto L7e
            X.0YbR r0 = r8.q
            int r0 = r0.LJ()
            r3 = 1
            if (r0 == r3) goto L14
            r3 = 0
        L14:
            int r7 = java.lang.System.identityHashCode(r6)
            java.util.Set<java.lang.Integer> r1 = r8.f2619J
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L7e
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchMixCachalotExperiment.LIZ()
            if (r0 == 0) goto L83
            androidx.recyclerview.widget.RecyclerView r1 = r8.j
            int r0 = r6.LJIIJJI()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.findViewHolderForAdapterPosition(r0)
            if (r0 == 0) goto L75
            android.view.View r5 = r0.itemView
            if (r5 == 0) goto L75
            X.0YAt r0 = r8.f2622t
            if (r0 == 0) goto L68
            java.util.List r0 = r0.LIZIZ()
            java.util.Iterator r4 = r0.iterator()
        L46:
            boolean r0 = r4.hasNext()
            r2 = 0
            if (r0 == 0) goto L81
            java.lang.Object r1 = r4.next()
            boolean r0 = r1 instanceof X.C0Y2B
            if (r0 == 0) goto L46
        L55:
            boolean r0 = r1 instanceof X.C0Y2B
            if (r0 == 0) goto L5a
            r2 = r1
        L5a:
            X.0Y2B r2 = (X.C0Y2B) r2
            if (r2 == 0) goto L68
            int r0 = r6.LJIIJJI()
            boolean r0 = r2.LLLLLLJ(r0)
            if (r0 != 0) goto L75
        L68:
            java.lang.Class<com.ss.android.ugc.aweme.search.components.media.SearchPlayer> r0 = com.ss.android.ugc.aweme.search.components.media.SearchPlayer.class
            java.lang.Object r0 = X.C0YN2.LIZIZ(r5, r0)
            com.ss.android.ugc.aweme.search.components.media.SearchPlayer r0 = (com.ss.android.ugc.aweme.search.components.media.SearchPlayer) r0
            if (r0 == 0) goto L75
            r0.muteInCurrentPage(r3)
        L75:
            java.util.Set<java.lang.Integer> r1 = r8.f2619J
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r1.add(r0)
        L7e:
            r8.A = r9
            return
        L81:
            r1 = r2
            goto L55
        L83:
            androidx.recyclerview.widget.RecyclerView r1 = r8.j
            int r0 = r6.LJIIJJI()
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r1.findViewHolderForAdapterPosition(r0)
            if (r0 == 0) goto L75
            android.view.View r2 = r0.itemView
            if (r2 == 0) goto L75
            int r1 = X.C883290YeC.LIZJ(r2)
            r0 = -2
            if (r1 == r0) goto L75
            r0 = -1
            if (r1 == r0) goto L75
            java.lang.Class<com.ss.android.ugc.aweme.search.components.media.SearchPlayer> r0 = com.ss.android.ugc.aweme.search.components.media.SearchPlayer.class
            java.lang.Object r0 = X.C0YN2.LIZIZ(r2, r0)
            com.ss.android.ugc.aweme.search.components.media.SearchPlayer r0 = (com.ss.android.ugc.aweme.search.components.media.SearchPlayer) r0
            if (r0 == 0) goto L75
            r0.muteInCurrentPage(r3)
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C883280YeB.LJJIIJ(java.lang.ref.WeakReference):void");
    }

    @Subscribe
    public final void onSearchAutoPlayControllerEvent(final C883320YeF searchAutoPlayController) {
        String strLJIIL;
        ScrollStateObserver scrollStateObserver;
        Intrinsics.checkNotNullParameter(searchAutoPlayController, "searchAutoPlayController");
        int i = searchAutoPlayController.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            this.S = this.C;
                            return;
                        }
                        return;
                    }
                    if (!this.y) {
                        this.z = -1;
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSearchAutoPlayControllerEvent: roofHasPartPlay=");
                    sb.append(LJJII());
                    sb.append(" mLastPlayPosition=");
                    sb.append(this.B);
                    sb.append(", observer=");
                    WeakReference<ScrollStateObserver> weakReference = this.A;
                    if (weakReference != null && (scrollStateObserver = weakReference.get()) != null) {
                        strLJIIL = scrollStateObserver.LJIIL();
                    } else {
                        strLJIIL = null;
                    }
                    sb.append(strLJIIL);
                    sb.append(" mRoofStaggeredObserversV2.size=");
                    sb.append(this.x.size());
                    StringBuilderCache.release(sb);
                    if (this.x.size() > 0 && (!LJJII() || this.B == 0)) {
                        Iterator<ScrollStateObserver> it = this.x.iterator();
                        while (it.hasNext()) {
                            ScrollStateObserver next = it.next();
                            if (next.LJIIJJI() != this.B) {
                                if (LJJII()) {
                                    this.y = false;
                                    this.z = -1;
                                }
                                if ((next.i && next.LJIIJJI() == 1) || !next.i) {
                                    LJJIIJZLJL(next);
                                    if (SearchColumnDynamicAddViewExp.LIZ()) {
                                        this.z = next.LJIIJJI();
                                    }
                                    LJJIIZ(null, CollectionsKt___CollectionsKt.toSet(this.x));
                                    next.LJIJJLI(0);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    if (!SearchColumnDynamicAddViewExp.LIZ()) {
                        return;
                    }
                    this.z = -1;
                    return;
                }
                this.y = false;
                this.z = -1;
                this.x.clear();
                this.S = searchAutoPlayController.LIZJ;
                if (!Intrinsics.areEqual(searchAutoPlayController.LIZIZ, "SearchSlidesPhotosPresenter")) {
                    return;
                }
                this.C = this.S;
                return;
            }
            this.k.LJIJ();
            return;
        }
        String from = searchAutoPlayController.LIZIZ;
        Intrinsics.checkNotNullParameter(from, "from");
        this.R = false;
        TimonTransmit.android_view_View_post(this.j, new Runnable() { // from class: X.0YeI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C883280YeB c883280YeB = this.a;
                String from2 = searchAutoPlayController.LIZIZ;
                c883280YeB.getClass();
                Intrinsics.checkNotNullParameter(from2, "from");
                c883280YeB.R = true;
            }
        });
    }

    public final void LJJIII(int i, boolean z) {
        if (z) {
            this.K = i;
        } else {
            if (i == 0) {
                return;
            }
            this.K = i;
        }
    }

    public static void LJJIIZ(ScrollStateObserver scrollStateObserver, Set set) {
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ScrollStateObserver scrollStateObserver2 = (ScrollStateObserver) it.next();
                if (!Intrinsics.areEqual(scrollStateObserver, scrollStateObserver2)) {
                    scrollStateObserver2.LJJIII();
                }
            }
        }
    }

    public final int LJJI(int i, RecyclerView.ViewHolder viewHolder) {
        Object next;
        InterfaceC884120YfX interfaceC884120YfXLJJLIIIJJIZ;
        View view = null;
        Object obj = null;
        if (SearchMixCachalotExperiment.LIZ()) {
            C874120YAt c874120YAt = this.f2622t;
            if (c874120YAt != null) {
                Iterator<T> it = c874120YAt.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof InterfaceC891850Ys0) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof InterfaceC891850Ys0) {
                    obj = next;
                }
                InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                if (interfaceC891850Ys0 != null && (interfaceC884120YfXLJJLIIIJJIZ = interfaceC891850Ys0.LJJLIIIJJIZ()) != null) {
                    return interfaceC884120YfXLJJLIIIJJIZ.a(i);
                }
                return -1;
            }
            return -1;
        }
        if (viewHolder != null) {
            view = viewHolder.itemView;
        }
        return C883290YeC.LIZJ(view);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C883280YeB(RecyclerView view, a0 manager, InterfaceC1177480gdb interfaceC1177480gdb) {
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        super(view, manager);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.j = view;
        this.k = manager;
        this.l = interfaceC1177480gdb;
        this.f2621m = true;
        C881580YbR c881580YbRLIZJ = C881600YbT.LIZJ.LIZJ();
        this.q = c881580YbRLIZJ == null ? new C881580YbR(0.15f, 0.45f, 0, CollectionsKt__CollectionsKt.emptyList(), 0.2f) : c881580YbRLIZJ;
        this.r = MixAutoPlayExperiment.LIZIZ;
        this.u = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{C0Y9G.class, C0Y9W.class, SearchMultiVideoScrollObserver.class});
        this.w = new ScrollStateObserver[2];
        this.x = new ArrayList<>();
        this.y = true;
        this.z = -1;
        this.B = -1;
        this.C = -1;
        this.D = new C883360YeJ();
        this.E = new C883360YeJ();
        this.G = true;
        this.H = -1;
        this.I = -1;
        this.f2619J = new LinkedHashSet();
        if (!GeneralSearchColumnAutoPlayCardWhitelist.LIZ(false) && !VideoSearchColumnAutoPlayCardWhitelist.LIZ() && !SearchLiveVerticalDualAutoPlayExp.LIZ()) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0YeE
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int height = view2.getHeight();
                    C883280YeB c883280YeB = this.a;
                    if (height != c883280YeB.F) {
                        c883280YeB.o = (int) (c883280YeB.q.LIZLLL() * view2.getHeight());
                        C883280YeB c883280YeB2 = this.a;
                        c883280YeB2.p = (int) (c883280YeB2.q.LIZ() * view2.getHeight());
                        this.a.k.LJIILL();
                        this.a.F = view2.getHeight();
                    }
                }
            });
            if (interfaceC1177480gdb != null) {
                interfaceC1177480gdb.ng(new InterfaceC901630ZIo() { // from class: X.0YeO
                    @Override // X.InterfaceC901630ZIo
                    public final void Mq(float f) {
                    }
                });
            }
        } else {
            view.addOnScrollListener(new ASListenerS12S0100000_21(this, 12));
        }
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.L = new Rect(0, 0, 0, 0);
        this.M = (int) C938603ev.LIZ(SearchTriggerLineConfigSettings.LIZ().getTopLineMargin());
        this.N = (int) C938603ev.LIZ(SearchTriggerLineConfigSettings.LIZ().getScreenPadding());
        this.R = true;
        this.S = -1;
    }
}
