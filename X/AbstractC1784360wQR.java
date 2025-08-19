package X;

import android.media.Image;
import android.media.ImageReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.grecorder.UnityRecorderV2;
import com.bytedance.grecorder.base.api.IEncoder;
import com.bytedance.grecorder.base.log.RecorderLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1784360wQR {
    public ImageReader a;
    public int b;
    public int c;
    public byte[] d;
    public byte[] e;
    public final String f = "unity";
    public long g;
    public volatile boolean h;
    public final InterfaceC1784410wQW i;

    public final void LIZ() {
        UnityRecorderV2 unityRecorderV2;
        IEncoder iEncoder;
        InterfaceC1784410wQW interfaceC1784410wQW = this.i;
        if (interfaceC1784410wQW != null && (iEncoder = (unityRecorderV2 = (UnityRecorderV2) interfaceC1784410wQW).LJIIIIZZ) != null) {
            iEncoder.LJ(new C1784390wQU(unityRecorderV2));
        }
        if (this.e != null) {
            this.e = null;
        }
        if (this.d != null) {
            this.d = null;
        }
    }

    public final void LIZIZ() throws JSONException {
        if (!this.h) {
            return;
        }
        this.h = false;
        ImageReader imageReader = this.a;
        if (imageReader != null) {
            imageReader.close();
            this.a = null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", this.f);
            jSONObject.put("duration", C1784440wQZ.LIZ("RgbaReaderBase#getRgbaFromImage"));
            C1799610wp2.LIZ("grecorder_duration_rgba", jSONObject2, jSONObject, null);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.gre3.gra3.com.RgbaReaderBase", "reportConvertImageDuration", "org/json/JSONException", ProfileManager.VERSION);
        }
        C1784440wQZ.LIZJ("RgbaReaderBase#frameInterval");
        C1784440wQZ.LIZ("RgbaReaderBase#frameInterval");
    }

    public AbstractC1784360wQR(UnityRecorderV2 unityRecorderV2) {
        this.i = unityRecorderV2;
    }

    public final byte[] LIZJ(Image image) {
        if (image.getPlanes() != null && image.getPlanes().length != 0) {
            Image.Plane plane = image.getPlanes()[0];
            int width = image.getWidth();
            int height = image.getHeight();
            int rowStride = (plane.getRowStride() - (plane.getPixelStride() * width)) / plane.getPixelStride();
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("RgbaReaderBase", "rowPadding = ");
            }
            byte[] bArr = this.d;
            if (bArr == null || bArr.length != plane.getBuffer().remaining()) {
                this.d = new byte[plane.getBuffer().remaining()];
            }
            plane.getBuffer().get(this.d);
            byte[] bArr2 = this.e;
            if (bArr2 == null || bArr2.length != width * height * 4) {
                this.e = new byte[width * height * 4];
            }
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("RgbaReaderBase", "System.arraycopy(mRawRgba) start");
            }
            for (int i = 0; i < height; i++) {
                System.arraycopy(this.d, (width + rowStride) * i * 4, this.e, i * width * 4, width * 4);
            }
            if (RecorderLog.LIZJ()) {
                RecorderLog.LIZ("RgbaReaderBase", "System.arraycopy(mRawRgba) end");
            }
            return this.e;
        }
        return null;
    }
}
