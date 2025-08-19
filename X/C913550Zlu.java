package X;

import android.graphics.Bitmap;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913550Zlu extends AbstractC913620Zm1 {
    @Override // X.AbstractC913620Zm1
    public final C913610Zm0 LIZIZ() {
        C913520Zlr value = C785630Ul4.LIZ.getValue();
        return new C913610Zm0(value.LJIILJJIL(), value.LJIILL());
    }

    @Override // X.AbstractC913620Zm1
    public final void LJI() {
        super.LJI();
        if (C785630Ul4.LIZ.getValue().LJFF()) {
            C912500ZkD.LIZ().releaseEngine("porn_live_demo");
        }
    }

    @Override // X.AbstractC913620Zm1
    public final InterfaceRunnableC436830Gxq LJFF(final int i, final Bitmap bitmap, final C913630Zm2 callback, final byte[] bArr) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new AbstractC913670Zm6(i, bitmap, callback, bArr) { // from class: X.0Zm7
            public CallbackRunnable _d_p;

            @Override // X.AbstractC913670Zm6
            public final Triple<C0UVG, C912420Zk5, String> LIZ(PTYCvMat cvMat) throws JSONException {
                Intrinsics.checkNotNullParameter(cvMat, "cvMat");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ab_params", C785630Ul4.LIZ.getValue().LJIIZILJ());
                jSONObject.put("image", cvMat);
                jSONObject.put("id", this.a);
                return new Triple<>(new C0UVG(jSONObject), new C912420Zk5(0), "porn_live_demo");
            }

            {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }
        };
    }
}
