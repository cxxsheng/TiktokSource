package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.GeckoLogger;
import java.io.File;

/* renamed from: X.0q5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540640q5L {
    public final C1540750q5W LIZ;

    public final void LIZJ() {
        this.LIZ.LJFF();
    }

    public final void finalize() throws Throwable {
        super.finalize();
        GeckoLogger.LIZ("gecko loader finalize lock");
        LIZJ();
    }

    public final boolean LIZ(String str) {
        return this.LIZ.LIZ(str);
    }

    public final String LIZIZ(String str) {
        return this.LIZ.LIZIZ(str);
    }

    public C1540640q5L(Context context, String str) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                String str2 = GeckoGlobalManager.inst().getAccessKeyDirs().get(str);
                if (TextUtils.isEmpty(str2)) {
                    this.LIZ = new C1540750q5W(context, new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "gecko_offline_res_x"), str);
                    return;
                } else {
                    this.LIZ = new C1540750q5W(context, new File(str2), str);
                    return;
                }
            }
            throw new RuntimeException("access key is empty");
        }
        throw new RuntimeException("context is null");
    }

    public C1540640q5L(Context context, File file, String str) {
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                if (file != null) {
                    this.LIZ = new C1540750q5W(context, file, str);
                    return;
                }
                throw new RuntimeException("resRootDir is null");
            }
            throw new RuntimeException("access key is empty");
        }
        throw new RuntimeException("context is null");
    }
}
