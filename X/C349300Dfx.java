package X;

import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349300Dfx {
    public static final C349110Dfe LIZ = new IECJsEventSubscriber() { // from class: X.0Dfe
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            EventBusWrapper.post(new Object() { // from class: X.0DgA
            });
        }
    };
}
