package X;

import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612140Nsv {
    public final String LIZ;
    public final C612150Nsw LIZIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Nsw] */
    public C612140Nsv(String actionName, final Function1<? super JSONObject, Unit> subscriber) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        this.LIZ = actionName;
        this.LIZIZ = new IECJsEventSubscriber(subscriber) { // from class: X.0Nsw
            public final Function1<JSONObject, Unit> LIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(subscriber, "action");
                this.LIZ = subscriber;
            }

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.LIZ.invoke(params);
            }
        };
    }
}
