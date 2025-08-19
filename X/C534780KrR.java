package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0KrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534780KrR implements InterfaceC1276910jDy {
    public OutputStream LIZ;

    @Override // X.InterfaceC1276910jDy
    public final void end() throws IOException {
        try {
            OutputStream outputStream = this.LIZ;
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sniper.OriginTransformer", "end", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1276910jDy
    public final void LIZ(File file) {
        try {
            this.LIZ = new BufferedOutputStream(new FileOutputStream(file));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sniper.OriginTransformer", "st", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.InterfaceC1276910jDy
    public final void LIZIZ(int i, byte[] bArr) throws IOException {
        OutputStream outputStream = this.LIZ;
        if (outputStream != null) {
            outputStream.write(bArr, 0, i);
        }
    }
}
