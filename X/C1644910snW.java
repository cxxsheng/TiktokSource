package X;

import com.bytedance.android.livesdk.gift.platform.business.sendGift.sendStrategy.ExchangeDiamondPluginCustomResultCode;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0snW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644910snW extends AbstractC1644900snV {
    public final ExchangeDiamondPluginCustomResultCode LIZ;

    public C1644910snW(ExchangeDiamondPluginCustomResultCode customCode) {
        Intrinsics.checkNotNullParameter(customCode, "customCode");
        this.LIZ = customCode;
    }

    @Override // X.AbstractC1644900snV
    public final void LIZ(JSONObject originObject) throws JSONException {
        Intrinsics.checkNotNullParameter(originObject, "originObject");
        originObject.put("exchange_result_code", this.LIZ.getValue());
    }
}
