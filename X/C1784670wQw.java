package X;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* renamed from: X.0wQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784670wQw {
    public final int LIZ;
    public final ByteBuffer LIZIZ;
    public final MediaCodec.BufferInfo LIZJ;

    public C1784670wQw(int i, MediaCodec.BufferInfo bufferInfo, ByteBuffer byteBuffer) {
        this.LIZ = i;
        this.LIZIZ = byteBuffer;
        if (bufferInfo == null) {
            this.LIZJ = new MediaCodec.BufferInfo();
        } else {
            this.LIZJ = bufferInfo;
        }
    }
}
