package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WuO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842370WuO implements InterfaceC780500Ucn {
    public final Course LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CourseInfoViewItem:%s", this.LIZ);
    }

    public C842370WuO(Course course) {
        Intrinsics.checkNotNullParameter(course, "course");
        this.LIZ = course;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C842370WuO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C842370WuO) obj).LIZ}, new Object[]{this.LIZ});
    }
}
