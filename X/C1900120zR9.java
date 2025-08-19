package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.airbnb.lottie.network.FileExtension;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0zR9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900120zR9 {
    public final Context LIZ;
    public final String LIZIZ;

    public C1900120zR9(Context context, String str) {
        this.LIZ = context.getApplicationContext();
        this.LIZIZ = str;
    }

    public final File LIZIZ(InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ), LIZ(this.LIZIZ, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        fileOutputStream.write(bArr, 0, i);
                    } else {
                        fileOutputStream.flush();
                        return file;
                    }
                }
            } finally {
                fileOutputStream.close();
            }
        } finally {
            inputStream.close();
        }
    }

    public static String LIZ(String str, FileExtension fileExtension, boolean z) {
        String strTempExtension;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        if (z) {
            strTempExtension = fileExtension.tempExtension();
        } else {
            strTempExtension = fileExtension.extension;
        }
        sb.append(strTempExtension);
        return StringBuilderCache.release(sb);
    }
}
