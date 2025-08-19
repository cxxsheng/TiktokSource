package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dfg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349130Dfg {
    public static Function1<? super String, Unit> LIZ;
    public static final C349060DfZ LIZIZ = new IECJsEventSubscriber() { // from class: X.0DfZ
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            Function1<? super String, Unit> function1 = C349130Dfg.LIZ;
            if (function1 != null) {
                function1.invoke(params.optString("product_id"));
            }
        }
    };
}
