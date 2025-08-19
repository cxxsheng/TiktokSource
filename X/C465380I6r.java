package X;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;

/* renamed from: X.0I6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465380I6r {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(Base64.decode(str, 2));
        int i = byteBufferWrap.getInt();
        if (i >= 12 && i < 16) {
            byte[] bArr = new byte[i];
            byteBufferWrap.get(bArr);
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            C465360I6p.LIZ.getClass();
            cipher.init(2, C465360I6p.LIZ(), new GCMParameterSpec(128, bArr));
            return new String(cipher.doFinal(bArr2));
        }
        throw new IllegalArgumentException("invalid iv length");
    }
}
