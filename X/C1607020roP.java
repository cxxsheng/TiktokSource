package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607020roP implements InterfaceC1602100rgT {
    @Override // X.InterfaceC1602100rgT
    public final void LIZIZ(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // X.InterfaceC1602100rgT
    public final Bitmap LIZ(int i, int i2, Bitmap.Config config) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, config);
        Intrinsics.checkExpressionValueIsNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "Bitmap.createBitmap(w, h, config)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
