package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149930fvA {
    public static final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"pass", MiPushCommandMessage.KEY_REASON, "ecommerce_type", "event_type", "item_type", "log_id", "push_type", "template_id", "template_tag", "shop_id", "shop_type", "talk_id", "author_id", "content_id", "store_type", "server_message_id"});

    public static Map LIZ(String str) {
        if (str != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                HashMap map = new HashMap();
                map.put("push_type", jSONObject.optString("push_type"));
                map.put("chat_type", jSONObject.optString("chat_type"));
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (LIZ.contains(next)) {
                        map.put(next, jSONObject.optString(next));
                    }
                }
                return map;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.pus.sho80", "gparfexstr2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static void LIZIZ(InnerPushContent innerPushContent, String actionType) {
        InnerPushMessage message;
        String str;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
        if (innerPushContent != null) {
            innerPushMobParams.setActionType(actionType);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(LIZ(innerPushContent.getExtraStr()));
            if (Intrinsics.areEqual(innerPushContent.getBusinessType(), "fans_groups")) {
                str = "enter_fans_group";
            } else {
                str = "";
            }
            linkedHashMap.put("im_push_type", str);
            innerPushMobParams.setExtra(linkedHashMap);
        }
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        if (innerPushContent != null) {
            message = innerPushContent.getMessage();
        } else {
            message = null;
        }
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, message);
    }
}
