package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.CommonHttpException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.0HNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444350HNu {
    public static C444380HNx LIZIZ(String str, byte[] bArr, Map map) throws CommonHttpException {
        try {
            return LIZ(str, bArr, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ttn.SyncNonMainProcessNetworkClient", "postV2", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof HttpResponseException) {
                throw new CommonHttpException(th.getStatusCode(), th.getMessage());
            }
            throw new CommonHttpException(0, th.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0102  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C444380HNx LIZ(final java.lang.String r22, byte[] r23, java.util.Map r24) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C444350HNu.LIZ(java.lang.String, byte[], java.util.Map):X.0HNx");
    }
}
