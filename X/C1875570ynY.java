package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.FaceInfo;

/* renamed from: X.0ynY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1875570ynY {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FaceInfo.values().length];
        try {
            iArr[FaceInfo.YES.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.eff.fet.DefaultGenericTemplateRepository$fetchGenericTemplatePanel$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FaceInfo.NO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.ed.eff.fet.DefaultGenericTemplateRepository$fetchGenericTemplatePanel$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
