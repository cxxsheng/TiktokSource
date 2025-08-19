package X;

import android.content.Context;
import com.bytedance.android.ec.model.response.action.ECBizParamsAddCart;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS11S0501000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OS9, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OS9 extends AbstractC624930OWi<ECBizParamsAddCart> {
    public static final /* synthetic */ int LIZIZ = 0;
    public InterfaceC624020OSv LIZ;

    static {
        new C344900DXh();
    }

    public final InterfaceC624020OSv LIZJ(ECBizParamsAddCart eCBizParamsAddCart) {
        String str;
        Map<String, String> extraInfo;
        if (eCBizParamsAddCart != null && (extraInfo = eCBizParamsAddCart.getExtraInfo()) != null) {
            str = extraInfo.get("source_page");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, String.valueOf(1))) {
            return this.LIZ;
        }
        Intrinsics.areEqual(str, String.valueOf(5));
        return null;
    }

    @Override // X.AbstractC624930OWi
    public final void LIZ(Context context, ECBizParamsAddCart eCBizParamsAddCart, Object obj, InterfaceC623520OQx interfaceC623520OQx, InterfaceC2346711Gmo interfaceC2346711Gmo) {
        C0OP6 c0op6LIZ;
        int i;
        C0OXX c0oxxLIZIZ;
        ECBizParamsAddCart eCBizParamsAddCart2 = eCBizParamsAddCart;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Atomic_AddCart");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute with ");
        sb.append(eCBizParamsAddCart2);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (interfaceC623520OQx != null) {
            interfaceC623520OQx.LIZIZ("add_cart_atomic", null, true, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("params", eCBizParamsAddCart2)), null, null);
        }
        C0OP6 c0op6LIZ2 = null;
        if (eCBizParamsAddCart2 != null) {
            c0op6LIZ = eCBizParamsAddCart2.LIZ();
        } else {
            c0op6LIZ = null;
        }
        if (c0op6LIZ == null && interfaceC623520OQx != null && (c0oxxLIZIZ = interfaceC623520OQx.LIZIZ("add_cart_atomic", "promotion_model_null", false, null, null, null)) != null) {
            c0oxxLIZIZ.LIZLLL(false);
        }
        if (eCBizParamsAddCart2 != null && eCBizParamsAddCart2.getNeedHideDefaultToast()) {
            i = -1;
        } else {
            i = 0;
        }
        if (eCBizParamsAddCart2 != null) {
            c0op6LIZ2 = eCBizParamsAddCart2.LIZ();
        }
        UtilityKotlinExtentionsKt.LIZLLL(c0op6LIZ2, context, new ALambdaS11S0501000_14(eCBizParamsAddCart2, context, i, this, interfaceC2346711Gmo, interfaceC623520OQx, 0));
    }
}
