package X;

import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0sji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642550sji extends AbstractC1761706oO<JsonObject, Object> {
    public final List<InterfaceC1644990sne> a = new ArrayList();
    public final GiftContext b = C1644670sn8.LIZIZ();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        GiftContext giftContext = this.b;
        if (giftContext == null) {
            return;
        }
        giftContext.ql1().getValue().removeAll(this.a);
        ((ArrayList) this.a).clear();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, final CallContext context) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b == null) {
            finishWithFailure(new Throwable("gift context is null"));
            return;
        }
        InterfaceC1644990sne interfaceC1644990sne = new InterfaceC1644990sne() { // from class: X.16jD
            @Override // X.InterfaceC1644990sne
            public final void LIZIZ(C20896016j5 result) {
                String message;
                Intrinsics.checkNotNullParameter(result, "result");
                CallContext callContext = context;
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("giftIds", new JSONArray((Collection) result.LIZ));
                pairArr[1] = TuplesKt.to("succeed", Boolean.valueOf(result.LIZJ));
                Exception exc = result.LIZLLL;
                if (exc != null) {
                    message = exc.getMessage();
                } else {
                    message = null;
                }
                pairArr[2] = TuplesKt.to("error", message);
                callContext.sendJsEvent("Hybrid_sendGiftSucceed", C784530UjI.LIZIZ(pairArr));
            }
        };
        ((ArrayList) this.a).add(interfaceC1644990sne);
        this.b.ql1().getValue().add(interfaceC1644990sne);
        finishWithSuccess();
    }
}
