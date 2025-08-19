package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1833306zw {
    public static WeakReference<View> LIZ;
    public static int LIZIZ;
    public static Bitmap LIZJ;
    public static boolean LIZLLL;

    public static Bitmap LIZ() {
        View view;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        if (LIZIZ == 0) {
            return null;
        }
        Bitmap bitmap = LIZJ;
        if (bitmap != null) {
            return bitmap;
        }
        WeakReference<View> weakReference = LIZ;
        if (weakReference == null || (view = weakReference.get()) == null) {
            return null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
        canvas.drawColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        view.draw(canvas);
        int iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = 0;
        if (LIZIZ > 0 && C1621630sBy.LIZJ(43.5f) + LIZIZ + C1621630sBy.LIZJ(8.0f) <= bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getHeight()) {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 0, LIZIZ + C1621630sBy.LIZJ(8.0f), view.getWidth(), C1621630sBy.LIZJ(43.5f));
        } else {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
        }
        LIZJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
            iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, view.getWidth() / 2, C1621630sBy.LIZJ(43.5f) / 2);
        }
        if (Color.red(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) == 0 && Color.green(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) == 0 && Color.blue(iCom_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel) == 0) {
            LIZJ = null;
        }
        return LIZJ;
    }

    public static void LIZIZ(DataCenter dataCenter) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtNl1 = replayDataContextLIZIZ.nl1()) != null) {
            interfaceC1162204ZtNl1.setValue(Boolean.TRUE);
        }
    }
}
