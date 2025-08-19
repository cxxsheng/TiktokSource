package X;

import android.content.Context;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.bridge.method.abs.MakePhoneCallResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0n1L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1422840n1L extends AbstractC1411150miU<C1422870n1O, MakePhoneCallResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1422870n1O params = (C1422870n1O) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.getContext() == null) {
            MakePhoneCallResultModel makePhoneCallResultModel = new MakePhoneCallResultModel();
            makePhoneCallResultModel.LIZ(MakePhoneCallResultModel.Code.Failed);
            makePhoneCallResultModel.LIZIZ("Context not provided in host");
            finishWithResult(makePhoneCallResultModel);
            return;
        }
        if (params.LIZ() == null) {
            MakePhoneCallResultModel makePhoneCallResultModel2 = new MakePhoneCallResultModel();
            makePhoneCallResultModel2.LIZ(MakePhoneCallResultModel.Code.Failed);
            makePhoneCallResultModel2.LIZIZ("phoneNumber is null");
            finishWithResult(makePhoneCallResultModel2);
            return;
        }
        String strLIZ = params.LIZ();
        Intrinsics.checkNotNull(strLIZ);
        if (StringsKt__StringsKt.isBlank(strLIZ)) {
            MakePhoneCallResultModel makePhoneCallResultModel3 = new MakePhoneCallResultModel();
            makePhoneCallResultModel3.LIZ(MakePhoneCallResultModel.Code.Failed);
            makePhoneCallResultModel3.LIZIZ("phoneNumber is  blank");
            finishWithResult(makePhoneCallResultModel3);
            return;
        }
        String bizKey = context.getBizKey();
        Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
        InterfaceC1422860n1N interfaceC1422860n1N = (InterfaceC1422860n1N) Annie.LJIIIZ(InterfaceC1422860n1N.class, bizKey);
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "context.context");
        interfaceC1422860n1N.LLI(params, context2, new C1422850n1M(this));
    }
}
