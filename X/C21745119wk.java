package X;

import com.GlobalProxyLancet;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;

/* renamed from: X.19wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21745119wk extends AbstractC21746119wu {
    public final InterfaceC21745019wj LIZ;

    public C21745119wk(InterfaceC21745019wj interfaceC21745019wj) {
        this.LIZ = interfaceC21745019wj;
    }

    @Override // X.AbstractC21746119wu
    public final void LIZIZ(AbstractC21746619wz abstractC21746619wz, InputStream inputStream, OutputStream outputStream, C21745719wq c21745719wq) {
        C21744819wh c21744819wh = (C21744819wh) this.LIZ;
        c21744819wh.getClass();
        File fileLIZLLL = null;
        try {
            fileLIZLLL = c21744819wh.LIZLLL(Collections.singletonList(abstractC21746619wz), inputStream);
            if (fileLIZLLL.length() > 0) {
                C21744619wf.LJ(fileLIZLLL, outputStream);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
        } catch (Throwable th) {
            if (fileLIZLLL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZLLL);
            }
            throw th;
        }
    }
}
