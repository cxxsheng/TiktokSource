package X;

import com.bytedance.android.annie.bridge.method.abs.MakePhoneCallResultModel;

/* renamed from: X.0n1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422850n1M {
    public final /* synthetic */ C1422840n1L LIZ;

    public final void LIZ() {
        C1422840n1L c1422840n1L = this.LIZ;
        MakePhoneCallResultModel makePhoneCallResultModel = new MakePhoneCallResultModel();
        makePhoneCallResultModel.LIZ(MakePhoneCallResultModel.Code.Failed);
        makePhoneCallResultModel.LIZIZ("phoneNumber is null");
        c1422840n1L.finishWithResult(makePhoneCallResultModel);
    }

    public final void LIZIZ() {
        C1422840n1L c1422840n1L = this.LIZ;
        MakePhoneCallResultModel makePhoneCallResultModel = new MakePhoneCallResultModel();
        makePhoneCallResultModel.LIZ(MakePhoneCallResultModel.Code.Success);
        makePhoneCallResultModel.LIZIZ("Call Success!");
        c1422840n1L.finishWithResult(makePhoneCallResultModel);
    }

    public C1422850n1M(C1422840n1L c1422840n1L) {
        this.LIZ = c1422840n1L;
    }
}
