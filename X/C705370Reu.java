package X;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0Reu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705370Reu {
    public final Context LIZ;
    public String LIZIZ;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(File.separator);
        sb.append("extract-frame-");
        sb.append(System.currentTimeMillis());
        sb.append("_hq.jpg");
        return StringBuilderCache.release(sb);
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(File.separator);
        sb.append("extract-frame-");
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        return StringBuilderCache.release(sb);
    }

    public C705370Reu(Application application) {
        Context applicationContext = application.getApplicationContext().getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationContext).getAbsolutePath();
    }

    public final String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(File.separator);
        sb.append("extract-frame-");
        sb.append(str);
        sb.append("_");
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(String str, String str2) {
        String absolutePath = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ).getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        String str3 = File.separator;
        sb.append(str3);
        sb.append(str);
        sb.append(str3);
        sb.append(str2);
        this.LIZIZ = StringBuilderCache.release(sb);
        File file = new File(this.LIZIZ);
        if (!file.exists()) {
            file.mkdirs();
        }
    }
}
