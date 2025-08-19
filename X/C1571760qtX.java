package X;

import com.bytedance.android.ad.sdk.api.IAdNetworkDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.InputStream;
import kotlin.Lazy;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;

/* renamed from: X.0qtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571760qtX {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZ(String str) {
        boolean z;
        TypedInput typedInputBody;
        InputStream inputStreamIn;
        LokiLogger.LIZ("TemplateDataFetcher", "begin fetchByAdSdk");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            IAdNetworkDepend iAdNetworkDepend = (IAdNetworkDepend) BDASdkServiceManager.Companion.getService(IAdNetworkDepend.class, null);
            if (iAdNetworkDepend == null || (typedInputBody = iAdNetworkDepend.LIZ().downloadFile(str, null, null, false).execute().body()) == null || (inputStreamIn = typedInputBody.in()) == null) {
                return null;
            }
            try {
                byte[] bytes = ByteStreamsKt.readBytes(inputStreamIn);
                CloseableKt.closeFinally(inputStreamIn, null);
                return bytes;
            } finally {
                th = th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.loki_lynx.co.dy.TemplateDataFetcher", "fetchByAdSdk", "java/lang/Exception", ProfileManager.VERSION);
            Lazy lazy = LokiLogger.LIZ;
            LokiLogger.LIZIZ("TemplateDataFetcher", "fetchByAdSdk error", e);
        }
        return null;
    }
}
