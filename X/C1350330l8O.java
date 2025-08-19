package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.0l8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350330l8O implements WsDataReceiveListener {
    public static final C1350330l8O a = new C1350330l8O();
    public static final PsmIdentifier b = new PsmIdentifier(20250, 1);

    @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
    public final void onReceiveMsg(WsDataHolder data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.getWsChannelMsg().getService() == 20250 && data.getWsChannelMsg().getMethod() == 1) {
            try {
                byte[] payload = data.getWsChannelMsg().getPayload();
                Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
                String str = new String(payload, Charsets.UTF_8);
                JSONObject jSONObject = new JSONObject(str);
                Event event = new Event("dataClientCustomPageMessage", 0L, new DefaultXReadableMapImpl(jSONObject));
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("data", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("data_client_custom_page_message_send", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "com.ss.android.ugc.aweme.enterprise.mob.EnterpriseMobUtil", "sendEnterpriseSendCustomMessageEvent", "(Ljava/lang/String;)V", "0");
                EventCenter.enqueueEvent(event);
                String strOptString = jSONObject.optString("channel");
                C807910Vfu c807910Vfu = C807920Vfv.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AccountProxyService.userService().getCurUserId());
                sb.append('_');
                sb.append(strOptString);
                c807910Vfu.LIZIZ(StringBuilderCache.release(sb), new DefaultXReadableMapImpl(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.wsc4.loc73", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
