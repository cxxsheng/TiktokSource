package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.model.DeepLinkType;
import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gEv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1162180gEv {
    public static String LIZ;
    public static String LIZIZ;

    public static void LIZIZ() {
        ALog.i("LuckyDeepLinkManager", "trySendLuckyDeepLinkEvent() called; ");
        if (LIZ != null) {
            ALog.i("LuckyDeepLinkManager", "trySendPendingDeepLinkEvent() 处理receive 的pending");
            if (LIZ(LIZ, DeepLinkType.TYPE_RECEIVE)) {
                ALog.i("LuckyDeepLinkManager", "trySendPendingDeepLinkEvent() 处理receivePending完成，置空");
                LIZ = null;
            }
        }
        if (LIZIZ != null) {
            ALog.i("LuckyDeepLinkManager", "trySendPendingDeepLinkEvent() 处理handle 的pending");
            if (LIZ(LIZIZ, DeepLinkType.TYPE_HANDLE)) {
                ALog.i("LuckyDeepLinkManager", "trySendPendingDeepLinkEvent() 处理handlePending完成，置空");
                LIZIZ = null;
            }
        }
    }

    public static boolean LIZ(String str, DeepLinkType deepLinkType) {
        ALog.i("LuckyDeepLinkManager", "onLuckyDeepLinkEvent() called; url = " + str);
        if (!TextUtils.isEmpty(str) && LuckyDogSchemaBean.LIZ(str)) {
            LuckyDogSDKApiManager luckyDogSDKApiManager = LuckyDogSDKApiManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager, "LuckyDogSDKApiManager.getInstance()");
            if (luckyDogSDKApiManager.LJIILJJIL.get()) {
                LuckyDogSDKApiManager luckyDogSDKApiManager2 = LuckyDogSDKApiManager.getInstance();
                Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager2, "LuckyDogSDKApiManager.getInstance()");
                if (luckyDogSDKApiManager2.LJ()) {
                    LuckyDogSDKApiManager luckyDogSDKApiManager3 = LuckyDogSDKApiManager.getInstance();
                    Intrinsics.checkExpressionValueIsNotNull(luckyDogSDKApiManager3, "LuckyDogSDKApiManager.getInstance()");
                    boolean zLJ = luckyDogSDKApiManager3.LJ();
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", str);
                        jSONObject.put("status", deepLinkType.getValue());
                        jSONObject.put("agree_privacy", zLJ ? 1 : 0);
                        jSONObject.put("luckydog_target_app_version", LuckyDogUtils.LIZ(LuckyDogApiConfigManager.INSTANCE.getAppContext()));
                        ALog.i("LuckyDeepLinkManager", "eventName = lucky_host_deeplink, params = " + jSONObject);
                        LuckyDogAppLog.onAppLogEvent("lucky_host_deeplink", jSONObject);
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckyDeepLinkManager", "onLuckyDeepLinkEvent", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        return true;
                    }
                }
            }
            ALog.i("LuckyDeepLinkManager", "onLuckyDeepLinkEvent() 激励SDK没初始化，或者隐私弹窗没同意，进行pending, type = " + deepLinkType);
            if (deepLinkType == DeepLinkType.TYPE_RECEIVE) {
                LIZ = str;
            } else if (deepLinkType == DeepLinkType.TYPE_HANDLE) {
                LIZIZ = str;
                return false;
            }
            return false;
        }
        ALog.i("LuckyDeepLinkManager", "onLuckyDeepLinkEvent() 不是luckydog/union的schema，return");
        return false;
    }
}
