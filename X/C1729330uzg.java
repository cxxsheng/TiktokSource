package X;

import Y.ACallableS421S0100000_34;
import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.ss.android.ugc.aweme.im.abtest.IMAddThreadCountOnScrollSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0uzg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1729330uzg extends C1728870uyw implements InterfaceC1729100uzJ {
    public final Activity LIZLLL;
    public final ConcurrentHashSet<Long> LJ;
    public final ConcurrentHashMap<Integer, Integer> LJFF;
    public final ConcurrentHashMap<String, C1729390uzm> LJI;
    public final ConcurrentHashMap<String, C1729390uzm> LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public ConcurrentHashMap<String, C1729390uzm> LJIIJ;
    public ConcurrentHashMap<String, C1729390uzm> LJIIJJI;
    public ConcurrentHashMap<String, C1729390uzm> LJIIL;
    public ConcurrentHashMap<String, C1729390uzm> LJIILIIL;

    @Override // X.InterfaceC1729100uzJ
    public final void LJFF() {
        if (!IMAddThreadCountOnScrollSetting.LIZ()) {
            return;
        }
        if (C470940ISb.LIZ()) {
            this.LJIIIIZZ++;
        } else {
            this.LJIIIZ++;
        }
    }

    @Override // X.InterfaceC1729100uzJ
    public final void release() {
        Nita nita = Nita.INSTANCE;
        Activity activity = this.LIZLLL;
        nita.getClass();
        Nita.LJ(activity, "CHAT_ROOM_SCROLL_PRELOAD");
        ImTask.callInBackground("ChatRoomPreloadCache_reportCacheMetrics", new ACallableS421S0100000_34(this, 0));
    }

    @Override // X.InterfaceC1729100uzJ
    public final void LIZLLL() throws NumberFormatException {
        if (!IMAddThreadCountOnScrollSetting.LIZ()) {
            return;
        }
        try {
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            String name = threadCurrentThread.getName();
            Intrinsics.checkNotNull(name);
            int i = Integer.parseInt((String) StringsKt__StringsKt.split$default((CharSequence) name, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null).get(r1.size() - 1));
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            ConcurrentHashMap<Integer, Long> concurrentHashMap = ImThreadManager.LJIIIIZZ;
            Long l = concurrentHashMap.get(Integer.valueOf(i));
            if (l == null || threadCurrentThread.getId() == l.longValue()) {
                this.LJ.add(Long.valueOf(threadCurrentThread.getId()));
            }
            concurrentHashMap.remove(Integer.valueOf(i));
        } catch (Exception e) {
            IMLog.e(e);
        }
    }

    @Override // X.InterfaceC1729100uzJ
    public final int LIZJ(int i) {
        Integer num = this.LJFF.get(Integer.valueOf(i));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    public final RecyclerView.ViewHolder getRecycledView(final int i) {
        RecyclerView.ViewHolder recycledView = super.getRecycledView(i);
        if (recycledView != null) {
            C1702300uI5.LIZ(new Runnable() { // from class: X.0uzi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1729390uzm c1729390uzmPutIfAbsent;
                    C1729390uzm c1729390uzmPutIfAbsent2;
                    String strValueOf = String.valueOf(i);
                    ConcurrentHashMap<String, C1729390uzm> concurrentHashMap = this.LJI;
                    C1729390uzm c1729390uzm = concurrentHashMap.get(strValueOf);
                    if (c1729390uzm == null && (c1729390uzmPutIfAbsent2 = concurrentHashMap.putIfAbsent(strValueOf, (c1729390uzm = new C1729390uzm(0)))) != null) {
                        c1729390uzm = c1729390uzmPutIfAbsent2;
                    }
                    C1729390uzm c1729390uzm2 = c1729390uzm;
                    Intrinsics.checkNotNull(c1729390uzm2);
                    synchronized (c1729390uzm2) {
                        c1729390uzm2.LIZ++;
                    }
                    ConcurrentHashMap<String, C1729390uzm> concurrentHashMap2 = this.LJIIL;
                    C1729390uzm c1729390uzm3 = concurrentHashMap2.get(strValueOf);
                    if (c1729390uzm3 == null && (c1729390uzmPutIfAbsent = concurrentHashMap2.putIfAbsent(strValueOf, (c1729390uzm3 = new C1729390uzm(0)))) != null) {
                        c1729390uzm3 = c1729390uzmPutIfAbsent;
                    }
                    C1729390uzm c1729390uzm4 = c1729390uzm3;
                    Intrinsics.checkNotNull(c1729390uzm4);
                    synchronized (c1729390uzm4) {
                        c1729390uzm4.LIZ++;
                    }
                }
            }, "ChatRoomPreloadCache_hitPool");
            return recycledView;
        }
        C1702300uI5.LIZ(new Runnable() { // from class: X.0uzl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1729390uzm c1729390uzmPutIfAbsent;
                C1729390uzm c1729390uzmPutIfAbsent2;
                String strValueOf = String.valueOf(i);
                ConcurrentHashMap<String, C1729390uzm> concurrentHashMap = this.LJI;
                C1729390uzm c1729390uzm = concurrentHashMap.get(strValueOf);
                if (c1729390uzm == null && (c1729390uzmPutIfAbsent2 = concurrentHashMap.putIfAbsent(strValueOf, (c1729390uzm = new C1729390uzm(0)))) != null) {
                    c1729390uzm = c1729390uzmPutIfAbsent2;
                }
                C1729390uzm c1729390uzm2 = c1729390uzm;
                Intrinsics.checkNotNull(c1729390uzm2);
                synchronized (c1729390uzm2) {
                    c1729390uzm2.LIZIZ++;
                }
                ConcurrentHashMap<String, C1729390uzm> concurrentHashMap2 = this.LJIIL;
                C1729390uzm c1729390uzm3 = concurrentHashMap2.get(strValueOf);
                if (c1729390uzm3 == null && (c1729390uzmPutIfAbsent = concurrentHashMap2.putIfAbsent(strValueOf, (c1729390uzm3 = new C1729390uzm(0)))) != null) {
                    c1729390uzm3 = c1729390uzmPutIfAbsent;
                }
                C1729390uzm c1729390uzm4 = c1729390uzm3;
                Intrinsics.checkNotNull(c1729390uzm4);
                synchronized (c1729390uzm4) {
                    c1729390uzm4.LIZIZ++;
                }
            }
        }, "ChatRoomPreloadCache_missPool");
        return recycledView;
    }

    public C1729330uzg(Activity activity) {
        C1704810uM8 layoutProvider = C1704810uM8.LIZ;
        Intrinsics.checkNotNullParameter(layoutProvider, "layoutProvider");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZLLL = activity;
        this.LJ = new ConcurrentHashSet<>();
        this.LJFF = new ConcurrentHashMap<>();
        this.LJI = new ConcurrentHashMap<>();
        this.LJII = new ConcurrentHashMap<>();
        this.LJIIJ = new ConcurrentHashMap<>();
        this.LJIIJJI = new ConcurrentHashMap<>();
        this.LJIIL = new ConcurrentHashMap<>();
        this.LJIILIIL = new ConcurrentHashMap<>();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        r4 = 1;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void putRecycledView(androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r5 = this;
            if (r6 != 0) goto L6
            super.putRecycledView(r6)
            return
        L6:
            android.util.SparseArray<X.0bfO> r1 = r5.mScrap
            int r0 = r6.getItemViewType()
            java.lang.Object r2 = r1.get(r0)
            X.0bfO r2 = (X.C986390bfO) r2
            java.util.ArrayList<androidx.recyclerview.widget.RecyclerView$ViewHolder> r0 = r2.LIZ
            int r1 = r0.size()
            int r0 = r2.LIZIZ
            if (r1 < r0) goto L50
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r1 = r5.LJFF
            int r0 = r6.getItemViewType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r1.get(r0)
            r3 = 1
            if (r4 != 0) goto L38
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            java.lang.Object r0 = r1.putIfAbsent(r0, r4)
            if (r0 == 0) goto L38
            r4 = r0
        L38:
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r2 = r5.LJFF
            int r0 = r6.getItemViewType()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r4.intValue()
            int r0 = r0 - r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.put(r1, r0)
        L50:
            super.putRecycledView(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729330uzg.putRecycledView(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1729100uzJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(java.util.List<X.C962480b2p> r11) {
        /*
            r10 = this;
            java.lang.String r0 = "requests"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r11.isEmpty()
            if (r0 == 0) goto L12
            boolean r0 = com.ss.android.ugc.aweme.im.service.experiment.ImConvPagePerfOpt1Exp.LIZIZ()
            if (r0 == 0) goto L12
            return
        L12:
            X.0tib r2 = new X.0tib
            r2.<init>()
            android.app.Activity r0 = r10.LIZLLL
            r2.b = r0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r9 = r11.iterator()
        L24:
            boolean r0 = r9.hasNext()
            r4 = 1
            if (r0 == 0) goto La4
            java.lang.Object r6 = r9.next()
            X.0b2p r6 = (X.C962480b2p) r6
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r7 = r10.LJFF
            int r0 = r6.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r1 = r7.get(r0)
            r5 = 0
            if (r1 != 0) goto L4b
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Object r0 = r7.putIfAbsent(r0, r1)
            if (r0 == 0) goto L4b
            r1 = r0
        L4b:
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, java.lang.Integer> r8 = r10.LJFF
            int r0 = r6.LIZ
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
            int r1 = r1.intValue()
            int r0 = r6.LIZJ
            int r1 = r1 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r8.put(r7, r0)
            X.0uIr r1 = X.C1702440uIJ.LIZ
            int r0 = r6.LIZ
            X.0Mfe r1 = r1.LIZJ(r0, r5)
            boolean r0 = r1 instanceof X.InterfaceC1704800uM7
            if (r0 == 0) goto L99
            X.0uM7 r1 = (X.InterfaceC1704800uM7) r1
            boolean r0 = r1.LIZ()
            if (r0 == 0) goto L99
            r0 = 2
            java.lang.Integer[] r1 = new java.lang.Integer[r0]
            int r0 = r6.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r5] = r0
            r0 = 2131564912(0x7f0d1970, float:1.8755323E38)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1[r4] = r0
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)
        L8f:
            int r0 = r6.LIZJ
        L91:
            if (r5 >= r0) goto L24
            r3.addAll(r1)
            int r5 = r5 + 1
            goto L91
        L99:
            int r0 = r6.LIZIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r0)
            goto L8f
        La4:
            int r0 = r3.size()
            if (r0 != 0) goto Lb7
            r2 = 0
        Lab:
            boolean r0 = X.C470940ISb.LIZ()
            if (r0 == 0) goto Ld2
            if (r2 == 0) goto Lb6
            r2.LIZ()
        Lb6:
            return
        Lb7:
            java.util.Iterator r1 = r3.iterator()
        Lbb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r1.next()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2.LIZIZ(r0)
            goto Lbb
        Lcf:
            r2.c = r4
            goto Lab
        Ld2:
            X.0tic r0 = new X.0tic
            r0.<init>()
            X.C470940ISb.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1729330uzg.LJ(java.util.List):void");
    }

    @Override // X.InterfaceC1729100uzJ
    public final View LIZ(final int i, Activity activity, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            if (Nita.LJIIJJI(i, activity, "CHAT_ROOM_SCROLL_PRELOAD")) {
                C1702300uI5.LIZ(new Runnable() { // from class: X.0uzk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        C1729390uzm c1729390uzmPutIfAbsent;
                        C1729390uzm c1729390uzmPutIfAbsent2;
                        String resourceEntryName = C1740710vI2.LIZJ().getResources().getResourceEntryName(i);
                        ConcurrentHashMap<String, C1729390uzm> concurrentHashMap = this.LJII;
                        C1729390uzm c1729390uzm = concurrentHashMap.get(resourceEntryName);
                        if (c1729390uzm == null && (c1729390uzmPutIfAbsent2 = concurrentHashMap.putIfAbsent(resourceEntryName, (c1729390uzm = new C1729390uzm(0)))) != null) {
                            c1729390uzm = c1729390uzmPutIfAbsent2;
                        }
                        C1729390uzm c1729390uzm2 = c1729390uzm;
                        Intrinsics.checkNotNull(c1729390uzm2);
                        synchronized (c1729390uzm2) {
                            c1729390uzm2.LIZ++;
                        }
                        ConcurrentHashMap<String, C1729390uzm> concurrentHashMap2 = this.LJIILIIL;
                        C1729390uzm c1729390uzm3 = concurrentHashMap2.get(resourceEntryName);
                        if (c1729390uzm3 == null && (c1729390uzmPutIfAbsent = concurrentHashMap2.putIfAbsent(resourceEntryName, (c1729390uzm3 = new C1729390uzm(0)))) != null) {
                            c1729390uzm3 = c1729390uzmPutIfAbsent;
                        }
                        C1729390uzm c1729390uzm4 = c1729390uzm3;
                        Intrinsics.checkNotNull(c1729390uzm4);
                        synchronized (c1729390uzm4) {
                            c1729390uzm4.LIZ++;
                        }
                    }
                }, "ChatRoomPreloadCache_hitNita");
                return ((AbstractC1680280tiZ) nita.getNitaView("CHAT_ROOM_SCROLL_PRELOAD")).getView(i, activity, true);
            }
            C1702300uI5.LIZ(new Runnable() { // from class: X.0uzj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    C1729390uzm c1729390uzmPutIfAbsent;
                    C1729390uzm c1729390uzmPutIfAbsent2;
                    String resourceEntryName = C1740710vI2.LIZJ().getResources().getResourceEntryName(i);
                    ConcurrentHashMap<String, C1729390uzm> concurrentHashMap = this.LJII;
                    C1729390uzm c1729390uzm = concurrentHashMap.get(resourceEntryName);
                    if (c1729390uzm == null && (c1729390uzmPutIfAbsent2 = concurrentHashMap.putIfAbsent(resourceEntryName, (c1729390uzm = new C1729390uzm(0)))) != null) {
                        c1729390uzm = c1729390uzmPutIfAbsent2;
                    }
                    C1729390uzm c1729390uzm2 = c1729390uzm;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("miss nita ");
                    sb.append(resourceEntryName);
                    IMLog.LIZIZ("chat_room_scroll_preload_tag", StringBuilderCache.release(sb));
                    Intrinsics.checkNotNull(c1729390uzm2);
                    synchronized (c1729390uzm2) {
                        c1729390uzm2.LIZIZ++;
                    }
                    ConcurrentHashMap<String, C1729390uzm> concurrentHashMap2 = this.LJIILIIL;
                    C1729390uzm c1729390uzm3 = concurrentHashMap2.get(resourceEntryName);
                    if (c1729390uzm3 == null && (c1729390uzmPutIfAbsent = concurrentHashMap2.putIfAbsent(resourceEntryName, (c1729390uzm3 = new C1729390uzm(0)))) != null) {
                        c1729390uzm3 = c1729390uzmPutIfAbsent;
                    }
                    C1729390uzm c1729390uzm4 = c1729390uzm3;
                    Intrinsics.checkNotNull(c1729390uzm4);
                    synchronized (c1729390uzm4) {
                        c1729390uzm4.LIZIZ++;
                    }
                }
            }, "ChatRoomPreloadCache_missNita");
            return null;
        } catch (NitaViewNotFindException unused) {
            return null;
        }
    }
}
