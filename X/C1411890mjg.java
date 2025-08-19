package X;

import com.bytedance.android.live.browser.jsbridge.base.CanIUseResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1411890mjg extends AbstractC1411880mjf<C1410910mi6, CanIUseResultModel> {
    public final InterfaceC945780abt a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    public C1411890mjg(InterfaceC945780abt interfaceC945780abt) {
        this.a = interfaceC945780abt;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        int i;
        List<String> listLIZIZ;
        C1410910mi6 params = (C1410910mi6) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        CanIUseResultModel canIUseResultModel = new CanIUseResultModel();
        InterfaceC945780abt interfaceC945780abt = this.a;
        if (interfaceC945780abt != null && (listLIZIZ = interfaceC945780abt.LIZIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZIZ, strLIZ)) {
            i = 1;
        } else {
            i = 0;
        }
        canIUseResultModel.LIZ(i);
        canIUseResultModel.LIZIZ(CanIUseResultModel.Code.Success);
        finishWithResult(canIUseResultModel);
    }
}
