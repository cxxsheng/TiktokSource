package X;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845040Wyh {
    public static String LIZ(LessonListSourceType sourceType, Long l, Long l2) {
        String string;
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        if (sourceType != LessonListSourceType.ONLY_CATEGORY) {
            StringBuffer stringBuffer = new StringBuffer("SharedSelectCategory");
            if (l != null) {
                stringBuffer.append("_");
                stringBuffer.append(l.longValue());
            }
            if (l2 != null) {
                stringBuffer.append("_");
                stringBuffer.append(l2.longValue());
            }
            string = stringBuffer.toString();
        } else {
            string = "SharedOnlyCategory";
        }
        Intrinsics.checkNotNull(string);
        return string;
    }
}
