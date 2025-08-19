package X;

import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11sD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public /* synthetic */ class C19678611sD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CommentEditViewModel.LoadingStatus.values().length];
        try {
            iArr[CommentEditViewModel.LoadingStatus.SUCCESS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.CommentEditorFullscreenDialog$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentEditViewModel.LoadingStatus.ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.com4.edi.CommentEditorFullscreenDialog$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CommentEditViewModel.LoadingStatus.LOADING.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.bu.com4.edi.CommentEditorFullscreenDialog$initData$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
