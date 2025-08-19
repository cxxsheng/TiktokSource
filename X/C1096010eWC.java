package X;

import Y.ARunnableS361S0100000_25;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerCommon;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096010eWC implements INLEListenerCommon {
    public final C1095860eVx a;
    public NLEModel b;
    public final TransmitHandler c;
    public NLEModel d;

    public C1096010eWC(C1095860eVx helper, NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.a = helper;
        this.b = nleModel;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NLEPreparedListenerForFilter_<init>_mainHandler");
        this.c = transmitHandler;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEListenerCommon
    public final void LLIIIL(int i, long j, float f, String str) {
        TransmitHandler transmitHandler;
        if (i == 4143 && (transmitHandler = this.c) != null) {
            transmitHandler.post(new ARunnableS361S0100000_25(this, 21));
        }
    }
}
