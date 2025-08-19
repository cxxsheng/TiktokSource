package X;

import java.lang.ref.SoftReference;

/* renamed from: X.0LJX, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LJX {
    public static SoftReference<C0LJZ> LIZ;
    public static int LIZIZ;

    public static void LIZ(C0LJV c0ljv) {
        C0LJZ c0ljz;
        C0LJZ c0ljz2;
        if (c0ljv.LIZ) {
            C0LJW c0ljw = c0ljv.LIZIZ;
            if (c0ljw != null) {
                c0ljw.LIZ = LIZIZ;
            }
            SoftReference<C0LJZ> softReference = LIZ;
            if (softReference != null && (c0ljz2 = softReference.get()) != null) {
                c0ljz2.LIZ(c0ljv.LIZIZ);
            }
        } else {
            C0LJY c0ljy = c0ljv.LIZJ;
            if (c0ljy != null) {
                c0ljy.LIZ = LIZIZ;
            }
            SoftReference<C0LJZ> softReference2 = LIZ;
            if (softReference2 != null && (c0ljz = softReference2.get()) != null) {
                c0ljz.LIZIZ(c0ljv.LIZJ);
            }
        }
        LIZ = null;
    }
}
