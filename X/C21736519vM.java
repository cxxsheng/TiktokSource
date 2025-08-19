package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* renamed from: X.19vM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21736519vM extends InputStream implements DataInput {
    public static final ByteOrder e = ByteOrder.LITTLE_ENDIAN;
    public static final ByteOrder f = ByteOrder.BIG_ENDIAN;
    public final DataInputStream a;
    public final ByteOrder b;
    public final int c;
    public int d;

    public C21736519vM(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.b = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.a = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.c = iAvailable;
        this.d = 0;
        dataInputStream.mark(iAvailable);
        this.b = byteOrder;
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.a.available();
    }

    @Override // java.io.InputStream
    public final int read() {
        this.d++;
        return this.a.read();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        this.d++;
        return this.a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() throws IOException {
        int i = this.d + 1;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        if (i2 >= 0) {
            return (byte) i2;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        this.d += 2;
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
    public final void readFully(byte[] bArr) throws IOException {
        int length = this.d + bArr.length;
        this.d = length;
        if (length > this.c) {
            throw new EOFException();
        }
        if (this.a.read(bArr, 0, bArr.length) != bArr.length) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.d + i2;
        this.d = i3;
        if (i3 > this.c) {
            throw new EOFException();
        }
        if (this.a.read(bArr, i, i2) != i2) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        int i = this.d + 4;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        int i5 = this.a.read();
        if ((i2 | i3 | i4 | i5) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
        }
        if (byteOrder == f) {
            return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid byte order: ");
        sb.append(this.b);
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // java.io.DataInput
    public final String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        int i = this.d + 8;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        int i4 = this.a.read();
        int i5 = this.a.read();
        int i6 = this.a.read();
        int i7 = this.a.read();
        int i8 = this.a.read();
        int i9 = this.a.read();
        if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i9 << 56) + (i8 << 48) + (i7 << 40) + (i6 << 32) + (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
        }
        if (byteOrder == f) {
            return (i2 << 56) + (i3 << 48) + (i4 << 40) + (i5 << 32) + (i6 << 24) + (i7 << 16) + (i8 << 8) + i9;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid byte order: ");
        sb.append(this.b);
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // java.io.DataInput
    public final short readShort() throws IOException {
        int i = this.d + 2;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (short) ((i3 << 8) + i2);
        }
        if (byteOrder == f) {
            return (short) ((i2 << 8) + i3);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid byte order: ");
        sb.append(this.b);
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        this.d += 2;
        return this.a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        this.d++;
        return this.a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        int i = this.d + 2;
        this.d = i;
        if (i > this.c) {
            throw new EOFException();
        }
        int i2 = this.a.read();
        int i3 = this.a.read();
        if ((i2 | i3) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.b;
        if (byteOrder == e) {
            return (i3 << 8) + i2;
        }
        if (byteOrder == f) {
            return (i2 << 8) + i3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid byte order: ");
        sb.append(this.b);
        throw new IOException(StringBuilderCache.release(sb));
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) throws IOException {
        int iMin = Math.min(i, this.c - this.d);
        int i2 = 0;
        while (i2 < iMin) {
            int iSkipBytes = this.a.skipBytes(iMin - i2);
            if (iSkipBytes <= 0) {
                break;
            }
            i2 += iSkipBytes;
        }
        this.d += i2;
        return i2;
    }
}
