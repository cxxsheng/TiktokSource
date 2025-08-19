package X;

import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0N63, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N63 implements C0N50 {
    public static final C0N63 LIZ = new C0N63();
    public static final IECHostLogService LIZIZ;

    static {
        Object service = ECSdk.INSTANCE.getService(IECHostService.class);
        Intrinsics.checkNotNull(service);
        LIZIZ = ((IECHostService) service).getIECHostLogService();
    }

    @Override // X.C0N50
    public final void logV3(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        LIZIZ.logV3(eventName, params);
    }
}
