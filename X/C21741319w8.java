package X;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* renamed from: X.19w8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21741319w8 extends FilterOutputStream {
    public final OutputStream a;
    public ByteOrder b;

    public final void LIZ(int i) throws IOException {
        this.a.write(i);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.a.write(bArr);
    }

    public final void LIZLLL(long j) throws IOException {
        if (j <= 4294967295L) {
            LIZIZ((int) j);
            return;
        }
        throw new IllegalArgumentException("val is larger than the maximum value of a 32-bit unsigned integer");
    }

    public final void LJ(int i) throws IOException {
        if (i <= 65535) {
            LIZJ((short) i);
            return;
        }
        throw new IllegalArgumentException("val is larger than the maximum value of a 16-bit unsigned integer");
    }

    public final void LIZJ(short s) throws IOException {
        ByteOrder byteOrder = this.b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.a.write((s >>> 0) & 255);
            this.a.write((s >>> 8) & 255);
        } else {
            if (byteOrder != ByteOrder.BIG_ENDIAN) {
                return;
            }
            this.a.write((s >>> 8) & 255);
            this.a.write((s >>> 0) & 255);
        }
    }

    public final void LIZIZ(int i) throws IOException {
        ByteOrder byteOrder = this.b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.a.write((i >>> 0) & 255);
            this.a.write((i >>> 8) & 255);
            this.a.write((i >>> 16) & 255);
            this.a.write((i >>> 24) & 255);
            return;
        }
        if (byteOrder != ByteOrder.BIG_ENDIAN) {
            return;
        }
        this.a.write((i >>> 24) & 255);
        this.a.write((i >>> 16) & 255);
        this.a.write((i >>> 8) & 255);
        this.a.write((i >>> 0) & 255);
    }

    public C21741319w8(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.a = outputStream;
        this.b = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
    }
}
