package X;

import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wy7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844680Wy7 extends AbstractC844700Wy9 {
    public boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public long LJIILIIL;
    public int LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public LessonType LJIJ;
    public int LJIJI;
    public long LJIJJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C844680Wy7(ClassroomMonitor$Value$CourseType courseType) {
        super(courseType, "ep_classroom_video_play");
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        this.LJIIJ = true;
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIJ = LessonType.VideoLesson;
        this.LJIJJ = -1L;
    }

    @Override // X.AbstractC844700Wy9, X.AbstractC844770WyG
    public final void LJ(HashMap<String, Object> exist) {
        String strValueOf;
        Object objValueOf;
        Intrinsics.checkNotNullParameter(exist, "exist");
        super.LJ(exist);
        exist.put("lesson_id", this.LJIILL);
        int i = this.LJIJI;
        if (i != 0) {
            if (i != 1) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "h265";
            }
        } else {
            strValueOf = "h264";
        }
        exist.put("code_type", strValueOf);
        exist.put("vid", this.LJIILLIIL);
        exist.put("first_frame_duration", Long.valueOf(Math.max(0L, this.LJII - this.LJI)));
        exist.put("is_trail_lesson", Boolean.valueOf(this.LJIIZILJ));
        exist.put("resolution", this.LJIIJJI);
        exist.put("resolution_strategy", this.LJIIL);
        exist.put("play_start_time", Integer.valueOf(this.LJIILJJIL));
        exist.put("media_duration", Long.valueOf(this.LJIILIIL));
        exist.put("is_first_play", Boolean.valueOf(this.LJIIJ));
        LessonType lessonType = this.LJIJ;
        if (lessonType != null) {
            objValueOf = Integer.valueOf(lessonType.getValue());
        } else {
            objValueOf = LessonType.VideoLesson;
        }
        exist.put("lesson_type", objValueOf);
        exist.put("pre_cache_size", Long.valueOf(this.LJIJJ));
    }
}
