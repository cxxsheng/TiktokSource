package X;

import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC844710WyA extends AbstractC844700Wy9 {
    public boolean LJIIJ;

    @Override // X.AbstractC844700Wy9, X.AbstractC844770WyG
    public void LJ(HashMap<String, Object> exist) {
        Intrinsics.checkNotNullParameter(exist, "exist");
        super.LJ(exist);
        exist.put("retry", Integer.valueOf(this.LJIIJ ? 1 : 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC844710WyA(ClassroomMonitor$Value$CourseType courseType, String eventName) {
        super(courseType, eventName);
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
