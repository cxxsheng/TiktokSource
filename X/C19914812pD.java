package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.DynamicInsertTriggerTiming;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.insert.InsertPosition;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.data.IResumeForceInsertInterceptSource;

/* renamed from: X.12pD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C19914812pD {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[DynamicInsertTriggerTiming.values().length];
        try {
            iArr[DynamicInsertTriggerTiming.PAGE_RESUME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicInsertTriggerTiming.NEW_DATA_INSERT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicInsertTriggerTiming.SCROLL_FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicInsertTriggerTiming.FIRST_REFRESH.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicInsertTriggerTiming.REFRESH_FINISH.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicInsertTriggerTiming.NEW_RESPONSE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[IResumeForceInsertInterceptSource.values().length];
        try {
            iArr2[IResumeForceInsertInterceptSource.AUTO_REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[IResumeForceInsertInterceptSource.QUESTIONNAIRE.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[InsertPosition.values().length];
        try {
            iArr3[InsertPosition.VISIBLE_CENTER.ordinal()] = 1;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[InsertPosition.VISIBLE_TOP.ordinal()] = 2;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[InsertPosition.VISIBLE_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[InsertPosition.SPECIFIC_POSITION.ordinal()] = 4;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.ml.vi.cha1.new9.com3.ins32.DynamicInsertComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
    }
}
