package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0qZz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1559640qZz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XResourceFrom.values().length];
        try {
            iArr[XResourceFrom.LOCAL_HOST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.LiveLynxAlphaPlayer$setSrc$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XResourceFrom.GECKO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ly.ui.LiveLynxAlphaPlayer$setSrc$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XResourceFrom.CDN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.ly.ui.LiveLynxAlphaPlayer$setSrc$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
