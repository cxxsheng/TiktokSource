package X;

import X.C355810DqS;
import X.InterfaceC355460Dpt;
import X.InterfaceC355890Dqa;
import X.InterfaceC356160Dr1;
import com.bytedance.android.shopping.abscontainer.commonbiz.customevent.SelfSubmitEvent$onExecute$1;
import com.bytedance.android.shopping.skubuy.platform.data.api.PlatformSkuBuyRepository;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355400Dpn<STATE extends InterfaceC355460Dpt & InterfaceC355890Dqa, PROPS extends C355810DqS & InterfaceC356160Dr1> extends AbstractC354900Doz<STATE, PROPS> {
    public final InterfaceC355690DqG LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    @Override // X.AbstractC354900Doz
    public final String LIZLLL() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355400Dpn(C355550Dq2 containerContext) {
        super(containerContext);
        PlatformSkuBuyRepository createOrderApi = PlatformSkuBuyRepository.LIZ;
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Intrinsics.checkNotNullParameter(createOrderApi, "createOrderApi");
        this.LIZIZ = createOrderApi;
        this.LIZJ = "selfSubmit";
        this.LIZLLL = 201001075;
    }

    @Override // X.AbstractC354900Doz
    public final void LJ(C354880Dox eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZ.LIZLLL.LJI().LIZIZ(new SelfSubmitEvent$onExecute$1(this, eventData, null));
    }
}
