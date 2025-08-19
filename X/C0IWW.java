package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IWW, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0IWW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GameEngineType.values().length];
        try {
            iArr[GameEngineType.LYNX_KRYPTON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.j.TMGRuntime$setupEngine$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameEngineType.SONIC.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.j.TMGRuntime$setupEngine$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GameEngineType.HELIUM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.j.TMGRuntime$setupEngine$2$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
