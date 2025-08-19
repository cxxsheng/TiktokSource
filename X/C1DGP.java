package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1DGP, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DGP {
    @JvmStatic
    public static final SdkResponse LIZ(byte[] bArr) {
        if (bArr != null) {
            try {
                return SdkResponse.ADAPTER.decode(bArr);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.ut.MessageDecodeUtils", "decodeSdkResponse", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
