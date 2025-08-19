package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.asr.ability.AsrSignalEnum;

/* renamed from: X.0hFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1201180hFp {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AsrSignalEnum.values().length];
        try {
            iArr[AsrSignalEnum.READY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.AVAILABLE_INPUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.FIRST_VOICE_SEND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.RECOGNITION_COMPLETION.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.NULL_INPUT.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.SILENCE_TIMEOUT.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.NETWORK_FAIL.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AsrSignalEnum.NETWORK_NOT_AVAILABLE.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.SearchAiAsrAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
