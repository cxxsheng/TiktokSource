package X;

import com.ss.bytertc.engine.utils.IAudioFrame;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643510P5u {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZIZ(ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "<this>");
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return bArr;
    }

    public static int LIZ(short[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int length = data.length;
        if (length <= 0) {
            return 0;
        }
        double d = 0.0d;
        double d2 = 0.0d;
        for (short s : data) {
            d2 += s * s;
        }
        if (d2 == 0.0d) {
            return 0;
        }
        double dLog10 = 20 * Math.log10(Math.sqrt(d2 / (length * 1.073741824E9d)));
        if (dLog10 <= 0.0d) {
            d = -60.0d;
            if (dLog10 >= -60.0d) {
                d = dLog10;
            }
        }
        return ((int) d) + 60;
    }

    public static C2179691ACe LIZJ(IAudioFrame iAudioFrame) {
        Intrinsics.checkNotNullParameter(iAudioFrame, "<this>");
        iAudioFrame.getDataBuffer().rewind();
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iAudioFrame.data_size());
        byteBufferAllocateDirect.put(iAudioFrame.getDataBuffer());
        byteBufferAllocateDirect.flip();
        int iValue = iAudioFrame.sample_rate().value();
        int iValue2 = iAudioFrame.channel().value();
        Intrinsics.checkNotNull(byteBufferAllocateDirect);
        return new C2179691ACe(iValue, iValue2, byteBufferAllocateDirect, iAudioFrame.data_size());
    }
}
