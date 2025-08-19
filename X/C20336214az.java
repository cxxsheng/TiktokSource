package X;

import com.bytedance.sync.v4.protocal.TopicType;

/* renamed from: X.14az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20336214az {
    public static int LIZ(TopicType topicType) {
        if (topicType == null) {
            return TopicType.SpecTopic.getValue();
        }
        return topicType.getValue();
    }

    public static TopicType LIZIZ(int i) {
        TopicType topicTypeFromValue = TopicType.fromValue(i);
        if (topicTypeFromValue == null) {
            return TopicType.SpecTopic;
        }
        return topicTypeFromValue;
    }
}
