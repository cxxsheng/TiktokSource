package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.CheckStage;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.pushchecker.ImPushCheckStage;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIssueFixSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1899150zPa {
    public C2246391CpO LIZ;
    public final Map<ImPushCheckStage, ArrayList<Method>> LIZIZ = new LinkedHashMap();
    public final ConcurrentHashMap<ImPushCheckStage, CopyOnWriteArrayList<Method>> LIZJ = new ConcurrentHashMap<>();
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final boolean LJ = InnerPushIssueFixSettings.imPushConcurrentErrorFix();

    public final void LIZIZ() {
        if (this.LJ) {
            if (!this.LIZLLL.get()) {
                synchronized (this) {
                    if (this.LIZLLL.get()) {
                        return;
                    }
                    try {
                        Method[] methods = getClass().getMethods();
                        Intrinsics.checkNotNull(methods);
                        for (Method method : methods) {
                            CheckStage checkStage = (CheckStage) method.getAnnotation(CheckStage.class);
                            if (checkStage != null && checkStage.value() != null) {
                                CopyOnWriteArrayList<Method> copyOnWriteArrayList = this.LIZJ.get(checkStage.value());
                                if (copyOnWriteArrayList == null) {
                                    ConcurrentHashMap<ImPushCheckStage, CopyOnWriteArrayList<Method>> concurrentHashMap = this.LIZJ;
                                    ImPushCheckStage imPushCheckStageValue = checkStage.value();
                                    CopyOnWriteArrayList<Method> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                                    copyOnWriteArrayList2.add(method);
                                    concurrentHashMap.put(imPushCheckStageValue, copyOnWriteArrayList2);
                                } else {
                                    copyOnWriteArrayList.add(method);
                                }
                            }
                        }
                        if (!this.LIZJ.isEmpty()) {
                            this.LIZLLL.set(true);
                        }
                        Collection<CopyOnWriteArrayList<Method>> collectionValues = this.LIZJ.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        Iterator<T> it = collectionValues.iterator();
                        int size = 0;
                        while (it.hasNext()) {
                            size += ((CopyOnWriteArrayList) it.next()).size();
                        }
                        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "BaseImPushCheckRules_initV2", MapsKt__MapsKt.mapOf(TuplesKt.to("className", getClass().getSimpleName()), TuplesKt.to("methodCachedMap_Size", Integer.valueOf(this.LIZJ.size())), TuplesKt.to("totalMethods", Integer.valueOf(size))));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.no.leg.op.pushchecker.BaseImPushCheckRules", "inv2", "java/lang/Throwable", ProfileManager.VERSION);
                        IMLog2.LJ(IMModuleTag.INNER_PUSH, "BaseImPushCheckRules_initV2", MapsKt__MapsKt.mapOf(TuplesKt.to("className", getClass().getSimpleName()), TuplesKt.to("methodCachedMap_Size", Integer.valueOf(this.LIZJ.size())), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, th)));
                    }
                    return;
                }
            }
            return;
        }
        if (this.LIZIZ.isEmpty()) {
            try {
                Method[] methods2 = getClass().getMethods();
                Intrinsics.checkNotNull(methods2);
                for (Method method2 : methods2) {
                    CheckStage checkStage2 = (CheckStage) method2.getAnnotation(CheckStage.class);
                    if (checkStage2 != null && checkStage2.value() != null) {
                        ArrayList arrayList = (ArrayList) ((LinkedHashMap) this.LIZIZ).get(checkStage2.value());
                        if (arrayList == null) {
                            this.LIZIZ.put(checkStage2.value(), CollectionsKt__CollectionsKt.arrayListOf(method2));
                        } else {
                            arrayList.add(method2);
                        }
                    }
                }
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "BaseImPushCheckRules_init", MapsKt__MapsKt.mapOf(TuplesKt.to("className", getClass().getSimpleName()), TuplesKt.to("methodCachedMap_Size", Integer.valueOf(this.LIZIZ.size()))));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.no.leg.op.pushchecker.BaseImPushCheckRules", "in", "java/lang/Throwable", ProfileManager.VERSION);
                IMLog2.LJ(IMModuleTag.INNER_PUSH, "BaseImPushCheckRules_init", MapsKt__MapsKt.mapOf(TuplesKt.to("className", getClass().getSimpleName()), TuplesKt.to("methodCachedMap_Size", Integer.valueOf(this.LIZIZ.size())), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, th2)));
            }
        }
    }

    public final CheckResult LIZ(C2246391CpO checkContext) {
        Map map;
        Intrinsics.checkNotNullParameter(checkContext, "checkContext");
        try {
            if (this.LJ) {
                map = this.LIZJ;
            } else {
                map = this.LIZIZ;
            }
            for (Map.Entry entry : map.entrySet()) {
                ImPushCheckStage imPushCheckStage = (ImPushCheckStage) entry.getKey();
                Object value = entry.getValue();
                if (imPushCheckStage == ImPushCheckStage.ALL || imPushCheckStage == checkContext.LIZ) {
                    Iterator it = ((Iterable) value).iterator();
                    while (it.hasNext()) {
                        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke((Method) it.next(), this, new Object[0]);
                        if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof CheckResult) {
                            return (CheckResult) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        }
                    }
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.pushchecker.BaseImPushCheckRules", "execCheck", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJ(IMModuleTag.INNER_PUSH, "BaseImPushCheckRules_execCheck", MapsKt__MapsKt.mapOf(TuplesKt.to("className", getClass().getSimpleName()), TuplesKt.to("methodCachedMap_Size", Integer.valueOf(this.LIZIZ.size())), TuplesKt.to("methodCachedMapV2_Size", Integer.valueOf(this.LIZJ.size())), TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, e)));
            return null;
        }
    }
}
