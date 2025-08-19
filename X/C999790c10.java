package X;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0c10, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999790c10 {
    public static final Object LIZ(TokenCert tokenCert, Function0 function0) {
        boolean zTransmitCert = BPEATransmit.transmitCert(tokenCert);
        try {
            return function0.invoke();
        } finally {
            if (zTransmitCert) {
                BPEATransmit.restore();
            }
        }
    }
}
