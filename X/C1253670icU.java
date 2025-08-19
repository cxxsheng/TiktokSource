package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.route_monitor.ComponentType;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.impl.route_out.control.bean.ControlRule;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0icU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253670icU {
    public static C1253680icV LIZ;
    public static C1251250iYa<InterfaceC1251290iYe> LJ;
    public static volatile Runnable LJI;
    public static final Deque<C1253710icY> LIZIZ = new LinkedList();
    public static final LinkedList<C1253680icV> LIZJ = new LinkedList<>();
    public static final C1251250iYa<InterfaceC1253640icR> LIZLLL = new C1251250iYa<>();
    public static final Deque<C283500Ax7> LJFF = new LinkedList();

    public static C1251250iYa LIZLLL() {
        if (LJ == null) {
            LJ = new C1251250iYa<>();
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                C1251250iYa<InterfaceC1251290iYe> c1251250iYa = LJ;
                if (c1251250iYa == null) {
                    Intrinsics.throwNpe();
                }
                List<InterfaceC1251290iYe> listLJI = c1253790icg.LJI();
                c1251250iYa.getClass();
                Iterator<InterfaceC1251290iYe> it = listLJI.iterator();
                while (it.hasNext()) {
                    c1251250iYa.LIZ(it.next());
                }
            }
        }
        return LJ;
    }

    public static Activity LIZJ() {
        WeakReference<Activity> weakReference;
        Deque<C283500Ax7> deque = LJFF;
        if (deque.isEmpty()) {
            return null;
        }
        for (C283500Ax7 c283500Ax7 : deque) {
            Activity activity = c283500Ax7.LIZIZ.get();
            if (RouteMonitorManager.LJIIJJI.LJ().LJIJI(c283500Ax7.LIZ)) {
                return activity;
            }
        }
        C283500Ax7 c283500Ax72 = (C283500Ax7) ((LinkedList) LJFF).getFirst();
        if (c283500Ax72 == null || (weakReference = c283500Ax72.LIZIZ) == null) {
            return null;
        }
        return weakReference.get();
    }

    public static boolean LIZ(WeakReference weakReference) {
        if (weakReference.get() != null) {
            Activity activity = (Activity) weakReference.get();
            if (activity == null || !activity.isFinishing()) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 == null || !activity2.isDestroyed()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static String LJFF(String str) {
        if (str != null && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "launcher", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "launcher2", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "home", false, 2, (Object) null)) {
            return "third_app";
        }
        return "back";
    }

    public static void LJI(C1253680icV c1253680icV) {
        C1253560icJ.LJ.LJII("route_out_monitor_result", c1253680icV.LIZ());
        Application application = C1254020id3.LIZ;
        ControlRule controlRule = c1253680icV.LJIILLIIL;
        if (controlRule != null) {
            List<C1254150idG> list = C1254020id3.LJII;
            synchronized (list) {
                ((ArrayList) list).remove(new C1254150idG(false, controlRule.getCertId(), 6));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(android.content.pm.ComponentInfo r10) {
        /*
            android.content.pm.ApplicationInfo r6 = r10.applicationInfo
            if (r6 == 0) goto L63
            r2 = 101319(0x18bc7, float:1.41978E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L60
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L60
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = -1813375079(0xffffffff93ea1799, float:-5.9093174E-27)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101319(0x18bc7, float:1.41978E-40)
            java.lang.String r4 = "android/content/pm/ApplicationInfo"
            java.lang.String r5 = "packageName"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L55
            java.lang.String r4 = "android/content/pm/ApplicationInfo"
            java.lang.String r5 = "packageName"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L50:
            java.lang.String r0 = LJFF(r8)
            return r0
        L55:
            java.lang.String r8 = r6.packageName
            java.lang.String r4 = "android/content/pm/ApplicationInfo"
            java.lang.String r5 = "packageName"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L50
        L60:
            java.lang.String r8 = r6.packageName
            goto L50
        L63:
            r8 = 0
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1253670icU.LJ(android.content.pm.ComponentInfo):java.lang.String");
    }

    public static void LJIIIIZZ(C1253680icV c1253680icV) {
        Intent intent = c1253680icV.LJIIL;
        Intent intentPutExtra = intent.putExtra("___route_out_monitor_session___", c1253680icV.LIZ);
        C440860HAj c440860HAj = C0HB9.LIZ;
        C1251250iYa c1251250iYaLIZLLL = LIZLLL();
        if (c1251250iYaLIZLLL == null) {
            Intrinsics.throwNpe();
        }
        final HashMap map = new HashMap();
        c1251250iYaLIZLLL.LIZIZ(new InterfaceC1251260iYb<InterfaceC1251290iYe>() { // from class: X.0iYf
            @Override // X.InterfaceC1251260iYb
            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                Activity activity;
                InterfaceC1251290iYe interfaceC1251290iYe = (InterfaceC1251290iYe) interfaceC454280Hkt;
                WeakReference<Activity> weakReference = C2362431HTa.LJIILIIL;
                if (weakReference != null && (activity = weakReference.get()) != null) {
                    map.putAll(interfaceC1251290iYe.LIZIZ(activity));
                }
            }
        });
        String json = GsonProtectorUtils.toJson(new Gson(), map);
        Intrinsics.checkExpressionValueIsNotNull(json, "Gson().toJson(extraMap)");
        intentPutExtra.putExtra("out_extra_obj", json);
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRouteOutSucceed() called with: intent = ");
        sb.append(intent);
        sb.append(", routeOutInfo = ");
        sb.append(c1253680icV);
        logger.i("RouteOutMonitor", StringBuilderCache.release(sb));
        LIZ = c1253680icV;
        C1253460ic9.LJIIZILJ(c1253680icV);
        C1253560icJ c1253560icJ = C1253560icJ.LJ;
        String str = c1253680icV.LIZ;
        JSONObject jSONObjectLIZ = c1253680icV.LIZ();
        c1253560icJ.getClass();
        if (!TextUtils.isEmpty(str)) {
            c1253560icJ.LIZLLL.execute(new RunnableC1253000ibP(c1253560icJ, str, jSONObjectLIZ, new Throwable()));
        }
        LJI(c1253680icV);
    }

    public static void LIZIZ(Activity activity) {
        final C1253680icV c1253680icV;
        Intent intent;
        LinkedList linkedList = (LinkedList) LIZIZ;
        if (linkedList.size() >= 10) {
            linkedList.removeLast();
        }
        C1253710icY c1253710icY = new C1253710icY(activity);
        linkedList.addFirst(c1253710icY);
        c1253710icY.LIZJ = System.currentTimeMillis();
        WeakReference weakReference = new WeakReference(activity);
        if (!LIZ(weakReference)) {
            return;
        }
        final String backActivityClassName = activity.getClass().getName();
        WeakReference weakReference2 = new WeakReference(activity);
        LinkedList linkedList2 = (LinkedList) LJFF;
        if (linkedList2.size() >= 10) {
            linkedList2.removeLast();
        }
        Intrinsics.checkExpressionValueIsNotNull(backActivityClassName, "backActivityClassName");
        linkedList2.addFirst(new C283500Ax7(backActivityClassName, weakReference2));
        C1250900iY1.LIZ().getClass();
        if ((!Intrinsics.areEqual(activity.getClass().getName(), "com.tencent.connect.common.AssistActivity")) && (c1253680icV = LIZ) != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            Runnable runnable = LJI;
            if (runnable != null) {
                QmiHandler.removeCallbacks2(C305600Brf.LIZ, runnable);
            }
            if (LIZ(weakReference)) {
                Activity activity2 = (Activity) weakReference.get();
                if (activity2 != null) {
                    intent = activity2.getIntent();
                } else {
                    intent = null;
                }
                final Intent intent2 = new Intent(intent);
                LJI = new Runnable() { // from class: X.0icP
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Type inference failed for: r2v3, types: [X.01uF] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1253680icV c1253680icV2 = c1253680icV;
                        c1253680icV2.LJFF = jCurrentTimeMillis;
                        c1253680icV2.LJIIIZ = jElapsedRealtime - c1253680icV2.LJ;
                        C1253610icO c1253610icO = new C1253610icO(c1253680icV2);
                        String backActivityClassName2 = backActivityClassName;
                        Intrinsics.checkExpressionValueIsNotNull(backActivityClassName2, "backActivityClassName");
                        Intent intent3 = intent2;
                        c1253610icO.LJFF = backActivityClassName2;
                        c1253610icO.LJI = intent3;
                        synchronized ("RouteOutMonitor") {
                            C1253560icJ.LJ.LJIIIZ(c1253610icO.LIZ, "route_back_monitor_result", c1253610icO.LIZ());
                        }
                        C1253680icV c1253680icV3 = c1253680icV;
                        final ?? r2 = new Object(c1253680icV3.LIZIZ, c1253680icV3.LIZLLL, c1253680icV3.LJIIL, c1253680icV3.LJFF) { // from class: X.01uF
                            public final String LIZ;
                            public final long LIZIZ;
                            public final Intent LIZJ;
                            public final long LIZLLL;

                            public final Object[] LIZ() {
                                return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, Long.valueOf(this.LIZLLL)};
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (obj instanceof C524001uF) {
                                    return CheckNpe.checkEqual(((C524001uF) obj).LIZ(), LIZ());
                                }
                                return false;
                            }

                            public final int hashCode() {
                                return Objects.hash(LIZ());
                            }

                            public final String toString() {
                                return CheckNpe.toStringFormat("AppBackData:%s,%s,%s,%s", LIZ());
                            }

                            {
                                this.LIZ = str;
                                this.LIZIZ = j;
                                this.LIZJ = intent;
                                this.LIZLLL = j;
                            }
                        };
                        C1253670icU.LIZLLL.LIZIZ(new InterfaceC1251260iYb<InterfaceC1253640icR>(r2) { // from class: X.0icQ
                            @Override // X.InterfaceC1251260iYb
                            public final void LIZ(InterfaceC454280Hkt interfaceC454280Hkt) {
                                ((InterfaceC1253640icR) interfaceC454280Hkt).LJII();
                            }
                        });
                        C1253670icU.LIZ = null;
                        C1253670icU.LJI = null;
                    }
                };
                TransmitHandler transmitHandler = C305600Brf.LIZ;
                Runnable runnable2 = LJI;
                if (runnable2 == null) {
                    Intrinsics.throwNpe();
                }
                C305600Brf.LIZ(runnable2, 1000L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(android.content.Context r21, android.content.Intent r22, com.ss.android.ugc.route_monitor.ComponentType r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1253670icU.LJIIJ(android.content.Context, android.content.Intent, com.ss.android.ugc.route_monitor.ComponentType):void");
    }

    public static void LJIILIIL(Intent intent, ComponentType componentType, ControlRule controlRule, String str, Intent[] intentArr) {
        C1253680icV c1253680icV = new C1253680icV(null, intent, LIZIZ, componentType, "third_app", controlRule, str, intentArr);
        c1253680icV.LJII = -1;
        c1253680icV.LJIIIIZZ = "activity not match";
        C1253460ic9.LJIIZILJ(c1253680icV);
        LJI(c1253680icV);
    }

    public static void LJIIL(ComponentInfo componentInfo, Intent intent, ComponentType componentType, ControlRule controlRule, String str, Intent[] intentArr) {
        C1253680icV c1253680icV = new C1253680icV(componentInfo, intent, LIZIZ, componentType, LJ(componentInfo), controlRule, str, intentArr);
        if (controlRule.actionIsUserAlertConfirm()) {
            c1253680icV.LJII = -3;
            c1253680icV.LJIIIIZZ = "control rule user deny";
        } else {
            c1253680icV.LJII = -2;
            c1253680icV.LJIIIIZZ = "control rule intercept";
        }
        C1253460ic9.LJIIZILJ(c1253680icV);
        LJI(c1253680icV);
    }

    public static void LJIIIZ(Context context, Intent intent, ResolveInfo resolveInfo, ControlRule controlRule, String str, Intent[] intentArr) {
        if (context != null && intent != null) {
            Logger logger = Logger.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("routeOutMonitor() called with: context = ");
            sb.append(context);
            sb.append(", intent = ");
            sb.append(intent);
            sb.append(", resolveInfo = ");
            sb.append(resolveInfo);
            logger.i("RouteOutMonitor", StringBuilderCache.release(sb));
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null) {
                C440860HAj c440860HAj = C0HB9.LIZ;
                C0HB9.LJFF = System.currentTimeMillis();
                LJII(activityInfo, intent, ComponentType.ACTIVITY, controlRule, str, intentArr);
                return;
            }
            LJIILIIL(intent, ComponentType.ACTIVITY, controlRule, str, intentArr);
        }
    }

    public static void LJII(ComponentInfo componentInfo, Intent intent, ComponentType componentType, ControlRule controlRule, String str, Intent[] intentArr) throws JSONException {
        String string;
        C1253680icV c1253680icV = new C1253680icV(componentInfo, intent, LIZIZ, componentType, LJ(componentInfo), controlRule, str, intentArr);
        LinkedList<C1253680icV> linkedList = LIZJ;
        synchronized (linkedList) {
            if (!C1253750icc.LIZ().LIZ(linkedList, c1253680icV)) {
                return;
            }
            LJIIIIZZ(c1253680icV);
            synchronized (linkedList) {
                if (linkedList.size() >= 10) {
                    linkedList.removeFirst();
                }
                linkedList.addLast(c1253680icV);
            }
            if (C1250900iY1.LIZ().LJIILL().LIZLLL) {
                Logger logger = Logger.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start reportRouteOutStackInfo() called with: componentInfo = ");
                sb.append(componentInfo);
                sb.append(", intent = ");
                sb.append(intent);
                sb.append(", componentType = ");
                sb.append(componentType);
                logger.i("RouteOutMonitor", StringBuilderCache.release(sb));
                String stackTraceString = Log.getStackTraceString(new Throwable("route_out_stack_info"));
                Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(…(\"route_out_stack_info\"))");
                AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("stack_info", stackTraceString);
                Uri data = intent.getData();
                if (data == null || (string = data.toString()) == null) {
                    string = "";
                }
                jSONObject.put("uri", string);
                jSONObject.put("target_app", componentInfo.packageName);
                jSONObject.put("target_page", componentInfo.name);
                jSONObject.put("component_type", componentType.toString());
                abstractC1252760ib1LIZ.LJJIII("route_out_stack_info", jSONObject);
            }
        }
    }

    public static void LJIIJJI(ComponentInfo componentInfo, Intent intent, ComponentType componentType, int i, String str, ControlRule controlRule, String str2, Intent[] intentArr) {
        C1253680icV c1253680icV = new C1253680icV(componentInfo, intent, LIZIZ, componentType, LJ(componentInfo), controlRule, str2, intentArr);
        c1253680icV.LJII = i;
        c1253680icV.LJIIIIZZ = str;
        C1253460ic9.LJIIZILJ(c1253680icV);
        LJI(c1253680icV);
    }
}
