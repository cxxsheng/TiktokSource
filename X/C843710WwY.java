package X;

import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.classroom.hostapi.business.base.IBaseHostAccount;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.mob.monitor.ClassroomMonitor$Value$CourseType;
import com.bytedance.ies.ugc.aweme.classroom.model.ClassroomEnterParams;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0WwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843710WwY extends QViewModel {
    public static final /* synthetic */ int c = 0;
    public ClassroomEnterParams a;
    public final C843740Wwb b = new C843740Wwb();

    public final HashMap<String, String> Zk1() {
        return this.b.a.LIZ;
    }

    public C843710WwY() {
        new MutableLiveData();
        new MutableLiveData();
    }

    public final ClassroomMonitor$Value$CourseType Yk1() {
        Integer courseType;
        ClassroomEnterParams classroomEnterParams = this.a;
        if (classroomEnterParams != null && (courseType = classroomEnterParams.getCourseType()) != null) {
            if (courseType.intValue() == 4) {
                return ClassroomMonitor$Value$CourseType.AUDIO;
            }
            if (courseType.intValue() == 1) {
                return ClassroomMonitor$Value$CourseType.Live;
            }
            if (courseType.intValue() == 3) {
                return ClassroomMonitor$Value$CourseType.COMBINATION;
            }
        }
        return ClassroomMonitor$Value$CourseType.VIDEO;
    }

    public final String al1() {
        ClassroomEnterParams classroomEnterParams;
        String sourcePage;
        String sourcePage2;
        ClassroomEnterParams classroomEnterParams2 = this.a;
        boolean z = false;
        if (classroomEnterParams2 != null && (sourcePage2 = classroomEnterParams2.getSourcePage()) != null && StringsKt__StringsJVMKt.startsWith$default(sourcePage2, "ep_", false, 2, null)) {
            z = true;
        }
        if (!z || (classroomEnterParams = this.a) == null || (sourcePage = classroomEnterParams.getSourcePage()) == null) {
            return "ep_trial";
        }
        return sourcePage;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void bl1(C843710WwY c843710WwY, Intent intent, LessonState lessonState, OrientationType orientationType, String str, int i) {
        String str2;
        long duration;
        String str3;
        LessonTrialType trial;
        String str4;
        if ((i & 1) != 0) {
            intent = null;
        }
        if ((i & 4) != 0) {
            lessonState = null;
        }
        if ((i & 8) != 0) {
            orientationType = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        String str5 = "course_play_detail_page";
        String str6 = "0";
        if (intent != null) {
            C843750Wwc c843750Wwc = c843710WwY.b.a;
            HashMap<String, String> map = c843750Wwc.LIZ;
            String stringExtra = intent.getStringExtra("course_id");
            String str7 = "";
            if (stringExtra == null) {
                stringExtra = "";
            }
            map.put("course_id", stringExtra);
            HashMap<String, String> map2 = c843750Wwc.LIZ;
            String stringExtra2 = intent.getStringExtra("path_tab");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            map2.put("path_tab", stringExtra2);
            HashMap<String, String> map3 = c843750Wwc.LIZ;
            String stringExtra3 = intent.getStringExtra("path_entrance");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            map3.put("path_entrance", stringExtra3);
            HashMap<String, String> map4 = c843750Wwc.LIZ;
            String stringExtra4 = intent.getStringExtra("ep_user_id");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            map4.put("ep_user_id", stringExtra4);
            HashMap<String, String> map5 = c843750Wwc.LIZ;
            IBaseHostAccount iBaseHostAccount = (IBaseHostAccount) AccountUtils.LIZ.getValue();
            if (iBaseHostAccount == null || !iBaseHostAccount.isLogin()) {
                str4 = "0";
            } else {
                str4 = ProfileManager.VERSION;
            }
            map5.put("ep_is_login", str4);
            HashMap<String, String> map6 = c843750Wwc.LIZ;
            String stringExtra5 = intent.getStringExtra("lesson_material_type");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            map6.put("lesson_material_type", stringExtra5);
            HashMap<String, String> map7 = c843750Wwc.LIZ;
            String stringExtra6 = intent.getStringExtra("enter_from");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            c843750Wwc.LIZIZ = stringExtra6;
            map7.put("enter_from", stringExtra6);
            HashMap<String, String> map8 = c843750Wwc.LIZ;
            String stringExtra7 = intent.getStringExtra("source_page");
            if (stringExtra7 != null) {
                str7 = stringExtra7;
            }
            map8.put("source_page", str7);
            c843750Wwc.LIZ.put("page_name", "course_play_detail_page");
        }
        if (lessonState != null) {
            C843750Wwc c843750Wwc2 = c843710WwY.b.a;
            c843750Wwc2.getClass();
            c843750Wwc2.LIZ.put("lesson_id", lessonState.getUniqueId());
            c843750Wwc2.LIZ.put("lesson_name", lessonState.getTitle());
            HashMap<String, String> map9 = c843750Wwc2.LIZ;
            VideoInfo video = lessonState.getVideo();
            if (video != null) {
                duration = (long) video.getDuration();
            } else {
                duration = 0;
            }
            map9.put("lesson_video_duration", String.valueOf(duration * 1000));
            HashMap<String, String> map10 = c843750Wwc2.LIZ;
            Lazy lazy = VideoSizeUtil.LIZ;
            if (VideoSizeUtil.LIZJ(lessonState.getVideo())) {
                str3 = "horizontal";
            } else {
                str3 = "vertical";
            }
            map10.put("direction", str3);
            int i2 = C843920Wwt.LIZ[lessonState.getLessonStatus().getLessonType().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        c843750Wwc2.LIZ.put("class_material_type", "live");
                    }
                } else {
                    c843750Wwc2.LIZ.put("class_material_type", "audio");
                }
            } else {
                c843750Wwc2.LIZ.put("class_material_type", UGCMonitor.TYPE_VIDEO);
            }
            if (c843750Wwc2.LIZJ && (trial = lessonState.getTrial()) != null) {
                HashMap<String, String> map11 = c843750Wwc2.LIZ;
                switch (C843920Wwt.LIZIZ[trial.ordinal()]) {
                    case 1:
                    case 2:
                        map11.put("trial_duration", str6);
                        break;
                    case 3:
                        str6 = GeckoXAdapter.INVALID_BUCKET_ID;
                        map11.put("trial_duration", str6);
                        break;
                    case 4:
                        str6 = "5";
                        map11.put("trial_duration", str6);
                        break;
                    case 5:
                        str6 = "10";
                        map11.put("trial_duration", str6);
                        break;
                    case 6:
                        str6 = "15";
                        map11.put("trial_duration", str6);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        if (orientationType != null) {
            C843750Wwc c843750Wwc3 = c843710WwY.b.a;
            c843750Wwc3.getClass();
            HashMap<String, String> map12 = c843750Wwc3.LIZ;
            if (C843720WwZ.LIZ[orientationType.ordinal()] == 1) {
                str2 = "course_play_detail_page";
            } else {
                str2 = "course_play";
            }
            map12.put("page_name", str2);
            HashMap<String, String> map13 = c843750Wwc3.LIZ;
            if (orientationType == OrientationType.HALF_SCREEN) {
                str5 = c843750Wwc3.LIZIZ;
            }
            map13.put("enter_from", str5);
        }
        if (str != null) {
            c843710WwY.b.a.LIZIZ("status", str);
        }
        c843710WwY.getClass();
    }
}
