package X;

import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0DGZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DGZ {
    public static long LIZ;
    public static final C0DFB LIZIZ = new IECJsEventSubscriber() { // from class: X.0DFB
        @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
        public void onReceiveJsEvent(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            String strOptString = params.optString("status");
            if (Intrinsics.areEqual(strOptString, "success") && System.currentTimeMillis() - C0DGZ.LIZ > 5000) {
                EventBusWrapper.post(new Object() { // from class: X.0DJK
                });
                C0DGZ.LIZ = System.currentTimeMillis();
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("marketing_card");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on receive js event, status = ");
            sb.append(strOptString);
            eCLoggerTag.i(StringBuilderCache.release(sb));
        }
    };
}
