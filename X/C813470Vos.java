package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vos, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813470Vos {
    public static final C813480Vot LIZ = new ThreadLocal<Mac>() { // from class: X.0Vot
        @Override // java.lang.ThreadLocal
        public final Mac initialValue() throws NoSuchAlgorithmException {
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                Intrinsics.checkExpressionValueIsNotNull(mac, "Mac.getInstance(HMAC_ALGORITHM)");
                return mac;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.key7.HmacHelper$macThreadLocal$1", "initialValue", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
    };
    public static final C813490Vou LIZIZ = new ThreadLocal<C813450Voq>() { // from class: X.0Vou
        @Override // java.lang.ThreadLocal
        public final C813450Voq initialValue() {
            try {
                return new C813450Voq();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.key7.HmacHelper$hmacContext$1", "initialValue", "java/lang/Exception", ProfileManager.VERSION);
                throw new RuntimeException(e);
            }
        }
    };
}
