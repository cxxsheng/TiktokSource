package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0jJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280630jJy implements InterfaceC1280580jJt {
    public static final Map<String, String> LIZJ = new LinkedHashMap();
    public static String LIZLLL;
    public final SharedPreferences LIZ;
    public final Map<URI, Set<SerializableHttpCookie>> LIZIZ = new LinkedHashMap();

    public final synchronized void LJ() {
        Map<URI, Set<SerializableHttpCookie>> map;
        Map<URI, Set<SerializableHttpCookie>> map2 = this.LIZIZ;
        if (map2 != null && !map2.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
                if (entry != null) {
                    URI uri = (URI) entry.getKey();
                    if (uri.getScheme() != null && uri.getScheme().equals("https")) {
                        linkedHashMap.put((URI) entry.getKey(), (Set) entry.getValue());
                    }
                }
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (entry2 != null) {
                    URI uri2 = (URI) entry2.getKey();
                    Set<SerializableHttpCookie> set = (Set) entry2.getValue();
                    try {
                        URI uri3 = new URI(uri2.toString().replace("https:", "http:"));
                        Set<SerializableHttpCookie> set2 = (Set) ((LinkedHashMap) this.LIZIZ).get(uri3);
                        if (set2 != null && !set2.isEmpty()) {
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            for (SerializableHttpCookie serializableHttpCookie : set2) {
                                boolean z = false;
                                for (SerializableHttpCookie serializableHttpCookie2 : set) {
                                    if (serializableHttpCookie != null && serializableHttpCookie2 != null && serializableHttpCookie.getHttpCookie().equals(serializableHttpCookie2.getHttpCookie()) && serializableHttpCookie2.getWhenCreated().longValue() >= serializableHttpCookie.getWhenCreated().longValue()) {
                                        linkedHashSet.add(serializableHttpCookie2);
                                        z = true;
                                    }
                                }
                                if (!z) {
                                    linkedHashSet.add(serializableHttpCookie);
                                }
                            }
                            for (SerializableHttpCookie serializableHttpCookie3 : set) {
                                if (!linkedHashSet.contains(serializableHttpCookie3)) {
                                    linkedHashSet.add(serializableHttpCookie3);
                                }
                            }
                            this.LIZIZ.remove(uri2);
                            this.LIZIZ.put(uri3, linkedHashSet);
                        } else {
                            this.LIZIZ.remove(uri2);
                            this.LIZIZ.put(uri3, set);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.PersistentCookieStore", "tryMvHttpsCookies2HttpCookie", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
            try {
                map = this.LIZIZ;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.fr.bas.n.ht.im.PersistentCookieStore", "tryMvHttpsCookies2HttpCookie", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            if (map != null && !map.isEmpty()) {
                SharedPreferences.Editor editorEdit = this.LIZ.edit();
                editorEdit.clear();
                for (Map.Entry entry3 : ((LinkedHashMap) this.LIZIZ).entrySet()) {
                    URI uri4 = (URI) entry3.getKey();
                    for (SerializableHttpCookie serializableHttpCookie4 : (Set) entry3.getValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(uri4.toString());
                        sb.append("|");
                        sb.append(serializableHttpCookie4.getHttpCookie().f);
                        String strRelease = StringBuilderCache.release(sb);
                        String strEncode = serializableHttpCookie4.encode();
                        if (serializableHttpCookie4.getHttpCookie().e > 0) {
                            editorEdit.putString(strRelease, strEncode);
                        } else {
                            LIZJ.put(strRelease, strEncode);
                        }
                    }
                }
                SharedPrefsEditorCompat.apply(editorEdit);
            }
        }
    }

    @Override // X.InterfaceC1280580jJt
    public final synchronized List<C1280640jJz> get(URI uri) {
        return LIZIZ(uri);
    }

    public C1280630jJy(Context context) {
        String str = LIZLLL;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str == null ? "cookieStore" : str, 4);
        this.LIZ = sharedPreferences;
        LIZJ(sharedPreferences.getAll(), true);
        LIZJ(LIZJ, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1280640jJz> LIZIZ(java.net.URI r11) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280630jJy.LIZIZ(java.net.URI):java.util.List");
    }

    public final void LIZLLL(URI uri, SerializableHttpCookie serializableHttpCookie) throws IOException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.toString());
        sb.append("|");
        sb.append(serializableHttpCookie.getHttpCookie().f);
        String strRelease = StringBuilderCache.release(sb);
        String strEncode = serializableHttpCookie.encode();
        if (serializableHttpCookie.getHttpCookie().e > 0) {
            SharedPreferences.Editor editorEdit = this.LIZ.edit();
            editorEdit.putString(strRelease, strEncode);
            editorEdit.apply();
            return;
        }
        LIZJ.put(strRelease, strEncode);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[Catch: all -> 0x0057, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000e, B:8:0x0013, B:11:0x001d, B:13:0x0024, B:14:0x002f, B:18:0x0045, B:19:0x004f, B:17:0x0041), top: B:25:0x0001, inners: #1 }] */
    @Override // X.InterfaceC1280580jJt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZ(X.C1280640jJz r6, java.net.URI r7) {
        /*
            r5 = this;
            monitor-enter(r5)
            java.lang.String r4 = r6.d     // Catch: java.lang.Throwable -> L57
            if (r4 == 0) goto L2f
            r0 = 0
            char r1 = r4.charAt(r0)     // Catch: java.lang.Throwable -> L57
            r0 = 46
            if (r1 != r0) goto L13
            r0 = 1
            java.lang.String r4 = r4.substring(r0)     // Catch: java.lang.Throwable -> L57
        L13:
            java.net.URI r3 = new java.net.URI     // Catch: java.net.URISyntaxException -> L23 java.lang.Throwable -> L57
            java.lang.String r2 = "http"
            java.lang.String r1 = r6.g     // Catch: java.net.URISyntaxException -> L23 java.lang.Throwable -> L57
            if (r1 != 0) goto L1d
            java.lang.String r1 = "/"
        L1d:
            r0 = 0
            r3.<init>(r2, r4, r1, r0)     // Catch: java.net.URISyntaxException -> L23 java.lang.Throwable -> L57
            r7 = r3
            goto L2f
        L23:
            r4 = move-exception
            java.lang.String r3 = "java/net/URISyntaxException"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.fr.bas.n.ht.im.PersistentCookieStore"
            java.lang.String r0 = "cookieUri"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)     // Catch: java.lang.Throwable -> L57
        L2f:
            java.util.Map<java.net.URI, java.util.Set<com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie>> r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L57
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L57
            java.lang.Object r2 = r0.get(r7)     // Catch: java.lang.Throwable -> L57
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.Throwable -> L57
            com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie r1 = new com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie     // Catch: java.lang.Throwable -> L57
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L57
            if (r2 != 0) goto L41
            goto L45
        L41:
            r2.remove(r1)     // Catch: java.lang.Throwable -> L57
            goto L4f
        L45:
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L57
            r2.<init>()     // Catch: java.lang.Throwable -> L57
            java.util.Map<java.net.URI, java.util.Set<com.bytedance.frameworks.baselib.network.http.impl.SerializableHttpCookie>> r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L57
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L57
        L4f:
            r2.add(r1)     // Catch: java.lang.Throwable -> L57
            r5.LIZLLL(r7, r1)     // Catch: java.lang.Throwable -> L57
            monitor-exit(r5)
            return
        L57:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1280630jJy.LIZ(X.0jJz, java.net.URI):void");
    }

    public final synchronized void LIZJ(Map<String, ?> map, boolean z) {
        if (map != null) {
            if (!map.isEmpty()) {
                try {
                    for (Map.Entry<String, ?> entry : map.entrySet()) {
                        try {
                            URI uri = new URI(entry.getKey().split("\\|", 2)[0]);
                            SerializableHttpCookie serializableHttpCookieDecode = SerializableHttpCookie.decode((String) entry.getValue());
                            Set<SerializableHttpCookie> hashSet = this.LIZIZ.get(uri);
                            if (hashSet == null) {
                                hashSet = new HashSet<>();
                                this.LIZIZ.put(uri, hashSet);
                            }
                            if (serializableHttpCookieDecode != null) {
                                hashSet.add(serializableHttpCookieDecode);
                            }
                        } catch (URISyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.ht.im.PersistentCookieStore", "loadAllFromPersistence", "java/net/URISyntaxException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                    if (z) {
                        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0IT1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    this.a.LJ();
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.PersistentCookieStore$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                            }
                        });
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.im.PersistentCookieStore", "loadAllFromPersistence", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        }
    }
}
