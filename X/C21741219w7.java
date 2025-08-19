package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: X.19w7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21741219w7 extends InputStream implements DataInput {
    public final DataInputStream a;
    public int b;
    public ByteOrder c;
    public byte[] d;
    public final int e;

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.available();
    }

    @Override // java.io.InputStream
    public final void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.b++;
        return this.a.readBoolean();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.b += 2;
        return this.a.readChar();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.b += 2;
        return this.a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.b++;
        return this.a.readUnsignedByte();
    }

    @Override // java.io.InputStream
    public final int read() {
        this.b++;
        return this.a.read();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        this.b++;
        int i = this.a.read();
        if (i >= 0) {
            return (byte) i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        this.b += 4;
        int i = this.a.read();
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        if ((i | i2 | i3 | i4) >= 0) {
            ByteOrder byteOrder = this.c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid byte order: ");
            sb.append(this.c);
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        this.b += 2;
        int i = this.a.read();
        int i2 = this.a.read();
        if ((i | i2) >= 0) {
            ByteOrder byteOrder = this.c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((i2 << 8) + i);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((i << 8) + i2);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid byte order: ");
            sb.append(this.c);
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        this.b += 2;
        int i = this.a.read();
        int i2 = this.a.read();
        if ((i | i2) >= 0) {
            ByteOrder byteOrder = this.c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i2 << 8) + i;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i << 8) + i2;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid byte order: ");
            sb.append(this.c);
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        this.b += 8;
        int i = this.a.read();
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        int i5 = this.a.read();
        int i6 = this.a.read();
        int i7 = this.a.read();
        int i8 = this.a.read();
        if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) >= 0) {
            ByteOrder byteOrder = this.c;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (i8 << 56) + (i7 << 48) + (i6 << 40) + (i5 << 32) + (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (i << 56) + (i2 << 48) + (i3 << 40) + (i4 << 32) + (i5 << 24) + (i6 << 16) + (i7 << 8) + i8;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid byte order: ");
            sb.append(this.c);
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new EOFException();
    }

    public C21741219w7(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public C21741219w7(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        this.e = bArr.length;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        this.b += bArr.length;
        this.a.readFully(bArr);
    }

    public final void LIZ(int i) throws IOException {
        int i2 = 0;
        while (i2 < i) {
            int i3 = i - i2;
            int iSkip = (int) this.a.skip(i3);
            if (iSkip <= 0) {
                if (this.d == null) {
                    this.d = new byte[8192];
                }
                iSkip = this.a.read(this.d, 0, Math.min(8192, i3));
                if (iSkip == -1) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Reached EOF while skipping ");
                    sb.append(i);
                    sb.append(" bytes.");
                    throw new EOFException(StringBuilderCache.release(sb));
                }
            }
            i2 += iSkip;
        }
        this.b += i2;
    }

    public C21741219w7(InputStream inputStream, ByteOrder byteOrder) {
        int i;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.a = dataInputStream;
        dataInputStream.mark(0);
        this.b = 0;
        this.c = byteOrder;
        if (inputStream instanceof C21741219w7) {
            i = ((C21741219w7) inputStream).e;
        } else {
            i = -1;
        }
        this.e = i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a.read(bArr, i, i2);
        this.b += i3;
        return i3;
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.b += i2;
        this.a.readFully(bArr, i, i2);
    }
}
