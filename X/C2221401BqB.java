package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;

/* renamed from: X.1BqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221401BqB {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZ(InputStream inputStream, C1561060qcH c1561060qcH) throws IOException {
        byte[] bArr = new byte[15];
        int i = inputStream.read(bArr);
        if (i >= 15) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            char[] cArr = C2221561BqR.LIZ;
            int i2 = 0;
            do {
                char c = cArr[i2];
                char c2 = (char) byteArrayInputStream.read();
                if (c2 == c) {
                    i2++;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Read unexpected magic number value ");
                    sb.append(c2);
                    sb.append(" in index ");
                    sb.append(i2);
                    sb.append(", ");
                    sb.append(c);
                    sb.append(" is correct!");
                    throw new IOException(StringBuilderCache.release(sb));
                }
            } while (i2 < 4);
            int i3 = byteArrayInputStream.read();
            if (i3 >= 1) {
                byte b = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b);
                long j = b & 255;
                ULong.m2040constructorimpl(j);
                long j2 = j << 56;
                ULong.m2040constructorimpl(j2);
                byte b2 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b2);
                long j3 = b2 & 255;
                ULong.m2040constructorimpl(j3);
                long j4 = j3 << 48;
                ULong.m2040constructorimpl(j4);
                long j5 = j2 + j4;
                ULong.m2040constructorimpl(j5);
                byte b3 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b3);
                long j6 = b3 & 255;
                ULong.m2040constructorimpl(j6);
                long j7 = j6 << 40;
                ULong.m2040constructorimpl(j7);
                long j8 = j5 + j7;
                ULong.m2040constructorimpl(j8);
                byte b4 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b4);
                long j9 = b4 & 255;
                ULong.m2040constructorimpl(j9);
                long j10 = j9 << 32;
                ULong.m2040constructorimpl(j10);
                long j11 = j8 + j10;
                ULong.m2040constructorimpl(j11);
                byte b5 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b5);
                long j12 = b5 & 255;
                ULong.m2040constructorimpl(j12);
                long j13 = j12 << 24;
                ULong.m2040constructorimpl(j13);
                long j14 = j11 + j13;
                ULong.m2040constructorimpl(j14);
                byte b6 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b6);
                long j15 = b6 & 255;
                ULong.m2040constructorimpl(j15);
                long j16 = j15 << 16;
                ULong.m2040constructorimpl(j16);
                long j17 = j14 + j16;
                ULong.m2040constructorimpl(j17);
                byte b7 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b7);
                long j18 = b7 & 255;
                ULong.m2040constructorimpl(j18);
                long j19 = j18 << 8;
                ULong.m2040constructorimpl(j19);
                long j20 = j17 + j19;
                ULong.m2040constructorimpl(j20);
                byte b8 = (byte) byteArrayInputStream.read();
                UByte.m1884constructorimpl(b8);
                long j21 = 255 & b8;
                ULong.m2040constructorimpl(j21);
                long j22 = j20 + j21;
                ULong.m2040constructorimpl(j22);
                if (j22 > 0) {
                    byte b9 = (byte) byteArrayInputStream.read();
                    UByte.m1884constructorimpl(b9);
                    int i4 = b9 & 255;
                    UInt.m1961constructorimpl(i4);
                    int i5 = i4 << 8;
                    UInt.m1961constructorimpl(i5);
                    byte b10 = (byte) byteArrayInputStream.read();
                    UByte.m1884constructorimpl(b10);
                    int i6 = b10 & 255;
                    UInt.m1961constructorimpl(i6);
                    int i7 = i5 + i6;
                    UInt.m1961constructorimpl(i7);
                    short s = (short) i7;
                    UShort.m2147constructorimpl(s);
                    int i8 = 65535 & s;
                    if (i8 > 0) {
                        int i9 = i8 * 44;
                        byte[] bArr2 = new byte[i9];
                        int i10 = inputStream.read(bArr2);
                        if (i10 >= i9) {
                            return TuplesKt.to(new C2221501BqL(i3, j22, i9 + 15), new C2221371Bq8(bArr2, i8, c1561060qcH));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("read chunks info failed, except ");
                        sb2.append(i9);
                        sb2.append(" but received ");
                        sb2.append(i10);
                        throw new IOException(StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Invalid chunk count ");
                    sb3.append(i8);
                    sb3.append('!');
                    throw new IOException(StringBuilderCache.release(sb3));
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("origin size from header is ");
                sb4.append(j22);
                sb4.append('!');
                throw new IOException(StringBuilderCache.release(sb4));
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Minimum version of SDK be able to support is 1, but file version is ");
            sb5.append(i3);
            throw new IOException(StringBuilderCache.release(sb5));
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("read header meta failed, except  ");
        sb6.append(15);
        sb6.append(" but received ");
        sb6.append(i);
        throw new IOException(StringBuilderCache.release(sb6));
    }
}
