package X;

import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import org.json.JSONObject;

/* renamed from: X.0nBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1429340nBp {
    public final /* synthetic */ InterfaceC1429310nBm LIZ;
    public final /* synthetic */ InterfaceC1429380nBt LIZIZ;
    public final /* synthetic */ BaseStatefulMethod<Object, Object> LIZJ;

    public final void LIZ(Throwable th) {
        this.LIZ.onFailed(th);
        this.LIZIZ.LIZ(this.LIZJ);
    }

    public final void LIZIZ(JSONObject jSONObject) {
        this.LIZ.onRawResult(jSONObject);
        this.LIZIZ.LIZ(this.LIZJ);
    }

    public final void LIZJ(Object obj) {
        this.LIZ.onSucceed(obj);
        this.LIZIZ.LIZ(this.LIZJ);
    }

    public C1429340nBp(InterfaceC1429310nBm interfaceC1429310nBm, InterfaceC1429380nBt interfaceC1429380nBt, BaseStatefulMethod<Object, Object> baseStatefulMethod) {
        this.LIZ = interfaceC1429310nBm;
        this.LIZIZ = interfaceC1429380nBt;
        this.LIZJ = baseStatefulMethod;
    }
}
