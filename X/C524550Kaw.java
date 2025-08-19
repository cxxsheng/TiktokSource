package X;

import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import com.ss.android.ugc.tools.utils.FileUtils;

/* renamed from: X.0Kaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524550Kaw {
    public static int[] LIZ(String str) {
        if (!FileUtils.LIZJ(str)) {
            return new int[]{0, 0};
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
        return new int[]{options.outWidth, options.outHeight};
    }
}
