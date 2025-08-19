package X;

import Y.ARunnableS15S2100000_12;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import org.json.JSONException;

/* renamed from: X.0Kv3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537020Kv3 implements C0I8Q {
    public final /* synthetic */ C536980Kuz LIZ;

    @Override // X.C0I8Q
    public final void t0() throws JSONException {
        C536980Kuz c536980Kuz = this.LIZ;
        c536980Kuz.LJIIIIZZ("image", c536980Kuz.LIZ(0, "", ""));
    }

    public C537020Kv3(C536980Kuz c536980Kuz) {
        this.LIZ = c536980Kuz;
    }

    @Override // X.C0I8Q
    public final void u0(String str, String str2) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HostUploadMultiFileAbility$6_onUploadSuccess");
        transmitHandler.post(new ARunnableS15S2100000_12(this, str, str2, 0));
    }
}
