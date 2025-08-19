package X;

import com.bytedance.ies.ezlist.paging.EzPagingLoadType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X35, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0X35 extends AbstractC844710WyA {
    public EzPagingLoadType LJIIJJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0X35(ClassroomMonitor$Value$CourseType courseType, String eventName) {
        super(courseType, eventName);
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
