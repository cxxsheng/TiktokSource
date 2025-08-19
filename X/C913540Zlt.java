package X;

import android.graphics.Bitmap;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zlt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C913540Zlt extends AbstractC913620Zm1 {
    @Override // X.AbstractC913620Zm1
    public final C913610Zm0 LIZIZ() {
        C913530Zls value = C911930ZjI.LIZ.getValue();
        return new C913610Zm0(value.LJIIJJI(), value.LJIIL());
    }

    @Override // X.AbstractC913620Zm1
    public final void LJI() {
        super.LJI();
        if (C911930ZjI.LIZ.getValue().LIZLLL()) {
            C912500ZkD.LIZ().releaseEngine("live_anchor_ocr");
        }
    }

    @Override // X.AbstractC913620Zm1
    public final InterfaceRunnableC436830Gxq LJFF(final int i, final Bitmap bitmap, final C913630Zm2 callback, final byte[] bArr) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new AbstractC913670Zm6(i, bitmap, callback, bArr) { // from class: X.0Zm5
            public CallbackRunnable _d_p;

            @Override // X.AbstractC913670Zm6
            public final Triple<C0UVG, C912420Zk5, String> LIZ(PTYCvMat cvMat) throws JSONException {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(cvMat, "cvMat");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("image", cvMat);
                jSONObject.put("ab_params", C911930ZjI.LIZ.getValue().LJIILIIL());
                Bitmap bitmap2 = cvMat.getBitmap();
                Integer numValueOf2 = null;
                if (bitmap2 != null) {
                    numValueOf = Integer.valueOf(bitmap2.getHeight());
                } else {
                    numValueOf = null;
                }
                jSONObject.put("image_height", numValueOf);
                Bitmap bitmap3 = cvMat.getBitmap();
                if (bitmap3 != null) {
                    numValueOf2 = Integer.valueOf(bitmap3.getWidth());
                }
                jSONObject.put("image_width", numValueOf2);
                jSONObject.put("id", this.a);
                return new Triple<>(new C0UVG(jSONObject), new C912420Zk5(0), "live_anchor_ocr");
            }

            {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }
        };
    }
}
