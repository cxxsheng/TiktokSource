package X;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844730WyC {
    public final OrientationType LIZ;
    public final SwitchLessonType LIZIZ;
    public final boolean LIZJ;
    public final LessonState LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C844730WyC) {
            return CheckNpe.checkEqual(((C844730WyC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PlayerControlEvent:%s,%s,%s,%s", LIZ());
    }

    public C844730WyC(OrientationType orientationType, SwitchLessonType switchLessonType, boolean z, LessonState lessonState) {
        Intrinsics.checkNotNullParameter(orientationType, "orientationType");
        Intrinsics.checkNotNullParameter(switchLessonType, "switchLessonType");
        Intrinsics.checkNotNullParameter(lessonState, "lessonState");
        this.LIZ = orientationType;
        this.LIZIZ = switchLessonType;
        this.LIZJ = z;
        this.LIZLLL = lessonState;
    }
}
