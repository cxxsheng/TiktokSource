package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.impl.route_out.control.MatchResult;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRuleList;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0id3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254020id3 {
    public static volatile Application LIZ;
    public static volatile File LIZIZ;
    public static volatile File LIZJ;
    public static volatile C1254160idH LIZLLL;
    public static final Executor LJFF;
    public static final C1254630ie2 LJI;
    public static final List<C1254150idG> LJII;
    public static final List<C1253780icf> LJIIIIZZ;
    public static volatile boolean LJIIIZ;
    public static volatile boolean LJIIJ;
    public static final C1254020id3 LJIIJJI = new C1254020id3();
    public static final C1254490ido LJ = new C1254490ido();

    public static boolean LIZ() {
        if (LJIIJ && Intrinsics.areEqual(LJ.LIZIZ, "on")) {
            return true;
        }
        return false;
    }

    static {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        Intrinsics.checkExpressionValueIsNotNull(executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor, "Executors.newSingleThreadExecutor()");
        LJFF = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor;
        LJI = new C1254630ie2(0);
        LJII = new ArrayList();
        LJIIIIZZ = new ArrayList();
        LJIIJ = true;
    }

    public static void LJIILIIL() {
        JSONObject jSONObjectLIZ;
        final File file = LIZJ;
        if (file != null) {
            C1254160idH c1254160idH = LIZLLL;
            if (c1254160idH != null) {
                jSONObjectLIZ = c1254160idH.LIZ();
            } else {
                jSONObjectLIZ = null;
            }
            final String strValueOf = String.valueOf(jSONObjectLIZ);
            LJFF.execute(new Runnable() { // from class: X.0HL4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    C0HL2.LIZIZ(file, strValueOf);
                }
            });
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveControlConfigToLocal success,controlConfigStr = ");
            sb.append(strValueOf);
            logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        }
    }

    public static void LJIIL(final int i) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGotHookDataVersion() called with: hookVersion = ");
        sb.append(i);
        sb.append(", enableRouteOutControl = ");
        sb.append(LJIIJ);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        if (LIZIZ == null) {
            return;
        }
        LJFF.execute(new Runnable() { // from class: X.0idQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Application application = C1254020id3.LIZ;
                if (C1254020id3.LJ.LIZ < i) {
                    C1254020id3.LJIIZILJ("hook");
                }
            }
        });
    }

    public static Map LIZLLL(String str) {
        Map<String, ? extends Object> map;
        C1254150idG c1254150idGPrevious;
        Object objPrevious;
        Map<String, ? extends Object> map2;
        C1254630ie2 c1254630ie2 = LJI;
        synchronized (c1254630ie2) {
            ListIterator<C1254150idG> listIterator = c1254630ie2.listIterator(c1254630ie2.size());
            while (true) {
                map = null;
                if (listIterator.hasPrevious()) {
                    c1254150idGPrevious = listIterator.previous();
                    if (Intrinsics.areEqual(c1254150idGPrevious.LJ, str)) {
                        break;
                    }
                } else {
                    c1254150idGPrevious = null;
                    break;
                }
            }
            C1254150idG c1254150idG = c1254150idGPrevious;
            if (c1254150idG == null || (map2 = c1254150idG.LIZIZ) == null) {
                ArrayList arrayList = (ArrayList) LJII;
                ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        objPrevious = listIterator2.previous();
                        if (Intrinsics.areEqual(((C1254150idG) objPrevious).LJ, str)) {
                            break;
                        }
                    } else {
                        objPrevious = null;
                        break;
                    }
                }
                C1254150idG c1254150idG2 = (C1254150idG) objPrevious;
                if (c1254150idG2 != null) {
                    map = c1254150idG2.LIZIZ;
                }
            } else {
                map = map2;
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIZILJ(java.lang.String r10) {
        /*
            com.ss.android.ugc.route_monitor.RouteMonitorManager r4 = com.ss.android.ugc.route_monitor.RouteMonitorManager.LJIIJJI
            android.app.Application r0 = r4.LIZLLL()
            java.lang.String r1 = X.C440000H7b.LIZ(r0)
            java.lang.String r0 = r0.getPackageName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L15
            return
        L15:
            com.ss.android.ugc.route_monitor.utils.Logger r7 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "trigDataFetch() called, scene = "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = "RouteOutControlManagerTag"
            r7.i(r6, r0)
            boolean r0 = X.C1254020id3.LJIIIZ
            if (r0 == 0) goto L31
            return
        L31:
            r9 = 1
            X.C1254020id3.LJIIIZ = r9
            X.0ido r3 = X.C1254020id3.LJ
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            r0 = 0
            r2.element = r0
            X.0ib1 r0 = r4.LJ()
            X.0ibx r0 = r0.LJIILL()
            boolean r0 = r0.LJIIIZ
            if (r0 == 0) goto L79
            X.0idH r0 = X.C1254020id3.LIZLLL
            r4 = 0
            if (r0 == 0) goto L55
            int r1 = r0.LIZ
            r0 = 3
            if (r1 == r0) goto L63
        L55:
            X.0idH r0 = X.C1254020id3.LIZLLL
            if (r0 == 0) goto Laf
            java.lang.String r1 = r0.LIZIZ
        L5b:
            java.lang.String r0 = "1.7.0-alpha.416"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L6a
        L63:
            long r0 = r3.LIZJ
            int r8 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r8 == 0) goto L6a
            r9 = 0
        L6a:
            r2.element = r9
            if (r9 == 0) goto L79
            X.0ido r0 = new X.0ido
            r0.<init>()
            r0.LIZ(r3)
            r0.LIZJ = r4
            r3 = r0
        L79:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "trigDataFetch() called, needPullAllConfigData = "
            r1.append(r0)
            boolean r0 = r2.element
            r1.append(r0)
            java.lang.String r0 = " ,scene = "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r0 = " ,requestControlRuleResponseData = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r7.i(r6, r0)
            X.0ib1 r0 = X.C1250900iY1.LIZ()
            X.0idq r1 = r0.LJIILIIL()
            X.0idF r0 = new X.0idF
            r0.<init>(r2)
            r1.LIZIZ(r3, r10, r0)
            return
        Laf:
            r1 = 0
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1254020id3.LJIIZILJ(java.lang.String):void");
    }

    public final ControlRule LJIIIIZZ(Intent intent, ResolveInfo resolveInfo) {
        ActivityInfo activityInfo;
        if (resolveInfo != null) {
            activityInfo = resolveInfo.activityInfo;
        } else {
            activityInfo = null;
        }
        return LJII(intent, activityInfo);
    }

    public static C1253720icZ LIZJ(Intent intent, String str) {
        boolean z;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z && (str = LJFF(intent, "ug_open_third_app_cert_id")) == null) {
            str = "";
        }
        String strLJFF = LJFF(intent, "ug_open_third_app_last_cert_id");
        if (strLJFF != null) {
            str2 = strLJFF;
        }
        return new C1253720icZ(str2, str, new ArrayList());
    }

    public static String LJFF(Intent intent, String str) {
        String queryParameter;
        Uri data = intent.getData();
        if (data != null && data.isHierarchical() && (queryParameter = data.getQueryParameter(str)) != null && queryParameter.length() != 0) {
            return Uri.decode(queryParameter);
        }
        return intent.getStringExtra(str);
    }

    public static void LJIIIZ(Map map, C1254150idG c1254150idG) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRouteOutBizMatchData() called with: bizReportParams = ");
        sb.append(map);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        C1254630ie2 c1254630ie2 = LJI;
        synchronized (c1254630ie2) {
            if (c1254150idG == null) {
                c1254150idG = (C1254150idG) CollectionsKt___CollectionsKt.lastOrNull((List) c1254630ie2);
                if (c1254150idG != null) {
                }
            }
            c1254150idG.LIZ = map;
        }
    }

    public static void LJIIJ(Map map, C1254150idG c1254150idG) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRouteOutBizReportParams() called with: bizReportParams = ");
        sb.append(map);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        C1254630ie2 c1254630ie2 = LJI;
        synchronized (c1254630ie2) {
            if (c1254150idG == null) {
                c1254150idG = (C1254150idG) CollectionsKt___CollectionsKt.lastOrNull((List) c1254630ie2);
                if (c1254150idG != null) {
                }
            }
            c1254150idG.LIZIZ = map;
        }
    }

    public static C1253720icZ LIZIZ(Intent intent, String str) {
        C1253720icZ c1253720icZLIZJ = LIZJ(intent, str);
        String str2 = c1253720icZLIZJ.LIZIZ;
        String str3 = c1253720icZLIZJ.LIZ;
        ArrayList arrayList = new ArrayList();
        if (str2.length() > 0) {
            arrayList.add(str2);
        }
        if (str3.length() > 0) {
            arrayList.add(str3);
        }
        C1254630ie2 c1254630ie2 = LJI;
        synchronized (c1254630ie2) {
            int i = 0;
            for (C1254150idG c1254150idG : CollectionsKt__ReversedViewsKt.asReversedMutable(c1254630ie2)) {
                if (i > 1 || ((!Intrinsics.areEqual(c1254150idG.LJ, str2)) && (!Intrinsics.areEqual(c1254150idG.LJ, str3)))) {
                    i++;
                    arrayList.add(c1254150idG.LJ);
                }
            }
        }
        if (str2.length() > 0 && str3.length() > 0) {
            return new C1253720icZ(str3, str2, arrayList);
        }
        if (str2.length() == 0) {
            C1254630ie2 c1254630ie22 = LJI;
            synchronized (c1254630ie22) {
                int size = c1254630ie22.size();
                if (size > 0) {
                    str2 = c1254630ie22.LIZ(size - 1).LJ;
                } else {
                    str2 = "";
                }
            }
        }
        if (str2.length() == 0) {
            return new C1253720icZ(str3, "", arrayList);
        }
        if (str3.length() == 0) {
            C1254630ie2 c1254630ie23 = LJI;
            synchronized (c1254630ie23) {
                for (int size2 = c1254630ie23.size() - 1; size2 >= 0 && (str3.length() == 0 || Intrinsics.areEqual(str3, str2)); size2--) {
                    str3 = LJI.LIZ(size2).LJ;
                }
                if (Intrinsics.areEqual(str3, str2)) {
                    str3 = "";
                }
            }
        }
        intent.putExtra("ug_open_third_app_last_cert_id", str3);
        intent.putExtra("ug_open_third_app_cert_id", str2);
        return new C1253720icZ(str3, str2, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r12v8 */
    public final C1254550idu LJ(Intent intent, ComponentInfo componentInfo) {
        ?? EmptyMap;
        C1254150idG c1254150idGPrevious;
        Object objPrevious;
        Map<String, ? extends Object> map;
        String scheme;
        C1253720icZ c1253720icZLIZIZ = LIZIZ(intent, "");
        String str = c1253720icZLIZIZ.LIZIZ;
        String strLJFF = LJFF(intent, "ug_open_third_app_biz_data");
        if (strLJFF != null && strLJFF.length() != 0) {
            try {
                EmptyMap = new LinkedHashMap();
                JSONObject jSONObject = new JSONObject(strLJFF);
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkExpressionValueIsNotNull(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String key = itKeys.next();
                    Intrinsics.checkExpressionValueIsNotNull(key, "key");
                    Object obj = jSONObject.get(key);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "it.get(key)");
                    EmptyMap.put(key, obj);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.RouteOutControlManager", "getBizData", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.LIZJ.LIZ(th);
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
        } else {
            C1254630ie2 c1254630ie2 = LJI;
            synchronized (c1254630ie2) {
                ListIterator<C1254150idG> listIterator = c1254630ie2.listIterator(c1254630ie2.size());
                while (true) {
                    EmptyMap = 0;
                    if (listIterator.hasPrevious()) {
                        c1254150idGPrevious = listIterator.previous();
                        if (Intrinsics.areEqual(c1254150idGPrevious.LJ, str)) {
                            break;
                        }
                    } else {
                        c1254150idGPrevious = null;
                        break;
                    }
                }
                C1254150idG c1254150idG = c1254150idGPrevious;
                if (c1254150idG == null || (map = c1254150idG.LIZ) == null) {
                    ArrayList arrayList = (ArrayList) LJII;
                    ListIterator listIterator2 = arrayList.listIterator(arrayList.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            objPrevious = listIterator2.previous();
                            if (Intrinsics.areEqual(((C1254150idG) objPrevious).LJ, str)) {
                                break;
                            }
                        } else {
                            objPrevious = null;
                            break;
                        }
                    }
                    C1254150idG c1254150idG2 = (C1254150idG) objPrevious;
                    if (c1254150idG2 != null) {
                        EmptyMap = c1254150idG2.LIZ;
                    }
                } else {
                    EmptyMap = map;
                }
            }
            if (EmptyMap == 0) {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        String strLIZJ = C1250900iY1.LIZ().LJIILIIL().LIZJ();
        String strLIZIZ = C1253690icW.LIZIZ(componentInfo);
        Uri data = intent.getData();
        long jLJIILLIIL = C1250900iY1.LIZ().LJIILLIIL();
        boolean zContains = C1253750icc.LIZ().LIZLLL().contains(strLIZIZ);
        String action = intent.getAction();
        if (action == null) {
            action = "";
        }
        if (data == null || (scheme = data.getScheme()) == null) {
            scheme = "";
        }
        return new C1254550idu(action, scheme, c1253720icZLIZIZ, strLIZJ, strLIZIZ, data, jLJIILLIIL, zContains, EmptyMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0080, code lost:
    
        if (r7 != null) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule LJII(android.content.Intent r6, android.content.pm.ComponentInfo r7) {
        /*
            r5 = this;
            boolean r0 = LIZ()
            r3 = 0
            if (r0 == 0) goto L8d
            com.ss.android.ugc.route_monitor.utils.Logger r2 = com.ss.android.ugc.route_monitor.utils.Logger.LIZJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "matchControlRuleFromIntent() called with: intent = "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", componentInfo = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "RouteOutControlManagerTag"
            r2.i(r0, r1)
            java.lang.String r0 = "ug_open_third_app_cert_id"
            java.lang.String r1 = r6.getStringExtra(r0)
            if (r1 == 0) goto L68
            java.lang.String r0 = "ug_open_third_app_rule_id"
            java.lang.String r4 = r6.getStringExtra(r0)
            if (r4 == 0) goto L68
            X.0ido r0 = X.C1254020id3.LJ
            com.ss.android.ugc.route_monitor.impl.route_out.control.bean.CertRuleStatusMap r0 = r0.LJ
            java.lang.Object r0 = r0.get(r1)
            X.0idm r0 = (X.C1254470idm) r0
            if (r0 == 0) goto L68
            com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRuleList r0 = r0.LIZIZ
            if (r0 == 0) goto L68
            java.util.Iterator r2 = r0.iterator()
        L4a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule r0 = (com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule) r0
            java.lang.String r0 = r0.getRuleId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L4a
        L61:
            com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule r1 = (com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule) r1
            if (r1 == 0) goto L68
            return r1
        L66:
            r1 = r3
            goto L61
        L68:
            if (r7 != 0) goto L82
            android.app.Application r1 = X.C1254020id3.LIZ
            if (r1 != 0) goto L73
            java.lang.String r0 = "app"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L73:
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            r0 = 0
            android.content.pm.ResolveInfo r0 = r1.resolveActivity(r6, r0)
            if (r0 == 0) goto L8d
            android.content.pm.ActivityInfo r7 = r0.activityInfo
            if (r7 == 0) goto L8d
        L82:
            X.0idu r0 = r5.LJ(r6, r7)
            X.0icf r0 = LJI(r0, r6)
            com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule r3 = r0.LIZJ
            return r3
        L8d:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1254020id3.LJII(android.content.Intent, android.content.pm.ComponentInfo):com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule");
    }

    public static C1253780icf LJI(C1254550idu c1254550idu, Intent intent) {
        boolean z;
        C1253780icf c1253780icf;
        ControlRuleList controlRuleList;
        if (!Intrinsics.areEqual(C1253670icU.LJFF(c1254550idu.LJ), "third_app")) {
            ControlRule.Companion.getClass();
            c1253780icf = new C1253780icf(c1254550idu, MatchResult.SUCCEED, C1254500idp.LIZ(""), false);
        } else {
            if (c1254550idu.LIZJ.LIZIZ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                c1253780icf = new C1253780icf(c1254550idu, MatchResult.CERT_ID_INVALID, null, false);
            } else {
                String str = c1254550idu.LIZJ.LIZIZ;
                C1254470idm c1254470idm = (C1254470idm) LJ.LJ.get((Object) str);
                if (c1254470idm != null && (controlRuleList = c1254470idm.LIZIZ) != null) {
                    Iterator<ControlRule> it = controlRuleList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ControlRule next = it.next();
                            if (next.match(c1254550idu)) {
                                c1253780icf = new C1253780icf(c1254550idu, MatchResult.SUCCEED, next, true);
                                break;
                            }
                        } else {
                            c1253780icf = new C1253780icf(c1254550idu, MatchResult.CONDITION_MISS_MATCH, null, true);
                            break;
                        }
                    }
                } else if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIILIIL) {
                    ControlRule.Companion.getClass();
                    c1253780icf = new C1253780icf(c1254550idu, MatchResult.SUCCEED, C1254500idp.LIZ(str), false);
                } else {
                    c1253780icf = new C1253780icf(c1254550idu, MatchResult.CERT_ID_MISS_MATCH, null, false);
                }
            }
        }
        if (c1253780icf.LIZIZ != MatchResult.SUCCEED || c1253780icf.LIZJ == null) {
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("matchControlRuleByCertId result is failed, try dynamic rule,matchResult = ");
            sb.append(c1253780icf);
            logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
            Iterator<ControlRule> it2 = LJ.LJFF.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                ControlRule next2 = it2.next();
                if (next2.match(c1254550idu)) {
                    List<String> list = c1254550idu.LIZJ.LIZJ;
                    c1254550idu.LIZJ = LIZIZ(intent, next2.getCertId());
                    if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIILIIL) {
                        List<String> list2 = c1254550idu.LIZJ.LIZJ;
                        list2.clear();
                        if (next2.getCertId().length() > 0) {
                            list2.add(next2.getCertId());
                        }
                        list2.addAll(list);
                    }
                    c1253780icf = new C1253780icf(c1254550idu, MatchResult.SUCCEED, next2, true);
                    Logger logger2 = Logger.LIZJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("matchControlRuleByDynamicRule result is succeed,matchResult = ");
                    sb2.append(c1253780icf);
                    logger2.i("RouteOutControlManagerTag", StringBuilderCache.release(sb2));
                }
            }
        }
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LJIILIIL) {
            List<C1253780icf> list3 = LJIIIIZZ;
            synchronized (list3) {
                if (((ArrayList) list3).size() > 5) {
                    C1253780icf c1253780icf2 = (C1253780icf) ((ArrayList) list3).remove(((ArrayList) list3).size() - 1);
                    Logger logger3 = Logger.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("addRuleMatchResult() called, remove last ruleMatchResult,ruleMatchResults.size = ");
                    sb3.append(((ArrayList) list3).size());
                    sb3.append(",removeRuleMatchResult = ");
                    sb3.append(c1253780icf2);
                    logger3.i("RouteOutControlManagerTag", StringBuilderCache.release(sb3));
                }
                ((ArrayList) list3).add(0, c1253780icf);
                Logger logger4 = Logger.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("addRuleMatchResult() called,ruleMatchResults.size = ");
                sb4.append(((ArrayList) list3).size());
                sb4.append(", ruleMatchResult = ");
                sb4.append(c1253780icf);
                logger4.i("RouteOutControlManagerTag", StringBuilderCache.release(sb4));
            }
        }
        Logger logger5 = Logger.LIZJ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("matchControlRule() called with: matchResult = ");
        sb5.append(c1253780icf);
        logger5.i("RouteOutControlManagerTag", StringBuilderCache.release(sb5));
        return c1253780icf;
    }

    public final void LJIILLIIL(Intent intent, ComponentInfo componentInfo, AbstractC1254170idI abstractC1254170idI) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startOpenThirdApp() called with: intent = ");
        sb.append(intent);
        sb.append(", resolveInfo = ");
        sb.append(componentInfo);
        sb.append(", openThirdAppListener = ");
        sb.append(abstractC1254170idI);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        C1254550idu c1254550iduLJ = LJ(intent, componentInfo);
        Activity activity = null;
        if (!LIZ()) {
            abstractC1254170idI.LIZIZ(new C1253780icf(c1254550iduLJ, MatchResult.SWITCH_OFF, null, false));
            return;
        }
        C1253780icf c1253780icfLJI = LJI(c1254550iduLJ, intent);
        if (c1253780icfLJI.LIZIZ == MatchResult.SUCCEED && c1253780icfLJI.LIZJ != null) {
            ControlRule controlRule = c1253780icfLJI.LIZJ;
            if (controlRule == null) {
                Intrinsics.throwNpe();
            }
            abstractC1254170idI.LIZJ(controlRule);
            WeakReference<Activity> weakReference = C1253220ibl.f;
            if (weakReference != null) {
                activity = weakReference.get();
            }
            controlRule.execRule(activity, abstractC1254170idI);
            return;
        }
        abstractC1254170idI.LIZIZ(c1253780icfLJI);
    }

    public final void LJIILJJIL(Context context, Intent[] intentArr, C1253840icl c1253840icl, C1253920ict c1253920ict) {
        Context contextLIZLLL;
        if (context == null || (contextLIZLLL = context.getApplicationContext()) == null) {
            contextLIZLLL = RouteMonitorManager.LJIIJJI.LIZLLL();
        }
        C1254340idZ c1254340idZ = c1253840icl.LIZJ;
        if (c1254340idZ == null) {
            Intrinsics.throwNpe();
        }
        Intent intent = c1254340idZ.LIZ;
        C1254340idZ c1254340idZ2 = c1253840icl.LIZJ;
        if (c1254340idZ2 == null) {
            Intrinsics.throwNpe();
        }
        ActivityInfo firstOutResolveInfo = c1254340idZ2.LIZIZ.activityInfo;
        Intrinsics.checkExpressionValueIsNotNull(firstOutResolveInfo, "firstOutResolveInfo");
        LJIILLIIL(intent, firstOutResolveInfo, new C1254040id5(contextLIZLLL, c1253920ict, c1253840icl, firstOutResolveInfo, intent, intentArr, context));
    }

    public static void LJIIJJI(Activity activity, C1254150idG c1254150idG, Map map, Map map2) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyRouteOutCertId() called with: certId = ");
        sb.append(c1254150idG);
        sb.append(", bizReportParams = ");
        sb.append(map2);
        logger.i("RouteOutControlManagerTag", StringBuilderCache.release(sb));
        C1254630ie2 c1254630ie2 = LJI;
        synchronized (c1254630ie2) {
            c1254630ie2.a.add(c1254150idG);
        }
        if (map != null) {
            LJIIIZ(map, c1254150idG);
        }
        if (map2 != null) {
            LJIIJ(map2, c1254150idG);
        }
        if (activity != null) {
            c1254150idG.getClass();
            c1254150idG.LIZJ = activity.hashCode();
            if (c1254150idG.LJI > 0) {
                TransmitHandler transmitHandler = C305600Brf.LIZ;
                QmiHandler.removeCallbacks2(C305600Brf.LIZ, c1254150idG.LIZLLL);
                return;
            }
            return;
        }
        C1254090idA.LJIIZILJ(c1254150idG);
    }

    public final void LJIILL(Context context, Intent intent, ResolveInfo resolveInfo, C1253830ick c1253830ick, C1253950icw c1253950icw) {
        Context contextLIZLLL;
        ResolveInfo resolveInfoResolveActivity;
        if (context == null || (contextLIZLLL = context.getApplicationContext()) == null) {
            contextLIZLLL = RouteMonitorManager.LJIIJJI.LIZLLL();
        }
        if (resolveInfo != null) {
            resolveInfoResolveActivity = resolveInfo;
        } else {
            resolveInfoResolveActivity = contextLIZLLL.getPackageManager().resolveActivity(intent, 0);
            if (resolveInfoResolveActivity == null) {
                return;
            }
        }
        ActivityInfo componentInfo = resolveInfoResolveActivity.activityInfo;
        Intrinsics.checkExpressionValueIsNotNull(componentInfo, "componentInfo");
        LJIILLIIL(intent, componentInfo, new C1254050id6(contextLIZLLL, c1253950icw, c1253830ick, componentInfo, intent, context, resolveInfo));
    }
}
