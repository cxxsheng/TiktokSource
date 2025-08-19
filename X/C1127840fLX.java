package X;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aweme_luckydog_api.ILuckyDogServiceProvider;
import com.ss.android.ugc.aweme.aweme_luckydog_impl.LuckyDogServiceProviderImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.task.tribute.IPayTributeRuleInit;
import com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.pendant.atom.impl.BasePageService;
import com.ss.android.ugc.pendant.atom.impl.BaseTriggerService;
import com.ss.android.ugc.pendant.atom.impl.PageAtomService;
import com.ss.android.ugc.pendant.core.manager.FloatLayerScheduler;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantLayerFactory;
import com.ss.android.ugc.pendant.new_pendant_frame.factory.IPendantTypeService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantTypeService;
import com.ss.android.ugc.pendant_base.new_pendant_frame.base.PendantLayerFactoryImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0fLX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127840fLX {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    /* JADX WARN: Type inference failed for: r2v7, types: [T, kotlin.Unit] */
    public static void LIZ() {
        IPayTributeRuleInit iPayTributeRuleInitLIZLLL;
        CampaignLogger.INSTANCE.i("PendantServiceHelper", "run: start PageService ");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application context = (Application) applicationContext;
        FloatLayerScheduler floatLayerScheduler = FloatLayerScheduler.a;
        C1127860fLZ c1127860fLZ = new C1127860fLZ();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getService not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1128070fLu)) {
            obj = null;
        }
        c1127860fLZ.LIZ = (InterfaceC1128070fLu) obj;
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
        if (obj3 == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getService not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class).getQualifiedName());
            C1102220egD.LIZIZ("UGPendantServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1126520fJP) {
            obj2 = obj3;
        }
        c1127860fLZ.LIZIZ = (InterfaceC1126520fJP) obj2;
        C1127850fLY c1127850fLY = new C1127850fLY(c1127860fLZ);
        Intrinsics.checkNotNullParameter(context, "context");
        FloatLayerScheduler.b = context;
        FloatLayerScheduler.c = c1127850fLY.LIZ;
        FloatLayerScheduler.d = c1127850fLY.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("init mPageService ");
        sb3.append(C1129030fNS.LIZ.size());
        C1102220egD.LIZJ("FloatLayerScheduler", StringBuilderCache.release(sb3));
        if ((!r2.isEmpty()) && !FloatLayerScheduler.o.getAndSet(true)) {
            C1102220egD.LIZJ("FloatLayerScheduler", "init after");
            floatLayerScheduler.LJFF();
        }
        C1102220egD.LIZJ("FloatLayerScheduler", "layerScheduler");
        IPendantTypeService iPendantTypeServiceLJIIJ = PendantTypeService.LJIIJ();
        if (iPendantTypeServiceLJIIJ.getPendantType() == 2) {
            IPendantLayerFactory iPendantLayerFactoryLJ = PendantLayerFactoryImpl.LJ();
            iPendantTypeServiceLJIIJ.LIZJ();
            iPendantLayerFactoryLJ.LIZIZ();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPayTributeRuleInit.class, false);
        if (serviceFromMap != null) {
            iPayTributeRuleInitLIZLLL = (IPayTributeRuleInit) serviceFromMap;
        } else {
            iPayTributeRuleInitLIZLLL = PayTributeRuleManager.LIZLLL();
        }
        if (iPayTributeRuleInitLIZLLL != null) {
            iPayTributeRuleInitLIZLLL.LIZIZ();
        }
        ?? r2 = Unit.INSTANCE;
        callResult.value = r2;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            CallResult callResult2 = callScope.getCallResult();
            ILuckyDogServiceProvider iLuckyDogServiceProviderLJIILJJIL = LuckyDogServiceProviderImpl.LJIILJJIL();
            if (iLuckyDogServiceProviderLJIILJJIL != null) {
                iLuckyDogServiceProviderLJIILJJIL.LJ();
            }
            callResult2.value = r2;
        }
        callScope.getCallResult();
    }

    public static void LIZIZ() {
        if (LIZ.get()) {
            ALog.i("PendantServiceHelper", "already init");
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            PageAtomService pageAtomService = new PageAtomService();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1101980efp.LIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class));
            if (obj != null && (obj instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1127930fLg.class), pageAtomService);
            C1107010enw c1107010enw = new C1107010enw();
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class));
            if (obj2 != null && (obj2 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj2).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1102270egI.class), c1107010enw);
            C1102580egn c1102580egn = new C1102580egn();
            Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class));
            if (obj3 != null && (obj3 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj3).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1102510egg.class), c1102580egn);
            C1127900fLd c1127900fLd = new C1127900fLd();
            Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1127790fLS.class));
            if (obj4 != null && (obj4 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj4).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1127790fLS.class), c1127900fLd);
            BasePageService basePageService = new BasePageService();
            Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class));
            if (obj5 != null && (obj5 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj5).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1128070fLu.class), basePageService);
            BaseTriggerService baseTriggerService = new BaseTriggerService();
            Object obj6 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class));
            if (obj6 != null && (obj6 instanceof InterfaceC1106010emK)) {
                ((InterfaceC1106010emK) obj6).LJIIIZ();
            }
            concurrentHashMap.put(Reflection.getOrCreateKotlinClass(InterfaceC1126520fJP.class), baseTriggerService);
            EventBusWrapper.post(new Object() { // from class: X.0fLc
            });
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            LIZ();
            C1121410fBA.LIZIZ(jCurrentTimeMillis2, System.currentTimeMillis() - jCurrentTimeMillis3);
            ALog.i("PendantServiceHelper", "state: initInner");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen1.pen15", "ininn", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init error:");
            sb.append(e.getMessage());
            ALog.i("PendantServiceHelper", StringBuilderCache.release(sb));
        }
        LIZ.set(true);
    }

    public static void LIZJ(boolean z) {
        ALog.i("PendantServiceHelper", "initService");
        if (z && PendantConfigImpl.LIZ().isHitPendantPerformance()) {
            return;
        }
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZIZ();
        } else {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0fLa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1127840fLX.LIZIZ();
                }
            });
        }
    }
}
