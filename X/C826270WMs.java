package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* renamed from: X.0WMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826270WMs extends Process {
    public final Process LIZ;
    public InterfaceC821970W6e LIZIZ;
    public byte[] LIZJ;

    @Override // java.lang.Process
    public final void destroy() {
        this.LIZ.destroy();
    }

    @Override // java.lang.Process
    public final int exitValue() {
        return this.LIZ.exitValue();
    }

    @Override // java.lang.Process
    public final InputStream getErrorStream() {
        return this.LIZ.getInputStream();
    }

    @Override // java.lang.Process
    public final OutputStream getOutputStream() {
        return this.LIZ.getOutputStream();
    }

    @Override // java.lang.Process
    public final int waitFor() {
        return this.LIZ.waitFor();
    }

    @Override // java.lang.Process
    public final InputStream getInputStream() throws IOException {
        InputStream inputStream = this.LIZ.getInputStream();
        if (!inputStream.markSupported()) {
            return inputStream;
        }
        inputStream.mark(UserPublishActiveness.INVALID_VALUE);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(byteArrayOutputStream);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = bufferedInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                bufferedOutputStream.write(bArr, 0, i);
            }
            bufferedOutputStream.flush();
            this.LIZJ = byteArrayOutputStream.toByteArray();
            inputStream.reset();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro3.rer1", "reacon2", "java/lang/Exception", ProfileManager.VERSION);
        }
        InterfaceC821970W6e interfaceC821970W6e = this.LIZIZ;
        if (interfaceC821970W6e != null) {
            C821960W6d c821960W6d = (C821960W6d) interfaceC821970W6e;
            byte[] bArr2 = c821960W6d.LIZ.LIZJ;
            if (bArr2 == null || bArr2.length == 0) {
                bArr2 = C821950W6c.LIZ;
            }
            C821950W6c.LIZIZ.put(c821960W6d.LIZIZ, bArr2);
        }
        return inputStream;
    }

    public C826270WMs(Process process) {
        this.LIZ = process;
    }
}
