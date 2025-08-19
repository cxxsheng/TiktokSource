package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.picker.rips.list.content.DataLoadStatus;

/* renamed from: X.0MQK, reason: invalid class name */
/* loaded from: classes6.dex */
public /* synthetic */ class C0MQK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DataLoadStatus.values().length];
        try {
            iArr[DataLoadStatus.LOADING_FIRST_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.pic.ri.lis.BasePickerListUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataLoadStatus.LOAD_FIRST_PAGE_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.pic.ri.lis.BasePickerListUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataLoadStatus.LOAD_FIRST_PAGE_FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.pic.ri.lis.BasePickerListUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataLoadStatus.LOADING_MORE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.pic.ri.lis.BasePickerListUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataLoadStatus.LOAD_MORE_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.i.pic.ri.lis.BasePickerListUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DataLoadStatus.LOAD_MORE_FINISH.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.i.pic.ri.lis.BasePickerListUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
