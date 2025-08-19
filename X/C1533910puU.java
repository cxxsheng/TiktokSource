package X;

import com.bytedance.locallife.model.constant.SaasHost;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533910puU {
    public static final C1533910puU LIZ = new C1533910puU();

    public final void LIZ(String eventName, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1015280cPz.LIZJ(eventName, C1906330zbA.LIZ(SaasHost.AWEME.getHostName(), params));
    }
}
