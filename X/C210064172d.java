package X;

import com.bytedance.android.live.browser.jsbridge.base.RevenueGetRevenueInteractDataResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210064172d extends C17NC<InterfaceC210066172f, RevenueGetRevenueInteractDataResultModel> {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20971716vI b;
    public final C21247817yj c;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.c;
    }

    public C210064172d(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20971716vI interfaceC20971716vI) {
        this.a = interfaceC20901816k1;
        this.b = interfaceC20971716vI;
        InterfaceC210066172f.LJJIIZI.getClass();
        this.c = C17TV.LIZJ;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        InterfaceC20901816k1 interfaceC20901816k1;
        InterfaceC210066172f param = (InterfaceC210066172f) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        InterfaceC20971716vI interfaceC20971716vIY = this.b;
        List<String> list = null;
        if (interfaceC20971716vIY == null && ((interfaceC20901816k1 = this.a) == null || (interfaceC20971716vIY = interfaceC20901816k1.Y()) == null)) {
            finishWithFailure();
        } else {
            List<String> tags = param.getTags();
            if (tags != null) {
                list = CollectionsKt___CollectionsKt.toList(tags);
            }
            interfaceC20971716vIY.LJIIJ(list);
        }
        RevenueGetRevenueInteractDataResultModel.Code code = RevenueGetRevenueInteractDataResultModel.Code.Success;
    }
}
