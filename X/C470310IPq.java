package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.source.Source;

/* renamed from: X.0IPq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C470310IPq {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Source.Type.values().length];
        LIZ = iArr;
        try {
            iArr[Source.Type.DIRECT_URL_SOURCE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.sou.str.CodecStrategyAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.sou.str.CodecStrategyAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Source.Type.VIDEO_MODEL_SOURCE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.sou.str.CodecStrategyAdapter$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
