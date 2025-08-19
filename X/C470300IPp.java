package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.source.strategy.CodecStrategy;

/* renamed from: X.0IPp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C470300IPp {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[Source.Type.values().length];
        LIZIZ = iArr;
        try {
            iArr[Source.Type.DIRECT_URL_SOURCE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[Source.Type.VID_PLAY_AUTH_TOKEN_SOURCE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[CodecStrategy.Dimension.values().length];
        LIZ = iArr2;
        try {
            iArr2[CodecStrategy.Dimension.BYTEVC1_HARDWARE.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CodecStrategy.Dimension.BYTEVC1_SOFTWARE.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CodecStrategy.Dimension.BYTEVC2_SOFTWARE.ordinal()] = 3;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CodecStrategy.Dimension.H264_HARDWARE.ordinal()] = 4;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[CodecStrategy.Dimension.H264_SOFTWARE.ordinal()] = 5;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.tt.sou.str.CodecStrategy$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
