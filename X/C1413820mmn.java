package X;

import com.bytedance.android.live.browser.jsbridge.event.OpenEmojiPanelEvent;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mmn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413820mmn extends AbstractC1410000mgd<C1413830mmo, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1413830mmo params = (C1413830mmo) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJIJI;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        RxBus.LIZJ().LIZ(new OpenEmojiPanelEvent(params.LIZ(), params.LIZIZ(), params.LIZJ()));
        if (LiveConfigSettingKeysCollection$LIVE_COMMENT_JSB_LOG_ENABLE.INSTANCE.getValue().booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strLIZJ = params.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            linkedHashMap.put("request_source", strLIZJ);
            linkedHashMap.put("jsb_name", "openEmojiPanel");
            MiddlewareLiveLogger.inst().sendLog("livesdk_comment_jsb_usage_stat", linkedHashMap, new Object[0]);
        }
        finishWithSuccess();
    }
}
