package X;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* renamed from: X.19wN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21742819wN {
    public static final C2375931Hsq LIZ = new C2375931Hsq();
    public static C2376071Ht4 LIZIZ = null;

    public static byte[] LIZ(C1A32 c1a32, C2376001Hsx c2376001Hsx) {
        if (c1a32 instanceof C2375811Hse) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
            C2375971Hsu.LIZ((C2375811Hse) c1a32, byteArrayOutputStream, c2376001Hsx);
            return byteArrayOutputStream.toByteArray();
        }
        throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
    }

    public static String LIZIZ(C1A32 c1a32, C2376001Hsx c2376001Hsx) {
        if (c1a32 instanceof C2375811Hse) {
            c2376001Hsx.LJI(3, false);
            c2376001Hsx.LJI(2, true);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(2048);
            C2375971Hsu.LIZ((C2375811Hse) c1a32, byteArrayOutputStream, c2376001Hsx);
            try {
                return byteArrayOutputStream.toString(c2376001Hsx.LJII());
            } catch (UnsupportedEncodingException unused) {
                return byteArrayOutputStream.toString();
            }
        }
        throw new UnsupportedOperationException("The serializing service works onlywith the XMPMeta implementation of this library");
    }
}
