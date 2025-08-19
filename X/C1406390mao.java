package X;

import android.graphics.Bitmap;
import android.graphics.Color;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.utils.RelationLog;

/* renamed from: X.0mao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406390mao implements ImageLoadListener {
    public final /* synthetic */ InterfaceC1406400map a;
    public final /* synthetic */ Runnable b;

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onCanceled() {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onProgress(float f) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onFailed(Throwable th) {
        RelationLog.LIZ("qr_log", "load avatar bitmap failed");
        C2229208hb.LIZ("qr_code_url_to_bitmap_failed");
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
    public final void onCompleted(Bitmap bitmap) {
        C1275970jCS.LIZ(bitmap);
        if (bitmap != null) {
            float[] fArr = new float[3];
            Color.colorToHSV(C2331891G9o.LIZ.LIZIZ(bitmap, true), fArr);
            InterfaceC1406400map interfaceC1406400map = this.a;
            float floatValue = SettingsManager.getInstance().getFloatValue("qr_code_background_brightness", 0.7f);
            if (fArr[2] > floatValue || fArr[1] <= 0.0f) {
                float f = fArr[1];
                if (f == 0.0f) {
                    fArr[2] = 0.5f;
                } else if (f > 0.0f) {
                    fArr[1] = f + 0.3f;
                    fArr[2] = floatValue;
                }
            }
            int iHSVToColor = Color.HSVToColor(fArr);
            float floatValue2 = SettingsManager.getInstance().getFloatValue("qr_code_brightness", 0.6f);
            if (fArr[2] > floatValue2 || fArr[1] <= 0.0f) {
                float f2 = fArr[1];
                if (f2 == 0.0f) {
                    fArr[2] = 0.3f;
                } else if (f2 > 0.0f) {
                    fArr[1] = f2 + 0.3f;
                    fArr[2] = floatValue2;
                }
            }
            interfaceC1406400map.LIZ(iHSVToColor, Color.HSVToColor(fArr));
            return;
        }
        RelationLog.LIZ("qr_log", "url to bitmap failed");
        C2229208hb.LIZ("qr_code_url_to_bitmap_null");
        Runnable runnable = this.b;
        if (runnable == null) {
            return;
        }
        runnable.run();
    }

    public C1406390mao(InterfaceC1406400map interfaceC1406400map, Runnable runnable) {
        this.a = interfaceC1406400map;
        this.b = runnable;
    }
}
