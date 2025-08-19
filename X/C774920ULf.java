package X;

import com.bytedance.android.live.base.model.push.LivePushViewStyle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ULf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774920ULf {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePushViewStyle.values().length];
        try {
            iArr[LivePushViewStyle.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.liv3.inn.LiveCommonInnerPushView$iPushView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePushViewStyle.Custom.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.liv3.inn.LiveCommonInnerPushView$iPushView$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
