package X;

import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844670Wy6 extends AbstractC844700Wy9 {
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public final LessonType LJIILIIL;
    public long LJIILJJIL;
    public int LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public float LJIL;
    public boolean LJJ;
    public long LJJI;

    public final void LJFF() {
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = jCurrentTimeMillis;
        this.LJII = jCurrentTimeMillis;
        this.LJIJ = 0;
        this.LJIJI = 0;
        this.LJJI = 0L;
        this.LJIJJLI = 0;
        this.LJIJJ = 0;
        this.LJJ = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C844670Wy6(ClassroomMonitor$Value$CourseType courseType) {
        super(courseType, "ep_classroom_play_block");
        Intrinsics.checkNotNullParameter(courseType, "courseType");
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIILIIL = LessonType.VideoLesson;
        this.LJIILLIIL = "";
        this.LJIL = 1.0f;
    }

    @Override // X.AbstractC844700Wy9, X.AbstractC844770WyG
    public final void LJ(HashMap<String, Object> exist) {
        String strValueOf;
        Object objValueOf;
        int i;
        Intrinsics.checkNotNullParameter(exist, "exist");
        super.LJ(exist);
        int i2 = this.LJIIZILJ;
        if (i2 != 0) {
            if (i2 != 1) {
                strValueOf = String.valueOf(i2);
            } else {
                strValueOf = "h266";
            }
        } else {
            strValueOf = "h264";
        }
        exist.put("code_type", strValueOf);
        exist.put("lesson_id", this.LJIIJ);
        LessonType lessonType = this.LJIILIIL;
        if (lessonType != null) {
            objValueOf = Integer.valueOf(lessonType.getValue());
        } else {
            objValueOf = LessonType.VideoLesson;
        }
        exist.put("lesson_type", objValueOf);
        exist.put("vid", this.LJIIJJI);
        exist.put("media_duration", Long.valueOf(this.LJIILJJIL));
        exist.put("is_trial_mode", Integer.valueOf(this.LJIIL ? 1 : 0));
        exist.put("resolution", this.LJIILLIIL);
        exist.put("play_start_time", Integer.valueOf(this.LJIILL));
        exist.put("speed", Float.valueOf(this.LJIL));
        exist.put("buffer_count", Integer.valueOf(this.LJIJ));
        int i3 = 0;
        if (this.LJIJ > 0) {
            i = this.LJIJI;
        } else {
            i = 0;
        }
        exist.put("buffer_time", Integer.valueOf(i));
        exist.put("buffer_count_s", Integer.valueOf(this.LJIJJ));
        if (this.LJIJJ > 0) {
            i3 = this.LJIJJLI;
        }
        exist.put("buffer_time_s", Integer.valueOf(i3));
    }
}
