package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;

/* renamed from: X.14UM, reason: invalid class name */
/* loaded from: classes37.dex */
public /* synthetic */ class C14UM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PushGuideScene.values().length];
        try {
            iArr[PushGuideScene.CHAT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mes.w.pop1.GuideDialogController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PushGuideScene.FIRST_CHAT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mes.w.pop1.GuideDialogController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
