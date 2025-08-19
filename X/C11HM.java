package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HM, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HM {
    public static String LIZ(String triggerIdentify, String businessId) {
        Intrinsics.checkNotNullParameter(triggerIdentify, "triggerIdentify");
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(triggerIdentify);
        sb.append('_');
        sb.append(businessId);
        return StringBuilderCache.release(sb);
    }
}
