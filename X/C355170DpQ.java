package X;

import X.C355810DqS;
import X.InterfaceC354650Doa;
import X.InterfaceC355760DqN;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355170DpQ<STATE extends InterfaceC355760DqN, PROPS extends C355810DqS & InterfaceC354650Doa> extends AbstractC356710Dru<STATE, PROPS> implements InterfaceC356840Ds7 {
    public final String LIZIZ;
    public final String LIZJ;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC356840Ds7
    public final String getEventName() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355170DpQ(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "PrescribeIMPageCloseModule";
        this.LIZJ = "prescribeIMPageClose";
    }

    @Override // X.InterfaceC356840Ds7
    public void onReceivedEvent(Map<String, ? extends Object> params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Object obj = params.get("product_id");
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "";
        }
        if (!C02TR.LIZJ(str) && !Intrinsics.areEqual(str, ((InterfaceC354650Doa) this.LIZ.LIZJ).getProductID())) {
            return;
        }
        C354860Dov.LIZ(this.LIZ.LIZLLL.LIZJ(), (InterfaceC355760DqN) this.LIZ.LIZ, "receive_update_sku_notice");
    }
}
