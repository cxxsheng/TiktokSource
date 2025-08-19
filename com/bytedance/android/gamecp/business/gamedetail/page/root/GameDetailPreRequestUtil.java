package com.bytedance.android.gamecp.business.gamedetail.page.root;

import O.O;
import X.C120I;
import X.C1294360jg7;
import X.C1294400jgB;
import X.C19619511ig;
import X.C19633411kv;
import X.C19643411mX;
import X.C930340aCz;
import X.C930350aD0;
import X.InterfaceC19606911ge;
import X.InterfaceC19633611kx;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.cache.LruCache;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.InputStream;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS47S2200000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDetailPreRequestUtil {
    public static boolean LIZ;
    public static Disposable LIZIZ;
    public static C1294360jg7 LJFF;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static boolean LJIIJ;
    public static final Object LIZJ = new Object();
    public static final LruCache<String, C19633411kv> LIZLLL = new LruCache<>(10);
    public static final Object LJ = new Object();
    public static final int LJI = 5;
    public static long LJIIJJI = 86400000;
    public static final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(5));

    public static void LIZIZ() {
        try {
            LIZ = false;
            Disposable disposable = LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZIZ = null;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "closeFetchUserPortrait", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LJIIIIZZ() {
        synchronized (LJ) {
            try {
                if (LJFF == null) {
                    File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(HostProxy.getHostService().getHostContext().getAppContext()), "gameCPDetailCache");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    LJFF = C1294360jg7.LJIIL(file);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "indis3ca", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    public static void LJIIIZ(String str) {
        GameCPLogger.LIZJ("GameDetailPreRequest", String.valueOf(str));
    }

    public static C19633411kv LJII(String str) {
        C19633411kv c19633411kvLIZ;
        synchronized (LIZJ) {
            c19633411kvLIZ = LIZ(LIZLLL.LIZIZ(str));
        }
        return c19633411kvLIZ;
    }

    public static String LJIJ(Object obj) {
        String string;
        if (obj != null && (string = obj.toString()) != null) {
            if (string.length() > 50) {
                String strSubstring = string.substring(0, 50);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return string;
        }
        return "";
    }

    public static C19633411kv LIZ(C19633411kv c19633411kv) {
        if (c19633411kv != null) {
            try {
                if (System.currentTimeMillis() - c19633411kv.LIZIZ <= LJIIJJI) {
                    return c19633411kv;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "chcad", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return null;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return null;
    }

    public static String LJ(C19619511ig c19619511ig) {
        int i = c19619511ig.LJIIJ;
        String str = c19619511ig.LIZ;
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        String str2 = "";
        if (currentUserId == null) {
            currentUserId = "";
        }
        String strValueOf = String.valueOf(HostProxy.getHostService().getHostContext().getVersionCode());
        String str3 = c19619511ig.LJJIJLIJ;
        if (str3 != null) {
            str2 = str3;
        }
        if (UtilsKt.LIZIZ(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('_');
            sb.append(i);
            sb.append('_');
            sb.append(str);
            sb.append('_');
            sb.append(currentUserId);
            sb.append('_');
            sb.append(strValueOf);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('_');
        sb2.append(str);
        sb2.append('_');
        sb2.append(currentUserId);
        sb2.append('_');
        sb2.append(strValueOf);
        return StringBuilderCache.release(sb2);
    }

    public static C19633411kv LJI(String str) {
        InputStream inputStream;
        byte[] bytes;
        synchronized (LJ) {
            LJIIIIZZ();
            try {
                C1294360jg7 c1294360jg7 = LJFF;
                if (c1294360jg7 != null) {
                    C1294400jgB c1294400jgBLJI = c1294360jg7.LJI(str);
                    if (c1294400jgBLJI != null && (inputStream = c1294400jgBLJI.a[0]) != null && (bytes = ByteStreamsKt.readBytes(inputStream)) != null) {
                        byte[] bytes2 = str.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                        int length = bytes.length;
                        for (int i = 0; i < length; i++) {
                            bytes[i] = (byte) (bytes[i] ^ bytes2[i % bytes2.length]);
                        }
                        return LIZ(LJIIJ(new String(bytes, Charsets.UTF_8)));
                    }
                } else {
                    c1294360jg7 = null;
                }
                Result.m1866constructorimpl(c1294360jg7);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "gdis3ca", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return null;
        }
    }

    public static C19633411kv LJIIJ(String str) {
        try {
            if (UtilsKt.LIZIZ(str)) {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                long j = JSONObjectProtectorUtils.getLong(jSONObject, "time");
                String strOptString = jSONObject.optString("video_id");
                String strOptString2 = jSONObject.optString("room_id");
                String strOptString3 = jSONObject.optString("data_from");
                Intrinsics.checkNotNull(str);
                return new C19633411kv(str, strOptString, strOptString2, strOptString3, j, jSONObject2);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "pacad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static String LJFF(C19619511ig c19619511ig) {
        String str;
        int i = c19619511ig.LJIIJ;
        String str2 = c19619511ig.LIZ;
        String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
        String str3 = "";
        if (currentUserId == null) {
            currentUserId = "";
        }
        String strValueOf = String.valueOf(HostProxy.getHostService().getHostContext().getVersionCode());
        String str4 = c19619511ig.LJ;
        if (str4 != null && str4.length() != 0) {
            str = c19619511ig.LJ;
        } else {
            str = c19619511ig.LJIIL;
        }
        if (str == null) {
            str = "";
        }
        String str5 = c19619511ig.LJJIJLIJ;
        if (str5 != null) {
            str3 = str5;
        }
        if (UtilsKt.LIZIZ(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append('_');
            sb.append(i);
            sb.append('_');
            sb.append(str2);
            sb.append('_');
            sb.append(currentUserId);
            sb.append('_');
            sb.append(strValueOf);
            sb.append('_');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append('_');
        sb2.append(str2);
        sb2.append('_');
        sb2.append(currentUserId);
        sb2.append('_');
        sb2.append(strValueOf);
        sb2.append('_');
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public static void LJIJI(String str, Map map) {
        HostProxy.getHostService().getLogService().logV3(str, map);
    }

    public static void LJIILIIL(C19619511ig c19619511ig, GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom) {
        if (LJIIJ) {
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS564S0200000_39(c19619511ig, gameDetailPreRequestTriggerFrom, 28), 31, null);
        } else {
            LJIIIZ("preRequestNow not support preRequest and enableCache");
        }
    }

    public static void LJIILL(String str, C19633411kv c19633411kv) {
        synchronized (LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("缓存数据到内存 ");
            sb.append(str);
            LJIIIZ(StringBuilderCache.release(sb));
            LIZLLL.LIZJ(str, c19633411kv);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ZkU] */
    public static void LJIIZILJ(final JSONObject jSONObject, final Function0 function0) {
        InterfaceC19606911ge aiService;
        LJIIIZ("开启端智能检测");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", "start");
        LJIJI("dygame_tech_ai_game_detail_task_status", linkedHashMap);
        IHostService hostService = HostProxy.getHostService();
        if (hostService != null && (aiService = hostService.getAiService()) != 0) {
            aiService.LJJIL(jSONObject, new C120I() { // from class: X.0ZkU
                @Override // X.C120I
                public final void onComplete(JSONObject result) throws JSONException {
                    String strRelease;
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(result, "result");
                    if (Intrinsics.areEqual(result.optString("code", ""), "0")) {
                        boolean z = GameDetailPreRequestUtil.LIZ;
                        String strOptString = jSONObject.optString("video_id", "");
                        String strOptString2 = result.optString("id", "");
                        boolean zAreEqual = Intrinsics.areEqual(strOptString2, strOptString);
                        if (!zAreEqual) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("触发端智能检测回调-请求&结果不一致, requestId=");
                            sb.append(strOptString);
                            sb.append(", responseId=");
                            sb.append(strOptString2);
                            strRelease = StringBuilderCache.release(sb);
                            GameDetailPreRequestUtil.LJIIIZ(strRelease);
                        } else {
                            strRelease = "success";
                        }
                        Pair pair = new Pair(Boolean.valueOf(zAreEqual), strRelease);
                        if (((Boolean) pair.getFirst()).booleanValue()) {
                            if (result.has("type") && result.optInt("type", 0) == -1) {
                                GameDetailPreRequestUtil.LJIIIZ("触发端智能检测回调-重新开启端智能检测");
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("status", "retry");
                                GameDetailPreRequestUtil.LJIJI("dygame_tech_ai_game_detail_task_status", linkedHashMap2);
                                JSONObject jSONObjectPut = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).put("trigger_type", "event_trigger");
                                Intrinsics.checkNotNull(jSONObjectPut);
                                GameDetailPreRequestUtil.LJIIZILJ(jSONObjectPut, function0);
                                return;
                            }
                            boolean zOptBoolean = result.optBoolean("prob_adjust", false);
                            GameDetailPreRequestUtil.LIZLLL(result, true, zOptBoolean);
                            if (zOptBoolean) {
                                GameDetailPreRequestUtil.LJIIIZ("触发端智能检测回调-可以预加载");
                                function0.invoke();
                                return;
                            } else {
                                GameDetailPreRequestUtil.LJIIIZ("触发端智能检测回调-不需要预加载");
                                return;
                            }
                        }
                        try {
                            result.put("code", -1);
                            result.put("message", pair.getSecond());
                            GameDetailPreRequestUtil.LIZLLL(result, false, false);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.GameDetailPreRequestUtil$triggerGameDetailPreloadPredict$1", "ocom10", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                        return;
                    }
                    boolean z2 = GameDetailPreRequestUtil.LIZ;
                    GameDetailPreRequestUtil.LJIIIZ("触发端智能检测回调-失败, " + result);
                    GameDetailPreRequestUtil.LIZLLL(result, false, false);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILJJIL(java.lang.String r11, java.lang.String r12) {
        /*
            if (r12 == 0) goto Lc2
            java.lang.Object r10 = com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil.LJ
            monitor-enter(r10)
            LJIIIIZZ()     // Catch: java.lang.Throwable -> Lbe
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = "缓存数据到磁盘 "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lbe
            r1.append(r11)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lbe
            LJIIIZ(r0)     // Catch: java.lang.Throwable -> Lbe
            r9 = 0
            X.0jg7 r0 = com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil.LJFF     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L5f
            X.0jg9 r5 = r0.LJFF(r11)     // Catch: java.lang.Throwable -> L8b
            if (r5 == 0) goto L73
            X.0jgA r8 = r5.LIZIZ()     // Catch: java.lang.Throwable -> L89
            r6 = 0
            if (r8 == 0) goto L5c
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8     // Catch: java.lang.Throwable -> L89
            byte[] r7 = r12.getBytes(r1)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> L89
            byte[] r4 = r11.getBytes(r1)     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Throwable -> L89
            int r3 = r7.length     // Catch: java.lang.Throwable -> L89
            r2 = 0
        L43:
            if (r2 >= r3) goto L53
            r1 = r7[r2]     // Catch: java.lang.Throwable -> L89
            int r0 = r4.length     // Catch: java.lang.Throwable -> L89
            int r0 = r2 % r0
            r0 = r4[r0]     // Catch: java.lang.Throwable -> L89
            r1 = r1 ^ r0
            byte r0 = (byte) r1     // Catch: java.lang.Throwable -> L89
            r7[r2] = r0     // Catch: java.lang.Throwable -> L89
            int r2 = r2 + 1
            goto L43
        L53:
            r8.write(r7)     // Catch: java.lang.Throwable -> L89
            r8.flush()     // Catch: java.lang.Throwable -> L89
            r8.close()     // Catch: java.lang.Throwable -> L89
        L5c:
            if (r5 == 0) goto L73
            goto L61
        L5f:
            r5 = r9
            goto L73
        L61:
            boolean r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L82
            X.0jg7 r0 = r5.LIZJ     // Catch: java.lang.Throwable -> L89
            r0.LIZJ(r5, r6)     // Catch: java.lang.Throwable -> L89
            X.0jg7 r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L89
            X.0jg8 r0 = r5.LIZ     // Catch: java.lang.Throwable -> L89
            java.lang.String r0 = r0.LIZ     // Catch: java.lang.Throwable -> L89
            r1.LJIJI(r0)     // Catch: java.lang.Throwable -> L89
        L73:
            X.0jg7 r0 = com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil.LJFF     // Catch: java.lang.Throwable -> L89
            if (r0 == 0) goto L80
            r0.flush()     // Catch: java.lang.Throwable -> L89
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L89
        L7c:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L89
            goto L9f
        L80:
            r0 = r9
            goto L7c
        L82:
            X.0jg7 r1 = r5.LIZJ     // Catch: java.lang.Throwable -> L89
            r0 = 1
            r1.LIZJ(r5, r0)     // Catch: java.lang.Throwable -> L89
            goto L73
        L89:
            r4 = move-exception
            goto L8d
        L8b:
            r4 = move-exception
            r5 = r9
        L8d:
            java.lang.String r3 = "c.b.a.g.bu.gam2.pag.roo.gam5"
            java.lang.String r2 = "sadis3ca"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> Lbe
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbe
        L9f:
            if (r5 == 0) goto La6
            r5.LIZ()     // Catch: java.lang.Throwable -> Laa
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Laa
        La6:
            kotlin.Result.m1866constructorimpl(r9)     // Catch: java.lang.Throwable -> Laa
            goto Lc1
        Laa:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.bu.gam2.pag.roo.gam5"
            java.lang.String r2 = "sadis3ca"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> Lbe
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lbe
            goto Lc1
        Lbe:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        Lc1:
            monitor-exit(r10)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil.LJIILJJIL(java.lang.String, java.lang.String):void");
    }

    public static void LJIILLIIL(int i, Runnable runnable) {
        Object objCreateFailure;
        String str;
        boolean z;
        try {
            if (i > 0) {
                LiveData liveDataPi = HostProxy.getHostService().getFeatureServiceApi().pi("{}", "gamecp_detail_preload_config", false);
                if (liveDataPi != null) {
                    str = (String) liveDataPi.getValue();
                } else {
                    str = null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init getFactor value ");
                sb.append(str);
                LJIIIZ(StringBuilderCache.release(sb));
                if (liveDataPi != null && str != null) {
                    if (new JSONObject(str).optDouble("enable_preload", 0.0d) == 1.0d) {
                        z = true;
                    } else {
                        z = false;
                    }
                    LJIIJ = z;
                    if (runnable != null) {
                        runnable.run();
                    }
                    LJII = true;
                    LJIIIIZZ = false;
                } else {
                    UtilityKotlinExtentionsKt.LJI(1000L, false, false, new ALambdaS183S0101000_39(runnable, i, 3));
                }
            } else {
                LJIIIIZZ = false;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "startInitGameCrowd", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init error ");
            sb2.append(Log.getStackTraceString(thM1869exceptionOrNullimpl));
            LJIIIZ(StringBuilderCache.release(sb2));
        }
    }

    public static C19633411kv LIZJ(C19619511ig c19619511ig, JSONObject jSONObject, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String str2 = c19619511ig.LJIIL;
            String str3 = c19619511ig.LJ;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", jSONObject);
            jSONObject2.put("time", jCurrentTimeMillis);
            jSONObject2.put("video_id", str2);
            jSONObject2.put("room_id", str3);
            jSONObject2.put("data_from", str);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return new C19633411kv(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, str2, str3, str, jCurrentTimeMillis, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "ccad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static void LIZLLL(JSONObject jSONObject, boolean z, boolean z2) {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("status", "result");
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("has_error", obj);
        if (z2) {
            str = ProfileManager.VERSION;
        }
        linkedHashMap.put("inference_success", str);
        linkedHashMap.put("code", jSONObject.optString("code", ""));
        linkedHashMap.put("message", jSONObject.optString("message", ""));
        linkedHashMap.put("output", jSONObject.optString("raw_data", ""));
        LJIJI("dygame_tech_ai_game_detail_task_status", linkedHashMap);
    }

    public static C19633411kv LJIIJJI(C19619511ig c19619511ig, JSONObject jSONObject, GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        JSONArray jSONArrayOptJSONArray2;
        JSONObject next;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("structure");
            if (jSONObjectOptJSONObject != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("children")) != null) {
                List<JSONObject> listLIZLLL = C19643411mX.LIZLLL(jSONArrayOptJSONArray);
                if (listLIZLLL != null) {
                    Iterator<JSONObject> it = listLIZLLL.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(next.optString("id"), "game_detail_page")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    jSONObject2 = next;
                } else {
                    jSONObject2 = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    while (jSONArrayOptJSONArray.length() > 0) {
                        jSONArrayOptJSONArray.remove(0);
                    }
                    jSONArrayOptJSONArray.put(0, jSONObject2);
                }
                if (jSONObject2 != null && (jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("children")) != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0);
                    while (jSONArrayOptJSONArray2.length() > 0) {
                        jSONArrayOptJSONArray2.remove(0);
                    }
                    jSONArrayOptJSONArray2.put(0, jSONObjectOptJSONObject2);
                }
            }
            return LIZJ(c19619511ig, jSONObject, gameDetailPreRequestTriggerFrom.getKey());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "panet1res1", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                LJIIIZ(O.C("网络预请求，数据解析失败 ", Log.getStackTraceString(thM1869exceptionOrNullimpl)));
            }
            return null;
        }
    }

    public static void LJIIL(String str, String str2, InterfaceC19633611kx listener) {
        Object objCreateFailure;
        InterfaceC19606911ge aiService;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C930350aD0 c930350aD0 = new SettingKey<C930340aCz>() { // from class: X.0aD0
            {
                new C930340aCz(0, 0, 86400000L);
                new C930340aCz(0, 0, 86400000L);
            }
        };
        if (c930350aD0.getValue().LIZIZ() == 1) {
            if (!listener.LIZIZ()) {
                LJIIIZ("收到人群划分预请求");
                LJIIIZ = true;
                LJIIJJI = c930350aD0.getValue().LIZJ();
                ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS47S2200000_39(str, (String) null, (Bundle) new ALambdaS923S0100000_39(listener, 278), (Function1<? super C19619511ig, Unit>) str2, (String) 2), 31, null);
                return;
            }
            LJIIIZ("关闭ai-忽视");
            return;
        }
        if (c930350aD0.getValue().LIZ() != 1) {
            return;
        }
        if (listener.LIZIZ()) {
            LJIIIZ("关闭ai");
            try {
                IHostService hostService = HostProxy.getHostService();
                if (hostService != null && (aiService = hostService.getAiService()) != null) {
                    aiService.stopGameDetailPreloadPredict();
                }
                LIZIZ();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.gam5", "preRequest", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        LJIIIZ("收到端智能预请求");
        LJIIIZ = true;
        LJIIJ = true;
        LJIIJJI = c930350aD0.getValue().LIZJ();
        ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS47S2200000_39(str, (String) null, (Bundle) new ALambdaS923S0100000_39(listener, 279), (Function1<? super C19619511ig, Unit>) str2, (String) 2), 31, null);
    }
}
