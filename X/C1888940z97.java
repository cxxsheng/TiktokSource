package X;

import android.text.TextUtils;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.imagepipeline.memory.MemoryPooledByteBufferOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0z97, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888940z97 {
    public final int LIZ;
    public final InterfaceC1889000z9D LIZIZ;

    public C1888940z97(InterfaceC1889000z9D interfaceC1889000z9D) {
        Preconditions.checkArgument(true);
        this.LIZ = 16384;
        this.LIZIZ = interfaceC1889000z9D;
    }

    public final void LIZIZ(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = this.LIZIZ.get(this.LIZ);
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, this.LIZ);
                if (i != -1) {
                    outputStream.write(bArr, 0, i);
                } else {
                    return;
                }
            } finally {
                this.LIZIZ.release(bArr);
            }
        }
    }

    public final long LIZ(InputStream inputStream, MemoryPooledByteBufferOutputStream memoryPooledByteBufferOutputStream, String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        byte[] bArr = this.LIZIZ.get(this.LIZ);
        long j = 0;
        String string = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
        } catch (Exception unused) {
            messageDigest = null;
        }
        while (true) {
            try {
                int i = inputStream.read(bArr, 0, this.LIZ);
                if (i == -1) {
                    break;
                }
                memoryPooledByteBufferOutputStream.write(bArr, 0, i);
                j += i;
                if (messageDigest != null && i > 0) {
                    messageDigest.update(bArr, 0, i);
                }
            } finally {
                this.LIZIZ.release(bArr);
            }
        }
        if (messageDigest != null) {
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                int i2 = b & 255;
                if (i2 < 16) {
                    sb.append(0);
                }
                sb.append(Integer.toHexString(i2));
            }
            string = sb.toString();
        }
        if (TextUtils.isEmpty(string)) {
            FLog.w((Class<?>) C1888940z97.class, "the image md5 should not be null, you should check the image is valid or not");
        } else if (str == null) {
            FLog.w((Class<?>) C1888940z97.class, "the target md5 should not be null, you should check the md5 file has been remove or not");
        } else if (!str.equals(string)) {
            this.LIZIZ.release(bArr);
            return -1L;
        }
        return j;
    }
}
