package com.bytedance.android.ec.core.hybrid.prefetch;

import X.C0NHP;
import X.C0NIV;
import X.C613910Nvm;
import X.C613950Nvq;
import X.C613980Nvt;
import X.C614010Nvw;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.alog.IECHostALogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class NativePrefetchUtil {
    public static final NativePrefetchUtil INSTANCE = new NativePrefetchUtil();
    public static final ConcurrentHashMap<String, NativePrefetch> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<NativeRequestCache>> LIZIZ = new ConcurrentHashMap<>();
    public static final TransmitHandler LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final ConcurrentHashMap<String, List<String>> LJFF;
    public static final ConcurrentSkipListSet<String> LJI;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NativePrefetchUtil_<clinit>_handle");
        LIZJ = transmitHandler;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(16));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(15));
        LJFF = new ConcurrentHashMap<>();
        LJI = new ConcurrentSkipListSet<>();
    }

    public static int LIZJ(Uri uri) {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("na_prefetch_strategy");
        if (queryParameter != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter)) != null) {
            return intOrNull.intValue();
        }
        return 0;
    }

    public static boolean LJIIJJI(String str) {
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        return LIZ.containsKey(str);
    }

    public static Pair LJIIIZ(String str) {
        Uri uri;
        C613950Nvq c613950Nvq;
        if (str == null) {
            return TuplesKt.to(null, null);
        }
        try {
            Uri uri2 = Uri.parse(str);
            if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                uri = uri2;
            } else {
                uri = Uri.parse(uri2.getQueryParameter("url"));
            }
            String path = uri.getPath();
            if (path != null && path.length() != 0) {
                INSTANCE.getClass();
                Lazy lazy = LIZLLL;
                if (((Map) lazy.getValue()).containsKey(path) && (c613950Nvq = (C613950Nvq) ((Map) lazy.getValue()).get(path)) != null) {
                    Intrinsics.checkNotNull(uri2);
                    return TuplesKt.to(LJIIIIZZ(path, c613950Nvq, uri2), path);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.nat5", "gusegectag1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return TuplesKt.to(null, null);
    }

    public static C0NHP LJII(String str, String apiKey) {
        boolean z;
        NativePrefetchLepus nativePrefetchLepus;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        C0NHP c0nhp = null;
        if (!z && apiKey != null && !StringsKt__StringsKt.isBlank(apiKey)) {
            NativePrefetch nativePrefetch = LIZ.get(str);
            if ((nativePrefetch instanceof NativePrefetchLepus) && (nativePrefetchLepus = (NativePrefetchLepus) nativePrefetch) != null) {
                synchronized (nativePrefetchLepus) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                    if (c613980Nvt != null) {
                        c0nhp = c613980Nvt.LIZJ;
                    }
                }
                return c0nhp;
            }
        }
        return null;
    }

    public static void LJIIJ(String tag, String msg) {
        IECHostALogService iECHostALogService;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (iECHostALogService = iECHostService.getIECHostALogService()) != null) {
            iECHostALogService.log(4, tag, msg);
        }
    }

    public static void LJIILJJIL(String str, String str2) {
        NativePrefetchLepus nativePrefetchLepus;
        if (str != null && !StringsKt__StringsKt.isBlank(str) && str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
            NativePrefetch nativePrefetch = LIZ.get(str);
            if ((nativePrefetch instanceof NativePrefetchLepus) && (nativePrefetchLepus = (NativePrefetchLepus) nativePrefetch) != null) {
                nativePrefetchLepus.LJJIII(str2);
            }
        }
    }

    public static String LIZLLL(String str, String apiKey) {
        boolean z;
        NativePrefetchLepus nativePrefetchLepus;
        C614010Nvw c614010Nvw;
        boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (apiKey == null || StringsKt__StringsKt.isBlank(apiKey)) {
                z2 = true;
            }
            if (!z2) {
                NativePrefetch nativePrefetch = LIZ.get(str);
                if (nativePrefetch instanceof NativePrefetchLepus) {
                    nativePrefetchLepus = (NativePrefetchLepus) nativePrefetch;
                } else {
                    nativePrefetchLepus = null;
                }
                if (nativePrefetchLepus != null) {
                    synchronized (nativePrefetchLepus) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        if (nativePrefetchLepus.LJIIIZ.containsKey(apiKey)) {
                            C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                            if (c613980Nvt != null) {
                                c614010Nvw = c613980Nvt.LIZIZ;
                            } else {
                                c614010Nvw = null;
                            }
                            if (c614010Nvw != null && c614010Nvw.LIZIZ == 1) {
                                C613980Nvt c613980Nvt2 = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                                if (c613980Nvt2 != null) {
                                    c613980Nvt2.LIZIZ = null;
                                }
                                return c614010Nvw.LIZ;
                            }
                        }
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public static JSONObject LJI(String str, String apiKey) {
        boolean z;
        NativePrefetchLepus nativePrefetchLepus;
        boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        JSONObject jSONObject = null;
        if (!z) {
            if (apiKey == null || StringsKt__StringsKt.isBlank(apiKey)) {
                z2 = true;
            }
            if (!z2) {
                NativePrefetch nativePrefetch = LIZ.get(str);
                if (nativePrefetch instanceof NativePrefetchLepus) {
                    nativePrefetchLepus = (NativePrefetchLepus) nativePrefetch;
                } else {
                    nativePrefetchLepus = null;
                }
                if (nativePrefetchLepus != null) {
                    synchronized (nativePrefetchLepus) {
                        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                        if (c613980Nvt != null) {
                            jSONObject = c613980Nvt.LIZLLL;
                        }
                    }
                    return jSONObject;
                }
            }
        }
        return null;
    }

    public static HashMap LJIILL(String url, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Pair<String, String> pairLJIIIIZZ = new NativePrefetch().LJIIIIZZ(url, jSONObject, str, false, null);
        String first = pairLJIIIIZZ.getFirst();
        if (first.length() <= 0) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("ec_request_id", first);
        String second = pairLJIIIIZZ.getSecond();
        if (second != null) {
            map.put("prefetch_config_tags", second);
        }
        return map;
    }

    public static void LJ(String str, String apiKey, NativePrefetchLepus.SyncCallback callback) {
        NativePrefetchLepus nativePrefetchLepus;
        C614010Nvw c614010Nvw;
        int i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (str != null && !StringsKt__StringsKt.isBlank(str) && apiKey != null && !StringsKt__StringsKt.isBlank(apiKey)) {
            NativePrefetch nativePrefetch = LIZ.get(str);
            if ((nativePrefetch instanceof NativePrefetchLepus) && (nativePrefetchLepus = (NativePrefetchLepus) nativePrefetch) != null) {
                synchronized (nativePrefetchLepus) {
                    Intrinsics.checkNotNullParameter(apiKey, "apiKey");
                    if (nativePrefetchLepus.LJIIIZ.containsKey(apiKey)) {
                        C613980Nvt c613980Nvt = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                        if (c613980Nvt != null && (c614010Nvw = c613980Nvt.LIZIZ) != null && (i = c614010Nvw.LIZIZ) != -999) {
                            if (i != 1) {
                                if (i == 2) {
                                    callback.fail("");
                                }
                            } else {
                                callback.success(c614010Nvw.LIZ, false);
                            }
                        } else {
                            C613980Nvt c613980Nvt2 = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                            if (c613980Nvt2 != null) {
                                c613980Nvt2.LIZ = callback;
                            }
                        }
                        C613980Nvt c613980Nvt3 = (C613980Nvt) ((LinkedHashMap) nativePrefetchLepus.LJIIIZ).get(apiKey);
                        if (c613980Nvt3 != null) {
                            c613980Nvt3.LIZIZ = null;
                        }
                    }
                }
            }
        }
    }

    public static boolean LIZ(String str, boolean z, boolean z2) {
        Map<String, C0NIV> mapLIZJ;
        C0NIV c0niv;
        Integer numLJ;
        if (str == null) {
            return false;
        }
        if (z) {
            try {
                List<String> listLIZ = C613910Nvm.LIZ().LIZ();
                Uri uri = Uri.parse(str);
                if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
                    uri = Uri.parse(uri.getQueryParameter("url"));
                }
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(uri.getPath());
                if (strTakeIfNotEmpty != null) {
                    C613950Nvq c613950Nvq = (C613950Nvq) ((Map) LIZLLL.getValue()).get(strTakeIfNotEmpty);
                    if (c613950Nvq == null || !c613950Nvq.LJIIJ) {
                        if (listLIZ != null) {
                            Iterator<T> it = listLIZ.iterator();
                            while (it.hasNext()) {
                                if (StringsKt__StringsJVMKt.endsWith$default(strTakeIfNotEmpty, (String) it.next(), false, 2, null)) {
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.hy.pre3.nat5", "chinnatpre3popwhili", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
            return false;
        }
        Pair pairLJIIIZ = LJIIIZ(str);
        if (((List) pairLJIIIZ.getFirst()) != null && (!r0.isEmpty())) {
            if (z2) {
                LJI.add(str);
            }
            return true;
        }
        Lazy lazy = EcPreloadDynamicCP.LIZ;
        Object second = pairLJIIIZ.getSecond();
        if (second == null || (mapLIZJ = EcPreloadDynamicCP.LIZIZ().LIZJ()) == null || (c0niv = mapLIZJ.get(second)) == null || (numLJ = c0niv.LJ()) == null || numLJ.intValue() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIIIZZ(java.lang.String r15, X.C613950Nvq r16, android.net.Uri r17) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LJIIIIZZ(java.lang.String, X.0Nvq, android.net.Uri):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONObject LJFF(java.lang.String r7, java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            r6 = 0
            r3 = 1
            if (r8 == 0) goto L2c
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            if (r0 != 0) goto L2c
            r0 = 0
        Lb:
            r5 = 0
            if (r0 != 0) goto Lc1
            if (r9 == 0) goto L2a
            boolean r0 = kotlin.text.StringsKt.isBlank(r9)
            if (r0 != 0) goto L2a
            r0 = 0
        L17:
            if (r0 != 0) goto Lc1
            if (r10 == 0) goto L2e
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch> r0 = com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LIZ
            java.lang.Object r0 = r0.get(r8)
            com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch r0 = (com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch) r0
            if (r0 == 0) goto L29
            org.json.JSONObject r5 = r0.LJFF(r9)
        L29:
            return r5
        L2a:
            r0 = 1
            goto L17
        L2c:
            r0 = 1
            goto Lb
        L2e:
            if (r7 == 0) goto L3a
            boolean r0 = kotlin.text.StringsKt.isBlank(r7)
            if (r0 != 0) goto L3a
            r0 = 0
        L37:
            if (r0 != 0) goto Lc1
            goto L3c
        L3a:
            r0 = 1
            goto L37
        L3c:
            com.google.gson.Gson r2 = com.bytedance.android.ec.core.utils.GsonHelper.get()     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil r0 = com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.INSTANCE     // Catch: java.lang.Throwable -> L8f
            r0.getClass()     // Catch: java.lang.Throwable -> L8f
            kotlin.Lazy r0 = com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LJ     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L8f
            com.google.gson.JsonObject r1 = (com.google.gson.JsonObject) r1     // Catch: java.lang.Throwable -> L8f
            java.lang.Class<com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig> r0 = com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig.class
            java.lang.Object r0 = r2.fromJson(r1, r0)     // Catch: java.lang.Throwable -> L8f
            com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig r0 = (com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchConfig) r0     // Catch: java.lang.Throwable -> L8f
            java.util.List r0 = r0.getRules()     // Catch: java.lang.Throwable -> L8f
            if (r0 == 0) goto L81
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L8f
        L5f:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L8f
            if (r0 == 0) goto L7f
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L8f
            r0 = r1
            com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule r0 = (com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule) r0     // Catch: java.lang.Throwable -> L8f
            java.lang.String r0 = r0.getBizTag()     // Catch: java.lang.Throwable -> L8f
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)     // Catch: java.lang.Throwable -> L8f
            if (r0 == 0) goto L5f
        L76:
            com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule r1 = (com.bytedance.android.ec.core.hybrid.model.TabKitDeeplinkPrefetchRule) r1     // Catch: java.lang.Throwable -> L8f
            if (r1 == 0) goto L81
            int r0 = r1.getStrategy()     // Catch: java.lang.Throwable -> L8f
            goto L82
        L7f:
            r1 = r5
            goto L76
        L81:
            r0 = 0
        L82:
            r0 = r0 & 2
            if (r0 > 0) goto L87
            r3 = 0
        L87:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> L8f
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L8f
            goto La2
        L8f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.hy.pre3.nat5"
            java.lang.String r0 = "enaboo1pre3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        La2:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto La9
            r1 = r5
        La9:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto Lb1
            boolean r6 = r1.booleanValue()
        Lb1:
            if (r6 == 0) goto Lc1
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch> r0 = com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LIZ
            java.lang.Object r0 = r0.get(r8)
            com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch r0 = (com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch) r0
            if (r0 == 0) goto Lc1
            org.json.JSONObject r5 = r0.LJFF(r9)
        Lc1:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LJFF(java.lang.String, java.lang.String, java.lang.String, boolean):org.json.JSONObject");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIL(java.lang.String r6, org.json.JSONObject r7, java.lang.String r8, boolean r9, boolean r10, boolean r11, org.json.JSONObject r12) {
        /*
            r6 = r6
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.Lazy r0 = com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP.LIZ
            int r0 = r6.length()
            r4 = 0
            r2 = 1
            if (r0 != 0) goto L4c
            r0 = 1
        L11:
            if (r0 != 0) goto L4a
            java.lang.String r1 = com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP.LIZJ(r6)
            if (r1 == 0) goto L48
            int r0 = r1.length()
            if (r0 == 0) goto L48
            r0 = 0
        L20:
            if (r0 != 0) goto L4a
            X.0NIW r0 = com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP.LIZIZ()
            java.util.Map r0 = r0.LIZJ()
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.get(r1)
            X.0NIV r0 = (X.C0NIV) r0
            if (r0 == 0) goto L4a
            java.lang.Integer r0 = r0.LJFF()
            if (r0 == 0) goto L4a
            int r0 = r0.intValue()
            if (r0 != r2) goto L4a
            r0 = 1
        L41:
            if (r0 == 0) goto L4e
            java.lang.String r0 = com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP.LIZ(r6)
            return r0
        L48:
            r0 = 1
            goto L20
        L4a:
            r0 = 0
            goto L41
        L4c:
            r0 = 0
            goto L11
        L4e:
            java.util.concurrent.ConcurrentSkipListSet<java.lang.String> r1 = com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LJI
            boolean r0 = r1.contains(r6)
            if (r0 == 0) goto L8b
            r1.remove(r6)
            r0 = 1
        L5a:
            if (r0 == 0) goto Ld1
            if (r10 == 0) goto L85
            com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus r5 = new com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchLepus
            r5.<init>()
        L63:
            r5.LJII = r9
            r8 = r8
            r10 = r12
            r7 = r7
            r9 = r11
            kotlin.Pair r0 = r5.LJIIIIZZ(r6, r7, r8, r9, r10)
            java.lang.Object r3 = r0.getFirst()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r0.getSecond()
            java.lang.String r2 = (java.lang.String) r2
            int r0 = r3.length()
            if (r0 <= 0) goto L83
            r0 = 1
        L80:
            if (r0 == 0) goto Ld1
            goto L90
        L83:
            r0 = 0
            goto L80
        L85:
            com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch r5 = new com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetch
            r5.<init>()
            goto L63
        L8b:
            boolean r0 = LIZ(r6, r4, r4)
            goto L5a
        L90:
            android.net.Uri r0 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> Lbc
            android.net.Uri$Builder r1 = r0.buildUpon()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "ec_request_id"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r0, r3)     // Catch: java.lang.Throwable -> Lbc
            if (r2 == 0) goto La6
            int r0 = r2.length()     // Catch: java.lang.Throwable -> Lbc
            if (r0 != 0) goto La7
        La6:
            r4 = 1
        La7:
            if (r4 != 0) goto Lae
            java.lang.String r0 = "prefetch_config_tags"
            r1.appendQueryParameter(r0, r2)     // Catch: java.lang.Throwable -> Lbc
        Lae:
            android.net.Uri r0 = r1.build()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = r0.toString()     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> Lbc
            goto Ld0
        Lbc:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.hy.pre3.nat5"
            java.lang.String r0 = "innpre3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            goto Ld1
        Ld0:
            r6 = r1
        Ld1:
            java.lang.String r0 = com.bytedance.android.ec.core.hybrid.prefetch.EcPreloadDynamicCP.LIZ(r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.hybrid.prefetch.NativePrefetchUtil.LJIIL(java.lang.String, org.json.JSONObject, java.lang.String, boolean, boolean, boolean, org.json.JSONObject):java.lang.String");
    }
}
