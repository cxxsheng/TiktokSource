package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;

/* renamed from: X.0hGX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1201620hGX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VoiceInputEndEvent.values().length];
        try {
            iArr[VoiceInputEndEvent.NORMAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VoiceInputEndEvent.TOUCH_INSUFFICIENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VoiceInputEndEvent.TOUCH_OUTSIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VoiceInputEndEvent.TOUCH_CANCEL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VoiceInputEndEvent.TOUCH_TIMEOUT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
