package X;

import com.bytedance.bdp.app.interactgame.biz.ui.button.LiveInteractButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wjj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1796320wjj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveInteractButton.TYPE.values().length];
        try {
            iArr[LiveInteractButton.TYPE.TEXT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.but.LiveInteractButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveInteractButton.TYPE.IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.biz.ui.but.LiveInteractButton$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
