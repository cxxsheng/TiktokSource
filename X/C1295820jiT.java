package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jiT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1295820jiT implements InterfaceC1295800jiR<Bitmap> {
    @Override // X.InterfaceC1295800jiR
    public final C1295830jiU<Bitmap> LIZIZ(InputStream inputStream) {
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStream);
        return new C1295830jiU<>(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
    }

    @Override // X.InterfaceC1295800jiR
    public final void LIZ(OutputStream outputStream, C1295830jiU<Bitmap> cacheData) {
        Intrinsics.checkNotNullParameter(outputStream, "outputStream");
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        cacheData.LIZJ.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
    }
}
