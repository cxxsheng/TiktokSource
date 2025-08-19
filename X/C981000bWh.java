package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;

/* renamed from: X.0bWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981000bWh {
    public static TopGuideType LIZ(Integer num) {
        for (TopGuideType topGuideType : TopGuideType.values()) {
            int value = topGuideType.getValue();
            if (num != null && value == num.intValue()) {
                return topGuideType;
            }
        }
        return TopGuideType.GuideTypeUnknown;
    }
}
