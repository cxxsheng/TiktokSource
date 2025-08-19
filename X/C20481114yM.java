package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.LuckyNewTimerManager;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20481114yM implements InterfaceC1153530g0y, InterfaceC470190IPe, InterfaceC1158080g8J, InterfaceC20488614zZ {
    public final InterfaceC20481314yO a;
    public final List<String> b;
    public String c;
    public C1222370ho0 d;
    public boolean e;
    public boolean f;
    public volatile boolean g;
    public final TransmitHandler h;
    public final boolean i;
    public final String j;
    public final C20473814xB k;

    @Override // X.InterfaceC1158080g8J
    public final String getTaskKey() {
        return this.j;
    }

    @Override // X.InterfaceC20488614zZ
    public final void LJIIJJI() {
        LuckyDogLogger.i("LuckyPendantHelper", "tryReleasePendant() called; 具体view通知helper进行释放");
        LIZ();
    }

    public final void LIZ() {
        LuckyDogLogger.i("LuckyPendantHelper", "releasePendant() daoliang");
        if (this.g) {
            LuckyDogLogger.i("LuckyPendantHelper", "releasePendant() 已经release释放掉了");
            return;
        }
        this.g = true;
        InterfaceC20481314yO interfaceC20481314yO = this.a;
        if (interfaceC20481314yO != null) {
            interfaceC20481314yO.LIZLLL();
        }
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZ(this);
        }
        InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
        if (interfaceC1153320g0d != null) {
            interfaceC1153320g0d.LJFF(this);
        }
        InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
        if (interfaceC470200IPf != null) {
            interfaceC470200IPf.LIZIZ(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    @Override // X.InterfaceC1158080g8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL(java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r1 = "LuckyPendantHelper"
            java.lang.String r0 = "canShowPendant() called;"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            java.lang.String r0 = "old_pendant"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L31
            java.lang.String r0 = "task_pendant"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L31
            X.14xB r0 = r2.k
            X.14ze r0 = r0.LIZLLL()
            if (r0 == 0) goto L2f
            java.util.List r0 = r0.LJIIJ()
            if (r0 == 0) goto L2f
            boolean r1 = r0.contains(r3)
            r0 = 1
            if (r1 != r0) goto L2f
        L2c:
            r2.f = r0
            return r0
        L2f:
            r0 = 0
            goto L2c
        L31:
            boolean r0 = r2.f
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20481114yM.LJIILLIIL(java.lang.String):boolean");
    }

    @Override // X.InterfaceC470190IPe
    public final void LJFF(String str) {
        InterfaceC20481514yQ interfaceC20481514yQ;
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "onRuleChanged onCall; 规则发生变化，重新判断规则，也需要走互斥逻辑", MapsKt__MapsKt.mapOf(TuplesKt.to("task_key", this.j), TuplesKt.to("ruleId", str)), null);
        String str2 = this.c;
        if (str2 != null && (interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class)) != null) {
            interfaceC20481514yQ.LIZJ(str2, this.d);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LuckyDogLogger.i("LuckyPendantHelper", "onRuleChanged() lastScene为空了");
    }

    public final void LIZJ(LuckyTimerStatus luckyTimerStatus) {
        int iLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateTimerStatus() called; status = ");
        sb.append(luckyTimerStatus);
        LuckyDogLogger.i("LuckyPendantHelper", StringBuilderCache.release(sb));
        if (this.g) {
            LuckyDogLogger.i("LuckyPendantHelper", "updateTimerStatus() 已经销毁释放了");
            return;
        }
        InterfaceC20481314yO interfaceC20481314yO = this.a;
        if (interfaceC20481314yO != null) {
            interfaceC20481314yO.LJIILJJIL(luckyTimerStatus);
        }
        int i = C20479614y7.LIZ[luckyTimerStatus.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    LuckyDogLogger.i("LuckyPendantHelper", "updateTimerStatus() 其他状态");
                    return;
                }
                LuckyDogLogger.i("LuckyPendantHelper", "updateTimerStatus() 任务完成，延迟释放挂件");
                C20489114ze c20489114zeLIZLLL = this.k.LIZLLL();
                if (c20489114zeLIZLLL == null || (iLIZJ = c20489114zeLIZLLL.LIZJ()) <= 0) {
                    iLIZJ = 60;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("delayReleasePendant() 延迟释放导量挂件； exitDuration = ");
                sb2.append(iLIZJ);
                LuckyDogLogger.i("LuckyPendantHelper", StringBuilderCache.release(sb2));
                this.h.postDelayed(new Runnable() { // from class: X.14yP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ();
                    }
                }, iLIZJ * 1000);
                return;
            }
            LuckyDogLogger.i("LuckyPendantHelper", "updateTimerStatus() 任务过期，或者失败，释放挂件");
            LIZ();
            return;
        }
        LuckyDogLogger.i("LuckyPendantHelper", "updateTimerStatus() 内部计时上报失败了，不需要重试");
    }

    @Override // X.InterfaceC1153530g0y
    public final void LJIIIIZZ(String str, C1222370ho0 c1222370ho0) {
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "onEnterScene onCall", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("task_key", this.j), TuplesKt.to(MiPushMessage.KEY_EXTRA, c1222370ho0)), null);
        this.c = str;
        this.d = c1222370ho0;
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZJ(str, c1222370ho0);
        }
    }

    @Override // X.InterfaceC1158080g8J
    public final void LJIIIZ(String str, C1222370ho0 c1222370ho0) {
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "removePendant onCall, 互斥处理后, 不能展示当前挂件, 移除当前挂件", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("task_key", this.j), TuplesKt.to(MiPushMessage.KEY_EXTRA, c1222370ho0)), null);
        InterfaceC20481314yO interfaceC20481314yO = this.a;
        if (interfaceC20481314yO != null) {
            interfaceC20481314yO.LJIILIIL(c1222370ho0);
        }
    }

    public C20481114yM(C20473814xB c20473814xB, JSONObject jSONObject) {
        InterfaceC20481314yO interfaceC20481314yOLIZLLL;
        Map<String, List<String>> mapLJII;
        List<String> list;
        InterfaceC470200IPf interfaceC470200IPf;
        this.k = c20473814xB;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyPendantHelper_<init>_mHandler");
        this.h = transmitHandler;
        String strLJFF = c20473814xB.LJFF();
        this.j = strLJFF;
        C20489114ze c20489114zeLIZLLL = c20473814xB.LIZLLL();
        String strLJIIIIZZ = (c20489114zeLIZLLL == null || (strLJIIIIZZ = c20489114zeLIZLLL.LJIIIIZZ()) == null) ? "" : strLJIIIIZZ;
        InterfaceC20480914yK interfaceC20480914yK = (InterfaceC20480914yK) C1127650fLE.LIZ(InterfaceC20480914yK.class);
        if (interfaceC20480914yK != null) {
            interfaceC20481314yOLIZLLL = interfaceC20480914yK.LIZLLL(strLJIIIIZZ);
        } else {
            interfaceC20481314yOLIZLLL = null;
        }
        this.a = interfaceC20481314yOLIZLLL;
        if (interfaceC20481314yOLIZLLL != null) {
            interfaceC20481314yOLIZLLL.LJIIJ(c20473814xB, jSONObject, this);
        }
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "LuckyPendantHelper init onCall", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("task_key", strLJFF)), null);
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZIZ(this);
        }
        C20489114ze c20489114zeLIZLLL2 = c20473814xB.LIZLLL();
        List<String> listLJIIJ = c20489114zeLIZLLL2 != null ? c20489114zeLIZLLL2.LJIIJ() : null;
        this.b = listLJIIJ;
        if (listLJIIJ != null && (!listLJIIJ.isEmpty())) {
            InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d != null) {
                interfaceC1153320g0d.LIZJ(this, listLJIIJ);
            }
            for (Object obj : listLJIIJ) {
                C20489114ze c20489114zeLIZLLL3 = this.k.LIZLLL();
                if (c20489114zeLIZLLL3 != null && (mapLJII = c20489114zeLIZLLL3.LJII()) != null && (list = mapLJII.get(obj)) != null && (!list.isEmpty()) && (interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class)) != null) {
                    interfaceC470200IPf.LJ(this, list);
                }
            }
        }
        this.i = SharePrefHelper.getInstance().getPref("timer_quit_scene_robust", Boolean.FALSE);
    }

    @Override // X.InterfaceC1158080g8J
    public final void LIZIZ(String str, C1222370ho0 c1222370ho0) throws JSONException {
        List<String> listLJIIJ;
        C20489114ze c20489114zeLIZLLL;
        Map<String, List<String>> mapLJII;
        List<String> list;
        InterfaceC470200IPf interfaceC470200IPf;
        List<InterfaceC470180IPd> listLIZJ;
        C20489114ze c20489114zeLIZLLL2 = this.k.LIZLLL();
        if (c20489114zeLIZLLL2 != null && (listLJIIJ = c20489114zeLIZLLL2.LJIIJ()) != null && listLJIIJ.contains(str)) {
            Gson gson = C1155680g4R.LIZ;
            C1155680g4R.LIZJ("LuckyDogTimerComponent", "handleRuleList onCall, 命中任务场景", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("task_key", this.j)), null);
            C20473814xB c20473814xB = this.k;
            if (c20473814xB != null && (c20489114zeLIZLLL = c20473814xB.LIZLLL()) != null && (mapLJII = c20489114zeLIZLLL.LJII()) != null && (list = mapLJII.get(str)) != null && (interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class)) != null && (listLIZJ = interfaceC470200IPf.LIZJ(list)) != null && (!listLIZJ.isEmpty())) {
                for (InterfaceC470180IPd interfaceC470180IPd : listLIZJ) {
                    if (!interfaceC470180IPd.LJ()) {
                        Gson gson2 = C1155680g4R.LIZ;
                        C1155680g4R.LIZJ("LuckyDogTimerComponent", "handleRuleList onCall, 展示挂件被规则拦截", MapsKt__MapsKt.mapOf(TuplesKt.to("rule", interfaceC470180IPd.getClass().getSimpleName()), TuplesKt.to("task_key", this.j)), null);
                        InterfaceC20481314yO interfaceC20481314yO = this.a;
                        if (interfaceC20481314yO != null) {
                            interfaceC20481314yO.LJIILIIL(c1222370ho0);
                            return;
                        }
                        return;
                    }
                }
            }
            InterfaceC20481314yO interfaceC20481314yO2 = this.a;
            if (interfaceC20481314yO2 != null) {
                interfaceC20481314yO2.LIZIZ(str, c1222370ho0);
            }
            if (this.e) {
                return;
            }
            this.e = true;
            LuckyNewTimerManager.LJIILLIIL.getClass();
            LuckyDogEventHelper.LJ("show_pendant", "show_pendant", C20465214vn.LIZ(LuckyNewTimerManager.LJI), this.k.LJFF(), "cross");
            return;
        }
        Gson gson3 = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "handleRuleList onCall, 进入的场景任务未配置", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("task_key", this.j)), null);
    }

    @Override // X.InterfaceC1153530g0y
    public final void LJIIJ(String str, C1222370ho0 c1222370ho0) {
        List<String> listLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onQuitScene() called; scene = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyPendantHelper", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(this.c, str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("last_scene", this.c);
                jSONObject.put("quit_scene", str);
                LuckyDogAppLog.onAppLogEvent("general_timer_quit_error", jSONObject);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantHelper", "reportQuitSceneError", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("LuckyPendantHelper", th.getLocalizedMessage(), th);
            }
            if (this.i) {
                LuckyDogLogger.i("LuckyPendantHelper", "当前场景不是要quit的场景，直接return");
                return;
            }
        }
        C20489114ze c20489114zeLIZLLL = this.k.LIZLLL();
        if (c20489114zeLIZLLL != null && (listLJIIJ = c20489114zeLIZLLL.LJIIJ()) != null && listLJIIJ.contains(str)) {
            Gson gson = C1155680g4R.LIZ;
            C1155680g4R.LIZJ("LuckyDogTimerComponent", "onQuitScene onCall, 匹配场景退出, 隐藏挂件", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, str), TuplesKt.to("task_key", this.j)), null);
            this.c = null;
            InterfaceC20481314yO interfaceC20481314yO = this.a;
            if (interfaceC20481314yO != null) {
                interfaceC20481314yO.LJIILIIL(c1222370ho0);
            }
        }
    }
}
