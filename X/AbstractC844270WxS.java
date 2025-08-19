package X;

import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.CourseLearningInfo;
import com.bytedance.ies.ugc.aweme.classroom.bean.Lesson;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonUnit;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0WxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC844270WxS extends AbstractC843410Ww4 {
    public final AnchorInfo v0() {
        Long longOrNull;
        CourseLearningInfo learningInfo;
        Lesson learningLesson;
        String unitId;
        AnchorInfo currentAnchorInfo = m0().hl1().getCurrentAnchorInfo();
        if (currentAnchorInfo == null) {
            ClassroomEnterParams classroomEnterParams = o0().a;
            Long longOrNull2 = null;
            if (classroomEnterParams == null || (currentAnchorInfo = classroomEnterParams.enterAnchorInfo$aweme_classroom_release()) == null) {
                Course value = Y().c.getValue();
                if (value != null && (learningInfo = value.getLearningInfo()) != null && (learningLesson = learningInfo.getLearningLesson()) != null) {
                    LessonUnit unit = learningLesson.getUnit();
                    if (unit != null && (unitId = unit.getUnitId()) != null) {
                        longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(unitId);
                    }
                    currentAnchorInfo = new AnchorInfo(longOrNull2, Long.valueOf(learningLesson.getLessonId()), 2);
                } else {
                    InterfaceC844280WxT interfaceC844280WxT = (InterfaceC844280WxT) CollectionsKt___CollectionsKt.firstOrNull((List) m0().hl1().getCategories());
                    if (interfaceC844280WxT == null) {
                        return null;
                    }
                    String uniqueId = interfaceC844280WxT.getUniqueId();
                    if (uniqueId != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uniqueId);
                    } else {
                        longOrNull = null;
                    }
                    return new AnchorInfo(longOrNull, null, 1);
                }
            }
        }
        return currentAnchorInfo;
    }
}
