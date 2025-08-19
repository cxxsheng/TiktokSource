package X;

import java.nio.charset.Charset;

/* renamed from: X.12XL, reason: invalid class name */
/* loaded from: classes35.dex */
public abstract class C12XL implements InterfaceC2334201GIl {
    public static final Charset LIZ = Charset.forName("UTF-8");

    @Override // X.InterfaceC2334201GIl
    public final long readLongLe() {
        long j = 0;
        int i = 0;
        do {
            j |= (readByte() & 255) << (i * 8);
            i++;
        } while (i < 8);
        return j;
    }

    @Override // X.InterfaceC2334201GIl
    public final int readIntLe() {
        return (readByte() & 255) | ((readByte() & 255) << 8) | ((readByte() & 255) << 16) | ((readByte() & 255) << 24);
    }
}
