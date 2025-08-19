package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.event.RoomTopRightBannerEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.06re, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1781906re extends BaseStatefulMethod<JSONObject, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, CallContext context) {
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objFromJson = GsonProtectorUtils.fromJson(C0E5W.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(params), (Class<Object>) RoomTopRightBannerEvent.class);
        if (objFromJson != null) {
            RxBus.LIZJ().LIZ(objFromJson);
        }
    }
}
