package X;

import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* renamed from: X.12bP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19829212bP {
    public final C19829312bQ LIZ;
    public final ArrayList<String> LIZIZ = new ArrayList<>();
    public final ArrayList<String> LIZJ = new ArrayList<>();

    public final void LJFF(JsonObject jsonObject) {
        C19829312bQ c19829312bQ = this.LIZ;
        synchronized (c19829312bQ) {
            C1551260qMT.LIZ(jsonObject, c19829312bQ.LIZ);
        }
    }

    public C19829212bP(C21698719pG c21698719pG) {
        this.LIZ = new C19829312bQ(c21698719pG);
    }

    public final void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.LIZJ) {
            this.LIZJ.add(str);
        }
    }

    public final boolean LIZLLL(String str) {
        boolean zRemove;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        synchronized (this.LIZJ) {
            zRemove = this.LIZJ.remove(str);
        }
        return zRemove;
    }

    public final void LJ(String str) {
        C19829312bQ c19829312bQ = this.LIZ;
        c19829312bQ.getClass();
        if (!TextUtils.isEmpty(str)) {
            String strLIZIZ = C19828712bK.LIZIZ(str);
            synchronized (c19829312bQ) {
                ((ArrayList) c19829312bQ.LJ).add(strLIZIZ);
            }
        }
    }

    public final WebResourceResponse LJI(String str) {
        C19829312bQ c19829312bQ = this.LIZ;
        c19829312bQ.getClass();
        Future<C19828312bG> future = c19829312bQ.LIZLLL.get(C19828712bK.LIZIZ(str));
        WebResourceResponse webResourceResponseLIZJ = null;
        if (future != null) {
            try {
                if (future.isDone()) {
                    webResourceResponseLIZJ = C19828712bK.LIZJ(future.get());
                    return webResourceResponseLIZJ;
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.ly.scc.cloudservice.wo.SccCloudServiceImpl", "tryGetPrefetchResponse", "java/lang/InterruptedException", ProfileManager.VERSION);
                e.toString();
                return webResourceResponseLIZJ;
            } catch (ExecutionException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ly.scc.cloudservice.wo.SccCloudServiceImpl", "tryGetPrefetchResponse", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                e2.toString();
            }
        }
        return webResourceResponseLIZJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19828912bM LIZJ(java.lang.String r10) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException, java.util.concurrent.TimeoutException {
        /*
            r9 = this;
            X.12bQ r7 = r9.LIZ
            r7.getClass()
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            r3 = 0
            if (r0 != 0) goto L71
            java.lang.String r6 = X.C19828712bK.LIZIZ(r10)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.concurrent.Future<X.12bM>> r0 = r7.LIZJ
            java.lang.Object r4 = r0.remove(r6)
            java.util.concurrent.Future r4 = (java.util.concurrent.Future) r4
            if (r4 == 0) goto L71
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.12bO> r0 = r7.LJFF
            java.lang.Object r8 = r0.get(r6)
            X.12bO r8 = (X.C19829112bO) r8
            if (r8 == 0) goto L2a
            long r0 = android.os.SystemClock.uptimeMillis()
            r8.LIZLLL = r0
        L2a:
            monitor-enter(r7)
            X.0qMT r0 = r7.LIZ     // Catch: java.lang.Throwable -> L6e
            int r0 = r0.LIZJ     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L6e
            long r1 = (long) r0     // Catch: java.lang.Throwable -> L6e
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch: java.util.concurrent.TimeoutException -> L44 java.util.concurrent.ExecutionException -> L46 java.lang.InterruptedException -> L48
            java.lang.Object r5 = r4.get(r1, r0)     // Catch: java.util.concurrent.TimeoutException -> L44 java.util.concurrent.ExecutionException -> L46 java.lang.InterruptedException -> L48
            X.12bM r5 = (X.C19828912bM) r5     // Catch: java.util.concurrent.TimeoutException -> L44 java.util.concurrent.ExecutionException -> L46 java.lang.InterruptedException -> L48
            if (r8 == 0) goto L64
            r0 = 1
            r8.LIZJ(r3, r0)     // Catch: java.util.concurrent.TimeoutException -> L40 java.util.concurrent.ExecutionException -> L42 java.lang.InterruptedException -> L4b
            goto L64
        L40:
            r4 = move-exception
            goto L4c
        L42:
            r4 = move-exception
            goto L4c
        L44:
            r4 = move-exception
            goto L49
        L46:
            r4 = move-exception
            goto L49
        L48:
            r4 = move-exception
        L49:
            r5 = r3
            goto L4c
        L4b:
            r4 = move-exception
        L4c:
            java.lang.String r3 = "c.b.ly.scc.cloudservice.wo.SccCloudServiceImpl"
            java.lang.String r2 = "getCloudServiceResponse"
            java.lang.String r1 = "java/util/concurrent/ExecutionException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            android.util.Log.getStackTraceString(r4)
            if (r8 == 0) goto L64
            r1 = 0
            java.lang.String r0 = r4.toString()
            r8.LIZJ(r0, r1)
        L64:
            r3 = r5
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.12bO> r0 = r7.LJFF
            r0.remove(r6)
            java.util.Objects.toString(r5)
            return r3
        L6e:
            r0 = move-exception
            monitor-exit(r7)     // Catch: java.lang.Throwable -> L6e
            throw r0
        L71:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19829212bP.LIZJ(java.lang.String):X.12bM");
    }

    public final void LIZIZ(String str) {
        String scheme;
        boolean z;
        boolean z2;
        final String str2;
        final int i;
        final C19829312bQ c19829312bQ = this.LIZ;
        c19829312bQ.getClass();
        if (C1551150qMI.LIZ() != null && !TextUtils.isEmpty(str)) {
            String host = null;
            if (TextUtils.isEmpty(str)) {
                scheme = null;
            } else {
                scheme = Uri.parse(str).getScheme();
            }
            if (!TextUtils.isEmpty(scheme)) {
                if ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    final String strLIZIZ = C19828712bK.LIZIZ(str);
                    final C19829112bO c19829112bO = new C19829112bO();
                    c19829112bO.LIZIZ = SystemClock.uptimeMillis();
                    ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_cloudservice_url", strLIZIZ);
                    synchronized (c19829312bQ) {
                        C1551260qMT c1551260qMT = c19829312bQ.LIZ;
                        z = c1551260qMT.LIZ;
                        z2 = c1551260qMT.LIZIZ;
                        str2 = c1551260qMT.LIZLLL;
                        i = c1551260qMT.LIZJ;
                    }
                    if (!z) {
                        c19829112bO.LIZIZ = SystemClock.uptimeMillis();
                        ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_report_reason", "internal_switch_off");
                        c19829112bO.LIZLLL();
                        return;
                    }
                    if (!TextUtils.isEmpty(strLIZIZ)) {
                        host = Uri.parse(strLIZIZ).getHost();
                    }
                    C962110b2E c962110b2ELIZ = c19829312bQ.LIZ(host);
                    if (c962110b2ELIZ != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("url hit allow host:");
                        sb.append(c962110b2ELIZ.LIZ);
                        StringBuilderCache.release(sb);
                        String str3 = c962110b2ELIZ.LIZ;
                        ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_report_reason", "scc_cloudservice_local_white_list");
                        Map<String, String> map = c19829112bO.LIZ;
                        if (str3 == null) {
                            str3 = "";
                        }
                        ((ConcurrentHashMap) map).put("scc_cs_local_white_list_matched_rule", str3);
                        c19829112bO.LIZLLL();
                        return;
                    }
                    if (C19829512bS.LIZ.LIZ(strLIZIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("url hit allow cache:");
                        sb2.append(strLIZIZ);
                        StringBuilderCache.release(sb2);
                        ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_report_reason", "scc_cloudservice");
                        ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_cloudservice_check_delta", "0");
                        ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_cloudservice_label", "cache_white");
                        c19829112bO.LIZLLL();
                        return;
                    }
                    C962110b2E c962110b2ELIZIZ = c19829312bQ.LIZIZ(strLIZIZ);
                    if (c962110b2ELIZIZ != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("url hit user allow:");
                        sb3.append(c962110b2ELIZIZ.LIZ);
                        StringBuilderCache.release(sb3);
                        ((ConcurrentHashMap) c19829112bO.LIZ).put("scc_report_reason", "user_skip");
                        c19829112bO.LIZLLL();
                        return;
                    }
                    synchronized (c19829312bQ) {
                        if (c19829312bQ.LIZJ.containsKey(strLIZIZ)) {
                            return;
                        }
                        c19829112bO.LIZIZ();
                        c19829312bQ.LJFF.put(strLIZIZ, c19829112bO);
                        c19829312bQ.LIZIZ.schedule(new Runnable() { // from class: X.12bR
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C19829112bO c19829112bORemove = c19829312bQ.LJFF.remove(strLIZIZ);
                                if (c19829112bORemove != null) {
                                    c19829112bORemove.LIZJ("UserTimeout", false);
                                }
                            }
                        }, 5L, TimeUnit.SECONDS);
                        c19829312bQ.LIZJ.putIfAbsent(strLIZIZ, c19829312bQ.LIZIZ.submit(new Callable<C19828912bM>(strLIZIZ, str2, c19829312bQ) { // from class: X.12bL
                            public final String a;
                            public final String b;
                            public final C19829312bQ c;

                            /* JADX WARN: Removed duplicated region for block: B:29:0x00cb  */
                            /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
                            /* JADX WARN: Removed duplicated region for block: B:53:0x0158  */
                            /* JADX WARN: Removed duplicated region for block: B:56:0x0160  */
                            /* JADX WARN: Type inference failed for: r0v39, types: [X.0eVD] */
                            @Override // java.util.concurrent.Callable
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C19828912bM call() throws org.json.JSONException {
                                /*
                                    Method dump skipped, instructions count: 364
                                    To view this dump add '--comments-level debug' option
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.CallableC19828812bL.call():java.lang.Object");
                            }

                            {
                                this.a = strLIZIZ;
                                this.b = str2;
                                this.c = c19829312bQ;
                            }
                        }));
                        if (z2) {
                            c19829312bQ.LIZLLL.putIfAbsent(strLIZIZ, c19829312bQ.LIZIZ.submit(new Callable<C19828312bG>(strLIZIZ, i, c19829112bO) { // from class: X.12bJ
                                public final String a;
                                public final int b;
                                public final C19829112bO c;

                                @Override // java.util.concurrent.Callable
                                public final C19828312bG call() {
                                    C19829112bO c19829112bO2 = this.c;
                                    c19829112bO2.getClass();
                                    c19829112bO2.LJ = SystemClock.uptimeMillis();
                                    ((ConcurrentHashMap) c19829112bO2.LIZ).put("scc_cloudservice_prefetch_check_delta", GeckoXAdapter.INVALID_BUCKET_ID);
                                    ((ConcurrentHashMap) c19829112bO2.LIZ).put("scc_cloudservice_prefetch_ttnet_code", GeckoXAdapter.INVALID_BUCKET_ID);
                                    C19828412bH c19828412bH = new C19828412bH(this.a);
                                    c19828412bH.LIZJ = "GET";
                                    c19828412bH.LIZ = new HashMap();
                                    c19828412bH.LJ = this.b;
                                    C19828312bG c19828312bGLIZ = C1551150qMI.LIZ().LIZ(c19828412bH, false);
                                    C19829112bO c19829112bO3 = this.c;
                                    int i2 = c19828312bGLIZ.LIZ;
                                    c19829112bO3.getClass();
                                    long jUptimeMillis = SystemClock.uptimeMillis() - c19829112bO3.LJ;
                                    Map<String, String> map2 = c19829112bO3.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(jUptimeMillis);
                                    sb4.append("");
                                    ((ConcurrentHashMap) map2).put("scc_cloudservice_prefetch_check_delta", StringBuilderCache.release(sb4));
                                    Map<String, String> map3 = c19829112bO3.LIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append(i2);
                                    sb5.append("");
                                    ((ConcurrentHashMap) map3).put("scc_cloudservice_prefetch_ttnet_code", StringBuilderCache.release(sb5));
                                    return c19828312bGLIZ;
                                }

                                {
                                    this.a = strLIZIZ;
                                    this.b = i;
                                    this.c = c19829112bO;
                                }
                            }));
                        }
                    }
                }
            }
        }
    }
}
