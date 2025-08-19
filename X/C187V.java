package X;

import com.bytedance.android.livesdk.livecommerce.utils.LogRule;
import com.bytedance.android.livesdk.livecommerce.utils.LogRuleInsertDelay;
import com.bytedance.android.livesdk.livecommerce.utils.LogRuleRevMsg;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.187V, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C187V {
    public static LogRule LIZ(JsonObject jsonObject) {
        String asString;
        int asInt;
        LogRule logRuleInsertDelay;
        String asString2;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JsonElement jsonElement = jsonObject.get("on");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        String str = "";
        if (asString == null) {
            asString = "";
        }
        JsonElement jsonElement2 = jsonObject.get("require");
        if (jsonElement2 != null && (asString2 = jsonElement2.getAsString()) != null) {
            str = asString2;
        }
        JsonElement jsonElement3 = jsonObject.get("involve_live");
        if (jsonElement3 != null) {
            asInt = jsonElement3.getAsInt();
        } else {
            asInt = 0;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(asString, "recv_msg", false, 2, null)) {
            logRuleInsertDelay = new LogRuleRevMsg();
        } else {
            if (!StringsKt__StringsJVMKt.startsWith$default(asString, "cart_insert_delay", false, 2, null)) {
                return null;
            }
            logRuleInsertDelay = new LogRuleInsertDelay();
        }
        logRuleInsertDelay.setOn(asString);
        logRuleInsertDelay.setRequire(str);
        logRuleInsertDelay.setInvolveLive(asInt);
        return logRuleInsertDelay.parse();
    }
}
