package X;

import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X36, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X36 extends C0X35 {
    public int LJIIL;
    public String LJIILIIL;
    public int LJIILJJIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X36(ClassroomMonitor$Value$CourseType courseType) {
        super(courseType, "ep_classroom_lesson_list");
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        this.LJIILIIL = "";
    }

    @Override // X.AbstractC844710WyA, X.AbstractC844700Wy9, X.AbstractC844770WyG
    public final void LJ(HashMap<String, Object> exist) {
        Intrinsics.checkNotNullParameter(exist, "exist");
        super.LJ(exist);
        exist.put("anchor_type", Integer.valueOf(this.LJIIL));
        exist.put("anchor_id", this.LJIILIIL);
        exist.put("filter_type", Integer.valueOf(this.LJIILJJIL));
    }
}
