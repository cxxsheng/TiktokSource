package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.resource.LoadFrom;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0plg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1528450plg {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadFrom.values().length];
        try {
            iArr[LoadFrom.Online.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.web.pi.PiaResourceLoader$load$response$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadFrom.Offline.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.web.pi.PiaResourceLoader$load$response$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
