package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.EventType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21696419ot {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EventType.values().length];
        LIZ = iArr;
        try {
            iArr[EventType.LOAD_END.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.in.SdkSharedPrefs$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
