package X;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;

/* renamed from: X.19sU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21718719sU extends FilterInputStream implements DataInput {
    public final C21718919sW LIZ() {
        return (C21718919sW) ((FilterInputStream) this).in;
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        return (byte) readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        return (char) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public final String readLine() {
        throw new UnsupportedOperationException("readLine is not supported");
    }

    @Override // java.io.DataInput
    public final short readShort() {
        return (short) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        if (readUnsignedByte() != 0) {
            return true;
        }
        return false;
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
        return new DataInputStream(((FilterInputStream) this).in).readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (i >= 0) {
            return i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws IOException {
        byte bLIZIZ = LIZIZ();
        return (bLIZIZ & 255) | ((LIZIZ() & 255) << 8);
    }

    public final byte LIZIZ() throws IOException {
        int i = ((FilterInputStream) this).in.read();
        if (-1 != i) {
            return (byte) i;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readInt() throws IOException {
        byte bLIZIZ = LIZIZ();
        byte bLIZIZ2 = LIZIZ();
        byte bLIZIZ3 = LIZIZ();
        return (bLIZIZ & 255) | ((bLIZIZ2 & 255) << 8) | ((bLIZIZ3 & 255) << 16) | (LIZIZ() << 24);
    }

    @Override // java.io.DataInput
    public final long readLong() throws IOException {
        byte bLIZIZ = LIZIZ();
        byte bLIZIZ2 = LIZIZ();
        byte bLIZIZ3 = LIZIZ();
        byte bLIZIZ4 = LIZIZ();
        byte bLIZIZ5 = LIZIZ();
        return ((LIZIZ() & 255) << 48) | ((LIZIZ() & 255) << 56) | ((LIZIZ() & 255) << 40) | ((bLIZIZ5 & 255) << 32) | ((bLIZIZ4 & 255) << 24) | ((bLIZIZ3 & 255) << 16) | ((bLIZIZ2 & 255) << 8) | (bLIZIZ & 255);
    }

    public C21718719sU(C21718919sW c21718919sW) {
        super(c21718919sW);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        C21718219sP.LIZ(this, bArr, 0, bArr.length);
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i) {
        return (int) ((FilterInputStream) this).in.skip(i);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        C21718219sP.LIZ(this, bArr, i, i2);
    }
}
