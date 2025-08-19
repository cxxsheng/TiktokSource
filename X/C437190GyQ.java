package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;

/* renamed from: X.0GyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437190GyQ {
    public static void LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        File file = new File(str);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }
}
