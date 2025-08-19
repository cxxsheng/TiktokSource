package com.alibaba.fastjson.util;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;

/* loaded from: classes30.dex */
public class UTF8Decoder extends CharsetDecoder {
    public static final Charset charset = Charset.forName("UTF-8");

    public static boolean isMalformed2(int i, int i2) {
        return (i & 30) == 0 || (i2 & 192) != 128;
    }

    public static boolean isMalformed3(int i, int i2, int i3) {
        return ((i != -32 || (i2 & 224) != 128) && (i2 & 192) == 128 && (i3 & 192) == 128) ? false : true;
    }

    public static boolean isMalformed4(int i, int i2, int i3) {
        return ((i & 192) == 128 && (i2 & 192) == 128 && (i3 & 192) == 128) ? false : true;
    }

    public static boolean isNotContinuation(int i) {
        return (i & 192) != 128;
    }

    public UTF8Decoder() {
        super(charset, 1.0f, 1.0f);
    }

    @Override // java.nio.charset.CharsetDecoder
    public CoderResult decodeLoop(ByteBuffer byteBuffer, CharBuffer charBuffer) {
        return decodeArrayLoop(byteBuffer, charBuffer);
    }

    public static CoderResult lookupN(ByteBuffer byteBuffer, int i) {
        for (int i2 = 1; i2 < i; i2++) {
            if (isNotContinuation(byteBuffer.get())) {
                return CoderResult.malformedForLength(i2);
            }
        }
        return CoderResult.malformedForLength(i);
    }

    public static CoderResult malformedN(ByteBuffer byteBuffer, int i) {
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        int i3 = byteBuffer.get() & 255;
                        int i4 = byteBuffer.get() & 255;
                        if (i3 <= 244 && (i3 != 240 ? i3 != 244 || (i4 & ReportExperiment.MASK_REPORT) == 128 : i4 >= 144 && i4 <= 191) && !isNotContinuation(i4)) {
                            if (isNotContinuation(byteBuffer.get())) {
                                return CoderResult.malformedForLength(2);
                            }
                            return CoderResult.malformedForLength(3);
                        }
                        return CoderResult.malformedForLength(1);
                    }
                    throw new IllegalStateException();
                }
                byte b = byteBuffer.get();
                byte b2 = byteBuffer.get();
                if ((b != -32 || (b2 & 224) != 128) && !isNotContinuation(b2)) {
                    i2 = 2;
                }
                return CoderResult.malformedForLength(i2);
            }
            return CoderResult.malformedForLength(1);
        }
        byte b3 = byteBuffer.get();
        if ((b3 >> 2) == -2) {
            if (byteBuffer.remaining() < 4) {
                return CoderResult.UNDERFLOW;
            }
            return lookupN(byteBuffer, 5);
        }
        if ((b3 >> 1) == -2) {
            if (byteBuffer.remaining() < 5) {
                return CoderResult.UNDERFLOW;
            }
            return lookupN(byteBuffer, 6);
        }
        return CoderResult.malformedForLength(1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0110, code lost:
    
        return xflow(r16, r10, r11, r17, r13, 2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0116, code lost:
    
        return xflow(r16, r10, r11, r17, r13, 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0121, code lost:
    
        return xflow(r16, r10, r11, r17, r13, 4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.nio.charset.CoderResult decodeArrayLoop(java.nio.ByteBuffer r16, java.nio.CharBuffer r17) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.util.UTF8Decoder.decodeArrayLoop(java.nio.ByteBuffer, java.nio.CharBuffer):java.nio.charset.CoderResult");
    }

    public static CoderResult malformed(ByteBuffer byteBuffer, int i, CharBuffer charBuffer, int i2, int i3) {
        byteBuffer.position(i - byteBuffer.arrayOffset());
        CoderResult coderResultMalformedN = malformedN(byteBuffer, i3);
        byteBuffer.position(i);
        charBuffer.position(i2);
        return coderResultMalformedN;
    }

    public static CoderResult xflow(Buffer buffer, int i, int i2, Buffer buffer2, int i3, int i4) {
        buffer.position(i);
        buffer2.position(i3);
        if (i4 != 0 && i2 - i >= i4) {
            return CoderResult.OVERFLOW;
        }
        return CoderResult.UNDERFLOW;
    }
}
