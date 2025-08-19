package X;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Voq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813450Voq {
    public final Mac LIZ;
    public SecretKeySpec LIZIZ;

    public C813450Voq() throws NoSuchAlgorithmException {
        Mac mac = Mac.getInstance("HmacSHA256");
        Intrinsics.checkExpressionValueIsNotNull(mac, "Mac.getInstance(HMAC_ALGORITHM)");
        this.LIZ = mac;
    }
}
