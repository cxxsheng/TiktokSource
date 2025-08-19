package X;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.md5.TTMd5;
import java.io.File;

/* renamed from: X.11LB, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11LB {
    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return TTMd5.ttmd5(new File(str));
    }
}
