package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.asr.ability.AsrSignalEnum;

/* renamed from: X.0hFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1201210hFs {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AsrSignalEnum.values().length];
        try {
            iArr[AsrSignalEnum.READY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$initObservers$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.INPUT_TIMEOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$initObservers$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.NULL_INPUT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$initObservers$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.SILENCE_TIMEOUT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$initObservers$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.NETWORK_FAIL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$initObservers$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.NETWORK_NOT_AVAILABLE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.inp.voi.HandleVoiceInputContainerPresenter$initObservers$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
