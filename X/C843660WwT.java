package X;

import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843660WwT implements QModel, InterfaceC843090WvY {
    public final LessonState a;
    public final boolean b;
    public final Boolean c;
    public final Boolean d;
    public final HashMap<String, String> e;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final LessonStatus LIZIZ() {
        LessonState lessonState = this.a;
        if (lessonState != null) {
            return lessonState.getLessonStatus();
        }
        return null;
    }

    public final VideoInfo LIZJ() {
        LessonState lessonState = this.a;
        if (lessonState != null) {
            return lessonState.getVideo();
        }
        return null;
    }

    @Override // X.InterfaceC843090WvY
    public final Pair<Integer, Integer> LIZ() {
        VideoInfo videoInfoLIZJ = LIZJ();
        if (videoInfoLIZJ == null) {
            return null;
        }
        return new Pair<>(Integer.valueOf((int) videoInfoLIZJ.getWidth()), Integer.valueOf((int) videoInfoLIZJ.getHeight()));
    }

    public final boolean LIZLLL() {
        LessonType lessonType;
        if (LIZIZ() == null) {
            return false;
        }
        LessonStatus lessonStatusLIZIZ = LIZIZ();
        if (lessonStatusLIZIZ != null) {
            lessonType = lessonStatusLIZIZ.getLessonType();
        } else {
            lessonType = null;
        }
        if (lessonType != LessonType.AudioLesson) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        LessonState lessonState;
        LessonTrialType trial;
        if (!Intrinsics.areEqual(this.c, Boolean.TRUE) || (lessonState = this.a) == null || (trial = lessonState.getTrial()) == null || !trial.disallowTrial()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC843090WvY
    public final long duration() {
        double duration;
        VideoInfo videoInfoLIZJ = LIZJ();
        if (videoInfoLIZJ != null) {
            duration = videoInfoLIZJ.getDuration();
        } else {
            duration = 0.0d;
        }
        return (long) (duration * 1000);
    }

    public final boolean LJFF() {
        LessonType lessonType;
        if (LIZIZ() == null) {
            return false;
        }
        LessonStatus lessonStatusLIZIZ = LIZIZ();
        if (lessonStatusLIZIZ != null) {
            lessonType = lessonStatusLIZIZ.getLessonType();
        } else {
            lessonType = null;
        }
        if (lessonType != LessonType.LiveLesson || LIZIZ() == LessonStatus.LIVE_HAS_PLAYBACK) {
            return false;
        }
        return true;
    }

    public final HashMap<String, String> LJI() {
        String vid;
        double duration;
        String str;
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = this.e;
        if (map2 != null) {
            map.putAll(map2);
        }
        LessonState lessonState = this.a;
        if (lessonState != null) {
            map.put("lesson_id", lessonState.getUniqueId());
            map.put("lesson_name", lessonState.getTitle());
            VideoInfo video = lessonState.getVideo();
            if (video == null || (vid = video.getVid()) == null) {
                vid = "";
            }
            map.put("vid", vid);
            VideoInfo videoInfoLIZJ = LIZJ();
            if (videoInfoLIZJ != null) {
                duration = videoInfoLIZJ.getDuration();
            } else {
                duration = 0.0d;
            }
            map.put("lesson_video_duration", String.valueOf(duration * 1000));
            if (VideoSizeUtil.LIZJ(LIZJ())) {
                str = "horizontal";
            } else {
                str = "vertical";
            }
            map.put("direction", str);
        }
        return map;
    }

    public C843660WwT(LessonState lessonState, boolean z, Boolean bool, Boolean bool2, HashMap<String, String> map) {
        this.a = lessonState;
        this.b = z;
        this.c = bool;
        this.d = bool2;
        this.e = map;
    }
}
