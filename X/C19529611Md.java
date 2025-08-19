package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GAppOrderDownloader;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.gamecenter.base.order.IOrderDownloader;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DownloadShortInfo;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19529611Md {
    public static final AtomicBoolean LIZ = new AtomicBoolean();

    public static void LIZ(Context context) {
        final Context applicationContext;
        if (!LIZ.compareAndSet(false, true)) {
            return;
        }
        Map<String, Object> liveSettings = null;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        try {
            GameCPLogger.LIZ("GameCenterBridge", "prepare bridge");
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                liveSettings = iGameCPService.getLiveSettings();
            }
            GameCenterBase.LJIIIIZZ().prepareLiveSettings(liveSettings);
            GAppOrderDownloader.getInstance().registerCurUserIdGetter(new IOrderDownloader.CurUserIdGetter() { // from class: X.11Mp
                @Override // com.bytedance.gamecenter.base.order.IOrderDownloader.CurUserIdGetter
                public final String getCurUserId() {
                    return HostProxy.getHostService().getUserService().getCurUserId();
                }
            });
            GAppOrderDownloader.getInstance().LIZIZ();
            GameCenterBase.LJIIIIZZ().setGameCPBridge(new IGameCPBridge() { // from class: X.11Ma
                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final boolean LIZIZ(String str) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        return iDownloadOuterServiceP.LL(str);
                    }
                    return false;
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final void LJIILLIIL(DownloadShortInfo downloadShortInfo) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        iDownloadOuterServiceP.LJIILLIIL(downloadShortInfo);
                    }
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final boolean LJIL(String str) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        return iDownloadOuterServiceP.LJIL(str);
                    }
                    return false;
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final void LJJIFFI(String str) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        iDownloadOuterServiceP.LJJIFFI(str);
                    }
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final void updateDownloadStatus(JSONObject jSONObject) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        iDownloadOuterServiceP.updateDownloadStatus(jSONObject);
                    }
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final boolean LIZ(JSONObject extraObj) {
                    IGameCPService iGameCPService2;
                    IDownloadOuterService iDownloadOuterServiceP;
                    Pair<Boolean, String> pairLJLJJI;
                    Intrinsics.checkNotNullParameter(extraObj, "extraObj");
                    if (applicationContext == null || (iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) == null || (iDownloadOuterServiceP = iGameCPService2.p()) == null || (pairLJLJJI = iDownloadOuterServiceP.LJLJJI(applicationContext, extraObj, false)) == null) {
                        return false;
                    }
                    return pairLJLJJI.getFirst().booleanValue();
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final void LJI(DownloadShortInfo downloadShortInfo, int i) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        iDownloadOuterServiceP.LJI(downloadShortInfo, i);
                    }
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final Pair<String, Integer> LJIIIZ(String str, String str2, String from) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    Intrinsics.checkNotNullParameter(from, "from");
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        return iDownloadOuterServiceP.LJIIIZ(str, str2, from);
                    }
                    return null;
                }

                @Override // com.bytedance.gamecenter.base.IGameCPBridge
                public final boolean LJJ(String str, String str2, Double d) {
                    IDownloadOuterService iDownloadOuterServiceP;
                    IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                    if (iGameCPService2 != null && (iDownloadOuterServiceP = iGameCPService2.p()) != null) {
                        return iDownloadOuterServiceP.LJJ(str, str2, d);
                    }
                    return false;
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.do.gam136", "pre2", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZIZ("GameCenterBridge", "e = " + e);
        }
    }
}
