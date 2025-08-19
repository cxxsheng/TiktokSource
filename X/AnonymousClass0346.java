package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0346, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0346 {
    public static String LIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (Intrinsics.areEqual(eventType, "homepage_hot")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("145_");
            sb.append(BusinessIdModel.CONTACTS_BIG_CARD.getBusinessId());
            return StringBuilderCache.release(sb);
        }
        return "4010";
    }
}
