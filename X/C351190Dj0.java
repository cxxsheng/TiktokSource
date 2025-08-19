package X;

import O.O;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351190Dj0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C353740Dn7 c353740Dn7, String errorType, String str, Map extraParams) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        Lazy lazy = BuyNowLog.LIZ;
        BuyNowLog.LIZJ("BuyNowErrorUtils", O.C("logForError errorType = ", errorType, ", errorMsg is ", str));
        JSONObject jSONObject = new JSONObject();
        if (c353740Dn7 != null) {
            for (Map.Entry<String, Object> entry : c353740Dn7.LIZJ().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : extraParams.entrySet()) {
            jSONObject.put((String) entry2.getKey(), entry2.getValue());
        }
        if (c353740Dn7 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(PushMessageHelper.ERROR_TYPE, errorType);
            linkedHashMap.put("error_msg", str);
            linkedHashMap.put(MiPushMessage.KEY_EXTRA, jSONObject);
            c353740Dn7.LIZ("buynow_error_monitor", linkedHashMap);
            return;
        }
        try {
            ECEventService eCEventService = ECEventService.INSTANCE;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(PushMessageHelper.ERROR_TYPE, errorType);
            jSONObject2.put("error_msg", str);
            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
            eCEventService.logV3("buynow_error_monitor", jSONObject2);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.buy.mon.er.buy5", "lfoer", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
    }
}
