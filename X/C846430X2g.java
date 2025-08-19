package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;

/* renamed from: X.0X2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C846430X2g {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentColorMode.values().length];
        try {
            iArr[CommentColorMode.MODE_LIGHT_OR_DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentEmojiHelper$CommentEmojiResData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentColorMode.MODE_DARK.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com4.uti.CommentEmojiHelper$CommentEmojiResData$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
