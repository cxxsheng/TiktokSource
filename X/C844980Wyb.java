package X;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wyb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844980Wyb {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(OrientationType orientationType) {
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        if (orientationType == OrientationType.HALF_SCREEN) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(OrientationType orientationType, LessonListSourceType sourceType) {
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        if (orientationType == OrientationType.HALF_SCREEN && sourceType == LessonListSourceType.ONLY_LESSON) {
            return true;
        }
        return false;
    }
}
