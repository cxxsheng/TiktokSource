package X;

import com.bytedance.android.livesdkapi.ws.LiveWsConnectState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.11KH, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C11KH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveWsConnectState.values().length];
        try {
            iArr[LiveWsConnectState.CONNECTED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.upl3.UplinkWSDependWithHost$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveWsConnectState.CONNECT_CLOSED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.se.upl3.UplinkWSDependWithHost$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiveWsConnectState.CONNECT_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.se.upl3.UplinkWSDependWithHost$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
