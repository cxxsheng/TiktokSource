package Y;

import X.C1428350nAE;
import X.C1429520nC7;
import X.C1447710nfS;
import X.C615460NyH;
import X.InterfaceC1446490ndU;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AConsumerS144S0300000_30 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS144S0300000_30 aConsumerS144S0300000_30, Object obj) {
        Throwable th = (Throwable) obj;
        ((Dialog) aConsumerS144S0300000_30.l0).dismiss();
        InterfaceC1446490ndU interfaceC1446490ndU = (InterfaceC1446490ndU) aConsumerS144S0300000_30.l1;
        Intrinsics.checkNotNull(th);
        interfaceC1446490ndU.LIZ(C1428350nAE.LIZ(th), th.getMessage());
        C1447710nfS.LJI((Activity) aConsumerS144S0300000_30.l2);
        ((Activity) aConsumerS144S0300000_30.l2).finish();
    }

    public static final void accept$0(AConsumerS144S0300000_30 aConsumerS144S0300000_30, Object obj) {
        String string;
        JsonObject result = (JsonObject) obj;
        C1429520nC7 c1429520nC7 = (C1429520nC7) aConsumerS144S0300000_30.l0;
        Intrinsics.checkNotNullExpressionValue(result, "result");
        Context context = ((CallContext) aConsumerS144S0300000_30.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context.context");
        IAnnieNetworkService iAnnieNetworkService = c1429520nC7.c;
        if (iAnnieNetworkService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("service");
            iAnnieNetworkService = null;
        }
        iAnnieNetworkService.handleStatusCodeInterception(result, context);
        FetchTimingSession fetchTimingSession = ((C1429520nC7) aConsumerS144S0300000_30.l0).d;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordJsbEndTiming(result);
        }
        C615460NyH.LIZ((JsonObject) aConsumerS144S0300000_30.l2, result);
        C1429520nC7 c1429520nC72 = (C1429520nC7) aConsumerS144S0300000_30.l0;
        if (c1429520nC72.b) {
            string = UtilsKt.LJII(result);
        } else {
            string = result.toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n                      …                        }");
        }
        c1429520nC72.finishWithResult(string);
    }

    public AConsumerS144S0300000_30(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
