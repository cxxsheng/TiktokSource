package X;

import Y.ARunnableS15S2100000_12;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.json.JSONException;

/* renamed from: X.0Kui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C536810Kui implements C0I8Q {
    public final /* synthetic */ H5UploadFileMethod LIZ;

    @Override // X.C0I8Q
    public final void t0() throws JSONException {
        H5UploadFileMethod h5UploadFileMethod = this.LIZ;
        h5UploadFileMethod.sendEventToJsBridge("image", h5UploadFileMethod.buildObject(0, "", ""));
    }

    public C536810Kui(H5UploadFileMethod h5UploadFileMethod) {
        this.LIZ = h5UploadFileMethod;
    }

    @Override // X.C0I8Q
    public final void u0(String str, String str2) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "H5UploadFileMethod$3_onUploadSuccess");
        transmitHandler.post(new ARunnableS15S2100000_12(this, str, str2, 3));
    }
}
