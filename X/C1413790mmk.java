package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE;
import com.bytedance.android.livesdk.interactivity.api.ICommentService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0mmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413790mmk extends AbstractC1409470mfm<C1413800mml, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Long longOrNull;
        C1413800mml params = (C1413800mml) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
            if (LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE.INSTANCE.getValue().booleanValue()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String strLIZLLL = params.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                linkedHashMap.put("request_source", strLIZLLL);
                linkedHashMap.put("jsb_name", "inputFusionEmoji");
                MiddlewareLiveLogger.inst().sendLog("livesdk_comment_jsb_usage_stat", linkedHashMap, new Object[0]);
            }
            ICommentService iCommentService = (ICommentService) ServiceManager.getService(ICommentService.class);
            if (iCommentService != null) {
                iCommentService.inputFusionEmoji(longOrNull.longValue(), params.LIZIZ(), params.LIZJ(), null);
            }
            finishWithSuccess();
            return;
        }
        finishWithFailure();
    }
}
