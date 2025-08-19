package X;

import com.bytedance.bdp.app.interactgame.biz.ui.button.InteractButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1796180wjV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractButton.TYPE.values().length];
        try {
            iArr[InteractButton.TYPE.MIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.but.InteractButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractButton.TYPE.CAMERA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.biz.ui.but.InteractButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
