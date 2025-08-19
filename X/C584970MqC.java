package X;

import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C584970MqC extends C0N0J {
    public final IECLynxCard d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C584970MqC(IECLynxCard lynxCard) {
        super("ec.lynxCardSetData");
        Intrinsics.checkNotNullParameter(lynxCard, "lynxCard");
        this.d = lynxCard;
    }

    @Override // X.C0N0J
    public final Pair<Boolean, String> LIZIZ(IBDXBridgeContext bridgeContext, Map<String, ? extends Object> params, Map<String, Object> result) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        Object obj = params.get("disableReset");
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        Object obj2 = params.get("data");
        if (obj2 != null && (obj2 instanceof Map)) {
            this.d.updateData(ECLynxUpdateParam.Companion.fromStringAndAppendMap("", (Map) obj2), !Intrinsics.areEqual(obj, Boolean.TRUE));
        }
        return TuplesKt.to(Boolean.TRUE, "success");
    }
}
