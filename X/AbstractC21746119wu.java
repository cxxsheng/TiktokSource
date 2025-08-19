package X;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.19wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21746119wu {
    public abstract void LIZIZ(AbstractC21746619wz abstractC21746619wz, InputStream inputStream, OutputStream outputStream, C21745719wq c21745719wq);

    public final void LIZ(File file, InputStream inputStream, OutputStream outputStream, C21745719wq c21745719wq) {
        AbstractC21746219wv abstractC21746219wvLJFF = C21746019wt.LJFF(file);
        try {
            LIZIZ(abstractC21746219wvLJFF, inputStream, outputStream, c21745719wq);
            abstractC21746219wvLJFF.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    abstractC21746219wvLJFF.close();
                    throw th2;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    throw th2;
                }
            }
        }
    }
}
