package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogSDKDebugApi;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0gEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161950gEY {
    public static ILuckyDogSDKDebugApi LIZ;
    public static final SharePrefHelper LIZIZ;
    public static JSONObject LIZJ;

    static {
        Object objCreateFailure;
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("luckydog_debug_local_config");
        Intrinsics.checkExpressionValueIsNotNull(sharePrefHelper, "SharePrefHelper.getInsta…e(KEY_DEBUG_LOCAL_CONFIG)");
        LIZIZ = sharePrefHelper;
        try {
            LIZJ = new JSONObject(sharePrefHelper.getPref("config_string", ""));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.man.LuckyDogDebugHelper", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LuckyDogLogger.e("LuckydogDebugHelper", thM1869exceptionOrNullimpl.getLocalizedMessage());
        }
    }
}
