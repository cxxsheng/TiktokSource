package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabConfig;
import com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FLD, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FLD implements C1FL6 {
    public final String LIZ;
    public final Function1<C1CYI, Unit> LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public ActivityTopicTabInfo LJFF;
    public final C1FLG LJI;
    public C1FLI LJII;
    public final C154W LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.C1FL6
    public final boolean LJFF() {
        return true;
    }

    @Override // X.C1FL6
    public final C1FLI LIZJ() {
        return this.LJII;
    }

    @Override // X.C1FL6
    public final ActivityTopicTabInfo getActivityInfo() {
        return this.LJFF;
    }

    @Override // X.C1FL6
    public final String getTabId() {
        return this.LIZ;
    }

    @Override // X.C1FL6
    public final Pair<Boolean, Long> LIZLLL() {
        return C1FL1.LIZIZ(this.LJFF);
    }

    @Override // X.C1FL6
    public final boolean s2() {
        return this.LJFF.isDisabled();
    }

    @Override // X.C1FL6
    public final void LJ() {
        CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList = C154V.LIZ;
        C154W listener = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        LuckyDogSDK.unregisterActivityStatus(listener);
        this.LJIIIZ = false;
    }

    @Override // X.C1FL6
    public final ActivityTopicTabConfig LJIIIIZZ() {
        C1FLI c1fli = this.LJII;
        if (c1fli != null) {
            return c1fli.LJ;
        }
        return null;
    }

    @Override // X.C1FL6
    public final void LJI() {
        ActivityTopicTabConfig activityTopicTabConfig;
        C1BTG.LIZIZ.LIZLLL("ActivityTab", "[RealTimeActivityTopicConfig]tryUpdateSchema");
        C1FLI c1fli = this.LJII;
        if (c1fli != null && (activityTopicTabConfig = c1fli.LJ) != null) {
            C1FL1.LIZJ(this.LIZ, activityTopicTabConfig);
        }
    }

    @Override // X.C1FL6
    public final void LJII() {
        boolean zLJIIJ = C1BTA.LIZIZ.LJIIJ(this.LIZ, "homepage_home");
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RealTimeActivityTopicConfig] registerActivityStage, exist:");
        sb.append(zLJIIJ);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
        if (!zLJIIJ || this.LJIIIZ) {
            return;
        }
        CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList = C154V.LIZ;
        String entryId = this.LIZJ;
        C154W listener = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(entryId, "entryId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        boolean zRegisterActivityStatus = LuckyDogSDK.registerActivityStatus(entryId, 0L, listener);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[RealTimeActivityTopicConfig] registerActivityStage, timeFailed:");
        sb2.append(this.LIZLLL);
        sb2.append(", ret:");
        sb2.append(zRegisterActivityStatus);
        c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb2));
        if (this.LIZLLL && zRegisterActivityStatus) {
            LJIIIZ("time_init");
        }
        this.LIZLLL = false;
        this.LJIIIZ = true;
    }

    public final void LJIIIZ(final String str) {
        TransmitHandler transmitHandler;
        synchronized (C1FLQ.LIZ) {
            if (C1FLQ.LIZJ == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("hp_realtime_activity");
                C1FLQ.LIZIZ = pthreadHandlerThreadV2;
                Intrinsics.checkNotNull(pthreadHandlerThreadV2);
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                PthreadHandlerThreadV2 pthreadHandlerThreadV22 = C1FLQ.LIZIZ;
                Intrinsics.checkNotNull(pthreadHandlerThreadV22);
                TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV22.getLooper());
                QmiHandler.setName2(transmitHandler2, "ActivityTabRealTimeHandler_tryGetHandler_handler");
                C1FLQ.LIZJ = transmitHandler2;
            }
            transmitHandler = C1FLQ.LIZJ;
            Intrinsics.checkNotNull(transmitHandler);
        }
        transmitHandler.post(new Runnable() { // from class: X.1FLE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair pair;
                ActivityTopicTabConfig tabConfig;
                C1FLP c1flp;
                String strLIZIZ;
                String strLIZIZ2;
                String strLIZJ;
                Object objValueOf;
                boolean z;
                ActivityTopicTabInfo activityTopicTabInfo;
                final C1FLD c1fld = this.a;
                String str2 = str;
                if (c1fld.LJ) {
                    C2309371FKy.LIZLLL(c1fld.LIZ, str2, new C1FLU(0, 2), new C1FLU(0, 2), null, null, null, null);
                    return;
                }
                ActivityTopicTabInfo activityTopicTabInfo2 = c1fld.LJFF;
                C1FLO c1floLIZIZ = C1FLF.LIZIZ(c1fld.LIZJ);
                if (c1floLIZIZ.LIZJ == null) {
                    C1BTG c1btg = C1BTG.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[RealTimeActivityTopicConfig]findResetDefaultData, failed: ");
                    sb.append(c1floLIZIZ.LIZ);
                    sb.append(", ");
                    sb.append(c1floLIZIZ.LIZIZ);
                    c1btg.LIZLLL("ActivityTab", StringBuilderCache.release(sb));
                } else {
                    C1BTG c1btg2 = C1BTG.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[RealTimeActivityTopicConfig]findResetDefaultData, defaultData.version=");
                    sb2.append(c1floLIZIZ.LIZJ.getVersion());
                    sb2.append(",  config.version=");
                    sb2.append(c1fld.LJFF.getVersion());
                    String strRelease = StringBuilderCache.release(sb2);
                    if (!HpHomeLogPerformanceOptExp.LIZ()) {
                        c1btg2.getClass();
                        PLog.LJFF("ActivityTab", strRelease);
                    }
                    if (c1floLIZIZ.LIZJ.getVersion() <= c1fld.LJFF.getVersion()) {
                        c1floLIZIZ = new C1FLO(0, 1, null);
                    }
                }
                if (c1floLIZIZ.LIZ == 0 && c1floLIZIZ.LIZIZ == 0 && (activityTopicTabInfo = c1floLIZIZ.LIZJ) != null) {
                    c1fld.LJFF = activityTopicTabInfo;
                }
                if (c1fld.LJ != c1fld.LJFF.isDisabled() && c1fld.LJFF.isDisabled()) {
                    c1fld.LJ = true;
                    C2309371FKy.LIZLLL(c1fld.LIZ, str2, new C1FLO(c1floLIZIZ.LIZ, 3, c1floLIZIZ.LIZJ), new C1FLU(0, 3), null, null, activityTopicTabInfo2, c1fld.LJFF);
                    CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList = C154V.LIZ;
                    String tabId = c1fld.LIZ;
                    boolean zIsDisabled = c1fld.LJFF.isDisabled();
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    C1BTG c1btg3 = C1BTG.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("triggerActivityOffline: ");
                    sb3.append(tabId);
                    sb3.append(", ");
                    sb3.append(zIsDisabled);
                    c1btg3.LIZLLL("HomepageActivityStageService", StringBuilderCache.release(sb3));
                    Iterator<InterfaceC2248871CtO> it = C154V.LIZ.iterator();
                    while (it.hasNext()) {
                        InterfaceC2248871CtO next = it.next();
                        if (next != null) {
                            next.LIZ(zIsDisabled);
                        }
                    }
                    return;
                }
                C1FLI c1fli = c1fld.LJII;
                String entryId = c1fld.LIZJ;
                Intrinsics.checkNotNullParameter(entryId, "entryId");
                CopyOnWriteArrayList<InterfaceC2248871CtO> copyOnWriteArrayList2 = C154V.LIZ;
                ActivityStageBean entranceStartData = LuckyDogSDK.getEntranceStartData(entryId);
                if (entranceStartData == null) {
                    C1BTG c1btg4 = C1BTG.LIZIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append('[');
                    sb4.append("RealTimeDataManager");
                    sb4.append("]findActivityStage: stage is null");
                    c1btg4.LIZLLL("ActivityTab", StringBuilderCache.release(sb4));
                    pair = new Pair(3, null);
                } else if (entranceStartData.LJIIIZ) {
                    C1BTG c1btg5 = C1BTG.LIZIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append('[');
                    sb5.append("RealTimeDataManager");
                    sb5.append("]findActivityStage: timeFailed");
                    c1btg5.LIZLLL("ActivityTab", StringBuilderCache.release(sb5));
                    pair = new Pair(1, null);
                } else {
                    String str3 = entranceStartData.LIZIZ;
                    if (str3 != null && str3.length() != 0) {
                        pair = TuplesKt.to(0, entranceStartData);
                    } else {
                        C1BTG c1btg6 = C1BTG.LIZIZ;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append('[');
                        sb6.append("RealTimeDataManager");
                        sb6.append("]findActivityStage: resource id empty");
                        c1btg6.LIZLLL("ActivityTab", StringBuilderCache.release(sb6));
                        pair = new Pair(2, null);
                    }
                }
                int iIntValue = ((Number) pair.getFirst()).intValue();
                ActivityStageBean activityStageBean = (ActivityStageBean) pair.getSecond();
                C1BTG c1btg7 = C1BTG.LIZIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("findHotSwitchStage, ");
                sb7.append(str2);
                sb7.append(", ");
                sb7.append(iIntValue);
                c1btg7.LIZLLL("ActivityTab", StringBuilderCache.release(sb7));
                if (iIntValue == 0) {
                    if (activityStageBean == null) {
                        strLIZIZ = null;
                        c1flp = new C1FLP(1, -1, null);
                    } else {
                        c1flp = C1FLF.LIZ(c1fld.LIZJ, activityStageBean);
                        strLIZIZ = null;
                    }
                } else if ((iIntValue != 2 && iIntValue != 3) || (tabConfig = c1fld.LJFF.getTabConfig()) == null) {
                    strLIZIZ = null;
                    c1flp = new C1FLP(1, iIntValue, null);
                } else {
                    c1flp = new C1FLP(1, iIntValue, new C1FLI(c1fld.LIZJ, "", "", c1fld.LJFF.getVersion(), tabConfig));
                    strLIZIZ = null;
                }
                if (c1flp.LIZJ == null) {
                    c1btg7.LIZLLL("ActivityTab", "[RealTimeActivityTopicConfig]triggerHotSwitch, newStage:empty");
                    C2309371FKy.LIZLLL(c1fld.LIZ, str2, c1floLIZIZ, c1flp, c1fli, c1fli, activityTopicTabInfo2, c1fld.LJFF);
                    return;
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("[RealTimeActivityTopicConfig]triggerHotSwitch, newStage:");
                sb8.append(c1flp.LIZJ.LIZIZ());
                sb8.append(", ");
                sb8.append(c1flp.LIZJ.LIZJ());
                sb8.append(", ");
                sb8.append(c1flp.LIZJ.LIZLLL());
                c1btg7.LIZLLL("ActivityTab", StringBuilderCache.release(sb8));
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("[RealTimeActivityTopicConfig]triggerHotSwitch, targetStageInfo:");
                C1FLI c1fli2 = c1fld.LJII;
                if (c1fli2 != null) {
                    strLIZIZ2 = c1fli2.LIZIZ();
                } else {
                    strLIZIZ2 = strLIZIZ;
                }
                sb9.append(strLIZIZ2);
                sb9.append(", ");
                C1FLI c1fli3 = c1fld.LJII;
                if (c1fli3 != null) {
                    strLIZJ = c1fli3.LIZJ();
                } else {
                    strLIZJ = strLIZIZ;
                }
                sb9.append(strLIZJ);
                sb9.append(", ");
                C1FLI c1fli4 = c1fld.LJII;
                if (c1fli4 != null) {
                    objValueOf = Integer.valueOf(c1fli4.LIZLLL());
                } else {
                    objValueOf = strLIZIZ;
                }
                sb9.append(objValueOf);
                c1btg7.LIZLLL("ActivityTab", StringBuilderCache.release(sb9));
                String strLIZIZ3 = c1flp.LIZJ.LIZIZ();
                if (c1fli != null) {
                    strLIZIZ = c1fli.LIZIZ();
                }
                if (Intrinsics.areEqual(strLIZIZ3, strLIZIZ) && Intrinsics.areEqual(c1flp.LIZJ.LIZJ(), c1fli.LIZJ()) && Intrinsics.areEqual(c1flp.LIZJ.LIZ(), c1fli.LIZ()) && c1flp.LIZJ.LIZLLL() == c1fli.LIZLLL()) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("[RealTimeActivityTopicConfig]findHotSwitchStage, isEquals=");
                sb10.append(z);
                c1btg7.LIZLLL("ActivityTab", StringBuilderCache.release(sb10));
                if (z) {
                    c1btg7.LIZLLL("ActivityTab", "[RealTimeActivityTopicConfig]triggerHotSwitch, equals, not switch");
                    C2309371FKy.LIZLLL(c1fld.LIZ, str2, c1floLIZIZ, new C1FLU(c1flp.LIZ, 1), c1fli, c1fli, activityTopicTabInfo2, c1fld.LJFF);
                    return;
                }
                C2309371FKy.LIZLLL(c1fld.LIZ, str2, c1floLIZIZ, c1flp, c1fli, c1flp.LIZJ, activityTopicTabInfo2, c1fld.LJFF);
                C1FLI c1fli5 = c1flp.LIZJ;
                c1btg7.LIZLLL("ActivityTab", "[RealTimeActivityTopicConfig] switchActivity");
                final ActivityTopicTabConfig activityTopicTabConfig = c1fli5.LJ;
                c1fld.LJII = c1fli5;
                c1fld.LJI.LIZ(c1fli5);
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1FLB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean zLJIJJ = C1BTA.LIZIZ.LJIJJ(c1fld.LIZ);
                        C1BTG c1btg8 = C1BTG.LIZIZ;
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("[RealTimeActivityTopicConfig] switchActivityConfig() called with: currentConfig = [");
                        sb11.append(activityTopicTabConfig);
                        sb11.append("], ");
                        sb11.append(activityTopicTabConfig.getActivityId());
                        sb11.append(", inMainTab: ");
                        sb11.append(zLJIJJ);
                        c1btg8.LIZLLL("ActivityTab", StringBuilderCache.release(sb11));
                        if (zLJIJJ) {
                            C1CYI c1cyi = new C1CYI(c1fld.LIZ);
                            Function1<C1CYI, Unit> function1 = c1fld.LIZIZ;
                            if (function1 != null) {
                                function1.invoke(c1cyi);
                            } else {
                                EventBusWrapper.post(c1cyi);
                            }
                        }
                    }
                });
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0190  */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.154W] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1FLD(com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo r33, java.lang.String r34, kotlin.jvm.functions.Function1<? super X.C1CYI, kotlin.Unit> r35) {
        /*
            Method dump skipped, instructions count: 1447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1FLD.<init>(com.ss.android.ugc.aweme.activitytab.data.ActivityTopicTabInfo, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
