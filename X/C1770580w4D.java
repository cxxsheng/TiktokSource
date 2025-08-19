package X;

import android.media.AudioTrack;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0w4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770580w4D {
    public static final String LIZLLL = C1770580w4D.class.getSimpleName();
    public final byte[] LIZ;
    public TransmitThread LIZIZ;
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public C1770580w4D() {
        byte[] bArr = new byte[AudioTrack.getMinBufferSize(44100, 12, 2)];
        this.LIZ = bArr;
        Arrays.fill(bArr, (byte) 0);
    }
}
