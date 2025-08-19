package X;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.IMglHostAppService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppLifeCycleManager;
import com.ss.android.ugc.aweme.miniapp_api.depend.IMonitorDepend;
import com.ss.android.ugc.aweme.miniapp_api.depend.INetWorkDepend;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame_api.merge.MiniGameUtils;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0x5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809910x5e extends C1810410x6S {
    @Override // X.C1810410x6S, X.C0JKN, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final boolean enableAnchorHandleRequire() {
        return true;
    }

    @Override // X.C0JKN, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final boolean enableGetUserInfo() {
        return true;
    }

    @Override // X.C1810410x6S, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final String getNetCommonParams() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        HashMap map = new HashMap();
        INetWorkDepend netWorkDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getNetWorkDepend();
        if (netWorkDepend != null) {
            netWorkDepend.putCommonParams(map, true);
        }
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.ip.bdp34", "gnet1comp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // X.C1810410x6S, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final void uploadAlog(String str) {
        long j = 1000;
        long jCurrentTimeMillis = (System.currentTimeMillis() / j) - 10800;
        long jCurrentTimeMillis2 = System.currentTimeMillis() / j;
        IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.uploadAlogHandler(jCurrentTimeMillis, jCurrentTimeMillis2);
        }
    }

    @Override // X.C1810410x6S, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final void updateRecentlyUsedRecord(final String str) {
        if (MiniGameService.inst().getBaseLibDepend().getLoginModel().isLogin) {
            StringBuilder sb = new StringBuilder();
            for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
                String className = stackTraceElement.getClassName();
                String methodName = stackTraceElement.getMethodName();
                sb.append("className = ");
                sb.append(className);
                sb.append(", methodName = ");
                sb.append(methodName);
            }
            if (TextUtils.isEmpty(MiniGameUtils.getAppId(str))) {
                MiniGameService.inst().getBaseLibDepend().log(3, "MICRO_APP_ID", sb.toString());
            }
            MiniGameService.inst().getBaseLibDepend().callInBackground(new Runnable() { // from class: X.0x5E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (MiniGameService.inst().getBaseLibDepend().updateMicroAppRecord(str).isFresh) {
                            MiniGameService.inst().getRouterDepend().updateMicroRecord();
                            MiniGameService.inst().getRouterDepend().fetchAnchorList();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ut.MiniAppUtils$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        MiniGameService.inst().getBaseLibDepend().catchException(e);
                    }
                }
            });
        }
    }

    @Override // X.C1810410x6S, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final Boolean anchorRequire(String str, String str2) {
        if (!Intrinsics.areEqual("ADD", str) && !Intrinsics.areEqual(str, "REMOVE") && !Intrinsics.areEqual(str, "REPLACE")) {
            return Boolean.FALSE;
        }
        IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend != null) {
            baseLibDepend.addMiniAppAnchorEvent(str2, str);
        }
        return Boolean.TRUE;
    }

    @Override // X.C1810410x6S, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final void handleMiniAppToFavoriteMiniAppList(String str, int i) {
        IMiniGameBaseLibDepend baseLibDepend;
        if (i != 0) {
            if (i == 1 && (baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend()) != null) {
                baseLibDepend.updateMiniAppFavoriteStatus(str, 2);
                return;
            }
            return;
        }
        IMiniGameBaseLibDepend baseLibDepend2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
        if (baseLibDepend2 == null) {
            return;
        }
        baseLibDepend2.updateMiniAppFavoriteStatus(str, 1);
    }

    @Override // X.C1810410x6S, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final void logMisc(String str, String str2) {
        try {
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend != null) {
                Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
                Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
                if (str2 == null) {
                    return;
                }
                baseLibDepend.appLogMisc(hostApplication, str, new JSONObject(str2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.bd.se.ip.bdp34", "lmis4", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JKN, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final void onMiniAppLifeCycleChange(String str, String str2) {
        IMiniGameBaseLibDepend baseLibDepend;
        Activity curForeGroundActivity;
        if (str2 != null) {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("miniAppId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            if (Intrinsics.areEqual(str, "open")) {
                MiniAppLifeCycleManager.INSTANCE.setCurrentForegroundMiniAppId(strOptString);
                return;
            }
            if (!Intrinsics.areEqual(str, "close")) {
                return;
            }
            MiniAppLifeCycleManager miniAppLifeCycleManager = MiniAppLifeCycleManager.INSTANCE;
            if (TextUtils.equals(miniAppLifeCycleManager.getCurrentForegroundMiniAppId(), strOptString)) {
                miniAppLifeCycleManager.setCurrentForegroundMiniAppId(null);
            }
            miniAppLifeCycleManager.setLastTimeReceiveMiniAppLifecycleClose(System.currentTimeMillis());
            String string = JSONObjectProtectorUtils.getString(jSONObject, "miniAppStopReason");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (TextUtils.equals(string, "click_close_btn") && MiniGameService.inst().getRouterDepend().getShowMiniAppFreshGuideDialogCache() && (curForeGroundActivity = MiniGameService.inst().getRouterDepend().getCurForeGroundActivity()) != null) {
                MiniGameService.inst().getRouterDepend().showMiniAppFreshGuide(curForeGroundActivity);
                MiniGameService.inst().getRouterDepend().setShowMiniAppFreshGuideDialogCache();
            }
            if (!C1809900x5d.LIZ || (baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend()) == null) {
                return;
            }
            baseLibDepend.unregisterLiveStreamEndListener();
        }
    }

    @Override // X.C0JKN, com.minigame.merge.miniapp.process.bdpipc.BdpHostSupportService
    public final void callHostLifecycleAction(String str, String str2, int i) {
        IMonitorDepend monitorDepend;
        Application hostApplication = ((IMglHostAppService) BdpManager.getInst().getService(IMglHostAppService.class)).getHostApplication();
        Intrinsics.checkNotNullExpressionValue(hostApplication, "getHostApplication(...)");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.equals("onResume", str)) {
                IMonitorDepend monitorDepend2 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getMonitorDepend();
                if (monitorDepend2 != null) {
                    monitorDepend2.onResume(hostApplication, str2, i);
                    return;
                }
                return;
            }
            if (TextUtils.equals("onPause", str)) {
                IMonitorDepend monitorDepend3 = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getMonitorDepend();
                if (monitorDepend3 == null) {
                    return;
                }
                monitorDepend3.onPause(hostApplication, str2, i);
                return;
            }
            if (!TextUtils.equals("onCreate", str) || (monitorDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getMonitorDepend()) == null) {
                return;
            }
            monitorDepend.onActivityCreate(str2);
        }
    }
}
