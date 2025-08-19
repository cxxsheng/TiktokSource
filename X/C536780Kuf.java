package X;

import Y.ARunnableS15S2100000_12;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Kuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536780Kuf implements C0I8Q {
    public final /* synthetic */ C536730Kua LIZ;

    @Override // X.C0I8Q
    public final void t0() {
        this.LIZ.b.onFailed(0, "uploadFileFailed");
    }

    public C536780Kuf(C536730Kua c536730Kua) {
        this.LIZ = c536730Kua;
    }

    @Override // X.C0I8Q
    public final void u0(String str, String str2) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LynxUploadFileMethod$3_onUploadSuccess");
        transmitHandler.post(new ARunnableS15S2100000_12(this, str, str2, 1));
    }
}
