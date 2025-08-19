package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.EffectPanelMode;

/* renamed from: X.0xVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1826200xVv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EffectPanelMode.values().length];
        try {
            iArr[EffectPanelMode.REPLACE_EFFECT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.scenes.ADVEditorEffectPanelScene$initObserver$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectPanelMode.ADD_EFFECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.t.inf.adv.v2.scenes.ADVEditorEffectPanelScene$initObserver$8$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
