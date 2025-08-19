package X;

import android.database.DatabaseUtils;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttvideoengine.model.VideoRef;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I32, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I32 implements InterfaceC1753406n3 {
    public static final C1I32 LIZ = new C1I32();
    public static final Map<String, VideoRef> LIZIZ = new HashMap();

    @Override // X.InterfaceC1753406n3
    public final long getCacheSize() {
        return ((ArrayList) LIZIZ()).size();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ() {
        /*
            X.1I3B r7 = X.C1I3B.LIZLLL()
            r7.getClass()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r7.LIZIZ()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.LinkedHashMap<java.lang.String, X.1I3C> r0 = r7.a     // Catch: java.lang.Exception -> La6
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Exception -> La6
            int r0 = r0.size()     // Catch: java.lang.Exception -> La6
            r6 = 1
            r11 = 0
            if (r0 <= 0) goto L6e
            java.util.LinkedHashMap<java.lang.String, X.1I3C> r0 = r7.a     // Catch: java.lang.Exception -> La6
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Exception -> La6
            java.util.Iterator r10 = r0.iterator()     // Catch: java.lang.Exception -> La6
        L2c:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Exception -> La6
            if (r0 == 0) goto L6e
            java.lang.Object r9 = r10.next()     // Catch: java.lang.Exception -> La6
            X.1I3C r9 = (X.C1I3C) r9     // Catch: java.lang.Exception -> La6
            if (r9 == 0) goto L63
            X.1I3S r2 = r9.LJIILIIL     // Catch: java.lang.Exception -> La6
            int r1 = r2.LIZJ     // Catch: java.lang.Exception -> La6
            r0 = 3
            if (r1 != r0) goto L4a
            long r3 = r2.LIZ     // Catch: java.lang.Exception -> La6
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L4a
            goto L61
        L4a:
            java.lang.String r0 = r9.LIZ     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = r7.LJ(r0)     // Catch: java.lang.Exception -> La6
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> La6
            if (r0 != 0) goto L63
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> La6
            r0.<init>(r1)     // Catch: java.lang.Exception -> La6
            boolean r0 = r0.exists()     // Catch: java.lang.Exception -> La6
            if (r0 == 0) goto L63
        L61:
            r0 = 1
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 == 0) goto L6a
            r5.add(r9)     // Catch: java.lang.Exception -> La6
            goto L2c
        L6a:
            r8.add(r9)     // Catch: java.lang.Exception -> La6
            goto L2c
        L6e:
            int r0 = r8.size()     // Catch: java.lang.Exception -> La6
            if (r0 <= 0) goto Lb7
            java.util.Iterator r4 = r8.iterator()     // Catch: java.lang.Exception -> La6
        L78:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Exception -> La6
            if (r0 == 0) goto Lb7
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Exception -> La6
            X.1I3C r3 = (X.C1I3C) r3     // Catch: java.lang.Exception -> La6
            java.lang.String r1 = r3.LIZ     // Catch: java.lang.Exception -> La6
            java.util.LinkedHashMap<java.lang.String, X.1I3C> r0 = r7.a     // Catch: java.lang.Exception -> La6
            boolean r0 = r0.containsKey(r1)     // Catch: java.lang.Exception -> La6
            if (r0 == 0) goto L93
            X.1I38 r0 = r7.c     // Catch: java.lang.Exception -> La6
            r0.LIZLLL(r1)     // Catch: java.lang.Exception -> La6
        L93:
            java.util.LinkedHashMap<java.lang.String, X.1I3C> r1 = r7.a     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = r3.LIZ     // Catch: java.lang.Exception -> La6
            r1.remove(r0)     // Catch: java.lang.Exception -> La6
            java.lang.String r2 = "video_id=?"
            java.lang.String[] r1 = new java.lang.String[r6]     // Catch: java.lang.Exception -> La6
            java.lang.String r0 = r3.LIZ     // Catch: java.lang.Exception -> La6
            r1[r11] = r0     // Catch: java.lang.Exception -> La6
            X.C1I3C.LIZIZ(r2, r1)     // Catch: java.lang.Exception -> La6
            goto L78
        La6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.rep2.ca.do.dow20"
            java.lang.String r0 = "gcadli"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = "DownloadManager"
            com.bytedance.android.live.core.log.ALogger.e(r0, r4)
        Lb7:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I32.LIZIZ():java.util.List");
    }

    @Override // X.InterfaceC1753406n3
    public final void cancelDownload(final String videoId) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        final C1I3B c1i3bLIZLLL = C1I3B.LIZLLL();
        c1i3bLIZLLL.getClass();
        Runnable runnable = new Runnable() { // from class: X.1I39
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (c1i3bLIZLLL.a.containsKey(videoId)) {
                    C1I3C c1i3c = c1i3bLIZLLL.a.get(videoId);
                    C1I3S c1i3s = c1i3c.LJIILIIL;
                    c1i3s.LIZ = 0L;
                    c1i3s.LIZJ = 0;
                    c1i3bLIZLLL.a.remove(c1i3c.LIZ);
                    c1i3bLIZLLL.d.put(c1i3c.LIZ, c1i3c);
                    C1I38 c1i38 = c1i3bLIZLLL.c;
                    String str = c1i3c.LIZ;
                    C1I3A c1i3a = (C1I3A) ((LinkedHashMap) c1i38.LIZIZ).get(str);
                    if (c1i3a != null) {
                        if (c1i3a.e == 1) {
                            if (c1i3a.d) {
                                c1i3a.LIZJ(4);
                                C1I35 c1i35 = c1i38.LJ;
                                if (c1i35 != null) {
                                    ((C1I33) c1i35).LIZ(str);
                                }
                                c1i38.LIZLLL[c1i3a.a] = null;
                                c1i38.LIZIZ();
                            }
                        } else {
                            c1i3a.LIZJ(4);
                            C1I35 c1i352 = c1i38.LJ;
                            if (c1i352 != null) {
                                ((C1I33) c1i352).LIZ(c1i3a.LIZ());
                            }
                        }
                        if (c1i3a.f == null) {
                            C19848912ea c19848912ea = new C19848912ea();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(C1I3B.LIZLLL().f);
                            sb.append(c1i3a.b.LIZ);
                            c19848912ea.LIZIZ(StringBuilderCache.release(sb));
                            c19848912ea.LIZJ("https://delete.com");
                            c19848912ea.LIZJ = false;
                            c19848912ea.LIZLLL = false;
                            c19848912ea.LJFF = true;
                            c19848912ea.LJ = 5;
                            c1i3a.f = c19848912ea.LIZ();
                        }
                        C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                        Task task = c1i3a.f;
                        if (task != null) {
                            C19850412ep c19850412ep = c19849712eiLIZLLL.LIZLLL;
                            synchronized (c19850412ep.LIZ) {
                                RunnableC19850812et runnableC19850812etLIZLLL = c19850412ep.LIZLLL(task);
                                if (runnableC19850812etLIZLLL != null) {
                                    ((ArrayList) c19850412ep.LIZ).remove(runnableC19850812etLIZLLL);
                                    runnableC19850812etLIZLLL.LJIILIIL(7, null);
                                } else {
                                    new ThreadPlus(new RunnableC19851412ez(c19850412ep, task), "downloader", false).start();
                                }
                            }
                        } else {
                            c19849712eiLIZLLL.getClass();
                        }
                        c1i38.LIZIZ.remove(str);
                        c1i38.LIZJ.remove(c1i3a);
                    }
                    Boolean bool = Boolean.FALSE;
                    if (StringUtils.isEmpty(c1i3c.LJIILLIIL)) {
                        C1I3C.LIZIZ("video_id=?", new String[]{videoId});
                        bool = Boolean.TRUE;
                    } else {
                        String str2 = videoId;
                        if (!TextUtils.isEmpty(str2)) {
                            try {
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ca.mo.vsc1", "qnum", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            if (DatabaseUtils.queryNumEntries(C21693119oM.b.getReadableDatabase(), "VSVideoCache", "video_id=?", new String[]{str2}) <= 1) {
                                bool = Boolean.TRUE;
                            }
                            C1I3C.LIZIZ("video_id=? AND download_uid=?", new String[]{videoId, c1i3c.LJIILLIIL});
                        } else {
                            bool = Boolean.TRUE;
                            C1I3C.LIZIZ("video_id=? AND download_uid=?", new String[]{videoId, c1i3c.LJIILLIIL});
                        }
                    }
                    if (!bool.booleanValue()) {
                        return;
                    }
                    final String strLJ = c1i3bLIZLLL.LJ(videoId);
                    final String str3 = c1i3bLIZLLL.g + videoId;
                    new ThreadPlus(new Runnable() { // from class: X.0IDz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (C445650HSu.LIZLLL(strLJ)) {
                                C445650HSu.LIZ(strLJ);
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strLJ);
                                sb2.append(".mp4");
                                C445650HSu.LIZ(StringBuilderCache.release(sb2));
                            }
                            C445650HSu.LIZ(str3);
                        }
                    }, "ASYNC_DELETE_THREAD", true).start();
                }
            }
        };
        c1i3bLIZLLL.LIZIZ();
        runnable.run();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    @Override // X.InterfaceC1753406n3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean LIZ(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "videoId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.1I3B r1 = X.C1I3B.LIZLLL()
            r1.LIZIZ()
            java.util.LinkedHashMap<java.lang.String, X.1I3C> r0 = r1.a
            if (r0 == 0) goto L24
            java.util.LinkedHashMap<java.lang.String, X.1I3C> r0 = r1.a
            java.lang.Object r0 = r0.get(r3)
            X.1I3C r0 = (X.C1I3C) r0
            if (r0 == 0) goto L24
            int r0 = r0.LJIIL
            r1 = 1
            if (r0 != r1) goto L24
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L24:
            r1 = 0
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1I32.LIZ(java.lang.String):java.lang.Boolean");
    }

    @Override // X.InterfaceC1753406n3
    public final String getCachedVideoId(long j) {
        C1I3B c1i3bLIZLLL = C1I3B.LIZLLL();
        c1i3bLIZLLL.LIZIZ();
        if (c1i3bLIZLLL.a != null) {
            Iterator<Map.Entry<String, C1I3C>> it = c1i3bLIZLLL.a.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, C1I3C> next = it.next();
                if (next.getValue().LJIIJJI == j) {
                    C1I3C value = next.getValue();
                    if (value != null) {
                        return value.LIZ;
                    }
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC1753406n3
    public final Map<String, Pair<String, String>> getLocalVideoPath(String videoId) {
        boolean z;
        C1I3C c1i3c;
        String str;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        String strLIZJ = C1I3B.LIZLLL().LIZJ(videoId);
        if (strLIZJ != null && strLIZJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        HashMap map = null;
        if (z) {
            return null;
        }
        if (new File(strLIZJ).exists()) {
            map = new HashMap();
            C1I3B c1i3bLIZLLL = C1I3B.LIZLLL();
            c1i3bLIZLLL.LIZIZ();
            if (c1i3bLIZLLL.a != null && (c1i3c = c1i3bLIZLLL.a.get(videoId)) != null && (str = c1i3c.LJII) != null) {
                map.put(str, TuplesKt.to(c1i3c.LJIILIIL.LJFF, strLIZJ));
            }
        }
        return map;
    }
}
