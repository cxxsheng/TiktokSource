package X;

import android.content.pm.Signature;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HTQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HTQ {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Signature signature) {
        byte[] byteArray = signature.toByteArray();
        Intrinsics.checkExpressionValueIsNotNull(byteArray, "sig.toByteArray()");
        try {
            StringBuffer stringBuffer = new StringBuffer();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            if (messageDigest != null) {
                messageDigest.reset();
                messageDigest.update(byteArray);
                byte[] byteArray2 = messageDigest.digest();
                Intrinsics.checkExpressionValueIsNotNull(byteArray2, "byteArray");
                int length = byteArray2.length;
                for (int i = 0; i < length; i++) {
                    if (Integer.toHexString(byteArray2[i] & 255).length() == 1) {
                        stringBuffer.append("0");
                        stringBuffer.append(Integer.toHexString(byteArray2[i] & 255));
                    } else {
                        stringBuffer.append(Integer.toHexString(byteArray2[i] & 255));
                    }
                }
                String string = stringBuffer.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "buffer.toString()");
                String upperCase = string.toUpperCase();
                Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
                return upperCase;
            }
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ac.sha.dat.write.SecShareUtil", "getSignatureString", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C0HTY c0hty = new C0HTY();
            c0hty.LIZIZ("share_sdk_get_pkg_sign_failed");
            c0hty.LIZ(e.getMessage(), "err_msg");
            c0hty.LIZ(Log.getStackTraceString(e), "err_msg_stack");
            c0hty.LIZJ();
            return "";
        }
    }
}
