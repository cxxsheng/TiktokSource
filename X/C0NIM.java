package X;

import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0NIM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NIM {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, boolean z) {
        int i;
        ECEventService eCEventService = ECEventService.INSTANCE;
        JSONObject jSONObject = new JSONObject();
        String str2 = "";
        if (str != null) {
            try {
                String strSubstringBefore = StringsKt__StringsKt.substringBefore(str, "?", "");
                if (strSubstringBefore != null) {
                    str2 = strSubstringBefore;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.pre138", "reportPreProcessorJsbRaceResult", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        jSONObject.putOpt("url", str2);
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        Result.m1866constructorimpl(jSONObject.putOpt("success", Integer.valueOf(i)));
        eCEventService.logV3("ies_ecommerce_na_prefetch_jsb_monitor", jSONObject);
    }

    public static void LIZ(String schema, Integer num, String str, String str2) {
        IECHostLogService iECHostLogService;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("schema", schema);
            jSONObject.putOpt("error_code", num);
            jSONObject.putOpt("result", 0);
            jSONObject.putOpt("api_key", str2);
            jSONObject.putOpt(PushMessageHelper.ERROR_MESSAGE, str);
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null && (iECHostLogService = iECHostService.getIECHostLogService()) != null) {
                iECHostLogService.logV3("ec_na_prefetch", jSONObject);
            }
            Result.m1866constructorimpl(jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.hy.pre3.pre138", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
