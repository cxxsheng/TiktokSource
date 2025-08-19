package X;

import O.O;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0g5g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156450g5g {
    public static boolean LIZ;
    public static long LIZIZ;
    public static final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();
    public static final TransmitHandler LIZLLL;
    public static C1156440g5f LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyForestPreloadManager_<clinit>_preloadHandle");
        LIZLLL = transmitHandler;
    }

    public static void LIZJ(final Function0 function0) {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            function0.invoke();
        } else {
            LIZLLL.post(new Runnable() { // from class: X.07ne
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        }
    }

    public static void LIZIZ(final InterfaceC1156500g5l interfaceC1156500g5l) {
        JSONObject jSONObject;
        try {
            LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(luckyCatSettingsManger, "LuckyCatSettingsManger.getInstance()");
            Object objLJIIJ = luckyCatSettingsManger.LJIIJ("container_config", "fmp_optimize_config");
            if (objLJIIJ instanceof JSONObject) {
                jSONObject = (JSONObject) objLJIIJ;
            } else {
                jSONObject = new JSONObject();
            }
            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "LuckyCatSettingsManger.g…OptimizeConfig.toString()");
            C1156440g5f c1156440g5f = LJ;
            if (c1156440g5f == null) {
                RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0g5h
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z = C1156450g5g.LIZ;
                        C1156440g5f c1156440g5f2 = (C1156440g5f) GsonProtectorUtils.fromJson(new Gson(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, C1156440g5f.class);
                        C1156450g5g.LJ = c1156440g5f2;
                        interfaceC1156500g5l.LIZ(c1156440g5f2);
                    }
                });
            } else {
                interfaceC1156500g5l.LIZ(c1156440g5f);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyForestPreloadManager", "getPreloadData", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZJ("LuckyForestPreloadManager", O.C("getPreloadData fail:", e.getMessage()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C1156510g5m r12) {
        /*
            com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger r2 = X.C818870Vxa.LIZ
            r2.getClass()
            java.lang.String r1 = "common"
            java.lang.String r0 = "enable_feed_forest_child_thread"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.lang.Object r1 = r2.LJIIJ(r0)
            boolean r0 = r1 instanceof java.lang.Boolean
            r9 = 1
            if (r0 == 0) goto Lec
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r10 = r1.booleanValue()
        L1c:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryPreload luckyPreloadConfig.mainUrl: "
            r2.append(r0)
            r1 = 0
            if (r12 == 0) goto Le9
            X.0g5o r0 = r12.LIZLLL()
            if (r0 == 0) goto Le9
            java.lang.String r0 = r0.LIZIZ()
        L32:
            r2.append(r0)
            java.lang.String r0 = ", startTime = "
            r2.append(r0)
            if (r12 == 0) goto Le6
            java.lang.Long r0 = r12.LJ()
        L40:
            r2.append(r0)
            java.lang.String r0 = ", endTime = "
            r2.append(r0)
            if (r12 == 0) goto L4e
            java.lang.Long r1 = r12.LIZJ()
        L4e:
            r2.append(r1)
            java.lang.String r0 = ", forceAsync = "
            r2.append(r0)
            r2.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r8 = "LuckyForestPreloadManager"
            X.C1160410gC4.LIZJ(r8, r0)
            if (r12 == 0) goto Le4
            java.lang.Long r0 = r12.LJ()
            if (r0 == 0) goto Le4
            long r5 = r0.longValue()
            java.lang.Long r0 = r12.LIZJ()
            if (r0 == 0) goto Le4
            long r3 = r0.longValue()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Le4
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto Le4
        L82:
            java.lang.String r7 = "tryPreload ForestLoader.preload"
            if (r9 == 0) goto Lc7
            long r5 = java.lang.System.currentTimeMillis()
            if (r12 == 0) goto Lc6
            java.lang.Long r0 = r12.LJ()
            if (r0 == 0) goto Lc6
            long r3 = r0.longValue()
            java.lang.Long r0 = r12.LIZJ()
            if (r0 == 0) goto Lc6
            long r1 = r0.longValue()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lc6
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 > 0) goto Lc6
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 < 0) goto Lc6
            X.C1160410gC4.LIZJ(r8, r7)
            r12.LIZ()
            com.bytedance.forest.model.PreloadConfig r6 = r12.LJII
            if (r6 == 0) goto Lc6
            com.bytedance.ies.bullet.forest.ForestLoader r4 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            com.bytedance.forest.Forest r5 = r4.getDefault()
            java.lang.String r7 = "PreloadSource"
            r8 = 0
            r11 = 24
            r9 = r8
            r12 = r8
            com.bytedance.ies.bullet.forest.ForestLoader.preload$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lc6:
            return
        Lc7:
            X.C1160410gC4.LIZJ(r8, r7)
            if (r12 == 0) goto Lc6
            r12.LIZ()
            com.bytedance.forest.model.PreloadConfig r6 = r12.LJII
            if (r6 == 0) goto Lc6
            com.bytedance.ies.bullet.forest.ForestLoader r4 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            com.bytedance.forest.Forest r5 = r4.getDefault()
            java.lang.String r7 = "PreloadSource"
            r8 = 0
            r11 = 24
            r9 = r8
            r12 = r8
            com.bytedance.ies.bullet.forest.ForestLoader.preload$default(r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return
        Le4:
            r9 = 0
            goto L82
        Le6:
            r0 = r1
            goto L40
        Le9:
            r0 = r1
            goto L32
        Lec:
            r10 = 1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1156450g5g.LIZLLL(X.0g5m):void");
    }

    public static void LIZ(Function1 function1, Function1 function12, C1156440g5f c1156440g5f, boolean z) {
        String string;
        try {
            if (c1156440g5f == null) {
                C1160410gC4.LIZJ("LuckyForestPreloadManager", "commonPreloadConfig == null");
                return;
            }
            if (z) {
                if (!c1156440g5f.LIZJ()) {
                    C1160410gC4.LIZJ("LuckyForestPreloadManager", "enable_forest_preload_feed_ready is false");
                    return;
                }
            } else if (!c1156440g5f.LIZLLL()) {
                C1160410gC4.LIZJ("LuckyForestPreloadManager", "enable_forest_preload_settings_ready is false");
                return;
            }
            LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
            Integer numValueOf = null;
            if (luckyCatConfigManager.isDebug()) {
                StringBuilder sb = new StringBuilder("commonPreloadConfig.luckyPreloadConfigList: ");
                List<C1156510g5m> listLJIIIIZZ = c1156440g5f.LJIIIIZZ();
                if (listLJIIIIZZ != null) {
                    string = listLJIIIIZZ.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                C1160410gC4.LIZJ("LuckyForestPreloadManager", sb.toString());
            }
            StringBuilder sb2 = new StringBuilder("commonPreloadConfig.luckyPreloadConfigList size: ");
            List<C1156510g5m> listLJIIIIZZ2 = c1156440g5f.LJIIIIZZ();
            if (listLJIIIIZZ2 != null) {
                numValueOf = Integer.valueOf(listLJIIIIZZ2.size());
            }
            sb2.append(numValueOf);
            C1160410gC4.LIZJ("LuckyForestPreloadManager", sb2.toString());
            List<C1156510g5m> listLJIIIIZZ3 = c1156440g5f.LJIIIIZZ();
            if (listLJIIIIZZ3 != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJIIIIZZ3) {
                    if (((Boolean) function1.invoke((C1156510g5m) obj)).booleanValue()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    function12.invoke((C1156510g5m) it.next());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.man.LuckyForestPreloadManager", "dealWithPreloadData", "java/lang/Exception", ProfileManager.VERSION);
            C1160410gC4.LIZIZ("LuckyCatBulletFragment", "Exception: " + e.getMessage());
        }
    }
}
