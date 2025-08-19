package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423110n1m extends BaseStatelessMethod<C1423120n1n, JSONObject> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(C1423120n1n c1423120n1n, CallContext context) {
        C1423120n1n params = c1423120n1n;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke status: ");
        sb.append(params.LJ());
        sb.append(", effectId: ");
        sb.append(params.LIZLLL());
        sb.append(",actionType: ");
        sb.append(params.LIZIZ());
        sb.append(", actionSchema: ");
        sb.append(params.LIZ());
        sb.append(", bizId: ");
        sb.append(params.LIZJ());
        ALogger.e("MagicGestureActivityMethod", StringBuilderCache.release(sb));
        RxBus.LIZJ().LIZ(new C1423130n1o(params.LJ(), params.LIZLLL(), params.LIZIZ(), params.LIZ(), params.LIZJ()));
        return null;
    }
}
