package com.bytedance.android.ec.common.api.abilities;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ec.base.pdp.PDPPreloadStrategy;
import com.bytedance.android.ec.common.api.ISkuPanelService;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes53.dex */
public interface IShoppingAbilities {
    void addCartDirectly(View view, AddCartRequired addCartRequired, AddCartOptional addCartOptional, AddCartResult addCartResult);

    void enterCart(Context context, EnterCartRequired enterCartRequired, EnterCartOptional enterCartOptional, EnterCartCallback enterCartCallback);

    void openIM(Context context, IMRequired iMRequired, IMOptional iMOptional, IMCallback iMCallback);

    void openPDP(Context context, PDPRequired pDPRequired, PDPOptional pDPOptional, PDPResult pDPResult);

    ISkuPanelService openSKU(FragmentManager fragmentManager, SKURequired sKURequired, SKUOptional sKUOptional, SKUCallback sKUCallback);

    Disposable pdpCollect(Context context, CollectRequired collectRequired, CollectOptional collectOptional, CollectCallback collectCallback);

    void pdpShare(ECShareResources eCShareResources, ShareRequired shareRequired, ShareOptional shareOptional, ShareCallback shareCallback);

    void preloadPDP(Context context, PDPRequired pDPRequired, PDPOptional pDPOptional, PDPResult pDPResult, PDPPreloadStrategy pDPPreloadStrategy);

    void preloadPdpBySchema(Context context, PDPRequired pDPRequired, PDPOptional pDPOptional, PDPResult pDPResult, String str);

    void submitOrderDirectly(OrderRequired orderRequired, OrderOptional orderOptional);

    void watchPDPAction(Function1<? super PDPAction, Unit> function1);
}
