package X;

import com.ss.android.ugc.aweme.comment.param.PublishGuideType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dBA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044530dBA {
    public static PublishGuideType LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        for (PublishGuideType publishGuideType : PublishGuideType.values()) {
            if (Intrinsics.areEqual(publishGuideType.getValue(), value)) {
                return publishGuideType;
            }
        }
        return PublishGuideType.NO;
    }
}
