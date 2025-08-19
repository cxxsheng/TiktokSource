package X;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346550DbW {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, List list) {
        if (!TextUtils.isEmpty(str) && new File(str).exists()) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), options.outMimeType)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
