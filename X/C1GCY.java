package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ManifestUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GCY, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCY {
    public static Keva LIZ;
    public static Keva LIZIZ;
    public static long LIZLLL;
    public static final Gson LIZJ = GsonUtils.LIZIZ();
    public static final AtomicBoolean LJ = new AtomicBoolean(false);

    @JvmStatic
    public static final void LIZLLL() {
        Lazy<Settings> lazy = Settings.LJJIII;
        if (C19869612hv.LIZ().LJII() && LJ.compareAndSet(false, true)) {
            Keva repo = Keva.getRepo("pia_cache_index_repo");
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(\"pia_cache_index_repo\")");
            LIZ = repo;
            Keva repo2 = Keva.getRepo("pia_cache_content_repo");
            Intrinsics.checkNotNullExpressionValue(repo2, "getRepo(\"pia_cache_content_repo\")");
            LIZIZ = repo2;
            C1GBK.LJI(6, "[PIACacheManager]: Finish Init PIA Cache Pool.", null);
        }
    }

    @JvmStatic
    public static final Keva LIZIZ(Uri uri) {
        String strLJ;
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII() || uri == null || (strLJ = C029N.LJ(uri, null)) == null || strLJ.length() == 0) {
            return null;
        }
        return LIZJ(strLJ);
    }

    public static void LJIILIIL(String str) {
        Keva keva = LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indexRepo");
            keva = null;
        }
        keva.erase(str);
        Keva keva3 = LIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indexRepo");
        } else {
            keva2 = keva3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_extraVary");
        keva2.erase(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final Keva LIZJ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII() || !LJ.get()) {
            return null;
        }
        Keva keva = LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indexRepo");
            keva = null;
        }
        if (keva.contains(url)) {
            Keva keva2 = LIZ;
            if (keva2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indexRepo");
                keva2 = null;
            }
            String uuid = keva2.getString(url, "");
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            if (uuid.length() > 0) {
                return Keva.getRepo(uuid);
            }
        }
        return null;
    }

    @JvmStatic
    public static final C2332621GCj LJII(JsonObject jsonObject) {
        Object objCreateFailure;
        if (jsonObject == null) {
            return null;
        }
        try {
            objCreateFailure = (C2332621GCj) GsonUtils.LIZIZ().fromJson(jsonObject.getAsJsonObject("cache").toString(), C2332621GCj.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ca.PIACacheManager", "parseHeadersFromManifest", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C2332621GCj c2332621GCj = (C2332621GCj) objCreateFailure;
        if (c2332621GCj == null || TextUtils.isEmpty(c2332621GCj.LJ())) {
            return null;
        }
        return c2332621GCj;
    }

    @JvmStatic
    public static final String LJIIIZ(String normalizeUrl) {
        Intrinsics.checkNotNullParameter(normalizeUrl, "normalizeUrl");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII() || !LJ.get()) {
            return null;
        }
        Keva keva = LIZIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
            keva = null;
        }
        if (!keva.contains(normalizeUrl)) {
            return null;
        }
        Keva keva2 = LIZIZ;
        if (keva2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
            keva2 = null;
        }
        String string = keva2.getString(normalizeUrl, "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return string;
    }

    public static void LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PIACacheManager] Remove ALL Cache. (URL: ");
        sb.append(str);
        sb.append(')');
        C1GBK.LJI(6, StringBuilderCache.release(sb), null);
        Keva kevaLIZJ = LIZJ(str);
        if (kevaLIZJ != null) {
            Map<String, ?> all = kevaLIZJ.getAll();
            Intrinsics.checkNotNull(all, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, *>");
            Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
            while (it.hasNext()) {
                LIZ(kevaLIZJ, it.next().getKey());
            }
            kevaLIZJ.clear();
        }
        LJIILIIL(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[PHI: r5
      0x00ab: PHI (r5v5 X.1GDO) = (r5v3 X.1GDO), (r5v2 X.1GDO) binds: [B:41:0x00a9, B:37:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1GDO LJIIIIZZ(android.net.Uri r8) {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.Lazy<com.bytedance.pia.core.setting.Settings> r0 = com.bytedance.pia.core.setting.Settings.LJJIII
            com.bytedance.pia.core.setting.Settings r0 = X.C19869612hv.LIZ()
            boolean r0 = r0.LJII()
            r3 = 0
            if (r0 != 0) goto L13
            return r3
        L13:
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C1GCY.LJ
            boolean r0 = r0.get()
            if (r0 != 0) goto L1c
            return r3
        L1c:
            long r4 = X.C1GCY.LIZLLL
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L32
            long r4 = java.lang.System.currentTimeMillis()
            long r0 = X.C1GCY.LIZLLL
            long r4 = r4 - r0
            r1 = 60000(0xea60, double:2.9644E-319)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L3d
        L32:
            android.os.Handler r4 = com.bytedance.pia.core.utils.ThreadUtil.LIZ()
            X.1GCZ r2 = new java.lang.Runnable() { // from class: X.1GCZ
                public com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable _d_p;

                static {
                    /*
                        X.1GCZ r0 = new X.1GCZ
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.1GCZ) X.1GCZ.a X.1GCZ
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1GCZ.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1GCZ.<init>():void");
                }

                @Override // java.lang.Runnable
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 272
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1GCZ.run():void");
                }
            }
            r0 = 5000(0x1388, double:2.4703E-320)
            r4.postDelayed(r2, r0)
        L3d:
            java.lang.String r7 = X.C029N.LJ(r8, r3)
            if (r7 != 0) goto L44
            return r3
        L44:
            com.bytedance.keva.Keva r6 = LIZJ(r7)
            r2 = 6
            r4 = 41
            if (r6 == 0) goto Ld5
            com.bytedance.keva.Keva r5 = X.C1GCY.LIZ
            if (r5 != 0) goto L57
            java.lang.String r0 = "indexRepo"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r3
        L57:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            java.lang.String r0 = "_extraVary"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String[] r0 = r5.getStringArray(r0, r3)
            if (r0 == 0) goto Ld2
            java.util.List r5 = kotlin.collections.ArraysKt.toList(r0)
            if (r5 == 0) goto Ld2
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Ld2
            java.lang.String r1 = X.C029N.LJ(r8, r5)
            if (r1 == 0) goto Ld2
            int r0 = r1.length()
            if (r0 == 0) goto Ld2
            boolean r0 = LJI(r6, r1)
            if (r0 == 0) goto Ld2
            com.google.gson.Gson r0 = com.bytedance.pia.core.utils.GsonUtils.LIZIZ()
            java.lang.String r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r0, r5)
        L93:
            X.1GDO r5 = LJIIJJI(r6, r1, r0)
            if (r5 == 0) goto L9f
            boolean r0 = X.C2332681GCp.LIZ(r5)
            if (r0 != 0) goto Lab
        L9f:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r7)
            if (r0 != 0) goto La9
            X.1GDO r5 = LJIIJJI(r6, r7, r3)
        La9:
            if (r5 == 0) goto Ld5
        Lab:
            boolean r0 = X.C2332681GCp.LIZ(r5)
            if (r0 == 0) goto Ld5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[PIACacheManager][Query] Find Matched PIA Cache. (URL = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", CacheConfig = "
            r1.append(r0)
            X.1GCj r0 = r5.LIZJ
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1GBK.LJI(r2, r0, r3)
            return r5
        Ld2:
            r1 = r7
            r0 = r3
            goto L93
        Ld5:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[PIACacheManager][Query] Find No Matched PIA Cache. (URL = "
            r1.append(r0)
            r1.append(r8)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1GBK.LJI(r2, r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GCY.LJIIIIZZ(android.net.Uri):X.1GDO");
    }

    public static boolean LJI(Keva keva, String str) {
        if (keva.contains(str)) {
            Keva keva2 = LIZIZ;
            if (keva2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
                keva2 = null;
            }
            if (keva2.contains(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJ(String str, List list) {
        Keva keva = LIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("indexRepo");
            keva = null;
        }
        keva.storeString(str, UUID.randomUUID().toString());
        if (list != null) {
            Keva keva3 = LIZ;
            if (keva3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("indexRepo");
            } else {
                keva2 = keva3;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_extraVary");
            keva2.storeStringArray(StringBuilderCache.release(sb), (String[]) list.toArray(new String[0]));
        }
    }

    @JvmStatic
    public static final boolean LIZ(Keva configRepo, String normalizeUrl) {
        Intrinsics.checkNotNullParameter(normalizeUrl, "normalizeUrl");
        Intrinsics.checkNotNullParameter(configRepo, "configRepo");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII() || !LJ.get() || !LJI(configRepo, normalizeUrl)) {
            return false;
        }
        configRepo.erase(normalizeUrl);
        Keva keva = LIZIZ;
        Keva keva2 = null;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
            keva = null;
        }
        keva.erase(normalizeUrl);
        Keva keva3 = LIZIZ;
        if (keva3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
        } else {
            keva2 = keva3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(normalizeUrl);
        sb.append("_headers");
        keva2.erase(StringBuilderCache.release(sb));
        return true;
    }

    @JvmStatic
    public static final C2332621GCj LJIIJ(Keva keva, String normalizeUrl) {
        Object objFromJson;
        JsonObject jsonObject;
        String string;
        Intrinsics.checkNotNullParameter(normalizeUrl, "normalizeUrl");
        Lazy<Settings> lazy = Settings.LJJIII;
        Object obj = null;
        if (!C19869612hv.LIZ().LJII() || !LJ.get()) {
            return null;
        }
        Keva keva2 = LIZIZ;
        if (keva2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
            keva2 = null;
        }
        if (!keva2.contains(normalizeUrl)) {
            return null;
        }
        if (keva != null) {
            if (!keva.contains(normalizeUrl) || (string = keva.getString(normalizeUrl, "")) == null || string.length() == 0) {
                return null;
            }
            try {
                objFromJson = (C2332621GCj) LIZJ.fromJson(string, C2332621GCj.class);
                Result.m1866constructorimpl(objFromJson);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ca.PIACacheManager", "queryHeaders", "java/lang/Throwable", ProfileManager.VERSION);
                objFromJson = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objFromJson);
            }
            if (!Result.m1872isFailureimpl(objFromJson)) {
                obj = objFromJson;
            }
        } else {
            Keva keva3 = LIZIZ;
            if (keva3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
                keva3 = null;
            }
            new StringBuilder();
            try {
                JsonElement jsonElement = GsonUtils.LIZIZ.parse(keva3.getString(O.C(normalizeUrl, "_headers"), ""));
                if ((jsonElement instanceof JsonObject) && (jsonObject = (JsonObject) jsonElement) != null) {
                    objFromJson = LIZJ.fromJson((JsonElement) jsonObject, (Class<Object>) C2332621GCj.class);
                    obj = Unit.INSTANCE;
                } else {
                    objFromJson = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                Result.m1866constructorimpl(obj);
                obj = objFromJson;
            } catch (Throwable th3) {
                th = th3;
                obj = objFromJson;
                CatcherTrace.reportThrowable(th, "c.b.pi.co.ca.PIACacheManager", "queryHeaders", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return (C2332621GCj) obj;
            }
        }
        return (C2332621GCj) obj;
    }

    @JvmStatic
    public static final C1GDO LJIIJJI(Keva configRepo, String normalizeUrl, String str) {
        C2332621GCj c2332621GCjLJIIJ;
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(normalizeUrl, "normalizeUrl");
        Intrinsics.checkNotNullParameter(configRepo, "configRepo");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII() || !LJ.get() || !LJI(configRepo, normalizeUrl) || (c2332621GCjLJIIJ = LJIIJ(configRepo, normalizeUrl)) == null || (strLJIIIZ = LJIIIZ(normalizeUrl)) == null) {
            return null;
        }
        return new C1GDO(normalizeUrl, strLJIIIZ, c2332621GCjLJIIJ, str);
    }

    public static void LJFF(Uri uri, C1GDV c1gdv, boolean z) {
        Keva kevaLIZIZ;
        if (c1gdv != null && (kevaLIZIZ = LIZIZ(uri)) != null && LJI(kevaLIZIZ, c1gdv.LIZJ())) {
            c1gdv.LIZIZ().LJI(Boolean.valueOf(z));
            LJIILL(c1gdv.LIZJ(), c1gdv.LIZIZ().LJII(), c1gdv.LIZ(), kevaLIZIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PIACacheManager] Finish Cache Mark. (URL: ");
            sb.append(c1gdv.LIZJ());
            sb.append(", CacheConfig: ");
            sb.append(c1gdv.LIZIZ());
            sb.append(')');
            C1GBK.LJI(6, StringBuilderCache.release(sb), null);
        }
    }

    @JvmStatic
    public static final void LJIILLIIL(final Uri uri, final C1GDV c1gdv, final JsonObject jsonObject, final String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Lazy<Settings> lazy = Settings.LJJIII;
        if (!C19869612hv.LIZ().LJII() || !LJ.get()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PIACacheManager] Begin to Validate Cache. (URL: ");
        sb.append(uri);
        sb.append(')');
        C1GBK.LJI(6, StringBuilderCache.release(sb), null);
        ThreadUtil.LIZJ(new Runnable() { // from class: X.1GCe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                String strLJ;
                String asString;
                C1GDV c1gdvLJIIJJI;
                C2332621GCj c2332621GCjLIZIZ;
                String strLJ2;
                String str2 = str;
                Uri uri2 = uri;
                JsonObject jsonObjectLIZJ = jsonObject;
                C1GDV c1gdv2 = c1gdv;
                if (str2 != null) {
                    try {
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pi.co.ca.PIACacheManager$update$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (str2.length() == 0 || (strLJ = C029N.LJ(uri2, null)) == null) {
                        return;
                    }
                    if ((jsonObjectLIZJ == null && (jsonObjectLIZJ = ManifestUtils.LIZJ(str2)) == null) || (asString = jsonObjectLIZJ.get("version").getAsString()) == null) {
                        return;
                    }
                    Keva kevaLIZJ = C1GCY.LIZJ(strLJ);
                    if (kevaLIZJ != null && (((c1gdvLJIIJJI = C1GCY.LJIIJJI(kevaLIZJ, strLJ, null)) != null || (c1gdvLJIIJJI = c1gdv2) != null) && (c2332621GCjLIZIZ = c1gdvLJIIJJI.LIZIZ()) != null && (strLJ2 = c2332621GCjLIZIZ.LJ()) != null)) {
                        if (Intrinsics.areEqual(strLJ2, asString)) {
                            C1GCY.LJFF(uri2, c1gdv2, false);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[PIACacheManager] No Need to validate Cache Finish. (URL: ");
                            sb2.append(uri2);
                            sb2.append(')');
                            C1GBK.LJI(6, StringBuilderCache.release(sb2), null);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } else {
                            C1GCY.LJIIL(strLJ);
                            boolean zLJIILJJIL = C1GCY.LJIILJJIL(uri2, str2, jsonObjectLIZJ, null);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[PIACacheManager] Validate Cache Finish. (URL: ");
                            sb3.append(uri2);
                            sb3.append(" , isUpdate: ");
                            sb3.append(zLJIILJJIL);
                            sb3.append(')');
                            C1GBK.LJI(6, StringBuilderCache.release(sb3), null);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                    } else {
                        boolean zLJIILJJIL2 = C1GCY.LJIILJJIL(uri2, str2, jsonObjectLIZJ, null);
                        StringBuilder sb32 = StringBuilderCache.get();
                        sb32.append("[PIACacheManager] Validate Cache Finish. (URL: ");
                        sb32.append(uri2);
                        sb32.append(" , isUpdate: ");
                        sb32.append(zLJIILJJIL2);
                        sb32.append(')');
                        C1GBK.LJI(6, StringBuilderCache.release(sb32), null);
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Uri uri3 = uri;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("[PIACacheManager] Validate Cache Exception. (URL: ");
                        sb4.append(uri3);
                        sb4.append(" , Error: ");
                        sb4.append(thM1869exceptionOrNullimpl);
                        sb4.append(')');
                        C1GBK.LIZLLL(6, StringBuilderCache.release(sb4), null);
                    }
                }
            }
        });
    }

    public static void LJIILL(String str, JsonObject jsonObject, String str2, Keva keva) {
        Keva keva2 = LIZIZ;
        if (keva2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
            keva2 = null;
        }
        synchronized (keva2) {
            keva.storeString(str, jsonObject.toString());
            Keva keva3 = LIZIZ;
            if (keva3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
                keva3 = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_headers");
            keva3.storeString(StringBuilderCache.release(sb), jsonObject.toString());
            Keva keva4 = LIZIZ;
            if (keva4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentRepo");
                keva4 = null;
            }
            keva4.storeString(str, str2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[PIACacheManager] Save Cache Success. (URL = ");
            sb2.append(str);
            sb2.append(", CacheConfig: ");
            sb2.append(jsonObject);
            sb2.append(')');
            C1GBK.LJI(6, StringBuilderCache.release(sb2), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIILJJIL(android.net.Uri r9, java.lang.String r10, com.google.gson.JsonObject r11, java.util.List<java.lang.String> r12) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GCY.LJIILJJIL(android.net.Uri, java.lang.String, com.google.gson.JsonObject, java.util.List):boolean");
    }
}
