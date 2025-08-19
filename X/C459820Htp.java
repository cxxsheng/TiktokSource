package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0Htp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459820Htp {
    public File LIZ;

    public final void LIZ() {
        File file;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("crop_main_image_");
            sb.append(System.currentTimeMillis());
            sb.append(".jpeg");
            String strRelease = StringBuilderCache.release(sb);
            file = new File(C0HLA.LIZ(C2317371Fga.LIZ), strRelease);
            try {
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    file = new File(C0HLA.LIZ(C2317371Fga.LIZ), strRelease);
                }
            } catch (Exception e) {
                e = e;
                Logger.throwException(e);
                this.LIZ = file;
            }
        } catch (Exception e2) {
            e = e2;
            file = null;
        }
        this.LIZ = file;
    }
}
