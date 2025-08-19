package X;

import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wy9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC844700Wy9 extends AbstractC844770WyG {
    public final ClassroomMonitor$Value$CourseType LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.AbstractC844770WyG
    public void LJ(HashMap<String, Object> exist) {
        Intrinsics.checkNotNullParameter(exist, "exist");
        exist.put("course_type", Integer.valueOf(this.LJIIIIZZ.getType()));
        exist.put("course_id", this.LJIIIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC844700Wy9(ClassroomMonitor$Value$CourseType courseType, String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LJIIIIZZ = courseType;
        this.LJIIIZ = "";
    }
}
