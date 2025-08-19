package X;

import java.nio.ByteBuffer;

/* renamed from: X.0z9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1889120z9P {
    void close();

    void copy(int i, InterfaceC1889120z9P interfaceC1889120z9P, int i2, int i3);

    ByteBuffer getByteBuffer();

    long getNativePtr();

    int getSize();

    long getUniqueId();

    boolean isClosed();

    byte read(int i);

    int read(int i, byte[] bArr, int i2, int i3);

    int write(int i, byte[] bArr, int i2, int i3);
}
