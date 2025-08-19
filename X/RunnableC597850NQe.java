package X;

import com.bytedance.android.ec.store.repository.vo.ShopSlcProductItemV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* renamed from: X.0NQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC597850NQe implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C597820NQb a;
    public final /* synthetic */ Function1<ShopSlcProductItemV2, Unit> b;
    public final /* synthetic */ ShopSlcProductItemV2 c;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC597850NQe(C597820NQb c597820NQb, Function1<? super ShopSlcProductItemV2, Unit> function1, ShopSlcProductItemV2 shopSlcProductItemV2) {
        this.a = c597820NQb;
        this.b = function1;
        this.c = shopSlcProductItemV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C597820NQb c597820NQb = this.a;
        Function1<ShopSlcProductItemV2, Unit> function1 = this.b;
        ShopSlcProductItemV2 shopSlcProductItemV2 = this.c;
        if (c597820NQb.s.R && c597820NQb.u > 1) {
            TimonTransmit.android_view_View_post(c597820NQb.itemView, new RunnableC597850NQe(c597820NQb, function1, shopSlcProductItemV2));
        } else {
            function1.invoke(shopSlcProductItemV2);
        }
    }
}
