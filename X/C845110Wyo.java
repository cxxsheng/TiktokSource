package X;

import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.bean.Cell;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonUnit;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonCategoryState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Wyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845110Wyo {
    public static final LessonCategoryState LIZIZ(Cell cell) {
        LessonUnit lessonUnit;
        int iIntValue;
        Intrinsics.checkNotNullParameter(cell, "<this>");
        Long type = cell.getType();
        if (type == null || type.longValue() != 30 || (lessonUnit = cell.getLessonUnit()) == null) {
            return null;
        }
        String unitId = lessonUnit.getUnitId();
        String str = "";
        if (unitId == null) {
            unitId = "";
        }
        Integer version = lessonUnit.getVersion();
        if (version != null) {
            iIntValue = version.intValue();
        } else {
            iIntValue = -1;
        }
        long j = iIntValue;
        String title = lessonUnit.getTitle();
        if (title != null) {
            str = title;
        }
        return new LessonCategoryState(unitId, str, j, false);
    }

    public static final LessonVideoPlayState LIZJ(EPPlayerState ePPlayerState) {
        if (ePPlayerState != null) {
            switch (C845560WzX.LIZ[ePPlayerState.ordinal()]) {
            }
            return LessonVideoPlayState.NOT_PLAYED;
        }
        return LessonVideoPlayState.NOT_PLAYED;
    }

    public static final boolean LIZ(LessonState lessonState) {
        String vid;
        String videoModel;
        Intrinsics.checkNotNullParameter(lessonState, "<this>");
        if (lessonState.getVideo() == null || (vid = lessonState.getVideo().getVid()) == null || StringsKt__StringsKt.isBlank(vid) || (videoModel = lessonState.getVideo().getVideoModel()) == null || StringsKt__StringsKt.isBlank(videoModel)) {
            return false;
        }
        if (lessonState.getTrial() != null && (!lessonState.getTrial().allowTrial() || lessonState.getLessonStatus().getLessonType() == LessonType.LiveLesson)) {
            return false;
        }
        return true;
    }
}
