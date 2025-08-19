package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357300Dsr {
    public final InterfaceC357490DtA LIZ;
    public final C357310Dss LIZIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Dss] */
    public C357300Dsr(C353010Dlw callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZIZ = new IECJsEventSubscriber() { // from class: X.0Dss
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.LIZ.LIZ();
            }
        };
    }
}
