package X;

import android.net.Uri;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyParams;
import com.bytedance.android.shopping.api.ultimate.UltimateBuyStyleParams;
import com.bytedance.android.shopping.buynow.starter.BuyNowStarter;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349730Dge {
    @JvmStatic
    public static BuyNowStarter LIZ(Uri uri, C349650DgW c349650DgW, String str, UltimateBuyParams ultimateBuyParams, UltimateBuyStyleParams ultimateBuyStyleParams, C349770Dgi c349770Dgi, String str2, boolean z) {
        String string = str;
        if (string == null) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        return new BuyNowStarter(string, uri, c349650DgW, ultimateBuyParams, ultimateBuyStyleParams, c349770Dgi, str2, z);
    }
}
