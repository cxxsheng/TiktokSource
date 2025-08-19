package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.api.response.AndroidDownloadInfo;
import com.bytedance.android.gamecp.business.api.response.GamePlatformInfo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11V9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11V9 {
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<C11VB>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Triple<GamePlatformInfo, C19545211Sd, Throwable>> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Disposable> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Disposable> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Integer, String> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LJFF = new ConcurrentHashMap<>();

    public static int LJ(Context context) {
        if (context instanceof Activity) {
            return context.hashCode();
        }
        while (context instanceof ContextWrapper) {
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        }
        return context.hashCode();
    }

    public static boolean LJI(GamePlatformInfo gamePlatformInfo) {
        C2495809jV c2495809jV;
        Integer num;
        if (gamePlatformInfo != null && (c2495809jV = gamePlatformInfo.f) != null && (num = c2495809jV.d) != null && num.intValue() == 10) {
            return true;
        }
        return false;
    }

    public static C19545211Sd LIZJ(C19545211Sd c19545211Sd) {
        try {
            Object objFromJson = GsonHelper.get().fromJson(GsonHelper.get().toJson(c19545211Sd), C19545211Sd.class);
            Intrinsics.checkNotNull(objFromJson);
            return (C19545211Sd) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.dow4.clo3.clo8", "con1dowi", "java/lang/Exception", ProfileManager.VERSION);
            return c19545211Sd;
        }
    }

    public static JSONObject LIZLLL(GamePlatformInfo gamePlatformInfo) {
        String str;
        AndroidDownloadInfo androidDownloadInfo = gamePlatformInfo.e;
        if (androidDownloadInfo != null) {
            str = androidDownloadInfo.r;
        } else {
            str = null;
        }
        if (str != null) {
            try {
                return new JSONObject(str).optJSONObject("ad_extra");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.clo3.clo8", "gadjob", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    GameCPLogger.LIZIZ("CloudDownloadInfoManager", "getAdJsonObject exception = " + thM1869exceptionOrNullimpl);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        GameCPLogger.LIZ("CloudDownloadInfoManager", "getAdJsonObject is null");
        return null;
    }

    public static boolean LJFF(GamePlatformInfo gamePlatformInfo) {
        String str;
        AndroidDownloadInfo androidDownloadInfo = gamePlatformInfo.e;
        Object objCreateFailure = null;
        if (androidDownloadInfo != null && (str = androidDownloadInfo.r) != null) {
            try {
                int iOptInt = new JSONObject(str).optInt("gamecp_is_ad");
                JSONObject jSONObjectLIZLLL = LIZLLL(gamePlatformInfo);
                if (jSONObjectLIZLLL != null) {
                    String strOptString = jSONObjectLIZLLL.optString("ad_id");
                    long jOptLong = jSONObjectLIZLLL.optLong("creative_id", 0L);
                    String strOptString2 = jSONObjectLIZLLL.optString("log_extra");
                    if (iOptInt == 1 && !TextUtils.isEmpty(strOptString) && jOptLong != 0 && !TextUtils.isEmpty(strOptString2)) {
                        return true;
                    }
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.dow4.clo3.clo8", "haadappced", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                GameCPLogger.LIZIZ("CloudDownloadInfoManager", "isAdAppCenter exception = " + thM1869exceptionOrNullimpl);
            }
            Result.m1865boximpl(objCreateFailure);
            return false;
        }
        return false;
    }

    public static void LIZ(String key, C11VB callback) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Triple<GamePlatformInfo, C19545211Sd, Throwable> triple = LIZIZ.get(key);
        if (triple != null) {
            if (triple.getThird() != null) {
                Throwable third = triple.getThird();
                Intrinsics.checkNotNull(third);
                callback.onError(third);
                return;
            } else {
                C19545211Sd second = triple.getSecond();
                if (second == null) {
                    callback.onError(new IllegalStateException("downloadInfo == null"));
                    return;
                } else {
                    callback.LIZ(triple.getFirst(), LIZJ(second));
                    return;
                }
            }
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<C11VB>> concurrentHashMap = LIZ;
        CopyOnWriteArrayList<C11VB> copyOnWriteArrayList = concurrentHashMap.get(key);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            concurrentHashMap.put(key, copyOnWriteArrayList);
        }
        if (!copyOnWriteArrayList.contains(callback)) {
            copyOnWriteArrayList.add(callback);
        }
    }

    public static void LJII(String str, Throwable th) {
        Triple<GamePlatformInfo, C19545211Sd, Throwable> triple = new Triple<>(null, null, th);
        ConcurrentHashMap<String, Triple<GamePlatformInfo, C19545211Sd, Throwable>> concurrentHashMap = LIZIZ;
        concurrentHashMap.put(str, triple);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        ConcurrentHashMap<String, CopyOnWriteArrayList<C11VB>> concurrentHashMap2 = LIZ;
        CopyOnWriteArrayList<C11VB> copyOnWriteArrayList2 = concurrentHashMap2.get(str);
        if (copyOnWriteArrayList2 != null) {
            copyOnWriteArrayList.addAll(copyOnWriteArrayList2);
        }
        concurrentHashMap2.remove(str);
        String str2 = LJFF.get(str);
        if (str2 != null) {
            concurrentHashMap.put(str2, triple);
            CopyOnWriteArrayList<C11VB> copyOnWriteArrayList3 = concurrentHashMap2.get(str2);
            if (copyOnWriteArrayList3 != null) {
                copyOnWriteArrayList.addAll(copyOnWriteArrayList3);
            }
            concurrentHashMap2.remove(str2);
        }
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((C11VB) it.next()).onError(th);
        }
    }

    public static void LIZIZ(String str, boolean z) {
        C19545211Sd second;
        ConcurrentHashMap<String, Disposable> concurrentHashMap = LIZJ;
        Disposable disposable = concurrentHashMap.get(str);
        boolean z2 = false;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        concurrentHashMap.remove(str);
        ConcurrentHashMap<String, Disposable> concurrentHashMap2 = LIZLLL;
        Disposable disposable2 = concurrentHashMap2.get(str);
        if (disposable2 != null && disposable2.isDisposed()) {
            z2 = true;
        }
        boolean z3 = true ^ z2;
        if (z3 && disposable2 != null) {
            disposable2.dispose();
        }
        concurrentHashMap2.remove(str);
        LIZ.remove(str);
        Triple<GamePlatformInfo, C19545211Sd, Throwable> tripleRemove = LIZIZ.remove(str);
        if (tripleRemove != null && (second = tripleRemove.getSecond()) != null && !z3) {
            C19540711Qk.LIZ.LJIIJ(HostProxy.getHostService().getHostContext().getAppContext(), second);
        }
        if (z) {
            ConcurrentHashMap<Integer, String> concurrentHashMap3 = LJ;
            if (!concurrentHashMap3.isEmpty()) {
                Iterator<Map.Entry<Integer, String>> it = concurrentHashMap3.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry<Integer, String> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry<Integer, String> entry = next;
                    if (Intrinsics.areEqual(entry.getValue(), str)) {
                        Integer key = entry.getKey();
                        if (key != null) {
                            LJ.remove(Integer.valueOf(key.intValue()));
                        }
                    }
                }
            }
        }
        ConcurrentHashMap<String, String> concurrentHashMap4 = LJFF;
        if (concurrentHashMap4.get(str) != null) {
            concurrentHashMap4.remove(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIIIIZZ(X.C11VA r21, X.C19719911ys r22) {
        /*
            java.lang.String r0 = "requestData"
            r4 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r3 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r0 = r22
            LIZ(r3, r0)
            java.lang.Integer r1 = r4.LIZ
            if (r1 == 0) goto Lac
            int r0 = r1.intValue()
            if (r0 != 0) goto La1
            java.lang.String r12 = r4.LJ
        L25:
            kotlin.Lazy r0 = com.bytedance.android.gamecp.business.patch.GameApkMd5Manager.LIZ
            java.lang.String r1 = r4.LIZJ
            java.lang.String r0 = "CloudDownloadInfoManager.preloadDownloadExtra"
            kotlin.Pair r2 = com.bytedance.android.gamecp.business.patch.GameApkMd5Manager.LIZLLL(r1, r0)
            X.12CK r1 = X.C12CK.LIZ()
            java.lang.Class<com.bytedance.android.gamecp.business.api.GamePromoteApi> r0 = com.bytedance.android.gamecp.business.api.GamePromoteApi.class
            java.lang.Object r8 = r1.LIZIZ(r0)
            com.bytedance.android.gamecp.business.api.GamePromoteApi r8 = (com.bytedance.android.gamecp.business.api.GamePromoteApi) r8
            java.lang.Integer r9 = r4.LIZ
            java.lang.String r10 = r4.LIZJ
            java.lang.String r11 = r4.LIZLLL
            java.lang.String r13 = r4.LJI
            java.lang.String r14 = r4.LJII
            java.lang.String r15 = "cloud_game"
            java.lang.String r6 = r4.LJIIIZ
            java.lang.String r5 = r4.LJIIJ
            boolean r7 = r4.LJIIIIZZ
            r0 = 0
            if (r2 == 0) goto L9f
            java.lang.Object r1 = r2.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r2.getSecond()
            java.lang.Integer r0 = (java.lang.Integer) r0
        L5c:
            java.lang.Boolean r16 = java.lang.Boolean.valueOf(r7)
            java.lang.String r20 = ""
            r19 = 0
            r21 = r1
            r22 = r0
            r18 = r5
            r17 = r6
            io.reactivex.Observable r1 = r8.getGameDownloadInfo(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            Y.AConsumerS191S0000000_39 r0 = X.C19613911hm.LIZ
            X.0sS1 r0 = new X.0sS1
            r0.<init>()
            io.reactivex.Observable r5 = r1.compose(r0)
            kotlin.jvm.internal.ALambdaS120S1200000_39 r1 = new kotlin.jvm.internal.ALambdaS120S1200000_39
            r0 = 0
            r1.<init>(r4, r2, r3, r0)
            Y.AConsumerS126S0100000_39 r4 = new Y.AConsumerS126S0100000_39
            r0 = 23
            r4.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS90S1000000_39 r2 = new kotlin.jvm.internal.ALambdaS90S1000000_39
            r0 = 4
            r2.<init>(r3, r0)
            Y.AConsumerS126S0100000_39 r1 = new Y.AConsumerS126S0100000_39
            r0 = 23
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r1 = r5.subscribe(r4, r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, io.reactivex.disposables.Disposable> r0 = X.C11V9.LIZJ
            r0.put(r3, r1)
            return r3
        L9f:
            r1 = r0
            goto L5c
        La1:
            int r1 = r1.intValue()
            r0 = 1
            if (r1 != r0) goto Lac
            java.lang.String r12 = r4.LJFF
            goto L25
        Lac:
            java.lang.String r12 = ""
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11V9.LJIIIIZZ(X.11VA, X.11ys):java.lang.String");
    }
}
