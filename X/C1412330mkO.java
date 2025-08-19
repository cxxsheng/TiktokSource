package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0mkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1412330mkO extends AbstractC1409450mfk<C1412340mkP, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        Long longOrNull;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        HashMap map;
        String asString;
        C1412340mkP params = (C1412340mkP) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            int iIntValue = 0;
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && iMiddlewareUserCenterUser.isLogin()) {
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
                HashMap map2 = new HashMap();
                if (Intrinsics.areEqual(params.LIZJ(), "emoji_detail_page")) {
                    map2.put("is_from_screen_chat", ProfileManager.VERSION);
                }
                String strLIZJ = params.LIZJ();
                if (strLIZJ != null) {
                    map2.put("message_source", strLIZJ);
                }
                RxBus rxBusLIZJ = RxBus.LIZJ();
                long jLongValue = longOrNull.longValue();
                Integer numLIZLLL = params.LIZLLL();
                if (numLIZLLL != null) {
                    iIntValue = numLIZLLL.intValue();
                }
                rxBusLIZJ.LIZ(new SendSubscribeEmojiEvent(jLongValue, 3, iIntValue, false, ISendCommentEvent.Sender.SubscribeJSB, map, null, map2));
                finishWithSuccess();
                return;
            }
            finishWithFailure();
            return;
        }
        finishWithFailure();
    }
}
