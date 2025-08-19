package X;

import com.bytedance.android.livesdk.chatroom.model.PreviewCardConditionRecord;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0a4M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C924990a4M {
    public static final Map<Long, PreviewCardConditionRecord> LIZ = new LinkedHashMap();

    public static void LIZ(Long l) {
        if (l != null) {
            l.longValue();
            LIZ.remove(l);
        }
    }

    public static PreviewCardConditionRecord LIZIZ(Long l) {
        if (l != null && l.longValue() != 0) {
            Map<Long, PreviewCardConditionRecord> map = LIZ;
            PreviewCardConditionRecord previewCardConditionRecord = (PreviewCardConditionRecord) ((LinkedHashMap) map).get(l);
            if (previewCardConditionRecord == null) {
                PreviewCardConditionRecord previewCardConditionRecord2 = new PreviewCardConditionRecord();
                map.put(l, previewCardConditionRecord2);
                previewCardConditionRecord2.LIZLLL = l;
                return previewCardConditionRecord2;
            }
            return previewCardConditionRecord;
        }
        return null;
    }
}
