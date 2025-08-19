package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.layout.SDKAlign;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17FA, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C17FA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SDKAlign.values().length];
        try {
            iArr[SDKAlign.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.l.lay.im.nor.Stream2VisibleAreaConvert$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SDKAlign.CENTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.l.lay.im.nor.Stream2VisibleAreaConvert$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SDKAlign.END.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.l.lay.im.nor.Stream2VisibleAreaConvert$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
