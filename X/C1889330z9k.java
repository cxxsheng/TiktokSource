package X;

import com.facebook.common.internal.Preconditions;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0z9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1889330z9k {
    public static void LIZ(int i, InputStream inputStream, byte[] bArr) throws IOException {
        boolean z;
        Preconditions.checkNotNull(inputStream);
        Preconditions.checkNotNull(bArr);
        if (bArr.length >= i) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        if (inputStream.markSupported()) {
            try {
                inputStream.mark(i);
                C1780550wKI.LIZIZ(inputStream, bArr, i);
                return;
            } finally {
                inputStream.reset();
            }
        }
        C1780550wKI.LIZIZ(inputStream, bArr, i);
    }
}
