package X;

import Y.ACallableS116S0200000_21;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hdP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1215800hdP extends AbstractC1506330pC0 {
    public final String a;
    public String b;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1215800hdP(ContextProviderFactory contextProviderFactory) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openFeedsFlow";
        this.b = "";
        Object context = getContext();
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C1215880hdX event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, this.b)) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("play_state", event.LIZIZ);
            jSONObject2.put("current_time", Float.valueOf(RangesKt___RangesKt.coerceAtLeast(event.LIZJ, 0L) / 1000.0f));
            jSONObject2.put("current_item_id", event.LIZLLL);
            jSONObject2.put("react_id", this.b);
            jSONObject.put("data", jSONObject2);
            jSONObject.put("eventName", "video_state_change");
            sendEvent("notification", jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        int i = 1;
        boolean z = false;
        if (params.has("react_id") && params.has("aweme_id") && params.has("enter_from") && 1 != 0) {
            String strOptString = params.optString("react_id");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.b = strOptString;
            String strOptString2 = params.optString("aweme_id");
            String strOptString3 = params.optString("enter_from");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://aweme/detail/");
            sb.append(strOptString2);
            C1B0H c1b0h = new C1B0H(StringBuilderCache.release(sb));
            c1b0h.LIZIZ("react_session_id", this.b);
            c1b0h.LIZIZ("page_type", strOptString3);
            c1b0h.LIZIZ("refer", strOptString3);
            c1b0h.LIZIZ("video_from", "from_feeds_operate");
            c1b0h.LIZIZ("from_group_id", params.optString("from_group_id"));
            c1b0h.LIZIZ("carrier_type", params.optString("carrier_type"));
            c1b0h.LIZIZ("refer_commodity_id", params.optString("refer_commodity_id"));
            c1b0h.LIZIZ("data_type", params.optString("data_type"));
            c1b0h.LIZIZ("previous_page", params.optString("previous_page"));
            if (params.has("current_time")) {
                c1b0h.LIZ((int) (params.optDouble("current_time") * 1000.0f), "video_current_position");
            }
            Task.call(new ACallableS116S0200000_21(this, c1b0h, 1), Task.UI_THREAD_EXECUTOR);
            z = true;
        }
        JSONObject jSONObject = new JSONObject();
        if (!z) {
            i = -1;
        }
        jSONObject.put("code", i);
        iReturn.onRawSuccess(jSONObject);
    }
}
