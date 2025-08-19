package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVD, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EVD {
    public static final C382540EsT LIZ(C0EV4 c0ev4, byte[] bytes) {
        Intrinsics.checkNotNullParameter(c0ev4, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray(bytes, 0, bytes.length);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray, "decodeByteArray(...)");
        return new C382540EsT(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeByteArray);
    }
}
