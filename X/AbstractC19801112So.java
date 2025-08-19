package X;

import Y.AComparatorS78S0000000_25;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.12So, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19801112So {
    public final int LIZ = 1048576;
    public C19801312Sq LIZIZ;

    public abstract File LIZJ();

    public abstract String LJFF();

    public abstract String LJI();

    public abstract long LJIIJ();

    public abstract long LJIIJJI();

    public void LJIIL() {
    }

    public final File LJII() {
        File fileLIZJ = LIZJ();
        if (!fileLIZJ.exists()) {
            fileLIZJ.mkdirs();
        }
        return fileLIZJ;
    }

    public final void LJIILIIL() {
        if (this.LIZIZ != null) {
            HamletPool.LIZ(new Runnable() { // from class: X.12Rc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String key = this.a.LJFF();
                    String strLIZLLL = C19800512Si.LIZLLL(this.a.LIZIZ);
                    Intrinsics.checkNotNullParameter(key, "key");
                    C12QW.LJ().storeString(key, strLIZLLL);
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a.LJI());
                    sb.append("@[store] cost:");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
                }
            });
        }
    }

    public final long LJIIIIZZ() {
        try {
            long jLIZ = C0HPZ.LIZ(LJII().getAbsolutePath());
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append("@[getResSizeFromDir] ");
            sb.append(jLIZ / 1048576);
            sb.append("MB");
            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
            return jLIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.met3.CacheMeta", "getResSizeFromDir", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJI());
            sb2.append("@[getResSizeFromDir] error:");
            sb2.append(th.getMessage());
            LogUtil.LIZIZ("HamletCacheManager", StringBuilderCache.release(sb2));
            WorldTechMonitor.monitorException("CacheMeta_getResSizeFromDir", th.getMessage());
            return 0L;
        }
    }

    public final void LJIIIZ() {
        List<C19801512Ss> listLIZ;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C19801312Sq c19801312Sq = (C19801312Sq) C19800512Si.LIZJ(C19801312Sq.class, C12QW.LIZJ(LJFF()));
            this.LIZIZ = c19801312Sq;
            if (c19801312Sq == null) {
                this.LIZIZ = new C19801312Sq(1, 0L, 0L, 0L, new ArrayList(), 0L);
            }
            C19801312Sq c19801312Sq2 = this.LIZIZ;
            if (c19801312Sq2 != null && (listLIZ = c19801312Sq2.LIZ()) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(listLIZ);
                Iterator it = arrayList.iterator();
                boolean z = false;
                long jLIZIZ = 0;
                while (it.hasNext()) {
                    C19801512Ss c19801512Ss = (C19801512Ss) it.next();
                    if (!LIZLLL(c19801512Ss.LIZ()).exists()) {
                        C19801312Sq c19801312Sq3 = this.LIZIZ;
                        if (c19801312Sq3 != null) {
                            c19801312Sq3.LIZ().remove(c19801512Ss);
                        }
                        z = true;
                    } else {
                        jLIZIZ += c19801512Ss.LIZIZ();
                    }
                }
                if (z) {
                    C19801312Sq c19801312Sq4 = this.LIZIZ;
                    if (c19801312Sq4 != null) {
                        c19801312Sq4.LJII(jLIZIZ);
                    }
                    LJIILIIL();
                }
            }
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append("@[load] cost: ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms");
            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.met3.CacheMeta", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJI());
            sb2.append("@[load] error: ");
            sb2.append(th.getMessage());
            LogUtil.LIZIZ("HamletCacheManager", StringBuilderCache.release(sb2));
            WorldTechMonitor.monitorException("CacheMeta_load", th.getMessage());
        }
    }

    public void LIZIZ() {
        long jLIZLLL;
        long jLIZLLL2;
        try {
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append("@[clearCacheBySize] maxCacheSizeM=");
            sb.append(LJIIJJI() / this.LIZ);
            sb.append("MB,");
            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
            C19801312Sq c19801312Sq = this.LIZIZ;
            if (c19801312Sq != null) {
                if (c19801312Sq.LIZ().isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(LJI());
                    sb2.append("@[clearCacheBySize] files is empty");
                    LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb2));
                    return;
                }
                long jLJIIJJI = LJIIJJI();
                C19801312Sq c19801312Sq2 = this.LIZIZ;
                if (c19801312Sq2 != null) {
                    jLIZLLL = c19801312Sq2.LIZLLL();
                } else {
                    jLIZLLL = 0;
                }
                if (jLIZLLL > jLJIIJJI) {
                    ArrayList arrayList = new ArrayList();
                    final ArrayList arrayList2 = new ArrayList();
                    arrayList.addAll(c19801312Sq.LIZ());
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS78S0000000_25(81));
                    }
                    Iterator it = arrayList.iterator();
                    long jLIZIZ = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C19801512Ss c19801512Ss = (C19801512Ss) it.next();
                        C19801312Sq c19801312Sq3 = this.LIZIZ;
                        if (c19801312Sq3 != null) {
                            jLIZLLL2 = c19801312Sq3.LIZLLL();
                        } else {
                            jLIZLLL2 = 0;
                        }
                        if (jLIZLLL2 >= jLJIIJJI) {
                            if (LIZLLL(c19801512Ss.LIZ()).exists()) {
                                synchronized (c19801312Sq) {
                                    c19801312Sq.LJII(c19801312Sq.LIZLLL() - c19801512Ss.LIZIZ());
                                    c19801312Sq.LIZ().remove(c19801512Ss);
                                }
                                arrayList2.add(c19801512Ss);
                                jLIZIZ += c19801512Ss.LIZIZ();
                                c19801312Sq.LJ(System.currentTimeMillis());
                            } else {
                                synchronized (c19801312Sq) {
                                    c19801312Sq.LJII(c19801312Sq.LIZLLL() - c19801512Ss.LIZIZ());
                                    c19801312Sq.LIZ().remove(c19801512Ss);
                                }
                            }
                        } else {
                            Lazy lazy2 = LogUtil.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(LJI());
                            sb3.append("@[clearCacheBySize] break,current size:");
                            sb3.append(jLIZLLL2);
                            sb3.append(" < maxCacheSize:");
                            sb3.append(jLJIIJJI);
                            sb3.append("Byte");
                            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb3));
                            break;
                        }
                    }
                    LJIILIIL();
                    C12TM.LIZ("clearCacheBySize", LJI(), C19800512Si.LIZLLL(arrayList2));
                    HamletPool.LIZ(new Runnable() { // from class: X.12Sp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ArrayList<C19801512Ss> arrayList3 = arrayList2;
                            AbstractC19801112So abstractC19801112So = this;
                            Iterator<C19801512Ss> it2 = arrayList3.iterator();
                            while (it2.hasNext()) {
                                C19801512Ss next = it2.next();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(abstractC19801112So.LIZLLL(next.LIZ()));
                                Lazy lazy3 = LogUtil.LIZ;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append(abstractC19801112So.LJI());
                                sb4.append("@[clearCacheBySize] delete cache file:");
                                sb4.append(next.LIZ());
                                sb4.append(",size:");
                                sb4.append(next.LIZIZ());
                                sb4.append("Byte,lastTime:");
                                sb4.append(next.LIZJ());
                                LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb4));
                            }
                        }
                    });
                    Lazy lazy3 = LogUtil.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(LJI());
                    sb4.append("@[clearCacheBySize] delete Size:");
                    sb4.append(jLIZIZ);
                    sb4.append(" Byte,left size:");
                    sb4.append(c19801312Sq.LIZLLL());
                    sb4.append(" Byte");
                    LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb4));
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.met3.CacheMeta", "clearCacheBySize", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy4 = LogUtil.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(LJI());
            sb5.append("@[clearCacheBySize] error:");
            sb5.append(th.getMessage());
            LogUtil.LIZIZ("HamletCacheManager", StringBuilderCache.release(sb5));
            WorldTechMonitor.monitorException("CacheMeta_clearCacheBySize", th.getMessage());
        }
    }

    public final File LIZLLL(String str) {
        return new File(LJII(), str);
    }

    public void LIZ(boolean z) {
        List<C19801512Ss> listLIZ;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            File fileLJII = LJII();
            if (fileLJII.exists()) {
                C0HPZ.LIZIZ(fileLJII);
            }
            C12QW.LIZ(LJFF());
            String strLJI = LJI();
            C19801312Sq c19801312Sq = this.LIZIZ;
            if (c19801312Sq != null) {
                listLIZ = c19801312Sq.LIZ();
            } else {
                listLIZ = null;
            }
            C12TM.LIZ("manual", strLJI, C19800512Si.LIZLLL(listLIZ));
            this.LIZIZ = new C19801312Sq(1, 0L, 0L, 0L, new ArrayList(), 0L);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJI());
            sb.append("@[clearAllCache],cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb.append("ms");
            LogUtil.LIZ("HamletCacheManager", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.ca.met3.CacheMeta", "clearAllCache", "java/lang/Throwable", ProfileManager.VERSION);
            Lazy lazy2 = LogUtil.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(LJI());
            sb2.append("@[clearAllCache] error:");
            sb2.append(th.getMessage());
            LogUtil.LIZIZ("HamletCacheManager", StringBuilderCache.release(sb2));
            WorldTechMonitor.monitorException("CacheMeta_clearAllCache", th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c A[Catch: all -> 0x0079, TryCatch #1 {all -> 0x0079, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000c, B:7:0x0010, B:9:0x0016, B:12:0x0028, B:22:0x0057, B:14:0x002c, B:16:0x003a, B:21:0x0056, B:19:0x0054, B:20:0x0055, B:17:0x003b), top: B:29:0x0000, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.String r14, java.lang.String r15) {
        /*
            r13 = this;
            X.12Sq r0 = r13.LIZIZ     // Catch: java.lang.Throwable -> L79
            r5 = 0
            r6 = r14
            if (r0 == 0) goto L2c
            java.util.List r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L2c
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L79
        L10:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L28
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L79
            r0 = r1
            X.12Ss r0 = (X.C19801512Ss) r0     // Catch: java.lang.Throwable -> L79
            java.lang.String r0 = r0.LIZ()     // Catch: java.lang.Throwable -> L79
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L10
            r5 = r1
        L28:
            X.12Ss r5 = (X.C19801512Ss) r5     // Catch: java.lang.Throwable -> L79
            if (r5 != 0) goto L57
        L2c:
            X.12Ss r5 = new X.12Ss     // Catch: java.lang.Throwable -> L79
            r7 = 0
            r9 = 0
            r12 = 0
            r10 = r7
            r5.<init>(r6, r7, r9, r10, r12)     // Catch: java.lang.Throwable -> L79
            X.12Sq r4 = r13.LIZIZ     // Catch: java.lang.Throwable -> L79
            if (r4 == 0) goto L57
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L79
            java.util.List r0 = r4.LIZ()     // Catch: java.lang.Throwable -> L53
            r0.add(r5)     // Catch: java.lang.Throwable -> L53
            long r0 = r4.LIZLLL()     // Catch: java.lang.Throwable -> L53
            java.io.File r2 = r13.LIZLLL(r6)     // Catch: java.lang.Throwable -> L53
            long r2 = r2.length()     // Catch: java.lang.Throwable -> L53
            long r0 = r0 + r2
            r4.LJII(r0)     // Catch: java.lang.Throwable -> L53
            goto L56
        L53:
            r0 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L79
            throw r0     // Catch: java.lang.Throwable -> L79
        L56:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L79
        L57:
            r5.LJI(r15)     // Catch: java.lang.Throwable -> L79
            int r0 = r5.LIZLLL()     // Catch: java.lang.Throwable -> L79
            int r0 = r0 + 1
            r5.LJII(r0)     // Catch: java.lang.Throwable -> L79
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L79
            r5.LJFF(r0)     // Catch: java.lang.Throwable -> L79
            java.io.File r0 = r13.LIZLLL(r6)     // Catch: java.lang.Throwable -> L79
            long r0 = r0.length()     // Catch: java.lang.Throwable -> L79
            r5.LJ(r0)     // Catch: java.lang.Throwable -> L79
            r13.LJIILIIL()     // Catch: java.lang.Throwable -> L79
            return
        L79:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ham.im.ca.met3.CacheMeta"
            java.lang.String r2 = "useCacheImpl"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
            java.lang.String r2 = "HamletCacheManager"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r13.LJI()
            r1.append(r0)
            java.lang.String r0 = "@[useCache] error:"
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZIZ(r2, r0)
            java.lang.String r1 = "CacheMeta_useCacheImpl"
            java.lang.String r0 = r4.getMessage()
            com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor.monitorException(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC19801112So.LJIILJJIL(java.lang.String, java.lang.String):void");
    }

    public static String LJ(String url, String str, String str2) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, ".", false, 2, null)) {
            str = "";
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = C12TL.LIZLLL(url);
        } else {
            Intrinsics.checkNotNull(str2);
        }
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('.');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str2;
    }
}
