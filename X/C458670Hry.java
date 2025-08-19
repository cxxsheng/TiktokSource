package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.io.ByteStreamsKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Hry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458670Hry {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(InputStream inputStream, File file, Function1 function1) throws IOException {
        File fileCreateTempFile = File.createTempFile("tmp-", file.getName(), file.getParentFile());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            if (function1 != null) {
                FilesKt__FileReadWriteKt.writeBytes(file, (byte[]) function1.invoke(ByteStreamsKt.readBytes(inputStream)));
            } else {
                byte[] bArr = new byte[8192];
                int i = inputStream.read(bArr);
                while (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                    i = inputStream.read(bArr);
                }
                if (fileCreateTempFile.setReadOnly()) {
                    if (!fileCreateTempFile.renameTo(file)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("uncompress zip failed to rename \"");
                        sb.append(fileCreateTempFile.getAbsolutePath());
                        sb.append("\" to \"");
                        sb.append(file.getAbsolutePath());
                        sb.append('\"');
                        throw new IOException(StringBuilderCache.release(sb));
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("uncompress zip failed to mark readonly \"");
                    sb2.append(fileCreateTempFile.getAbsolutePath());
                    sb2.append("\" (tmp of \"");
                    sb2.append(file.getAbsolutePath());
                    sb2.append("\")");
                    throw new IOException(StringBuilderCache.release(sb2));
                }
            }
        } finally {
            fileOutputStream.close();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileCreateTempFile);
        }
    }
}
