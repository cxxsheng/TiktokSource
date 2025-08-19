package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.friends.viewmodel.ShownDataType;

/* renamed from: X.112W, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C112W {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShownDataType.values().length];
        try {
            iArr[ShownDataType.SHOWN_DATA_TYPE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.RawFamiliarFriendsFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShownDataType.SHOWN_DATA_TYPE_NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fri.ui.RawFamiliarFriendsFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShownDataType.SHOWN_DATA_TYPE_PREPARE_TO_SEARCH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fri.ui.RawFamiliarFriendsFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShownDataType.SHOWN_DATA_TYPE_SEARCHING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fri.ui.RawFamiliarFriendsFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
