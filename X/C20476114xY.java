package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import org.json.JSONObject;

/* renamed from: X.14xY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20476114xY {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"transfer_target", "luckydog_target_page"});

    public static void LIZ(String str) {
        LuckyDogLogger.i("ThirdPartyExchangeManager", "reportHandleThirdPartyExchange onCall, transferTarget: ".concat(str));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("transfer_target", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_handle_exchange_schema", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.ThirdPartyExchangeManager", "reportHandleThirdPartyExchange", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("ThirdPartyExchangeManager", th.getLocalizedMessage(), th);
        }
    }
}
