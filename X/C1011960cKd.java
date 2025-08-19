package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.dcard.DCardStats;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cKd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1011960cKd implements JsEventSubscriber {
    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        String eventName = jsEvent.getEventName();
        switch (eventName.hashCode()) {
            case -1356564551:
                if (!eventName.equals("dynamicCardGetStatus")) {
                    return;
                }
                DCardStats.Companion.getClass();
                FormatExtensionKtKt.toJSONObject(DCardStats.allStats);
                throw null;
            case -550128010:
                if (!eventName.equals("dynamicCardGetControl")) {
                    return;
                }
                new LinkedHashMap();
                throw null;
            case 669439880:
                if (!eventName.equals("dynamicCardInsert")) {
                    return;
                }
                String string = null;
                if (params != null) {
                    string = params.getString("awemeStruct");
                }
                try {
                    if (params != null && params.getString("feedTab") != null) {
                        throw null;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.DcardDebugTool$jsEventSubscriber$1", "orec1jse", "java/lang/Exception", ProfileManager.VERSION);
                    new JSONObject().put("card_status", "aweme解析失败");
                    throw null;
                }
            case 940377055:
                if (!eventName.equals("dynamicCardClearControl")) {
                    return;
                } else {
                    throw null;
                }
            case 1323915568:
                if (!eventName.equals("dynamicCardClearStatus")) {
                    return;
                }
                DCardStats.Companion.getClass();
                DCardStats.repo.clear();
                DCardStats.allStats.clear();
                return;
            default:
                return;
        }
    }
}
