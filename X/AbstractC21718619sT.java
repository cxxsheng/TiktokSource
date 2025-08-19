package X;

import java.io.DataInput;
import java.io.IOException;

/* renamed from: X.19sT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21718619sT implements DataInput {
    public final C21718719sU a;

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        return this.a.readBoolean();
    }

    @Override // java.io.DataInput
    public final byte readByte() {
        return (byte) this.a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final char readChar() {
        return (char) this.a.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return this.a.readDouble();
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return this.a.readFloat();
    }

    @Override // java.io.DataInput
    public final int readInt() {
        return this.a.readInt();
    }

    @Override // java.io.DataInput
    public final String readLine() {
        this.a.readLine();
        throw null;
    }

    @Override // java.io.DataInput
    public final long readLong() {
        return this.a.readLong();
    }

    @Override // java.io.DataInput
    public final short readShort() {
        return (short) this.a.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        return this.a.readUTF();
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() {
        return this.a.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() {
        return this.a.readUnsignedShort();
    }

    public AbstractC21718619sT(C21718719sU c21718719sU) {
        this.a = c21718719sU;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) {
        return this.a.skipBytes(i);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws IOException {
        C21718719sU c21718719sU = this.a;
        c21718719sU.getClass();
        C21718219sP.LIZ(c21718719sU, bArr, 0, bArr.length);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i, int i2) throws IOException {
        C21718719sU c21718719sU = this.a;
        c21718719sU.getClass();
        C21718219sP.LIZ(c21718719sU, bArr, i, i2);
    }
}
