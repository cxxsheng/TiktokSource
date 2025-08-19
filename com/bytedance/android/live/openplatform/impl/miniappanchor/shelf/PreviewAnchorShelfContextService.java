package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf;

import X.C12M5;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1468740oDN;
import X.C1469220oE9;
import X.C1469370oEO;
import X.C1470590oGM;
import X.C1473370oKq;
import X.C1474120oM3;
import X.C1566205xx;
import X.C1637570sbg;
import X.C2503309ki;
import X.C268930AZc;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462190o2o;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.LiveToolbarMountType;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.PreviewMountApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.PreviewMiniAppChooseActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.preview.PreviewShelfManagementActivityV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewAnchorShelfContextService extends AnchorShelfContextService {
    public static final C1469370oEO Companion = new Object() { // from class: X.0oEO
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewAnchorShelfContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void onOffShelfSuccess(Function0<Unit> function0) {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        String str;
        C1468740oDN c1468740oDN;
        ShelfInfo curShelfInfo = getCurShelfInfo();
        if (curShelfInfo != null && curShelfInfo.LJ()) {
            OpenPlatformContext openPlatformContext = getOpenPlatformContext();
            if ((openPlatformContext instanceof C1468740oDN) && (c1468740oDN = (C1468740oDN) openPlatformContext) != null) {
                c1468740oDN.LJIILJJIL();
            }
        }
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class);
            ShelfMicroAppInfo shelfMicroAppInfo = value.a;
            if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            iInteractGameService.deleteData(str);
        }
        super.onOffShelfSuccess(function0);
        RxBus.LIZJ().LIZ(new Object() { // from class: X.0o5q
        });
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void offShelf(String exitSource, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
        onOffShelfSuccess(function0);
        ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).removeToolbarComponent(3);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void openShelfManagementPage(ShelfInfo shelfInfo, String str) {
        if (C1470590oGM.LIZ.getValue().LJI()) {
            Context context = getOpenPlatformContext().b;
            Intrinsics.checkNotNullParameter(context, "context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) PreviewShelfManagementActivityV2.class));
            return;
        }
        Context context2 = getOpenPlatformContext().b;
        if (shelfInfo == null) {
            return;
        }
        Intrinsics.checkNotNullParameter(context2, "context");
        Intent intent = new Intent(context2, (Class<?>) PreviewShelfManagementActivity.class);
        intent.putExtra("key_shelf_info_data", shelfInfo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void openChoosePage(String clickSource, String liveType, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        PerformanceScene performanceScene = PerformanceScene.CHOOSE_PAGE;
        C1473370oKq.LIZIZ(performanceScene).LJIILL();
        C1469220oE9.LIZ(performanceScene).LIZ();
        Context context = getOpenPlatformContext().b;
        Intent intent = new Intent(context, (Class<?>) PreviewMiniAppChooseActivity.class);
        intent.putExtra("extra_key_click_source", clickSource);
        intent.putExtra("extra_key_live_type", liveType);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void onModifyShelfSuccess(ShelfInfo shelfInfo, Function1<? super ShelfInfo, Unit> function1, boolean z) {
        String str;
        ShelfInfo curShelfInfo;
        C1468740oDN c1468740oDN;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        if (!shelfInfo.LJ() && (curShelfInfo = getCurShelfInfo()) != null && curShelfInfo.LJ()) {
            OpenPlatformContext openPlatformContext = getOpenPlatformContext();
            if ((openPlatformContext instanceof C1468740oDN) && (c1468740oDN = (C1468740oDN) openPlatformContext) != null) {
                c1468740oDN.LJIILJJIL();
            }
        }
        ShelfInfo shelfInfoUpdateAnchorLiveStatus = updateAnchorLiveStatus(0, shelfInfo);
        super.onModifyShelfSuccess(shelfInfoUpdateAnchorLiveStatus, function1, z);
        IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class);
        ShelfMicroAppInfo shelfMicroAppInfo = shelfInfoUpdateAnchorLiveStatus.a;
        if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        iInteractGameService.addItemToDataCacheHelper(str);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void modifyShelf(ShelfInfo shelfInfo, boolean z, Function1<? super ShelfInfo, Unit> function1, Function0<Unit> function0) {
        String str;
        LiveToolbarMountType liveToolbarMountType;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        onModifyShelfSuccess(shelfInfo, function1, z);
        C268930AZc.LIZJ("PreviewAnchorShelfContextService", "request pre/app/start begin");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        PreviewMountApi previewMountApi = (PreviewMountApi) C1474120oM3.LIZ().LIZ(PreviewMountApi.class);
        ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
        if (shelfMicroAppInfo == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        Observable<C12M5<C2503309ki>> observablePreAppStart = previewMountApi.preAppStart(str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observablePreAppStart.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(177), 406), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(208), 406));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (shelfInfo.q) {
            liveToolbarMountType = LiveToolbarMountType.AUTO;
        } else {
            liveToolbarMountType = LiveToolbarMountType.MANUAL;
        }
        iBroadcastService.mountToolbarComponent(3, liveToolbarMountType);
    }
}
