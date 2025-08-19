package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;

/* renamed from: X.0QLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public /* synthetic */ class C673190QLy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePhotoMode.values().length];
        try {
            iArr[LivePhotoMode.STATIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.mix7.api.VideoImageMixedBaseAdapter$VideoImageMixedBaseViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePhotoMode.LIVE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.al.ui.mix7.api.VideoImageMixedBaseAdapter$VideoImageMixedBaseViewHolder$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
