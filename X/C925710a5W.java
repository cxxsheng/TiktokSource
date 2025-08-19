package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.merge.PreviewViewHolderStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0a5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C925710a5W {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreviewViewHolderStatus.values().length];
        try {
            iArr[PreviewViewHolderStatus.ON_BIND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.li.pre2.AbsPreviewDelegateViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewViewHolderStatus.ON_SELECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.li.pre2.AbsPreviewDelegateViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewViewHolderStatus.ON_PAUSE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.li.pre2.AbsPreviewDelegateViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreviewViewHolderStatus.UN_SELECT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.li.pre2.AbsPreviewDelegateViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
