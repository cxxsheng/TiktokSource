package com.bytedance.android.gamecp_business_api;

import X.C19543011Rh;
import X.C19611511hO;
import android.os.SystemClock;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.bytedance.android.gamecp_business_api.service.IBusinessInnerService;
import com.bytedance.android.gamecp_business_impl.service.inner.BusinessInnerServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;

/* loaded from: classes35.dex */
public final class GameCPManager {
    public static volatile boolean LIZIZ;
    public static final GameCPManager LIZ = new GameCPManager();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    @JvmStatic
    public static final IGameCPService getGameCPService() {
        IBusinessInnerService iBusinessInnerServiceLIZLLL;
        String str;
        IBusinessInnerService iBusinessInnerServiceLIZLLL2;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBusinessInnerService.class, false);
        if (serviceFromMap != null) {
            iBusinessInnerServiceLIZLLL = (IBusinessInnerService) serviceFromMap;
        } else {
            iBusinessInnerServiceLIZLLL = BusinessInnerServiceImpl.LIZLLL();
        }
        if (!iBusinessInnerServiceLIZLLL.isLiveAvailable()) {
            return null;
        }
        if (!LIZIZ) {
            GameCPManager gameCPManager = LIZ;
            if (!LIZIZ) {
                synchronized (gameCPManager) {
                    if (!LIZIZ) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        try {
                            IHostService hostService = HostProxy.getHostService();
                            if (!(hostService instanceof C19611511hO) && C19543011Rh.LIZ.LIZIZ(hostService)) {
                                LIZIZ = true;
                                Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IBusinessInnerService.class, false);
                                if (serviceFromMap2 != null) {
                                    iBusinessInnerServiceLIZLLL2 = (IBusinessInnerService) serviceFromMap2;
                                } else {
                                    iBusinessInnerServiceLIZLLL2 = BusinessInnerServiceImpl.LIZLLL();
                                }
                                iBusinessInnerServiceLIZLLL2.LIZIZ();
                            }
                            boolean z = LIZIZ;
                            if (LIZIZ) {
                                LIZ(hostService);
                            }
                            IHostLogService logService = hostService.getLogService();
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            if (LIZIZ) {
                                str = "success";
                            } else {
                                str = "failed";
                            }
                            linkedHashMap.put("result", str);
                            linkedHashMap.put("init_time", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                            logService.logV3("dygame_tech_gamecp_init", linkedHashMap);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.gam122.gam123", "in", "java/lang/Exception", ProfileManager.VERSION);
                            boolean z2 = LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("GameCPManager init error ");
                            sb.append(e.getMessage());
                            sb.append("!!!");
                            GameCPLogger.LIZIZ("GameCPManager", StringBuilderCache.release(sb));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("spend time: ");
                        sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        StringBuilderCache.release(sb2);
                    }
                }
            } else {
                gameCPManager.getClass();
            }
        }
        return C19543011Rh.LIZ();
    }

    public static void LIZ(IHostService iHostService) {
        if (!LIZJ.compareAndSet(false, true)) {
            return;
        }
        if (iHostService.getHostSettingService().LJJIIJ()) {
            iHostService.getLiveService().LLILII(new Runnable() { // from class: X.11Rg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IGameCPService iGameCPServiceLIZ = C19543011Rh.LIZ();
                    if (iGameCPServiceLIZ != null) {
                        iGameCPServiceLIZ.preLoadDetailLynxCard(null, null);
                    }
                }
            });
            return;
        }
        IGameCPService iGameCPServiceLIZ = C19543011Rh.LIZ();
        if (iGameCPServiceLIZ == null) {
            return;
        }
        iGameCPServiceLIZ.preLoadDetailLynxCard(null, null);
    }
}
