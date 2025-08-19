package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444880HPv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(File file, ZipOutputStream zipOutputStream, String str) {
        int i = 0;
        if (file.isDirectory()) {
            File[] files = file.listFiles();
            Intrinsics.checkNotNullExpressionValue(files, "files");
            int length = files.length;
            while (i < length) {
                File file2 = files[i];
                i++;
                if (file2 != null) {
                    if (file2.isDirectory()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(file.getName());
                        String str2 = File.separator;
                        sb.append((Object) str2);
                        sb.append((Object) file2.getName());
                        sb.append((Object) str2);
                        LIZ(file2, zipOutputStream, StringBuilderCache.release(sb));
                    } else {
                        LIZ(file2, zipOutputStream, str);
                    }
                }
            }
            return;
        }
        byte[] bArr = new byte[2048];
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        try {
            zipOutputStream.putNextEntry(new ZipEntry(Intrinsics.stringPlus(str, file.getName())));
            while (true) {
                int i2 = bufferedInputStream.read(bArr);
                if (i2 != -1) {
                    zipOutputStream.write(bArr, 0, i2);
                } else {
                    CloseableKt.closeFinally(bufferedInputStream, null);
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedInputStream, th);
                throw th2;
            }
        }
    }
}
