package com.bytedance.android.live.revenue.service.recharge;

import X.C07VH;
import X.C19912712os;
import X.C21093317Zo;
import X.C21150417j1;
import X.C21155217jn;
import X.InterfaceC21150317j0;
import X.InterfaceC21151817jF;
import Y.AFunctionS475S0100000_43;
import android.content.Context;
import com.bytedance.android.live.api.IImageModelBase;
import com.bytedance.android.live.recharge.RechargeService;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.platform.aio.context.AioCallContext;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class RechargeServiceKt extends RechargeService implements C07VH, InterfaceC21150317j0 {
    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // X.InterfaceC21150317j0
    public String getCoinCurrency() {
        return LiveCoinConfigUtils.INSTANCE.getCurrency();
    }

    @Override // X.InterfaceC21150317j0
    public IImageModelBase getCoinImage() {
        return LiveCoinConfigUtils.INSTANCE.getCoinIconImage();
    }

    @Override // X.InterfaceC21150317j0
    public long getAvailableDiamonds() {
        return rechargeCenter().getAvailableDiamonds();
    }

    @Override // X.InterfaceC21150317j0
    public void refreshAvailableDiamonds(String str) {
        rechargeCenter().sync(str);
    }

    @Override // X.InterfaceC21150317j0
    public Observable<Long> observeAvailableDiamonds(boolean z, String str) {
        if (z) {
            rechargeCenter().sync(str);
        }
        Observable map = rechargeCenter().observeWallet().map(new AFunctionS475S0100000_43((Function1) AFLambdaS353S0000000_1.get$arr$(13), 44));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21150317j0
    public void openRechargeDialog(Context context, C21150417j1 param) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        showRechargeDialogFragment(context, new C21155217jn(true, param.LIZ, null, 0L, false, 0, 0, null, null, null, null, null, null, 32764), (InterfaceC21151817jF) null);
    }

    @Override // X.InterfaceC21150317j0
    public void openRechargeDialog(AioCallContext aioCallContext, C19912712os param) {
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Intrinsics.checkNotNullParameter(param, "param");
        Context context = (Context) aioCallContext.get(C21093317Zo.LIZ.LIZ());
        if (context != null) {
            param.getClass();
            openRechargeDialog(context, new C21150417j1(param.LIZ()));
        }
    }
}
