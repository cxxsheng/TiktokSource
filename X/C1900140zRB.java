package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.lottie.network.FileExtension;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0zRB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900140zRB {
    public final Context LIZ;
    public final String LIZIZ;

    public final void LIZIZ(FileExtension fileExtension) {
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.LIZ), LIZ(this.LIZIZ, fileExtension, true));
        File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
        boolean zRenameTo = file.renameTo(file2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Copying temp file to real file (");
        sb.append(file2);
        sb.append(")");
        StringBuilderCache.release(sb);
        if (!zRenameTo) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unable to rename cache file ");
            sb2.append(file.getAbsolutePath());
            sb2.append(" to ");
            sb2.append(file2.getAbsolutePath());
            sb2.append(".");
            C1900160zRD.LIZIZ(StringBuilderCache.release(sb2));
        }
    }

    public C1900140zRB(Context context, String str) {
        this.LIZ = context.getApplicationContext();
        this.LIZIZ = str;
    }

    public static String LIZ(String str, FileExtension fileExtension, boolean z) {
        String strTempExtension;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lottie_cache_");
        sb.append(str.replaceAll("\\W+", ""));
        if (z) {
            strTempExtension = fileExtension.extension;
        } else {
            strTempExtension = fileExtension.tempExtension();
        }
        sb.append(strTempExtension);
        return StringBuilderCache.release(sb);
    }
}
