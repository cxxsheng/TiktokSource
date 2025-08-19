package X;

import android.app.Activity;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110830eu6 {
    public static LoadingDialog LIZ;
    public static WeakReference<Activity> LIZIZ;
    public static final ConcurrentHashMap<String, TimerTask> LIZJ = new ConcurrentHashMap<>();

    public static boolean LIZ(DesktopRequestData desktopRequestData, C1110030eso c1110030eso) {
        String strLIZIZ;
        AbstractC1110790eu2 abstractC1110790eu2;
        C1110980euL c1110980euLLJ;
        C1110520etb c1110520etbLIZ;
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        if (c1110030eso != null && (c1110520etbLIZ = c1110030eso.LIZ()) != null) {
            strLIZIZ = c1110520etbLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        boolean z = true;
        if (Intrinsics.areEqual(strLIZIZ, "home_tab_bubble")) {
            return true;
        }
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        String str = desktopRequestData.LIZ;
        desktopAppManager.getClass();
        AbstractC1110330etI abstractC1110330etILJII = DesktopAppManager.LJII(str);
        if ((abstractC1110330etILJII instanceof AbstractC1110790eu2) && (abstractC1110790eu2 = (AbstractC1110790eu2) abstractC1110330etILJII) != null && (c1110980euLLJ = abstractC1110790eu2.LJ(desktopRequestData, null)) != null) {
            C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
            if (homeTabPzAbility != null) {
                homeTabPzAbility.CU0();
                z = C1791570wc4.LIZ.LIZLLL(c1110980euLLJ).LIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkCanShowByEzHome, result =");
            sb.append(z);
            sb.append(", config:component id =");
            sb.append(c1110980euLLJ.LIZIZ);
            sb.append(", tab id = ");
            sb.append(c1110980euLLJ.LIZLLL);
            sb.append(", type = ");
            sb.append(c1110980euLLJ.LIZ.getDesc());
            ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
        }
        return z;
    }

    public static void LIZIZ(DesktopRequestData desktopRequestData, String status) {
        AbstractC1110790eu2 abstractC1110790eu2;
        C1110980euL c1110980euLLJ;
        C1BXY homeTabPzAbility;
        C1BXY homeTabPzAbility2;
        C1BXY homeTabPzAbility3;
        Intrinsics.checkNotNullParameter(desktopRequestData, "desktopRequestData");
        Intrinsics.checkNotNullParameter(status, "status");
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        String str = desktopRequestData.LIZ;
        desktopAppManager.getClass();
        AbstractC1110330etI abstractC1110330etILJII = DesktopAppManager.LJII(str);
        if ((abstractC1110330etILJII instanceof AbstractC1110790eu2) && (abstractC1110790eu2 = (AbstractC1110790eu2) abstractC1110330etILJII) != null && (c1110980euLLJ = abstractC1110790eu2.LJ(desktopRequestData, null)) != null) {
            int iHashCode = status.hashCode();
            if (iHashCode != 3202370) {
                if (iHashCode != 3529469) {
                    if (iHashCode == 951516156 && status.equals("consume") && (homeTabPzAbility3 = EzHomePage.INSTANCE.getHomeTabPzAbility()) != null) {
                        homeTabPzAbility3.CU0();
                        C1791570wc4.LIZ.LIZ(c1110980euLLJ);
                        return;
                    }
                    return;
                }
                if (!status.equals("show") || (homeTabPzAbility2 = EzHomePage.INSTANCE.getHomeTabPzAbility()) == null) {
                    return;
                }
                homeTabPzAbility2.CU0();
                C1791570wc4.LIZ.LIZJ(c1110980euLLJ);
                return;
            }
            if (!status.equals("hide") || (homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility()) == null) {
                return;
            }
            homeTabPzAbility.CU0();
            C1791570wc4.LIZ.LIZIZ(c1110980euLLJ);
        }
    }

    public static void LIZJ(final DesktopRequestData requestData, boolean z, final InterfaceC1110430etS interfaceC1110430etS) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        try {
            if (!SettingsManager.getInstance().getBooleanValue("desktop_guide_timeout_config_for_pitaya", true)) {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.ex.des19", "isusedes4gutim2con", "java/lang/Exception", ProfileManager.VERSION);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(requestData.LIZ);
        sb.append(requestData.getEnterFrom());
        String strRelease = StringBuilderCache.release(sb);
        if (z) {
            ALog.i("DesktopComponentGuideUt", "setShowDesktopGuideTimeoutTask: clear task");
            ConcurrentHashMap<String, TimerTask> concurrentHashMap = LIZJ;
            TimerTask timerTask = concurrentHashMap.get(strRelease);
            if (timerTask != null) {
                timerTask.cancel();
            }
            concurrentHashMap.remove(strRelease);
            return;
        }
        ConcurrentHashMap<String, TimerTask> concurrentHashMap2 = LIZJ;
        TimerTask timerTask2 = concurrentHashMap2.get(strRelease);
        if (timerTask2 != null) {
            timerTask2.cancel();
        }
        concurrentHashMap2.remove(strRelease);
        PthreadTimer pthreadTimer = new PthreadTimer("DesktopComponentGuideUtil");
        long longValue = 500;
        try {
            longValue = SettingsManager.getInstance().getLongValue("desktop_guide_timeout_setting_for_pitaya", 500L);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ug.leg.api.ex.des28", "gtim2ti", "java/lang/Exception", ProfileManager.VERSION);
        }
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0etG
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() {
                DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
                DesktopGuideMonitorModel.LIZ.LIZLLL(requestData, null, null, "pitaya_callback_timeout", "receive_pitaya_data", true);
                C1110350etK c1110350etK = new C1110350etK(new C1110420etR(), new C1110520etb(), new C1110340etJ(), requestData);
                ALog.i("DesktopComponentGuideUt", "setShowDesktopGuideTimeoutTask: pitaya callback timeout");
                InterfaceC1110430etS interfaceC1110430etS2 = interfaceC1110430etS;
                if (interfaceC1110430etS2 != null) {
                    interfaceC1110430etS2.LIZIZ(c1110350etK, "pitaya_callback_timeout");
                }
                C1110830eu6.LIZJ(requestData, true, null);
            }
        };
        pthreadTimer.schedule(transmitTimerTask, longValue);
        LIZJ.put(strRelease, transmitTimerTask);
    }
}
