package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialogType;

/* renamed from: X.0LcS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C550970LcS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MultiImageSelectionDialogType.values().length];
        try {
            iArr[MultiImageSelectionDialogType.SAVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.multiimage.MultiImageSelectionDialogTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MultiImageSelectionDialogType.COLLECT_TO_EMOJI.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.sha.multiimage.MultiImageSelectionDialogTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
