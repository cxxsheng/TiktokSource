package X;

import android.content.Context;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.1GlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345911GlW extends AbstractC624930OWi<JSONObject> implements InterfaceC624950OWk {
    public final /* synthetic */ C2260851DUi LIZ = new C2260851DUi("ListBackTop");

    @Override // X.InterfaceC624950OWk
    public final void logE(String str) {
        this.LIZ.logE(str);
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, JSONObject jSONObject, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        PromotionCategory promotionCategory;
        JSONObject jSONObject2 = jSONObject;
        if (context != null && jSONObject2 != null) {
            String strOptString = jSONObject2.optString("room_id");
            String strOptString2 = jSONObject2.optString("room_unique_key");
            if (strOptString == null || strOptString.length() == 0) {
                this.LIZ.LIZ("room_id is null");
            }
            if (obj instanceof PromotionCategory) {
                promotionCategory = (PromotionCategory) obj;
            } else {
                promotionCategory = null;
            }
            C0OWG c0owgLIZIZ = C623840OSd.LIZIZ(strOptString, strOptString2);
            if (c0owgLIZIZ != null) {
                c0owgLIZIZ.iw(promotionCategory);
                if (interfaceC2346711Gmo != null) {
                    interfaceC2346711Gmo.onSuccess();
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cannot find list controller of room_id ");
            sb.append(strOptString);
            LIZIZ(interfaceC2346711Gmo, StringBuilderCache.release(sb));
            return;
        }
        LIZIZ(interfaceC2346711Gmo, "context or params is null");
    }
}
