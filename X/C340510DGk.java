package X;

import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.innerflow.di.CloseInnerFeedPageEvent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C340510DGk {
    public static final C340190DFe LIZ = new IECJsEventSubscriber() { // from class: X.0DFe
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            EventBusWrapper.post(new CloseInnerFeedPageEvent(C337620D5h.LJIIJJI(params.optString("feedTabPause"), false)));
        }
    };
}
