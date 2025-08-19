package com.bytedance.android.ec.window.base.product.presenter.element.extmodule;

import X.C279760Ar5;
import X.C606080Nj9;
import X.C608240Nmd;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.window.base.repository.vo.ECWindowTagListDTO;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowProductExtModuleElementPresenter$subscribeExtModule$1 extends FunctionReferenceImpl implements Function2<String, C279760Ar5, Unit> {
    public ECWindowProductExtModuleElementPresenter$subscribeExtModule$1(Object obj) {
        super(2, obj, ECWindowProductExtModuleElementPresenter.class, "onReceiveExtModule", "onReceiveExtModule(Ljava/lang/String;Lcom/bytedance/android/window/shop/repository/dto/WindowProductRefreshInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, C279760Ar5 c279760Ar5) {
        invoke2(str, c279760Ar5);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, C279760Ar5 p1) {
        String str;
        C606080Nj9 c606080Nj9;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        final ECWindowProductExtModuleElementPresenter eCWindowProductExtModuleElementPresenter = (ECWindowProductExtModuleElementPresenter) this.receiver;
        eCWindowProductExtModuleElementPresenter.getClass();
        Map<String, ECWindowTagListDTO> mapLIZ = p1.LIZ();
        T t2 = eCWindowProductExtModuleElementPresenter.e;
        if (t2 != 0) {
            str = t2.b;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(p0, str)) {
            if (mapLIZ != null && !mapLIZ.isEmpty()) {
                T t3 = eCWindowProductExtModuleElementPresenter.e;
                if (t3 != 0) {
                    Map<String, ECWindowTagListDTO> mapEmptyMap = t3.K;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    t3.K = MapsKt__MapsKt.plus(mapEmptyMap, mapLIZ);
                }
                ViewGroup viewGroupLLJZIJLIL = eCWindowProductExtModuleElementPresenter.LLJZIJLIL();
                if (viewGroupLLJZIJLIL != null) {
                    int[] iArr = {R.id.store_product_card_extra_info_area, R.id.store_product_card_source_wrapper};
                    for (int i = 0; i < 2; i++) {
                        Integer numLLLFF = ECWindowProductExtModuleElementPresenter.LLLFF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(eCWindowProductExtModuleElementPresenter.getView(), iArr[i]));
                        if (numLLLFF != null && numLLLFF.intValue() <= 0) {
                            TimonTransmit.android_view_View_post(viewGroupLLJZIJLIL, new Runnable() { // from class: X.0NpW
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    eCWindowProductExtModuleElementPresenter.LLLIIIIL(eCWindowProductExtModuleElementPresenter.LLLFFI(R.id.store_product_card_source_wrapper, true) + eCWindowProductExtModuleElementPresenter.LLLFZ(true));
                                    eCWindowProductExtModuleElementPresenter.LLLIIII(true);
                                }
                            });
                            return;
                        }
                    }
                    eCWindowProductExtModuleElementPresenter.LLLIIIIL(eCWindowProductExtModuleElementPresenter.LLLFFI(R.id.store_product_card_source_wrapper, true) + eCWindowProductExtModuleElementPresenter.LLLFZ(true));
                    eCWindowProductExtModuleElementPresenter.LLLIIII(true);
                    return;
                }
                return;
            }
            T t4 = eCWindowProductExtModuleElementPresenter.e;
            if (t4 == 0 || (c606080Nj9 = t4.C) == null) {
                return;
            }
            c606080Nj9.LIZIZ(C608240Nmd.LJIIZILJ, Boolean.TRUE);
        }
    }
}
