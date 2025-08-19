package X;

import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import com.bytedance.android.window.shop.product.presenter.lynxCard.ECLynxCardPresenter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS590S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597400NOl {
    public boolean LIZ = true;
    public final ConcurrentHashMap<C0NL6<? extends C0NPE>, C597640NPj> LIZIZ = new ConcurrentHashMap<>();
    public final C597350NOg LIZJ = new C0NL4() { // from class: X.0NOg
        @Override // X.C0NL4
        public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(vo, "vo");
            this.LIZ.LIZIZ.put(holder, new C597640NPj(System.currentTimeMillis(), holder instanceof WindowLynxHolder, Integer.valueOf(holder.getLayoutPosition()), false, -1L, null));
        }
    };
    public final C597340NOf LIZLLL = new C0NL4() { // from class: X.0NOf
        @Override // X.C0NL4
        public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Intrinsics.checkNotNullParameter(vo, "vo");
            C597400NOl c597400NOl = this.LIZ;
            c597400NOl.getClass();
            if (holder instanceof WindowLynxHolder) {
                WindowLynxHolder windowLynxHolder = (WindowLynxHolder) holder;
                ALambdaS590S0200000_14 aLambdaS590S0200000_14 = new ALambdaS590S0200000_14(c597400NOl, (C597400NOl) holder, (C0NL6<? extends C0NPE>) 13);
                windowLynxHolder.getClass();
                ECLynxCardPresenter eCLynxCardPresenter = (ECLynxCardPresenter) windowLynxHolder.C.getValue();
                eCLynxCardPresenter.getClass();
                eCLynxCardPresenter.h = aLambdaS590S0200000_14;
                return;
            }
            C597640NPj c597640NPj = c597400NOl.LIZIZ.get(holder);
            if (c597640NPj == null) {
                return;
            }
            c597640NPj.LIZIZ = System.currentTimeMillis();
        }
    };
}
