package X;

import android.text.TextUtils;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007560cDX implements JsEventSubscriber {
    public Long a;

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        if (TextUtils.equals(jsEvent.getEventName(), "livesdk_dynamic_page_show_time")) {
            XReadableMap params = jsEvent.getParams();
            String strOptString = null;
            if (params != null) {
                lValueOf = Long.valueOf((long) XCollectionsKt.optDouble(params, "timestamp", 0.0d));
            } else {
                lValueOf = null;
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 != null) {
                strOptString = XCollectionsKt.optString(params2, "page_type", "");
            }
            if (lValueOf != null && this.a != null) {
                long jLongValue = lValueOf.longValue();
                Long l = this.a;
                Intrinsics.checkNotNull(l);
                long jLongValue2 = jLongValue - l.longValue();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("duration", jLongValue2);
                eventMapBuilderNewBuilder.appendParam("type", "show");
                eventMapBuilderNewBuilder.appendParam("page_type", strOptString);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_relax_dynamic_page_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.LiveDynamicCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.LiveDynamicCardEntryService$pageShowEventSubscriber$1", "onReceiveJsEvent", "(Lcom/bytedance/ies/xbridge/event/Js2NativeEvent;)V", "0");
            }
        }
    }
}
