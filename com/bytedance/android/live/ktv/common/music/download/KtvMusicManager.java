package com.bytedance.android.live.ktv.common.music.download;

import X.C271040Ad1;
import X.C271050Ad2;
import X.C271060Ad3;
import X.C648560PPf;
import X.C648570PPg;
import X.C648580PPh;
import X.C648590PPi;
import X.C648600PPj;
import X.C648690PPs;
import X.C668970Q5s;
import X.InterfaceC271070Ad4;
import X.InterfaceC652420Pbh;
import Y.AConsumerS93S0100000_5;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.music.download.DownLoadFailException;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS56S1000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class KtvMusicManager {
    public static final KtvMusicManager LIZ = new KtvMusicManager();
    public static C271050Ad2 LIZIZ = new C271050Ad2(false, false, 31);
    public static long LIZJ;
    public static final Lazy LIZLLL;
    public static final C271040Ad1 LJ;
    public static final List<Pair<MusicPanel, InterfaceC271070Ad4>> LJFF;
    public static final List<Pair<MusicPanel, InterfaceC271070Ad4>> LJI;
    public static final List<C271040Ad1> LJII;
    public static final C271040Ad1 LJIIIIZZ;
    public static final CopyOnWriteArrayList<Pair<MusicPanel, InterfaceC271070Ad4>> LJIIIZ;
    public static final Function1<String, Boolean> LJIIJ;
    public static InterfaceC652420Pbh LJIIJJI;
    public static Disposable LJIIL;

    public static boolean LJI() {
        if (LJ.LIZ() && ((CopyOnWriteArrayList) LJFF).isEmpty()) {
            return false;
        }
        return true;
    }

    public static C271040Ad1 LIZJ() {
        return new C271040Ad1(new C648690PPs(new C648560PPf()), new C648690PPs(new C648590PPi()), new C648690PPs(new C648580PPh()), new C648690PPs(new C648600PPj()), new C648690PPs(new C648570PPg()));
    }

    public static void LJIIIZ() {
        Disposable disposable = LJIIL;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LJIIL = null;
        LJIIL = Observable.interval(3L, TimeUnit.SECONDS).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(7), 5));
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS301S0000000_5.get$arr$(543));
        LIZLLL = lazy;
        LJ = LIZJ();
        LJFF = new CopyOnWriteArrayList();
        LJI = new CopyOnWriteArrayList();
        LJII = new ArrayList();
        LJIIIIZZ = LIZJ();
        LJIIIZ = new CopyOnWriteArrayList<>();
        LJIIJ = AFLambdaS357S0000000_5.get$arr$(6);
        int iIntValue = ((Number) lazy.getValue()).intValue();
        int i = 1;
        if (1 > iIntValue) {
            return;
        }
        while (true) {
            ((ArrayList) LJII).add(LIZJ());
            if (i != iIntValue) {
                i++;
            } else {
                return;
            }
        }
    }

    public static void LIZLLL() {
        Disposable disposable = LJIIL;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        LJIIL = null;
        LJIIJJI = null;
        LJ.LJFF();
        ((CopyOnWriteArrayList) LJFF).clear();
        Iterator it = ((ArrayList) LJII).iterator();
        while (it.hasNext()) {
            ((C271040Ad1) it.next()).LJFF();
        }
        ((CopyOnWriteArrayList) LJI).clear();
        if (C668970Q5s.LJIILL()) {
            LJIIIIZZ.LJFF();
            LJIIIZ.clear();
        }
        LIZIZ = new C271050Ad2(false, false, 31);
        LIZJ = 0L;
    }

    public final void LJIIJJI() {
        Long lValueOf;
        KtvMusic music;
        KtvMusic music2;
        CopyOnWriteArrayList<Pair<MusicPanel, InterfaceC271070Ad4>> copyOnWriteArrayList = LJIIIZ;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        Pair<MusicPanel, InterfaceC271070Ad4> pair = copyOnWriteArrayList.get(0);
        copyOnWriteArrayList.remove(0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvMusicManager#tryConsumeOneInWifi, start download, songId: ");
        MusicPanel first = pair.getFirst();
        String strLJIJJ = null;
        if (first != null && (music2 = first.getMusic()) != null) {
            lValueOf = Long.valueOf(music2.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", title: ");
        MusicPanel first2 = pair.getFirst();
        if (first2 != null && (music = first2.getMusic()) != null) {
            strLJIJJ = music.LJIJJ();
        }
        sb.append(strLJIJJ);
        C271060Ad3.LIZ(StringBuilderCache.release(sb));
        LJ(this, pair.getFirst(), pair.getSecond(), true, null, false, 24);
    }

    public static void LIZ(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        C271040Ad1 c271040Ad1 = LJ;
        if (Intrinsics.areEqual(c271040Ad1.LIZJ(panel), Boolean.TRUE)) {
            c271040Ad1.LJFF();
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) LJFF, (Function1) new ALambdaS889S0100000_5(panel, 26));
        Iterator it = ((ArrayList) LJII).iterator();
        while (it.hasNext()) {
            C271040Ad1 c271040Ad12 = (C271040Ad1) it.next();
            if (Intrinsics.areEqual(c271040Ad12.LIZJ(panel), Boolean.TRUE)) {
                c271040Ad12.LJFF();
            }
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) LJI, (Function1) new ALambdaS889S0100000_5(panel, 27));
        C271040Ad1 c271040Ad13 = LJIIIIZZ;
        if (Intrinsics.areEqual(c271040Ad13.LIZJ(panel), Boolean.TRUE)) {
            c271040Ad13.LJFF();
        }
        CollectionsKt__MutableCollectionsKt.removeAll((List) LJIIIZ, (Function1) new ALambdaS889S0100000_5(panel, 28));
    }

    public static boolean LJII(MusicPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (LJ.LIZIZ(panel.getMusic().LJIILIIL())) {
            return true;
        }
        Iterator it = ((ArrayList) LJII).iterator();
        while (it.hasNext()) {
            if (((C271040Ad1) it.next()).LIZIZ(panel.getMusic().LJIILIIL())) {
                return true;
            }
        }
        if (LJIIIIZZ.LIZIZ(panel.getMusic().LJIILIIL())) {
            return true;
        }
        return false;
    }

    public final void LJIIJ(boolean z) {
        Long lValueOf;
        KtvMusic music;
        KtvMusic music2;
        Long lValueOf2;
        KtvMusic music3;
        KtvMusic music4;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) LJFF;
        String strLJIJJ = null;
        if (!copyOnWriteArrayList.isEmpty()) {
            if (!copyOnWriteArrayList.isEmpty()) {
                Pair pair = (Pair) copyOnWriteArrayList.get(0);
                copyOnWriteArrayList.remove(0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("KtvMusicManager#tryConsumeOnePriority, start download, songId: ");
                MusicPanel musicPanel = (MusicPanel) pair.getFirst();
                if (musicPanel != null && (music4 = musicPanel.getMusic()) != null) {
                    lValueOf2 = Long.valueOf(music4.LJIILIIL());
                } else {
                    lValueOf2 = null;
                }
                sb.append(lValueOf2);
                sb.append(", title: ");
                MusicPanel musicPanel2 = (MusicPanel) pair.getFirst();
                if (musicPanel2 != null && (music3 = musicPanel2.getMusic()) != null) {
                    strLJIJJ = music3.LJIJJ();
                }
                sb.append(strLJIJJ);
                C271060Ad3.LIZ(StringBuilderCache.release(sb));
                LJ(this, (MusicPanel) pair.getFirst(), (InterfaceC271070Ad4) pair.getSecond(), z, null, true, 8);
                return;
            }
            return;
        }
        if (!z) {
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) LJI;
            if (copyOnWriteArrayList2.isEmpty()) {
                return;
            }
            Pair pair2 = (Pair) copyOnWriteArrayList2.get(0);
            copyOnWriteArrayList2.remove(0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KtvMusicManager#tryConsumeOneDefault, start download, songId: ");
            MusicPanel musicPanel3 = (MusicPanel) pair2.getFirst();
            if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
                lValueOf = Long.valueOf(music2.LJIILIIL());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(", title: ");
            MusicPanel musicPanel4 = (MusicPanel) pair2.getFirst();
            if (musicPanel4 != null && (music = musicPanel4.getMusic()) != null) {
                strLJIJJ = music.LJIJJ();
            }
            sb2.append(strLJIJJ);
            C271060Ad3.LIZ(StringBuilderCache.release(sb2));
            LJ(this, (MusicPanel) pair2.getFirst(), (InterfaceC271070Ad4) pair2.getSecond(), false, null, false, 24);
            return;
        }
        LJIIJJI();
    }

    public static void LJIIIIZZ(String str, List... listArr) {
        for (List list : listArr) {
            CollectionsKt__MutableCollectionsKt.removeAll(list, (Function1) new ALambdaS56S1000000_5(str, 0));
        }
    }

    public static void LJIIL(List list, MusicPanel musicPanel, InterfaceC271070Ad4 interfaceC271070Ad4) {
        Long lValueOf;
        Long lValueOf2;
        long musicId = musicPanel.getMusicId();
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
        Iterator it = copyOnWriteArrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (((MusicPanel) ((Pair) it.next()).getFirst()).getMusicId() == musicId) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        String strLJIJJ = null;
        if (i >= 0) {
            copyOnWriteArrayList.set(i, new Pair(musicPanel, interfaceC271070Ad4));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KtvMusicManager#updateQueueIfNeeded, replace task, songId: ");
            KtvMusic music = musicPanel.getMusic();
            if (music != null) {
                lValueOf2 = Long.valueOf(music.LJIILIIL());
            } else {
                lValueOf2 = null;
            }
            sb.append(lValueOf2);
            sb.append(", title: ");
            KtvMusic music2 = musicPanel.getMusic();
            if (music2 != null) {
                strLJIJJ = music2.LJIJJ();
            }
            sb.append(strLJIJJ);
            C271060Ad3.LIZ(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KtvMusicManager#updateQueueIfNeeded, add task, songId: ");
        KtvMusic music3 = musicPanel.getMusic();
        if (music3 != null) {
            lValueOf = Long.valueOf(music3.LJIILIIL());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(", title: ");
        KtvMusic music4 = musicPanel.getMusic();
        if (music4 != null) {
            strLJIJJ = music4.LJIJJ();
        }
        sb2.append(strLJIJJ);
        C271060Ad3.LIZ(StringBuilderCache.release(sb2));
        copyOnWriteArrayList.add(new Pair(musicPanel, interfaceC271070Ad4));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0128 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final X.C271040Ad1 r19, final com.bytedance.android.livesdk.message.model.MusicPanel r20, final X.InterfaceC271070Ad4 r21, final boolean r22) {
        /*
            Method dump skipped, instructions count: 493
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LJFF(X.0Ad1, com.bytedance.android.livesdk.message.model.MusicPanel, X.0Ad4, boolean):void");
    }

    public static Observable LIZIZ(final int i, final C648690PPs c648690PPs, final MusicPanel musicPanel, final boolean z, final boolean z2) {
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0PPq
            /* JADX WARN: Type inference failed for: r14v0, types: [X.0PPv] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Integer> it) throws Throwable {
                int iIntValue;
                Intrinsics.checkNotNullParameter(it, "it");
                if (z) {
                    String strLIZLLL = null;
                    if (z2) {
                        iIntValue = 0;
                    } else {
                        iIntValue = ((Number) C0Q6W.v.getValue(null, C0Q6W.LIZ[253])).intValue();
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final C648690PPs c648690PPs2 = c648690PPs;
                    MusicPanel musicPanel2 = musicPanel;
                    KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
                    final int i2 = i;
                    KtvMusic music = musicPanel2.getMusic();
                    AbstractC648660PPp abstractC648660PPp = c648690PPs2.LIZ;
                    if (abstractC648660PPp != null && music != null) {
                        strLIZLLL = abstractC648660PPp.LIZLLL(music);
                    }
                    final String str = strLIZLLL;
                    final ?? r14 = new InterfaceC271070Ad4() { // from class: X.0PPv
                        /* JADX WARN: Removed duplicated region for block: B:40:0x0094  */
                        /* JADX WARN: Removed duplicated region for block: B:44:0x009a A[PHI: r3
                          0x009a: PHI (r3v2 int) = (r3v1 int), (r3v7 int), (r3v7 int) binds: [B:42:0x0097, B:20:0x0045, B:22:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
                        @Override // X.InterfaceC271070Ad4
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZJ(int r7, com.bytedance.android.livesdk.message.model.MusicPanel r8) {
                            /*
                                r6 = this;
                                int r0 = r1
                                r5 = 1
                                r4 = 0
                                r3 = 4
                                if (r0 == r3) goto L9c
                                if (r8 == 0) goto L1d
                                java.util.Map r2 = r8.getProgressRecorder()
                                if (r2 == 0) goto L1d
                                int r0 = r1
                                java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                                int r7 = r7 / r3
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
                                r2.put(r1, r0)
                            L1d:
                                io.reactivex.ObservableEmitter<java.lang.Integer> r0 = r4
                                if (r0 == 0) goto L93
                                boolean r0 = r0.isDisposed()
                                if (r0 != 0) goto L93
                                io.reactivex.ObservableEmitter<java.lang.Integer> r2 = r4
                                if (r8 == 0) goto L96
                                java.util.Map r1 = r8.getProgressRecorder()
                                if (r1 == 0) goto L96
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                                java.lang.Object r0 = r1.get(r0)
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                if (r0 == 0) goto L96
                                int r3 = r0.intValue()
                            L41:
                                java.util.Map r1 = r8.getProgressRecorder()
                                if (r1 == 0) goto L9a
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                                java.lang.Object r0 = r1.get(r0)
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                if (r0 == 0) goto L9a
                                int r0 = r0.intValue()
                            L57:
                                int r3 = r3 + r0
                                if (r8 == 0) goto L94
                                java.util.Map r1 = r8.getProgressRecorder()
                                if (r1 == 0) goto L94
                                r0 = 2
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                java.lang.Object r0 = r1.get(r0)
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                if (r0 == 0) goto L94
                                int r0 = r0.intValue()
                            L71:
                                int r3 = r3 + r0
                                if (r8 == 0) goto L8b
                                java.util.Map r1 = r8.getProgressRecorder()
                                if (r1 == 0) goto L8b
                                r0 = 3
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                java.lang.Object r0 = r1.get(r0)
                                java.lang.Integer r0 = (java.lang.Integer) r0
                                if (r0 == 0) goto L8b
                                int r4 = r0.intValue()
                            L8b:
                                int r3 = r3 + r4
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                                r2.onNext(r0)
                            L93:
                                return
                            L94:
                                r0 = 0
                                goto L71
                            L96:
                                r3 = 0
                                if (r8 == 0) goto L9a
                                goto L41
                            L9a:
                                r0 = 0
                                goto L57
                            L9c:
                                io.reactivex.ObservableEmitter<java.lang.Integer> r0 = r4
                                if (r0 == 0) goto L93
                                boolean r0 = r0.isDisposed()
                                if (r0 != 0) goto L93
                                io.reactivex.ObservableEmitter<java.lang.Integer> r1 = r4
                                java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
                                r1.onNext(r0)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C648720PPv.LIZJ(int, com.bytedance.android.livesdk.message.model.MusicPanel):void");
                        }

                        @Override // X.InterfaceC271070Ad4
                        public final void LIZ(MusicPanel musicPanel3, int i3, String errorMsg) {
                            String strLJIJJ;
                            Throwable th;
                            KtvMusic music2;
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onFailed,resType:");
                            sb.append(i2);
                            sb.append(",song:");
                            if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
                                strLJIJJ = music2.LJIJJ();
                            } else {
                                strLJIJJ = null;
                            }
                            sb.append(strLJIJJ);
                            sb.append(", errorMsg:");
                            sb.append(errorMsg);
                            C271060Ad3.LIZ(StringBuilderCache.release(sb));
                            InterfaceC652420Pbh interfaceC652420Pbh = KtvMusicManager.LJIIJJI;
                            if (interfaceC652420Pbh != null) {
                                interfaceC652420Pbh.LIZIZ(C652550Pbu.LIZ(i2), musicPanel3, i3, errorMsg, str);
                            }
                            ObservableEmitter<Integer> observableEmitter = it;
                            if (observableEmitter != null && !observableEmitter.isDisposed()) {
                                ObservableEmitter<Integer> observableEmitter2 = it;
                                if (C668970Q5s.LJIILIIL()) {
                                    th = new DownLoadFailException(i3, errorMsg);
                                } else {
                                    th = new Throwable(errorMsg);
                                }
                                observableEmitter2.onError(th);
                            }
                        }

                        @Override // X.InterfaceC271070Ad4
                        public final void LIZIZ(MusicPanel musicPanel3, String str2, String str3) {
                            String strLJIJJ;
                            Map<Integer, Integer> progressRecorder;
                            KtvMusic music2;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSuccessed,resType:");
                            sb.append(i2);
                            sb.append(",song:");
                            if (musicPanel3 != null && (music2 = musicPanel3.getMusic()) != null) {
                                strLJIJJ = music2.LJIJJ();
                            } else {
                                strLJIJJ = null;
                            }
                            sb.append(strLJIJJ);
                            C271060Ad3.LIZ(StringBuilderCache.release(sb));
                            InterfaceC652420Pbh interfaceC652420Pbh = KtvMusicManager.LJIIJJI;
                            if (interfaceC652420Pbh != null) {
                                interfaceC652420Pbh.LIZJ(C652550Pbu.LIZ(i2), musicPanel3, str2, jCurrentTimeMillis);
                            }
                            if (musicPanel3 != null && (progressRecorder = musicPanel3.getProgressRecorder()) != null) {
                                progressRecorder.put(Integer.valueOf(i2), 25);
                            }
                            ObservableEmitter<Integer> observableEmitter = it;
                            if (observableEmitter != null && !observableEmitter.isDisposed()) {
                                it.onComplete();
                            }
                        }
                    };
                    if (!c648690PPs2.LIZIZ) {
                        c648690PPs2.LIZJ = musicPanel2;
                        final String strLIZLLL2 = c648690PPs2.LIZ.LIZLLL(musicPanel2.getMusic());
                        c648690PPs2.LIZIZ = true;
                        try {
                            String strLIZ = c648690PPs2.LIZ(musicPanel2.getMusic());
                            if (new File(strLIZ).exists()) {
                                c648690PPs2.LIZIZ = false;
                                File file = new File(C648540PPd.LIZLLL(musicPanel2.getMusic().getId()));
                                if (file.isDirectory()) {
                                    file.setLastModified(System.currentTimeMillis());
                                }
                                r14.LIZIZ(c648690PPs2.LIZJ, strLIZLLL2, c648690PPs2.LIZ.LIZJ());
                                return;
                            }
                            if (TextUtils.isEmpty(strLIZLLL2)) {
                                c648690PPs2.LIZIZ = false;
                                r14.LIZ(c648690PPs2.LIZJ, 101, "url empty");
                                return;
                            }
                            final Long lValueOf = Long.valueOf(System.currentTimeMillis());
                            DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                            downloadTaskWith.url(strLIZLLL2);
                            downloadTaskWith.name(C648540PPd.LJ(strLIZ));
                            downloadTaskWith.savePath(C648540PPd.LJII(strLIZ));
                            downloadTaskWith.monitorScene("musicpack_midi");
                            c648690PPs2.LIZLLL = downloadTaskWith;
                            try {
                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask");
                                Object objNewInstance = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance();
                                Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
                                declaredMethod.setAccessible(true);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, objNewInstance, new Object[]{1209600});
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.mu.do.ktv11", "dow", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            c648690PPs2.LIZLLL.subThreadListener(new AbsDownloadListener() { // from class: X.0PPr
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onProgress(DownloadInfo downloadInfo) {
                                    super.onProgress(downloadInfo);
                                    if (downloadInfo != null) {
                                        r14.LIZJ(downloadInfo.getDownloadProcess(), c648690PPs2.LIZJ);
                                    }
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                                    String url;
                                    long id;
                                    super.onSuccessed(downloadInfo);
                                    C648690PPs c648690PPs3 = c648690PPs2;
                                    c648690PPs3.LIZIZ = false;
                                    r14.LIZIZ(c648690PPs3.LIZJ, strLIZLLL2, c648690PPs3.LIZ.LIZJ());
                                    String title = "";
                                    if (downloadInfo == null) {
                                        url = "";
                                    } else {
                                        url = downloadInfo.getUrl();
                                    }
                                    C648690PPs c648690PPs4 = c648690PPs2;
                                    AbstractC648660PPp abstractC648660PPp2 = c648690PPs4.LIZ;
                                    if (abstractC648660PPp2 instanceof C648590PPi) {
                                        C649390PSk.LIZLLL(System.currentTimeMillis() - lValueOf.longValue(), c648690PPs4.LIZJ, "full_track", url);
                                        return;
                                    }
                                    if (abstractC648660PPp2 instanceof C648580PPh) {
                                        C649390PSk.LIZLLL(System.currentTimeMillis() - lValueOf.longValue(), c648690PPs4.LIZJ, "accompaniment_track", url);
                                        return;
                                    }
                                    if (abstractC648660PPp2 instanceof C648560PPf) {
                                        C649390PSk.LIZLLL(System.currentTimeMillis() - lValueOf.longValue(), c648690PPs4.LIZJ, "lyric", url);
                                        long id2 = c648690PPs2.LIZJ.getMusic().getId();
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - lValueOf.longValue();
                                        Intrinsics.checkNotNullParameter(url, "url");
                                        InterfaceC649400PSl interfaceC649400PSl = C649390PSk.LIZ;
                                        if (interfaceC649400PSl != null) {
                                            interfaceC649400PSl.LIZ(id2, jCurrentTimeMillis2, url);
                                        }
                                        MusicPanel musicPanel3 = c648690PPs2.LIZJ;
                                        Intrinsics.checkNotNullParameter(musicPanel3, "musicPanel");
                                        JSONObject jSONObject = new JSONObject();
                                        KtvMusic music2 = musicPanel3.getMusic();
                                        if (music2 != null) {
                                            id = music2.getId();
                                        } else {
                                            id = 0;
                                        }
                                        C648740PPx.LIZIZ(id, jSONObject);
                                        KtvMusic music3 = musicPanel3.getMusic();
                                        if (music3 != null) {
                                            title = music3.getTitle();
                                        }
                                        C648740PPx.LIZJ(title, jSONObject);
                                        jSONObject.put("url", url);
                                        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "lyricsDownload", 0, null, jSONObject, 88);
                                        return;
                                    }
                                    if (!(abstractC648660PPp2 instanceof C648600PPj)) {
                                        return;
                                    }
                                    C649390PSk.LIZLLL(System.currentTimeMillis() - lValueOf.longValue(), c648690PPs4.LIZJ, "midi", url);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException throwable) throws JSONException {
                                    int errorCode;
                                    String errorMessage;
                                    String url;
                                    int errorCode2;
                                    String errorMsg;
                                    String errorMessage2;
                                    long id;
                                    super.onFailed(downloadInfo, throwable);
                                    int errorCode3 = 0;
                                    c648690PPs2.LIZIZ = false;
                                    if (throwable != null) {
                                        errorCode = throwable.getErrorCode();
                                    } else {
                                        errorCode = 0;
                                    }
                                    InterfaceC271070Ad4 interfaceC271070Ad4 = r14;
                                    MusicPanel musicPanel3 = c648690PPs2.LIZJ;
                                    String errorMessage3 = "";
                                    if (throwable == null) {
                                        errorMessage = "";
                                    } else {
                                        errorMessage = throwable.getErrorMessage();
                                    }
                                    interfaceC271070Ad4.LIZ(musicPanel3, errorCode, errorMessage);
                                    if (downloadInfo == null) {
                                        url = "";
                                    } else {
                                        url = downloadInfo.getUrl();
                                    }
                                    C648690PPs c648690PPs3 = c648690PPs2;
                                    AbstractC648660PPp abstractC648660PPp2 = c648690PPs3.LIZ;
                                    if (abstractC648660PPp2 instanceof C648590PPi) {
                                        MusicPanel musicPanel4 = c648690PPs3.LIZJ;
                                        if (throwable != null) {
                                            errorCode3 = throwable.getErrorCode();
                                            errorMessage3 = throwable.getErrorMessage();
                                        }
                                        C649390PSk.LIZJ(musicPanel4, "full_track", url, errorCode3, errorMessage3);
                                        return;
                                    }
                                    if (abstractC648660PPp2 instanceof C648580PPh) {
                                        MusicPanel musicPanel5 = c648690PPs3.LIZJ;
                                        if (throwable != null) {
                                            errorCode3 = throwable.getErrorCode();
                                            errorMessage3 = throwable.getErrorMessage();
                                        }
                                        C649390PSk.LIZJ(musicPanel5, "accompaniment_track", url, errorCode3, errorMessage3);
                                        return;
                                    }
                                    if (abstractC648660PPp2 instanceof C648560PPf) {
                                        long id2 = c648690PPs3.LIZJ.getMusic().getId();
                                        if (throwable != null) {
                                            errorCode2 = throwable.getErrorCode();
                                            errorMsg = throwable.getErrorMessage();
                                        } else {
                                            errorCode2 = 0;
                                            errorMsg = "";
                                        }
                                        Intrinsics.checkNotNullParameter(url, "url");
                                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                                        InterfaceC649400PSl interfaceC649400PSl = C649390PSk.LIZ;
                                        if (interfaceC649400PSl != null) {
                                            interfaceC649400PSl.LJFF(errorCode2, id2, url, errorMsg);
                                        }
                                        MusicPanel musicPanel6 = c648690PPs2.LIZJ;
                                        if (throwable == null) {
                                            errorMessage2 = "";
                                        } else {
                                            errorCode3 = throwable.getErrorCode();
                                            errorMessage2 = throwable.getErrorMessage();
                                        }
                                        C649390PSk.LIZJ(musicPanel6, "lyric", url, errorCode3, errorMessage2);
                                        MusicPanel musicPanel7 = c648690PPs2.LIZJ;
                                        Intrinsics.checkNotNullParameter(musicPanel7, "musicPanel");
                                        Intrinsics.checkNotNullParameter(throwable, "throwable");
                                        JSONObject jSONObject = new JSONObject();
                                        KtvMusic music2 = musicPanel7.getMusic();
                                        if (music2 != null) {
                                            id = music2.getId();
                                        } else {
                                            id = 0;
                                        }
                                        C648740PPx.LIZIZ(id, jSONObject);
                                        KtvMusic music3 = musicPanel7.getMusic();
                                        if (music3 != null) {
                                            errorMessage3 = music3.getTitle();
                                        }
                                        C648740PPx.LIZJ(errorMessage3, jSONObject);
                                        jSONObject.put("url", url);
                                        Pair pairLJJII = C0CKT.LJJII(throwable, jSONObject);
                                        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.KTV, MultiTraceData$TraceEvent.MusicPlayFlow, "lyricsDownload", ((Number) pairLJJII.getFirst()).intValue(), (String) pairLJJII.getSecond(), jSONObject, 64);
                                        return;
                                    }
                                    if (!(abstractC648660PPp2 instanceof C648600PPj)) {
                                        return;
                                    }
                                    MusicPanel musicPanel8 = c648690PPs3.LIZJ;
                                    if (throwable != null) {
                                        errorCode3 = throwable.getErrorCode();
                                        errorMessage3 = throwable.getErrorMessage();
                                    }
                                    C649390PSk.LIZJ(musicPanel8, "midi", url, errorCode3, errorMessage3);
                                }
                            });
                            if (((Boolean) C668970Q5s.LLJJLIIIJLLLLLLLZ.getValue(null, C668970Q5s.LIZ[149])).booleanValue()) {
                                c648690PPs2.LIZLLL.autoSetHashCodeForSameTask(true);
                                if (iIntValue > 0) {
                                    c648690PPs2.LIZLLL.retryCount(iIntValue);
                                }
                            }
                            Single.create(new SingleOnSubscribe() { // from class: X.0PPt
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(SingleEmitter singleEmitter) {
                                    c648690PPs2.LIZLLL.download();
                                }
                            }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                            return;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.l.kt.com.mu.do.ktv11", "dow", "java/lang/Exception", ProfileManager.VERSION);
                            c648690PPs2.LIZIZ = false;
                            r14.LIZ(c648690PPs2.LIZJ, 100, e2.getMessage());
                            return;
                        }
                    }
                    return;
                }
                musicPanel.getProgressRecorder().put(Integer.valueOf(i), 25);
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x01d1, code lost:
    
        if (r6.LIZIZ(r11.getMusic().LJIILIIL()) != false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(com.bytedance.android.live.ktv.common.music.download.KtvMusicManager r10, com.bytedance.android.livesdk.message.model.MusicPanel r11, X.InterfaceC271070Ad4 r12, boolean r13, X.C271050Ad2 r14, boolean r15, int r16) {
        /*
            Method dump skipped, instructions count: 1230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LJ(com.bytedance.android.live.ktv.common.music.download.KtvMusicManager, com.bytedance.android.livesdk.message.model.MusicPanel, X.0Ad4, boolean, X.0Ad2, boolean, int):void");
    }
}
