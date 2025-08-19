package X;

import com.bytedance.android.livesdkapi.host.HostDataKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UID, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UID {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HostDataKey.values().length];
        try {
            iArr[HostDataKey.NETWORK_QUALITY.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pla7.ini.LivePlayerHostServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
