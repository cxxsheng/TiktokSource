package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.legoImp.task.jarvis.JarvisUploader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.BufferedSink;

/* renamed from: X.0I8O, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I8O extends RequestBody {
    public final File LIZ;
    public final File LIZIZ;

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.LIZIZ.length();
    }

    @Override // okhttp3.RequestBody
    public final MediaType contentType() {
        return MediaType.parse("application/zip");
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(this.LIZIZ);
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i >= 0) {
                    bufferedSink.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.jar1", "wrt", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                fileInputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.ja.jar1", "wrt", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public C0I8O(File file) throws IOException {
        this.LIZ = file;
        File parentFile = file.getParentFile();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(file.getName());
        sb.append(".zip");
        File file2 = new File(parentFile, StringBuilderCache.release(sb));
        this.LIZIZ = file2;
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            JarvisUploader.LIZLLL(file, fileOutputStream);
            fileOutputStream.close();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.jar1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            try {
                fileOutputStream.close();
                throw th;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.ja.jar1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                th.addSuppressed(th2);
                throw th;
            }
        }
    }
}
