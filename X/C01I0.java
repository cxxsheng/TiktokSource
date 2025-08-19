package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.CommentPermissionCopywritingStruct;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("comment_permission_copy_writing")
/* renamed from: X.01I0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01I0 {

    @Group
    public static final CommentPermissionCopywritingStruct LIZ = CommentPermissionCopywritingStruct.LIZLLL;
    public static final CommentPermissionCopywritingStruct LIZIZ;

    static {
        CommentPermissionCopywritingStruct commentPermissionCopywritingStruct;
        try {
            Object value = SettingsManager.getInstance().getValue("comment_permission_copy_writing", CommentPermissionCopywritingStruct.class);
            Intrinsics.checkNotNull(value);
            commentPermissionCopywritingStruct = (CommentPermissionCopywritingStruct) value;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.CommentPermissionCopywriting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            commentPermissionCopywritingStruct = LIZ;
        }
        LIZIZ = commentPermissionCopywritingStruct;
    }
}
