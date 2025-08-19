package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableType;

/* renamed from: X.0pSB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1516360pSB {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ReadableType.values().length];
        LIZ = iArr;
        try {
            iArr[ReadableType.Boolean.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.xe.eco56.ECLynxImage$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ReadableType.String.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.xe.eco56.ECLynxImage$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
