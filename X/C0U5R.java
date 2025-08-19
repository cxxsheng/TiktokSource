package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;

/* renamed from: X.0U5R, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0U5R {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ImageTemplateScene.values().length];
        try {
            iArr[ImageTemplateScene.COVER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.api.TemplatePanelApi$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ImageTemplateScene.NEW_COVER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.ima1.api.TemplatePanelApi$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
