package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.slideslip.refactor.processor.DefaultSelectType;

/* renamed from: X.0RiB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C707400RiB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DefaultSelectType.values().length];
        try {
            iArr[DefaultSelectType.DEFAULT_SELECT_TYPE_RIGHT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.re.pro13.RecordDefaultSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DefaultSelectType.DEFAULT_SELECT_TYPE_CANCEL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.sli3.re.pro13.RecordDefaultSelectProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
