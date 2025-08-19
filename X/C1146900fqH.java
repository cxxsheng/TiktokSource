package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146900fqH {
    public static final Map<String, Cipher> LIZ = new LinkedHashMap();
    public static final Map<String, Cipher> LIZIZ = new LinkedHashMap();

    public static Cipher LIZ(boolean z) {
        int i;
        try {
            byte[] bArrDecode = Base64.decode("xp+AWAoxb0d1neF+Xp3fr/QtbotKDC93", 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            Cipher cipher = Cipher.getInstance("AES");
            byte[] bArrCopyOf = Arrays.copyOf(bArrDecode, 16);
            Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArrCopyOf, "AES");
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            cipher.init(i, secretKeySpec);
            return cipher;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.enc3", "ccip", "java/lang/Throwable", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(th);
            return null;
        }
    }
}
