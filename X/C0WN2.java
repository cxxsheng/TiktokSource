package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.PublishExtensionController;

/* renamed from: X.0WN2, reason: invalid class name */
/* loaded from: classes14.dex */
public /* synthetic */ class C0WN2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PublishExtensionController.ActionListener.ActionType.values().length];
        try {
            iArr[PublishExtensionController.ActionListener.ActionType.RightClick.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.ta.pu.PoiTaskPublishExtension$mViewActionListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
