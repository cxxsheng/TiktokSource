package X;

import android.os.Bundle;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844960WyZ {
    public static C844950WyY LIZ(LessonListSourceType source, boolean z, Long l, Long l2, int i, OrientationType orientationType, boolean z2) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        Bundle bundle = new Bundle();
        bundle.putInt("source_type", source.getValue());
        bundle.putBoolean("from_filter_category", z);
        long jLongValue2 = -1;
        if (l2 != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = -1;
        }
        bundle.putLong("anchor_lesson_id", jLongValue);
        if (l != null) {
            jLongValue2 = l.longValue();
        }
        bundle.putLong("anchor_category_id", jLongValue2);
        bundle.putInt("anchor_type", i);
        bundle.putInt("orientation_type", orientationType.getValue());
        bundle.putBoolean("is_horizontal_style", z2);
        C844950WyY c844950WyY = new C844950WyY();
        c844950WyY.setArguments(bundle);
        return c844950WyY;
    }
}
