package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* renamed from: X.19y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21753719y8 extends RequestBody {
    public final List<C21753819y9> LIZ;

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return MediaType.parse("application/zip");
    }

    public final void LIZ() {
        for (C21753819y9 c21753819y9 : this.LIZ) {
            try {
                if (c21753819y9.LIZIZ.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(c21753819y9.LIZIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.mem.lig10.ViewDetailMonitor$ZipStreamRequestBody", "cle1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public C21753719y8(List<C21753819y9> list) {
        this.LIZ = list;
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) throws IOException {
        ZipOutputStream zipOutputStream = new ZipOutputStream(bufferedSink.outputStream());
        for (C21753819y9 c21753819y9 : this.LIZ) {
            if (c21753819y9.LIZIZ.exists()) {
                String absolutePath = c21753819y9.LIZIZ.getAbsolutePath();
                String str = c21753819y9.LIZ;
                FileInputStream fileInputStream = new FileInputStream(absolutePath);
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    try {
                        zipOutputStream.putNextEntry(new ZipEntry(str));
                        channel.transferTo(0L, channel.size(), Channels.newChannel(zipOutputStream));
                        zipOutputStream.closeEntry();
                        channel.close();
                        fileInputStream.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.lig10.ViewDetailMonitor", "addFileWithNio", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        fileInputStream.close();
                        throw th;
                    } finally {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.lig10.ViewDetailMonitor", "addFileWithNio", "java/lang/Throwable", ProfileManager.VERSION);
                        th.addSuppressed(th);
                    }
                }
            }
        }
        zipOutputStream.flush();
        zipOutputStream.finish();
    }
}
