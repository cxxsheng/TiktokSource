package X;

import android.util.LongSparseArray;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0PY2, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PY2 {
    public static final C0PY7 LJIJ = new C0PY7();
    public final WeakReference<KtvContext> LIZ;
    public final KtvContext LIZIZ;
    public boolean LIZJ;
    public final boolean LIZLLL;
    public boolean LJ;
    public final NextLiveData<Long> LJFF;
    public final NextLiveData<C0PYK> LJI;
    public long LJII;
    public final CompositeDisposable LJIIIIZZ;
    public final String LJIIIZ;
    public final LongSparseArray<C0PYA> LJIIJ;
    public final ArrayList<Long> LJIIJJI;
    public final C0PPV LJIIL;
    public final long LJIILIIL;
    public final LongSparseArray<ArrayList<C0PPX>> LJIILJJIL;
    public final C0PY5 LJIILL;
    public final ArrayList<Function1<C0PYK, Unit>> LJIILLIIL;
    public Function1<? super C0PYA, Unit> LJIIZILJ;

    public static void LIZ(C0PY2 c0py2) {
        c0py2.LJIIJ.clear();
        c0py2.LJIIJJI.clear();
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0PY5] */
    public C0PY2(KtvContext ktvContext) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        ReadOnlyProperty readOnlyProperty = C668970Q5s.z;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.LIZLLL = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[258])).booleanValue();
        if (C0C7J.LIZ.getValue().enableKTVMemoryLeakOpt()) {
            this.LIZ = new WeakReference<>(ktvContext);
        } else {
            this.LIZIZ = ktvContext;
        }
        this.LJ = true;
        this.LJFF = new NextLiveData<>();
        this.LJI = new NextLiveData<>();
        this.LJIIIIZZ = new CompositeDisposable();
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        this.LJIIIZ = (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) ? null : currentUserIdStr;
        this.LJIIJ = new LongSparseArray<>();
        this.LJIIJJI = new ArrayList<>();
        this.LJIIL = new C0PPV();
        this.LJIILIIL = ((Number) C668970Q5s.y.getValue(null, kPropertyArr[257])).longValue();
        this.LJIILJJIL = new LongSparseArray<>();
        this.LJIILL = new C0PPX() { // from class: X.0PY5
            @Override // X.C0PPX
            public final void LIZ(C648750PPy lyricsDownloadInfo) {
                C0PYA c0pya;
                List<C652880PcR> list;
                Intrinsics.checkNotNullParameter(lyricsDownloadInfo, "lyricsDownloadInfo");
                long j = lyricsDownloadInfo.LIZIZ;
                this.LIZ.LJIIJJI.remove(Long.valueOf(j));
                if (this.LIZ.LJIIJ.get(j) != null && (c0pya = this.LIZ.LJIIJ.get(lyricsDownloadInfo.LIZIZ)) != null && (list = c0pya.LIZJ) != null && !list.isEmpty()) {
                    C0PY2 c0py2 = this.LIZ;
                    Function1<? super C0PYA, Unit> function1 = c0py2.LJIIZILJ;
                    if (function1 != null) {
                        C0PYA c0pya2 = c0py2.LJIIJ.get(j);
                        Intrinsics.checkNotNullExpressionValue(c0pya2, "get(...)");
                        function1.invoke(c0pya2);
                    }
                } else {
                    C0PYA c0pyaLJ = this.LIZ.LJ(lyricsDownloadInfo);
                    C0PY2 c0py22 = this.LIZ;
                    Function1<? super C0PYA, Unit> function12 = c0py22.LJIIZILJ;
                    if (function12 != null) {
                        function12.invoke(c0pyaLJ);
                    }
                    c0py22.LJIIJ.put(c0pyaLJ.LIZ, c0pyaLJ);
                }
                ArrayList<C0PPX> arrayList = this.LIZ.LJIILJJIL.get(j);
                if (arrayList != null) {
                    Iterator<C0PPX> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ(lyricsDownloadInfo);
                    }
                }
                this.LIZ.LJIILJJIL.remove(j);
                C0PY7 c0py7 = C0PY2.LJIJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("歌词下载完成，id：");
                sb.append(lyricsDownloadInfo.LIZIZ);
                String strRelease = StringBuilderCache.release(sb);
                c0py7.getClass();
                C0PY7.LIZ(strRelease);
            }

            @Override // X.C0PPX
            public final void LIZIZ(int i, long j, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C0PY7 c0py7 = C0PY2.LJIJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("歌词下载失败，status_code: ");
                sb.append(i);
                sb.append(", errorMsg: ");
                sb.append(errorMsg);
                String strRelease = StringBuilderCache.release(sb);
                c0py7.getClass();
                C0PY7.LIZ(strRelease);
                this.LIZ.LJIIJJI.remove(Long.valueOf(j));
                ArrayList<C0PPX> arrayList = this.LIZ.LJIILJJIL.get(j);
                if (arrayList != null) {
                    Iterator<C0PPX> it = arrayList.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(i, j, errorMsg);
                    }
                }
                this.LIZ.LJIILJJIL.remove(j);
            }
        };
        this.LJIILLIIL = new ArrayList<>();
    }

    public final void LIZLLL(C0PV8 sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (Intrinsics.areEqual(sei.LJJII(), this.LJIIIZ)) {
            return;
        }
        int iLIZLLL = sei.LIZLLL();
        if (iLIZLLL != 0 && iLIZLLL != 1 && iLIZLLL != 3 && iLIZLLL != 4 && iLIZLLL != 5) {
            return;
        }
        long jLongValue = 0;
        if (sei.LJIIIZ() <= 0 || !this.LJ) {
            return;
        }
        String strLJIILL = sei.LJIILL();
        if (strLJIILL != null && strLJIILL.length() != 0 && sei.LJIILIIL() > 0 && sei.LJIIIZ() != this.LJII) {
            String strLJIILL2 = sei.LJIILL();
            Intrinsics.checkNotNull(strLJIILL2);
            LIZIZ(strLJIILL2, sei.LJIIIZ(), sei.LJIILIIL(), this.LJIILL);
            this.LJII = sei.LJIIIZ();
        }
        double dLJJI = sei.LJJI();
        if (dLJJI <= 1.0E-6d && dLJJI >= -1.0E-6d) {
            return;
        }
        long jLJJI = (long) ((sei.LJJI() + sei.LJIIL()) * 1000.0f);
        Long value = this.LJFF.getValue();
        if (value != null) {
            jLongValue = value.longValue();
        }
        if (Math.abs(jLongValue - jLJJI) <= this.LJIILIIL) {
            return;
        }
        this.LJFF.setValue(Long.valueOf((long) ((sei.LJJI() + sei.LJIIL()) * 1000.0f)));
    }

    public final C0PYA LJ(C648750PPy c648750PPy) {
        C0PYK c0pyl;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        int size;
        List<C652880PcR> listLIZ;
        KtvContext ktvContext;
        NextLiveData<C0PYK> nextLiveData;
        C0PY7 c0py7 = LJIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始解析歌词，id: ");
        sb.append(c648750PPy.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        c0py7.getClass();
        C0PY7.LIZ(strRelease);
        C0PYB c0pyb = C0PYB.LIZ;
        long j = c648750PPy.LIZIZ;
        String str = c648750PPy.LIZLLL;
        String str2 = c648750PPy.LIZ;
        int i = c648750PPy.LIZJ;
        c0pyb.getClass();
        C0PYA c0pyaLIZ = C0PYB.LIZ(i, j, str, str2);
        NextLiveData<C0PYK> nextLiveData2 = this.LJI;
        if (c0pyaLIZ.LIZJ.isEmpty()) {
            C0PY7.LIZ("歌词解析失败");
            c0pyl = new C0PYH(c648750PPy.LIZIZ);
        } else {
            C0PY7.LIZ("歌词解析成功, parseLyrics");
            c0pyl = new C0PYL(c0pyaLIZ.LIZJ, c0pyaLIZ.LIZIZ, c648750PPy.LIZIZ);
        }
        nextLiveData2.setValue(c0pyl);
        if (this.LIZJ && this.LIZLLL) {
            if (C0C7J.LIZ.getValue().enableKTVMemoryLeakOpt()) {
                WeakReference<KtvContext> weakReference = this.LIZ;
                if (weakReference != null) {
                    ktvContext = weakReference.get();
                }
            } else {
                ktvContext = this.LIZIZ;
            }
            if (ktvContext != null && (nextLiveData = ktvContext.R) != null) {
                nextLiveData.setValue(this.LJI.getValue());
            }
        }
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162204ZtBl1 = c650040PUxLIZ.bl1()) != null) {
            C0PYK value = this.LJI.getValue();
            if (value != null && (listLIZ = value.LIZ()) != null) {
                size = listLIZ.size();
            } else {
                size = 0;
            }
            interfaceC1162204ZtBl1.setValue(Integer.valueOf(size));
        }
        return c0pyaLIZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
        r9.add(java.lang.Long.valueOf(r5));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007d, code lost:
    
        r9.add(java.lang.Long.valueOf(r5));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.util.List<com.bytedance.android.livesdk.message.model.MusicPanel> r11) {
        /*
            r10 = this;
            if (r11 == 0) goto La3
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto La3
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.ArrayList<java.lang.Long> r0 = r10.LJIIJJI
            java.util.Iterator r7 = r0.iterator()
        L13:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r7.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r5 = r0.longValue()
            java.util.Iterator r4 = r11.iterator()
        L27:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            long r1 = r0.getId()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L27
            if (r3 != 0) goto L13
        L42:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r9.add(r0)
            goto L13
        L4a:
            java.util.ArrayList<java.lang.Long> r0 = r10.LJIIJJI
            r0.removeAll(r9)
            android.util.LongSparseArray<X.0PYA> r0 = r10.LJIIJ
            int r8 = r0.size()
            r7 = 0
        L56:
            if (r7 >= r8) goto L87
            android.util.LongSparseArray<X.0PYA> r0 = r10.LJIIJ
            long r5 = r0.keyAt(r7)
            java.util.Iterator r4 = r11.iterator()
        L62:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r0.getMusic()
            long r1 = r0.getId()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L62
            if (r3 != 0) goto L84
        L7d:
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r9.add(r0)
        L84:
            int r7 = r7 + 1
            goto L56
        L87:
            java.util.ArrayList<java.lang.Long> r0 = r10.LJIIJJI
            java.util.Iterator r3 = r0.iterator()
        L8d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r3.next()
            java.lang.Number r0 = (java.lang.Number) r0
            long r1 = r0.longValue()
            android.util.LongSparseArray<X.0PYA> r0 = r10.LJIIJ
            r0.remove(r1)
            goto L8d
        La3:
            android.util.LongSparseArray<X.0PYA> r0 = r10.LJIIJ
            r0.clear()
            java.util.ArrayList<java.lang.Long> r0 = r10.LJIIJJI
            r0.clear()
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0PY2.LJFF(java.util.List):void");
    }

    public final void LIZJ(KtvMusic music, Function1<? super C0PYK, Unit> cb) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(cb, "cb");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLyricResultEvent:");
        sb.append(music.LJIILIIL());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric-");
        sb2.append("KtvLyricsResourceManager");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(C0PY2.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        List<String> listLJIILLIIL = music.LJIILLIIL();
        Object obj = null;
        if (listLJIILLIIL != null) {
            Iterator<T> it = listLJIILLIIL.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty((String) next)) {
                    C0PV9.LIZ.getClass();
                    if (C0PV9.LIZLLL(music)) {
                        obj = next;
                        break;
                    }
                }
            }
            String url = (String) obj;
            if (url != null && url.length() != 0) {
                long jLJIILIIL = music.LJIILIIL();
                int iLJIILL = music.LJIILL();
                Intrinsics.checkNotNullParameter(url, "url");
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getLyricResultEvent:");
                sb4.append(jLJIILIIL);
                String strRelease3 = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(C269880Ab9.LIZIZ());
                sb5.append("-lyric-");
                sb5.append("KtvLyricsResourceManager");
                String strRelease4 = StringBuilderCache.release(sb5);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease3);
                sb6.append(", invoke class :");
                sb6.append(C0PY2.class.getSimpleName());
                ALogger.i(strRelease4, StringBuilderCache.release(sb6));
                C0PYA c0pya = this.LJIIJ.get(jLJIILIIL);
                if (c0pya != null) {
                    cb.invoke(new C0PYL(c0pya.LIZJ, c0pya.LIZIZ, jLJIILIIL));
                    return;
                }
                this.LJIILLIIL.add(cb);
                final WeakReference weakReference = new WeakReference(cb);
                LIZIZ(url, jLJIILIIL, iLJIILL, new C0PPX(this, weakReference) { // from class: X.0PY4
                    public final C0PY2 LIZ;
                    public final WeakReference<Function1<C0PYK, Unit>> LIZIZ;

                    @Override // X.C0PPX
                    public final void LIZ(C648750PPy lyricsDownloadInfo) {
                        C0PYK c0pyl;
                        Intrinsics.checkNotNullParameter(lyricsDownloadInfo, "lyricsDownloadInfo");
                        C0PY7 c0py7 = C0PY2.LJIJ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("歌词下载成功，LyricDownLoaderListener，");
                        sb7.append(lyricsDownloadInfo.LIZ);
                        String strRelease5 = StringBuilderCache.release(sb7);
                        c0py7.getClass();
                        C0PY7.LIZ(strRelease5);
                        this.LIZ.LJIIJJI.remove(Long.valueOf(lyricsDownloadInfo.LIZIZ));
                        String str = lyricsDownloadInfo.LIZ;
                        if (str != null && str.length() != 0) {
                            C0PY2 c0py2 = this.LIZ;
                            c0py2.LJIIJJI.remove(Long.valueOf(lyricsDownloadInfo.LIZIZ));
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("歌词下载完成，id：");
                            sb8.append(lyricsDownloadInfo.LIZIZ);
                            C0PY7.LIZ(StringBuilderCache.release(sb8));
                            C0PYA c0pyaLJ = c0py2.LJ(lyricsDownloadInfo);
                            c0py2.LJIIJ.put(c0pyaLJ.LIZ, c0pyaLJ);
                            Function1<C0PYK, Unit> function1 = this.LIZIZ.get();
                            if (function1 != null) {
                                if (c0pyaLJ.LIZJ.isEmpty()) {
                                    c0pyl = new C0PYH(lyricsDownloadInfo.LIZIZ);
                                } else {
                                    c0pyl = new C0PYL(c0pyaLJ.LIZJ, c0pyaLJ.LIZIZ, lyricsDownloadInfo.LIZIZ);
                                }
                                function1.invoke(c0pyl);
                            }
                            Function1<C0PYK, Unit> function12 = this.LIZIZ.get();
                            if (function12 != null) {
                                this.LIZ.LJIILLIIL.remove(function12);
                                return;
                            }
                            return;
                        }
                        Function1<C0PYK, Unit> function13 = this.LIZIZ.get();
                        if (function13 != null) {
                            function13.invoke(new C0PYH(lyricsDownloadInfo.LIZIZ));
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "rsManager");
                        Intrinsics.checkNotNullParameter(weakReference, "wefCb");
                        this.LIZ = this;
                        this.LIZIZ = weakReference;
                    }

                    @Override // X.C0PPX
                    public final void LIZIZ(int i, long j, String errorMsg) {
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        C0PY7 c0py7 = C0PY2.LJIJ;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("歌词下载失败，status_code: ");
                        sb7.append(i);
                        sb7.append(", errorMsg: ");
                        sb7.append(errorMsg);
                        String strRelease5 = StringBuilderCache.release(sb7);
                        c0py7.getClass();
                        C0PY7.LIZ(strRelease5);
                        this.LIZ.LJIIJJI.remove(Long.valueOf(j));
                        Function1<C0PYK, Unit> function1 = this.LIZIZ.get();
                        if (function1 != null) {
                            function1.invoke(new C0PYH(j));
                        }
                        Function1<C0PYK, Unit> function12 = this.LIZIZ.get();
                        if (function12 != null) {
                            this.LIZ.LJIILLIIL.remove(function12);
                        }
                    }
                });
                return;
            }
        }
        cb.invoke(new C0PYH(music.LJIILIIL()));
    }

    public final void LIZIZ(String url, long j, int i, C0PPX callback) {
        KtvContext ktvContext;
        C0PYS c0pys;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C648750PPy c648750PPy = new C648750PPy(i, j, url, C648540PPd.LJFF(j, url));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downAndParse：");
        sb.append(j);
        sb.append(", type:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric-");
        sb2.append("KtvLyricsResourceManager");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(C0PY2.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        if (!this.LJIIJJI.contains(Long.valueOf(j)) && url.length() != 0) {
            if (C0PYS.LJ) {
                if (C0C7J.LIZ.getValue().enableKTVMemoryLeakOpt()) {
                    WeakReference<KtvContext> weakReference = this.LIZ;
                    if (weakReference != null) {
                        ktvContext = weakReference.get();
                    }
                } else {
                    ktvContext = this.LIZIZ;
                }
                if (ktvContext != null && (c0pys = ktvContext.G.get(j)) != null && url.length() > 0) {
                    c0pys.LIZLLL = Boolean.TRUE;
                }
            }
            if (this.LJIIJ.indexOfKey(j) <= 0) {
                String str = c648750PPy.LIZLLL;
                if (new File(str).exists()) {
                    C0PY7 c0py7 = LJIJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("文件已经存在, path: ");
                    sb4.append(str);
                    String strRelease3 = StringBuilderCache.release(sb4);
                    c0py7.getClass();
                    C0PY7.LIZ(strRelease3);
                } else {
                    this.LJIIJJI.add(Long.valueOf(j));
                    this.LJIIL.LIZ(c648750PPy, callback);
                    return;
                }
            }
            callback.LIZ(c648750PPy);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(j);
        sb5.append(" is download or already parse");
        String strRelease4 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(C269880Ab9.LIZIZ());
        sb6.append("-lyric-");
        sb6.append("downAndParse");
        String strRelease5 = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strRelease4);
        sb7.append(", invoke class :");
        sb7.append(C0PY2.class.getSimpleName());
        ALogger.i(strRelease5, StringBuilderCache.release(sb7));
        if (!Intrinsics.areEqual(callback, this.LJIILL)) {
            ArrayList<C0PPX> arrayList = this.LJIILJJIL.get(j);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(callback);
            this.LJIILJJIL.put(j, arrayList);
        }
    }
}
