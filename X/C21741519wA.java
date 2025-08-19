package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.19wA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21741519wA extends C21741219w7 {
    public C21741519wA(byte[] bArr) {
        super(bArr);
        this.a.mark(UserPublishActiveness.INVALID_VALUE);
    }

    public C21741519wA(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.a.mark(UserPublishActiveness.INVALID_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }

    public final void LIZIZ(long j) throws IOException {
        int i = this.b;
        if (i > j) {
            this.b = 0;
            this.a.reset();
        } else {
            j -= i;
        }
        LIZ((int) j);
    }
}
