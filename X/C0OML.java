package X;

import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.IAddToCartEntranceInfo;
import com.bytedance.android.ec.common.api.jump.model.IEntranceInfo;
import com.bytedance.android.ec.model.response.ExtendInfoContent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OML, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OML extends AbsBaseParams implements IAddToCartEntranceInfo, IEntranceInfo {
    public final FromType a;
    public final Function0<ExtendInfoContent> b;
    public final Function0<Boolean> c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OML)) {
            return false;
        }
        C0OML c0oml = (C0OML) obj;
        return Intrinsics.areEqual(this.a, c0oml.a) && Intrinsics.areEqual(this.b, c0oml.b) && Intrinsics.areEqual(this.c, c0oml.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Function0<ExtendInfoContent> function0 = this.b;
        return ((iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31) + this.c.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainCardParams(fromType=");
        sb.append(this.a);
        sb.append(", extendInfo=");
        sb.append(this.b);
        sb.append(", isShowBottomBtnAnimation=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IAddToCartEntranceInfo
    public final JSONObject addToCartEntranceInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("carrier_type", "live_popup_card_add_to_cart");
        return jSONObject;
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.IEntranceInfo
    public final JSONObject entranceInfo() throws JSONException {
        ExtendInfoContent extendInfoContentInvoke;
        Map<String, String> eventParam;
        JSONObject jSONObject = new JSONObject();
        Function0<ExtendInfoContent> function0 = this.b;
        if (function0 != null && (extendInfoContentInvoke = function0.invoke()) != null && (eventParam = extendInfoContentInvoke.getEventParam()) != null) {
            for (Map.Entry<String, String> entry : eventParam.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public C0OML(FromType fromType, Function0<ExtendInfoContent> function0, Function0<Boolean> isShowBottomBtnAnimation) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(isShowBottomBtnAnimation, "isShowBottomBtnAnimation");
        this.a = fromType;
        this.b = function0;
        this.c = isShowBottomBtnAnimation;
    }
}
