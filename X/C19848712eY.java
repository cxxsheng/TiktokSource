package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* renamed from: X.12eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19848712eY {
    public static volatile C19848712eY LIZIZ = null;
    public static volatile String LIZJ = "";
    public final Context LIZ;

    public C19848712eY(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            this.LIZ = applicationContext;
            if (applicationContext == null) {
                this.LIZ = context;
            }
        }
        C19849712ei.LIZLLL().LIZJ(context);
        Context context2 = this.LIZ;
        if (context2 != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context2, "resources")) != null) {
            LIZJ = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath();
            new ThreadPlus() { // from class: X.0HTs
                public CallbackRunnable _d_p;

                @Override // com.bytedance.common.utility.concurrent.ThreadPlus, java.lang.Runnable
                public final void run() throws IOException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C19848712eY.LIZJ);
                    sb.append(File.separator);
                    sb.append(".nomedia");
                    File file = new File(StringBuilderCache.release(sb));
                    if (file.exists() && file.isFile()) {
                        return;
                    }
                    FileOutputStream fileOutputStream = null;
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            fileOutputStream2.close();
                            file.setLastModified(System.currentTimeMillis());
                        } catch (IOException unused) {
                            fileOutputStream = fileOutputStream2;
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                                throw th;
                            } catch (IOException unused3) {
                            }
                        }
                    } catch (IOException unused4) {
                        if (0 == 0) {
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }.start();
        }
    }
}
