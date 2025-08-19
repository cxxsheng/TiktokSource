package X;

import com.bytedance.android.live.browser.jsbridge.base.ObserveRevenueInteractDataResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210063172c extends C17NC<InterfaceC210065172e, ObserveRevenueInteractDataResultModel> {
    public final InterfaceC20971716vI a;
    public final C21247817yj b;

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.b;
    }

    public C210063172c(InterfaceC20971716vI interfaceC20971716vI) {
        this.a = interfaceC20971716vI;
        InterfaceC210065172e.LJJIIJZLJL.getClass();
        this.b = C17TG.LIZLLL;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext context) {
        InterfaceC210065172e params = (InterfaceC210065172e) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ObserveRevenueInteractDataResultModel observeRevenueInteractDataResultModel = new ObserveRevenueInteractDataResultModel();
        InterfaceC20971716vI interfaceC20971716vI = this.a;
        if (context.getHybridView() == null) {
            finishWithFailure();
        }
        if (interfaceC20971716vI == null) {
            observeRevenueInteractDataResultModel.LIZ(ObserveRevenueInteractDataResultModel.Code.Failed);
            finishWithResult(observeRevenueInteractDataResultModel);
        }
        if (params.getType() == 0) {
            List<String> list = CollectionsKt___CollectionsKt.toList(params.getTags());
            if (interfaceC20971716vI != null) {
                interfaceC20971716vI.LJIIJJI(context, list);
                return;
            }
            return;
        }
        if (interfaceC20971716vI == null) {
            return;
        }
        interfaceC20971716vI.LJII(context);
    }
}
