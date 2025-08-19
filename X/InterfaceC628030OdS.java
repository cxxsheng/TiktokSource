package X;

import java.nio.ByteBuffer;

/* renamed from: X.0OdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC628030OdS extends InterfaceC406280Fpf {
    @Override // X.InterfaceC406280Fpf
    /* synthetic */ Object LIZ();

    void LLIIL(float f, float f2, float f3, float f4);

    void LLJJJJJIL(C170O c170o);

    C170O getMixerDescription();

    int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j);

    void pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    void release();

    void start();
}
