package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0mmh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413760mmh extends AbstractC1410140mgr<C1413770mmi, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Long longOrNull;
        HashMap map;
        String asString;
        C1413770mmi params = (C1413770mmi) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
            JsonObject jsonObjectLIZIZ = params.LIZIZ();
            if (jsonObjectLIZIZ != null) {
                map = new HashMap();
                for (String str : jsonObjectLIZIZ.keySet()) {
                    JsonElement jsonElement = jsonObjectLIZIZ.get(str);
                    if ((jsonElement instanceof JsonPrimitive) && jsonElement != null && (asString = jsonElement.getAsString()) != null) {
                        map.put(str, asString);
                    }
                }
            } else {
                map = new HashMap();
            }
            ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
            if (iCommentService != null) {
                iCommentService.inputActivityEmoji(longOrNull.longValue(), params.LIZJ(), map);
            }
            if (LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE.INSTANCE.getValue().booleanValue()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strLIZLLL = params.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                linkedHashMap.put("request_source", strLIZLLL);
                linkedHashMap.put("jsb_name", "inputActivityEmoji");
                MiddlewareLiveLogger.inst().sendLog("livesdk_comment_jsb_usage_stat", linkedHashMap, new Object[0]);
            }
            finishWithSuccess();
            return;
        }
        finishWithFailure();
    }
}
