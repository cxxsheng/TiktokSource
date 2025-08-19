package X;

import android.content.Context;
import com.bytedance.android.live.api.IImageModelBase;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.revenue.biz.recharge.RechargeService")
/* renamed from: X.17j0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21150317j0 extends AioContainerService, C07VH {
    long getAvailableDiamonds();

    String getCoinCurrency();

    IImageModelBase getCoinImage();

    Observable<Long> observeAvailableDiamonds(boolean z, String str);

    void openRechargeDialog(Context context, C21150417j1 c21150417j1);

    @BindsRpc(rpcName = "openRechargeDialog")
    void openRechargeDialog(AioCallContext aioCallContext, C19912712os c19912712os);

    void refreshAvailableDiamonds(String str);
}
