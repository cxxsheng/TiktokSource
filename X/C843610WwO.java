package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.ClassroomPreloadViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.SwitchLessonType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C843610WwO {
    public final C845180Wyv LIZ;
    public final ClassroomPreloadViewModel LIZIZ;
    public final ClassroomMonitor$Value$CourseType LIZJ;

    public final LessonState LIZIZ(SwitchLessonType type) {
        long jLongValue;
        Long lessonNum;
        Intrinsics.checkNotNullParameter(type, "type");
        Course course = this.LIZ.hl1().getCourse();
        if (course != null && (lessonNum = course.getLessonNum()) != null) {
            jLongValue = lessonNum.longValue();
        } else {
            jLongValue = 0;
        }
        List<InterfaceC844280WxT> allLessons = this.LIZ.hl1().getAllLessons();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allLessons) {
            if (obj instanceof LessonState) {
                arrayList.add(obj);
            }
        }
        LessonState lessonState = null;
        if (jLongValue <= 0 || arrayList.isEmpty()) {
            return null;
        }
        LessonState currentLesson = this.LIZ.hl1().getCurrentLesson();
        int i = -1;
        LessonState lessonStateLIZ = LIZ(-1, arrayList);
        if (lessonStateLIZ == null) {
            lessonStateLIZ = (LessonState) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }
        if (currentLesson == null) {
            return lessonStateLIZ;
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (Intrinsics.areEqual(((LessonState) it.next()).getUniqueId(), currentLesson.getUniqueId())) {
                i = i2;
                break;
            }
            i2++;
        }
        LessonState lessonStateLIZ2 = LIZ(i, arrayList);
        if (lessonStateLIZ2 == null) {
            int i3 = i + 1;
            if (i3 >= 0 && i3 < arrayList.size()) {
                lessonState = (LessonState) arrayList.get(i3);
            }
            lessonStateLIZ2 = lessonState;
        }
        if (i < 0 || i >= arrayList.size() || (this.LIZJ == ClassroomMonitor$Value$CourseType.AUDIO && type == SwitchLessonType.AUTO_PLAY && lessonStateLIZ2 == null)) {
            return lessonStateLIZ;
        }
        return lessonStateLIZ2;
    }

    public final LessonState LIZLLL(SwitchLessonType type) {
        long jLongValue;
        Long lessonNum;
        Intrinsics.checkNotNullParameter(type, "type");
        Course course = this.LIZ.hl1().getCourse();
        if (course != null && (lessonNum = course.getLessonNum()) != null) {
            jLongValue = lessonNum.longValue();
        } else {
            jLongValue = 0;
        }
        List<InterfaceC844280WxT> allLessons = this.LIZ.hl1().getAllLessons();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allLessons) {
            if (obj instanceof LessonState) {
                arrayList.add(obj);
            }
        }
        LessonState lessonState = null;
        if (jLongValue <= 0 || arrayList.isEmpty()) {
            return null;
        }
        LessonState currentLesson = this.LIZ.hl1().getCurrentLesson();
        LessonState lessonStateLIZJ = LIZJ(1, arrayList);
        if (lessonStateLIZJ == null) {
            lessonStateLIZJ = (LessonState) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }
        if (currentLesson == null) {
            return lessonStateLIZJ;
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(((LessonState) it.next()).getUniqueId(), currentLesson.getUniqueId())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        LessonState lessonStateLIZJ2 = LIZJ(i, arrayList);
        if (lessonStateLIZJ2 == null) {
            int i2 = i - 1;
            if (i2 >= 0 && i2 < arrayList.size()) {
                lessonState = (LessonState) arrayList.get(i2);
            }
            lessonStateLIZJ2 = lessonState;
        }
        if (i >= 0 && i < arrayList.size()) {
            return lessonStateLIZJ2;
        }
        return lessonStateLIZJ;
    }

    public static LessonState LIZ(int i, List source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = (ArrayList) source;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = source.size();
        int i2 = i + 1;
        if (i2 < 0 || i2 >= size) {
            return null;
        }
        int size2 = arrayList.size();
        while (i2 < size2) {
            LessonState lessonState = (LessonState) arrayList.get(i2);
            if (C845110Wyo.LIZ(lessonState)) {
                return lessonState;
            }
            i2++;
        }
        return null;
    }

    public static LessonState LIZJ(int i, List source) {
        Intrinsics.checkNotNullParameter(source, "source");
        ArrayList arrayList = (ArrayList) source;
        if (arrayList.isEmpty()) {
            return null;
        }
        int size = source.size();
        int i2 = i - 1;
        if (i2 < 0 || i2 >= size) {
            return null;
        }
        do {
            LessonState lessonState = (LessonState) arrayList.get(i2);
            if (C845110Wyo.LIZ(lessonState)) {
                return lessonState;
            }
            i2--;
        } while (-1 < i2);
        return null;
    }

    public C843610WwO(C845180Wyv pageViewModel, ClassroomPreloadViewModel preloadViewModel, ClassroomMonitor$Value$CourseType courseType) {
        Intrinsics.checkNotNullParameter(pageViewModel, "pageViewModel");
        Intrinsics.checkNotNullParameter(preloadViewModel, "preloadViewModel");
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        this.LIZ = pageViewModel;
        this.LIZIZ = preloadViewModel;
        this.LIZJ = courseType;
    }
}
