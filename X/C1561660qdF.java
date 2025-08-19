package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.network.RequestMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0qdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1561660qdF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestMethod.values().length];
        try {
            iArr[RequestMethod.GET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.sd.im.baseruntime.NetworkDependCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.POST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ad.sd.im.baseruntime.NetworkDependCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.HEAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.ad.sd.im.baseruntime.NetworkDependCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.DOWNLOAD.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.ad.sd.im.baseruntime.NetworkDependCompat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
