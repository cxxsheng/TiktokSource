package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cv2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034530cv2 extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getVideoShowTime";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1034530cv2(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        EventBusWrapper.post(new C1971807hB(new InterfaceC1668750tPy() { // from class: X.0cv1
            @Override // X.InterfaceC1668750tPy
            public final void LIZ(long j, String from) {
                Intrinsics.checkNotNullParameter(from, "from");
                if (j == -1) {
                    iReturn.onFailed(0, "video start time not record");
                } else {
                    iReturn.onSuccess(new JSONObject(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("show_time", Long.valueOf(System.currentTimeMillis() - j)))));
                }
            }
        }));
    }
}
