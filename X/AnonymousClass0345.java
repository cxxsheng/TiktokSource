package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0345, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0345 {
    public static String LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(eventType, "homepage_hot") && C786402vT.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("145_");
            sb.append(BusinessIdModel.IM_GREET_CARD.getBusinessId());
            return StringBuilderCache.release(sb);
        }
        return "6099";
    }
}
