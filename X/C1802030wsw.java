package X;

import com.bytedance.bdp.cpapi.impl.handler.innerability.LoadOfflineScriptResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wsw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1802030wsw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadOfflineScriptResultCallback.LoadOfflineScriptError.values().length];
        try {
            iArr[LoadOfflineScriptResultCallback.LoadOfflineScriptError.MODULE_DOWNLOAD_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ope1.com.cp.inn3.LoadOfflineScriptApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadOfflineScriptResultCallback.LoadOfflineScriptError.MODULE_FILE_NOT_EXISTS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ope1.com.cp.inn3.LoadOfflineScriptApiHandler$handleApi$callback$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
