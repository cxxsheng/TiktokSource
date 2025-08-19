package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;

/* renamed from: X.0X2f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C846420X2f {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentColorMode.values().length];
        try {
            iArr[CommentColorMode.MODE_LIGHT_OR_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.col2.com4.CollectUserInfoViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentColorMode.MODE_LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.col2.com4.CollectUserInfoViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentColorMode.MODE_DARK.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.tab2.col2.com4.CollectUserInfoViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
