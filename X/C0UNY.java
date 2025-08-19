package X;

import com.bytedance.android.livesdk.chatroom.view.PreviewType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UNY, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewType.values().length];
        try {
            iArr[PreviewType.SERVER_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.v.SharePanelPreviewPlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewType.LOCAL_IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.v.SharePanelPreviewPlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewType.VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.v.SharePanelPreviewPlayer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
