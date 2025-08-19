package X;

import Y.AObjectS524S0100000_47;
import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.wallet.pay.iap.model.LiveIAPProductType;
import com.bytedance.android.livesdkapi.depend.model.wallet.DetailChargeDeal;
import com.bytedance.caijing.sdk.biz.googleiap.api.CJIAPService;
import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPPayParams;
import com.bytedance.caijing.sdk.biz.googleiap.api.bean.CJIAPQueryProductsParams;
import com.bytedance.caijing.sdk.biz.googleiap.api.service.CJIAPInitListener;
import com.bytedance.caijing.sdk.biz.googleiap.api.service.CJIAPPayListener;
import com.bytedance.caijing.sdk.biz.googleiap.api.service.CJIAPQueryProductsListener;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387521IRn implements InterfaceC21184817oZ, C07VH {
    public final InterfaceC21163717lA a;
    public final String b;
    public final String c;
    public final C11GS d;
    public final Lazy e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C2387521IRn(InterfaceC21163717lA queryOrderService) {
        Intrinsics.checkNotNullParameter(queryOrderService, "queryOrderService");
        this.a = queryOrderService;
        this.b = "1200004784";
        this.c = "800047848555";
        this.d = C11GS.LIZ;
        this.e = LazyKt__LazyJVMKt.lazy(new AObjectS524S0100000_47(this, 2));
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1IRs] */
    @Override // X.InterfaceC21184817oZ
    public final void LJJIZ(Context context) {
        if (context == null) {
            return;
        }
        C11GS c11gs = this.d;
        C2214071BeM iapContext = (C2214071BeM) this.e.getValue();
        final ?? r3 = new Object() { // from class: X.1IRs
        };
        c11gs.getClass();
        Intrinsics.checkNotNullParameter(iapContext, "iapContext");
        CJIAPService cJIAPService = (CJIAPService) C11GS.LIZIZ.getValue();
        if (cJIAPService != null) {
            cJIAPService.initIAP(C2214061BeL.LIZ(iapContext), context, new CJIAPInitListener(r3) { // from class: X.1IRp
            });
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.1IRt] */
    @Override // X.InterfaceC21184817oZ
    public final void LJIJI(List productIds) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        LiveIAPProductType productType = LiveIAPProductType.INAPP;
        C11GS c11gs = this.d;
        C2214071BeM iapContext = (C2214071BeM) this.e.getValue();
        final ?? r4 = new Object() { // from class: X.1IRt
        };
        c11gs.getClass();
        Intrinsics.checkNotNullParameter(iapContext, "iapContext");
        Intrinsics.checkNotNullParameter(productType, "productType");
        CJIAPService cJIAPService = (CJIAPService) C11GS.LIZIZ.getValue();
        if (cJIAPService != null) {
            cJIAPService.queryProductDetails(C2214061BeL.LIZ(iapContext), new CJIAPQueryProductsParams(productIds, productType.getValue()), new CJIAPQueryProductsListener(r4) { // from class: X.1IRq
            });
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1IRr] */
    @Override // X.InterfaceC21184817oZ
    public final void LJJL(Activity activity, DetailChargeDeal chargeDeal, AnonymousClass1814 orderData, final InterfaceC21187917p4 interfaceC21187917p4) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(chargeDeal, "chargeDeal");
        Intrinsics.checkNotNullParameter(orderData, "orderData");
        C2387511IRm c2387511IRm = new C2387511IRm(orderData.LIZJ, orderData.LIZIZ, orderData.LIZ, LiveIAPProductType.INAPP, orderData.LIZLLL, orderData.LJ);
        System.currentTimeMillis();
        C11GS c11gs = this.d;
        C2214071BeM iapContext = (C2214071BeM) this.e.getValue();
        final ?? r3 = new Object(interfaceC21187917p4) { // from class: X.1IRr
        };
        c11gs.getClass();
        Intrinsics.checkNotNullParameter(iapContext, "iapContext");
        CJIAPService cJIAPService = (CJIAPService) C11GS.LIZIZ.getValue();
        if (cJIAPService != null) {
            cJIAPService.pay(C2214061BeL.LIZ(iapContext), activity, new CJIAPPayParams(c2387511IRm.LIZ, c2387511IRm.LIZIZ, c2387511IRm.LIZJ, c2387511IRm.LIZLLL.getValue(), c2387511IRm.LJ, c2387511IRm.LJFF), new CJIAPPayListener(r3) { // from class: X.1IRo
            });
        }
    }
}
