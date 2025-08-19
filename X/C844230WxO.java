package X;

import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WxO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C844230WxO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LessonType.values().length];
        try {
            iArr[LessonType.LiveLesson.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.vie.les.pro4.AbsLabelLessonComponentBinder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
