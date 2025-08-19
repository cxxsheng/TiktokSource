package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;

/* renamed from: X.0SPJ, reason: invalid class name */
/* loaded from: classes10.dex */
public /* synthetic */ class C0SPJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ADVEditorNavigationBarAPI.BarShowStateChangeFrom.values().length];
        try {
            iArr[ADVEditorNavigationBarAPI.BarShowStateChangeFrom.SPEED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorNavigationBarComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorNavigationBarAPI.BarShowStateChangeFrom.VOLUME.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorNavigationBarComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorNavigationBarAPI.BarShowStateChangeFrom.INFO_STICKER_PANEL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorNavigationBarComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorNavigationBarAPI.BarShowStateChangeFrom.SOUND_EFFECT_PANEL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorNavigationBarComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ADVEditorNavigationBarAPI.BarShowStateChangeFrom.MUSIC_PANEL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.t.inf.adv.v2.uic1.ADVEditorNavigationBarComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
