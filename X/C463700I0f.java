package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.user.engagement.service.model.ServiceCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463700I0f {
    public static final String LIZ(ServiceCard serviceCard) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(serviceCard, "<this>");
        String serviceId = serviceCard.getServiceId();
        String str = "";
        if (serviceId == null) {
            serviceId = "";
        }
        C09CH c09chLIZ = C2119508By.LIZ(serviceId);
        if (c09chLIZ != null && (strLIZ = c09chLIZ.LIZ()) != null) {
            str = strLIZ;
        }
        if (Intrinsics.areEqual(serviceCard.getServiceId(), "536875654")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(serviceCard.getHost());
            sb.append('_');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }
}
