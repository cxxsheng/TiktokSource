package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf;

import X.AbstractC1461890o2K;
import X.AbstractC1525340pgf;
import X.C04YG;
import X.C0C2R;
import X.C0C7G;
import X.C12M5;
import X.C1333790khi;
import X.C1461930o2O;
import X.C1461940o2P;
import X.C1462200o2p;
import X.C1463590o54;
import X.C1465330o7s;
import X.C1468590oD8;
import X.C1469220oE9;
import X.C1469650oEq;
import X.C1469890oFE;
import X.C1469930oFI;
import X.C1469960oFL;
import X.C1470080oFX;
import X.C1470590oGM;
import X.C1473370oKq;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C1654106Sy;
import X.C2503509kk;
import X.C268930AZc;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1461790o2A;
import X.InterfaceC1462190o2o;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.api.model.shelf.OpenPlatformShelfInfoMessage;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.ShelfApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.request.ModifyShelfRequest;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.ModifyShelfResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.LiveMiniAppChooseDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincard.AnchorExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.memory.MemoryContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.live.LiveShelfManagementActivity;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.live.LiveShelfManagementActivityV2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveAnchorShelfContextService extends AnchorShelfContextService {
    public static final C1469890oFE Companion = new Object() { // from class: X.0oFE
    };
    public LiveMiniAppChooseDialog chooseDialog;
    public Disposable explainGuideOnToolbarDisposable;
    public boolean hasMountedBeforeStart;
    public boolean isFirstMount;
    public boolean isMountedBeforeStart;
    public boolean isTalentMountBeforeStart;

    private final String buildClientExtra() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("live_miniapp_shelf_optimize", 2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.she.liv580", "bucliex", "org/json/JSONException", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    private final void showExplainGuideOnToolbar() {
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "start to show explain card guide on toolbar");
        Observable<Long> observableTimer = Observable.timer(5L, TimeUnit.MINUTES);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        Disposable disposableSubscribe = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 910), 405));
        this.explainGuideOnToolbarDisposable = disposableSubscribe;
        if (disposableSubscribe != null) {
            autoDispose(disposableSubscribe);
        }
    }

    private final void stopLinkCastIfNeed() {
        String str;
        ShelfMicroAppInfo shelfMicroAppInfo;
        boolean zIsLinkCasting = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting();
        AnchorCastContextService anchorCastContextService = (AnchorCastContextService) getOpenPlatformContext().LIZIZ(AnchorCastContextService.class);
        boolean zLIZ = C1468590oD8.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopLinkCastIfNeed linkCasting:");
        sb.append(zIsLinkCasting);
        sb.append(" switching:");
        sb.append(zLIZ);
        C268930AZc.LIZJ("LiveAnchorShelfContextService", StringBuilderCache.release(sb));
        if (zIsLinkCasting || zLIZ) {
            if (C1468590oD8.LIZ()) {
                AnchorCastContextService.LJI();
            }
            ShelfInfo curShelfInfo = getCurShelfInfo();
            if (curShelfInfo == null || (shelfMicroAppInfo = curShelfInfo.a) == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorCastContextService.LJIIL(LinkScreenCastType.CAST_TYPE_MINI_APP, str, "MiniApp offShelf");
        }
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void clickAnchorToolbarMiniApp() {
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (isMounted()) {
            C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_DIALOG);
            c1470080oFXLIZIZ.LJIILL();
            C1473370oKq.LIZ(c1470080oFXLIZIZ, "snow_flake");
            AbstractC1461890o2K.d.getClass();
            openShelfDisplayPage(C1461940o2P.LIZIZ(), "snow_icon");
            return;
        }
        LiveMode streamType = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            streamType = value.getStreamType();
        }
        AnchorShelfContextService.openChoosePage$default(this, "snow_icon", C0C7G.LIZ(streamType), null, 4, null);
    }

    public final void startFirstCardExplain() {
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "start first card explain");
        ShelfInfo curShelfInfo = getCurShelfInfo();
        if (curShelfInfo != null && (list = curShelfInfo.b) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            AnchorExplainCardContextService anchorExplainCardContextService = (AnchorExplainCardContextService) getOpenPlatformContext().LIZIZ(AnchorExplainCardContextService.class);
            long cardId = shelfCardInfo.getCardId();
            AFLambdaS328S0000000_30 onSuccess = AFLambdaS328S0000000_30.get$arr$(343);
            AFLambdaS388S0000000_30 onFail = AFLambdaS388S0000000_30.get$arr$(207);
            Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
            Intrinsics.checkNotNullParameter(onFail, "onFail");
            anchorExplainCardContextService.LJII(cardId, 1L, onSuccess, onFail);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAnchorShelfContextService(OpenPlatformContext openPlatformContext) {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.isFirstMount = true;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null) {
            DataContextExtensionKt.LIZIZ(interfaceC1162704ZyZk1, new ALambdaS914S0100000_30(this, 907));
        }
    }

    public final void initShelfInfo(boolean z) {
        if (!z) {
            C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILL();
        }
        requestShelfInfo(new ALambdaS99S0110000_30(z, this, 9), AFLambdaS388S0000000_30.get$arr$(205));
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJ(getOpenPlatformContext().c, NewToolbarButtonConstants.MiniApp.LJ, new ToolbarComponentCheckInterface() { // from class: X.0oFC
            @Override // com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface
            public final boolean LIZ(ToolbarMatchInterface model, Function0<Unit> loadButton, Function1<? super String, Unit> stopLoadCallback) {
                Object objCreateFailure;
                Object objCreateFailure2;
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(loadButton, "loadButton");
                Intrinsics.checkNotNullParameter(stopLoadCallback, "stopLoadCallback");
                String componentExtra = model.getComponentExtra();
                int source = model.getSource();
                C0C2R c0c2r = null;
                ShelfInfo shelfInfo = null;
                if (source != 0) {
                    if (source == 1) {
                        try {
                            objCreateFailure2 = (OpenPlatformShelfInfoMessage) GsonHelper.get().fromJson(model.getComponentExtra(), OpenPlatformShelfInfoMessage.class);
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.she.LiveAnchorShelfContextService$initShelfInfo$3", "checkThenLoad", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        OpenPlatformShelfInfoMessage openPlatformShelfInfoMessage = (OpenPlatformShelfInfoMessage) objCreateFailure2;
                        if (openPlatformShelfInfoMessage != null) {
                            shelfInfo = openPlatformShelfInfoMessage.a;
                        }
                        C268930AZc.LIZJ("LiveAnchorShelfContextService", "receive toolbar im");
                        if (shelfInfo == null) {
                            C268930AZc.LIZJ("LiveAnchorShelfContextService", "shelf info is null, stop load button");
                            stopLoadCallback.invoke("shelf info is null");
                            return true;
                        }
                        C268930AZc.LIZJ("LiveAnchorShelfContextService", "shelf info is not null, load button");
                        if (!C1673506aA.LJFF().LJIJJLI(ToolbarButton.OPEN_PLATFORM_MINI_APP)) {
                            C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SNOW_FLAKE);
                            c1470080oFXLIZIZ.LJIILL();
                            c1470080oFXLIZIZ.LJIILIIL("is_from_enter", false);
                            long j = shelfInfo.d;
                            synchronized (c1470080oFXLIZIZ) {
                                c1470080oFXLIZIZ.LIZJ.putLong("anchor_data_source", j);
                            }
                        }
                        loadButton.invoke();
                        return true;
                    }
                } else {
                    try {
                        objCreateFailure = (List) GsonHelper.get().fromJson(componentExtra, new TypeToken<List<? extends C0C2R>>() { // from class: X.0oFD
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min6.she.LiveAnchorShelfContextService$initShelfInfo$3", "checkThenLoad", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    List list = (List) objCreateFailure;
                    if (list != null) {
                        c0c2r = (C0C2R) CollectionsKt___CollectionsKt.lastOrNull(list);
                    }
                    this.LIZ.checkOnRoomEnter(c0c2r, loadButton, stopLoadCallback);
                }
                return true;
            }
        });
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void onOffShelfSuccess(Function0<Unit> function0) {
        this.isMountedBeforeStart = false;
        AnchorShelfAppLogContextService anchorShelfAppLogContextService = (AnchorShelfAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorShelfAppLogContextService.class);
        AbstractC1461890o2K.d.getClass();
        anchorShelfAppLogContextService.tryReportCoexistStatusChanged(C1461940o2P.LIZIZ(), null, this.isMountedBeforeStart);
        super.onOffShelfSuccess(function0);
        Disposable disposable = this.explainGuideOnToolbarDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILJJIL();
    }

    private final void tryToStartFirstCardExplain(ShelfInfo shelfInfo) {
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "try to start first card explain on mount");
        if (!C1469960oFL.LIZJ(shelfInfo)) {
            List<ShelfCardInfo> list2 = shelfInfo.b;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((ShelfCardInfo) next).getStatus() == 1) {
                        if (next != null) {
                            return;
                        }
                    }
                }
            }
            if (!((MemoryContextService) getOpenPlatformContext().LIZIZ(MemoryContextService.class)).a.LIZJ()) {
                return;
            }
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "default open first explain card switch is open");
            ShelfInfo curShelfInfo = getCurShelfInfo();
            if (curShelfInfo != null && (list = curShelfInfo.b) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && shelfCardInfo.getStatus() == 1) {
                return;
            }
            startFirstCardExplain();
        }
    }

    private final ShelfInfo updateAnchorCustomTitle(ShelfInfo shelfInfo) {
        ArrayList arrayList;
        String strLJJIIJZLJL;
        List<ShelfCardInfo> list = shelfInfo.b;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (ShelfCardInfo shelfCardInfoLJFF : list) {
                if (shelfCardInfoLJFF.LJJJJ(2) && (strLJJIIJZLJL = shelfCardInfoLJFF.LJJIIJZLJL()) != null && !StringsKt__StringsKt.isBlank(strLJJIIJZLJL)) {
                    shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, shelfCardInfoLJFF.LJJIIJZLJL(), false, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -33, 7);
                }
                arrayList.add(shelfCardInfoLJFF);
            }
        } else {
            arrayList = null;
        }
        return ShelfInfo.LIZ(shelfInfo, null, arrayList, false, null, null, null, 1048573);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void offShelf(String exitSource, Function0<Unit> function0) {
        String str;
        long j;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Intrinsics.checkNotNullParameter(exitSource, "exitSource");
        stopLinkCastIfNeed();
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "request shelf/remove begin");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        ShelfApi shelfApi = (ShelfApi) C1474120oM3.LIZ().LIZ(ShelfApi.class);
        ShelfInfo curShelfInfo = getCurShelfInfo();
        if (curShelfInfo != null && (shelfMicroAppInfo = curShelfInfo.a) != null) {
            str = shelfMicroAppInfo.a;
        } else {
            str = null;
        }
        long j2 = getOpenPlatformContext().f;
        ShelfInfo curShelfInfo2 = getCurShelfInfo();
        if (curShelfInfo2 != null) {
            j = curShelfInfo2.c;
        } else {
            j = -1;
        }
        Observable<C12M5<C2503509kk>> observableRemoveShelf = shelfApi.removeShelf(str, j2, j, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableRemoveShelf.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, (LiveAnchorShelfContextService) exitSource, (String) function0, (Function0<Unit>) 11), 405), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(206), 405));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void openShelfManagementPage(ShelfInfo shelfInfo, String str) {
        if (C1470590oGM.LIZ.getValue().LJI()) {
            Context context = getOpenPlatformContext().b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) LiveShelfManagementActivityV2.class);
            if (str == null) {
                str = "";
            }
            intent.putExtra("click_source", str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        Context context2 = getOpenPlatformContext().b;
        Intrinsics.checkNotNullParameter(context2, "context");
        Intent intent2 = new Intent(context2, (Class<?>) LiveShelfManagementActivity.class);
        if (str == null) {
            str = "";
        }
        intent2.putExtra("click_source", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent2);
    }

    private final List<ShelfCardInfo> buildCardInfoList(ShelfInfo shelfInfo, boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        List<ShelfCardInfo> list;
        if (z) {
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1462200o2pLIZ.h.LIZ(c1462200o2pLIZ, C1462200o2p.p[2])) != null && ((Number) interfaceC1162304Zu.getValue()).intValue() != 0) {
                if (shelfInfo != null && (list = shelfInfo.b) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (ShelfCardInfo shelfCardInfoLJFF : list) {
                        if (shelfCardInfoLJFF.getStatus() == 1) {
                            shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, null, false, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -8193, 7);
                        }
                        arrayList.add(shelfCardInfoLJFF);
                    }
                    return arrayList;
                }
                return null;
            }
            if (shelfInfo != null) {
                return shelfInfo.b;
            }
            return null;
        }
        if (shelfInfo != null) {
            return shelfInfo.b;
        }
        return null;
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void onModifyShelfSuccess(ShelfInfo shelfInfo, Function1<? super ShelfInfo, Unit> function1, boolean z) {
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        ShelfInfo curShelfInfo = getCurShelfInfo();
        super.onModifyShelfSuccess(updateAnchorCustomTitle(updateAnchorLiveStatus(!z ? 1 : 0, shelfInfo)), function1, z);
        ShelfInfo curShelfInfo2 = getCurShelfInfo();
        Intrinsics.checkNotNull(curShelfInfo2);
        afterOnModifyShelfSuccess(curShelfInfo, curShelfInfo2, z);
    }

    private final void afterOnModifyShelfSuccess(ShelfInfo shelfInfo, ShelfInfo shelfInfo2, boolean z) {
        if (shelfInfo == null) {
            tryToStartFirstCardExplain(shelfInfo2);
        }
        if (this.isFirstMount) {
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "mount miniapp for the first time");
            this.isFirstMount = false;
            if (!C1469960oFL.LIZJ(shelfInfo2) && !((AnchorExplainCardContextService) getOpenPlatformContext().LIZIZ(AnchorExplainCardContextService.class)).a) {
                showExplainGuideOnToolbar();
            }
        }
        if (z) {
            this.isTalentMountBeforeStart = shelfInfo2.LJ();
        }
        ((AnchorShelfAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorShelfAppLogContextService.class)).tryReportCoexistStatusChanged(shelfInfo, shelfInfo2, this.isMountedBeforeStart);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void openChoosePage(String clickSource, String liveType, InterfaceC1462190o2o interfaceC1462190o2o) {
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        PerformanceScene performanceScene = PerformanceScene.CHOOSE_PAGE;
        C1473370oKq.LIZIZ(performanceScene).LJIILL();
        C1469220oE9.LIZ(performanceScene).LIZ();
        if (this.chooseDialog == null) {
            LiveMiniAppChooseDialog.Companion.getClass();
            LiveMiniAppChooseDialog liveMiniAppChooseDialog = new LiveMiniAppChooseDialog();
            liveMiniAppChooseDialog.setNoTitleAndCancelOutside(true);
            liveMiniAppChooseDialog.setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0oFF
                @Override // X.InterfaceC1461790o2A
                public final boolean LIZ(int i) {
                    return false;
                }

                @Override // X.InterfaceC1461790o2A
                public final boolean LIZIZ() {
                    return true;
                }
            });
            this.chooseDialog = liveMiniAppChooseDialog;
        }
        if (getOpenPlatformContext().b instanceof FragmentActivity) {
            FragmentManager supportFragmentManager = ((FragmentActivity) getOpenPlatformContext().b).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            if (supportFragmentManager.findFragmentByTag("LiveMiniAppChooseDialog") == null) {
                LiveMiniAppChooseDialog liveMiniAppChooseDialog2 = this.chooseDialog;
                if (liveMiniAppChooseDialog2 != null) {
                    liveMiniAppChooseDialog2.setStartParameter(new C1333790khi(clickSource, liveType, this.isTalentMountBeforeStart, interfaceC1462190o2o));
                }
                LiveMiniAppChooseDialog liveMiniAppChooseDialog3 = this.chooseDialog;
                if (liveMiniAppChooseDialog3 != null) {
                    liveMiniAppChooseDialog3.showNow(supportFragmentManager, "LiveMiniAppChooseDialog");
                }
            }
        }
    }

    public final void checkOnRoomEnter(C0C2R c0c2r, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        if (c0c2r == null) {
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "receive enter im, stamp info is null");
            if (C1654106Sy.LIZ.getValue().booleanValue()) {
                if (this.hasMountedBeforeStart) {
                    C268930AZc.LIZJ("LiveAnchorShelfContextService", "has mounted before start, new path, wait until the toolbar im is received, stop load button");
                    function1.invoke("has mounted before start");
                    return;
                }
                C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SNOW_FLAKE);
                c1470080oFXLIZIZ.LJIILL();
                c1470080oFXLIZIZ.LJIILIIL("is_from_enter", true);
                C268930AZc.LIZJ("LiveAnchorShelfContextService", "no mount before start, new path, load button");
                function0.invoke();
                return;
            }
            C268930AZc.LIZJ("LiveAnchorShelfContextService", "no mount before start, old path, stop load button");
            function1.invoke("stamps is empty");
            return;
        }
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "receive enter im, stamp info is not null");
        if ((c0c2r.LIZLLL() != 0 && c0c2r.LIZLLL() != 1) || c0c2r.LJ() != 4) {
            return;
        }
        C1470080oFX c1470080oFXLIZIZ2 = C1473370oKq.LIZIZ(PerformanceScene.SNOW_FLAKE);
        c1470080oFXLIZIZ2.LJIILL();
        c1470080oFXLIZIZ2.LJIILIIL("is_from_enter", true);
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "the type of stamp info is mini app, start to request shelf info");
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILL();
        requestShelfInfo(new ALambdaS253S0300000_30((Function1) function1, (Function1<? super String, Unit>) this, (LiveAnchorShelfContextService) function0, (Function0<Unit>) 36), new ALambdaS914S0100000_30(function1, (Function1<? super C1463590o54, Unit>) 908));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v26, types: [T, com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo] */
    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService
    public void modifyShelf(ShelfInfo shelfInfo, final boolean z, final Function1<? super ShelfInfo, Unit> function1, final Function0<Unit> function0) throws JSONException {
        String appId;
        String str;
        String str2;
        ShelfMicroAppInfo shelfMicroAppInfoLIZ;
        ArrayList arrayList;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(shelfInfo, "shelfInfo");
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILL();
        if (z) {
            this.hasMountedBeforeStart = true;
            this.isMountedBeforeStart = true;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = shelfInfo;
        AbstractC1525340pgf abstractC1525340pgf = (AbstractC1525340pgf) getOpenPlatformContext().LIZIZ(C1465330o7s.class);
        ShelfMicroAppInfo shelfMicroAppInfo = shelfInfo.a;
        if (shelfMicroAppInfo == null || (str4 = shelfMicroAppInfo.d) == null) {
            appId = "";
        } else {
            appId = C1469650oEq.LIZ(str4);
        }
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (Intrinsics.areEqual(abstractC1525340pgf.b, appId)) {
            ShelfMicroAppInfo shelfMicroAppInfo2 = shelfInfo.a;
            if (shelfMicroAppInfo2 != null) {
                C1465330o7s c1465330o7s = (C1465330o7s) getOpenPlatformContext().LIZIZ(C1465330o7s.class);
                ShelfMicroAppInfo shelfMicroAppInfo3 = shelfInfo.a;
                if (shelfMicroAppInfo3 == null || (str3 = shelfMicroAppInfo3.d) == null) {
                    str3 = "";
                }
                shelfMicroAppInfoLIZ = ShelfMicroAppInfo.LIZ(shelfMicroAppInfo2, c1465330o7s.LJII(str3), 0, 55);
            } else {
                shelfMicroAppInfoLIZ = null;
            }
            List<ShelfCardInfo> list = shelfInfo.b;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (ShelfCardInfo shelfCardInfo : list) {
                    C1465330o7s c1465330o7s2 = (C1465330o7s) getOpenPlatformContext().LIZIZ(C1465330o7s.class);
                    String schema = shelfCardInfo.getSchema();
                    if (schema == null) {
                        schema = "";
                    }
                    arrayList.add(ShelfCardInfo.LJFF(shelfCardInfo, c1465330o7s2.LJII(schema), null, null, null, false, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -5, 7));
                }
            } else {
                arrayList = null;
            }
            objectRef.element = ShelfInfo.LIZ(shelfInfo, shelfMicroAppInfoLIZ, arrayList, false, null, null, null, 1048572);
        }
        ((AnchorShelfAppLogContextService) getOpenPlatformContext().LIZIZ(AnchorShelfAppLogContextService.class)).reportPageShelfSubmitAudit((ShelfInfo) objectRef.element);
        C268930AZc.LIZJ("LiveAnchorShelfContextService", "request shelf/modify begin");
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        ShelfApi shelfApi = (ShelfApi) C1474120oM3.LIZ().LIZ(ShelfApi.class);
        ShelfMicroAppInfo shelfMicroAppInfo4 = ((ShelfInfo) objectRef.element).a;
        if (shelfMicroAppInfo4 != null) {
            str = shelfMicroAppInfo4.a;
        } else {
            str = null;
        }
        long j = getOpenPlatformContext().f;
        long j2 = ((ShelfInfo) objectRef.element).c;
        long value = ((LiveAnchorLaunchContextService) getOpenPlatformContext().LIZIZ(LiveAnchorLaunchContextService.class)).getLaunchSource().getValue();
        ShelfInfo shelfInfo2 = (ShelfInfo) objectRef.element;
        ShelfMicroAppInfo shelfMicroAppInfo5 = shelfInfo2.a;
        if (shelfMicroAppInfo5 != null) {
            str2 = shelfMicroAppInfo5.d;
        } else {
            str2 = null;
        }
        List<ShelfCardInfo> listBuildCardInfoList = buildCardInfoList(shelfInfo2, z);
        ShelfInfo shelfInfo3 = (ShelfInfo) objectRef.element;
        int i = shelfInfo3.g;
        String str5 = shelfInfo3.r;
        String strBuildClientExtra = buildClientExtra();
        String str6 = ((ShelfInfo) objectRef.element).f6021t;
        if (str6 == null) {
            str6 = "bind";
        }
        Observable<C12M5<ModifyShelfResponse>> observableModifyShelf = shelfApi.modifyShelf(new ModifyShelfRequest(str, j, j2, value, str2, z, listBuildCardInfoList, i, str6, str5, strBuildClientExtra));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableModifyShelf.compose(new C945080aal()).doOnError(new C1469930oFI(null)).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C12M5<ModifyShelfResponse>, Unit>() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService.modifyShelf.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x005f  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C12M5<com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.ModifyShelfResponse> r12) {
                /*
                    r11 = this;
                    X.12M5 r12 = (X.C12M5) r12
                    java.lang.String r0 = "request shelf/modify success"
                    java.lang.String r2 = "LiveAnchorShelfContextService"
                    X.C268930AZc.LIZJ(r2, r0)
                    com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene r0 = com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene.SHELF_REQUEST
                    X.0oFX r4 = X.C1473370oKq.LIZIZ(r0)
                    r4.LIZIZ()
                    boolean r3 = r2
                    java.lang.String r1 = "anchor_request_source"
                    monitor-enter(r4)
                    android.os.Bundle r0 = r4.LIZJ     // Catch: java.lang.Throwable -> L7c
                    r0.putInt(r1, r3)     // Catch: java.lang.Throwable -> L7c
                    monitor-exit(r4)
                    DATA r0 = r12.LIZJ
                    com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.ModifyShelfResponse r0 = (com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.ModifyShelfResponse) r0
                    com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r3 = r0.LIZ()
                    r4 = 0
                    if (r3 == 0) goto L5f
                    kotlin.jvm.internal.Ref$ObjectRef<com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo> r0 = r3
                    T r0 = r0.element
                    com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r0 = (com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo) r0
                    boolean r6 = r0.q
                    java.lang.String r7 = r0.r
                    java.lang.String r8 = r0.s
                    java.lang.String r9 = r0.f6021t
                    r10 = 65535(0xffff, float:9.1834E-41)
                    r5 = r4
                    com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo r3 = com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo.LIZ(r3, r4, r5, r6, r7, r8, r9, r10)
                    if (r3 == 0) goto L5f
                    com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService r0 = r5
                    com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext r1 = r0.getOpenPlatformContext()
                    java.lang.Class<com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService> r0 = com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService.class
                    X.0o7w r1 = r1.LIZIZ(r0)
                    com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService r1 = (com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorShelfAppLogContextService) r1
                    boolean r0 = r2
                    r1.reportAddShelfPageSuccess(r0, r3)
                    com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService r2 = r5
                    kotlin.jvm.functions.Function1<com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo, kotlin.Unit> r1 = r6
                    boolean r0 = r2
                    r2.onModifyShelfSuccess(r3, r1, r0)
                L5c:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L5f:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "shelf/modify return null, logId: "
                    r1.append(r0)
                    java.lang.String r0 = r12.logId
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.C268930AZc.LIZIZ(r2, r0, r4)
                    kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r4
                    if (r0 == 0) goto L5c
                    r0.invoke()
                    goto L5c
                L7c:
                    r0 = move-exception
                    monitor-exit(r4)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.LiveAnchorShelfContextService.AnonymousClass2.invoke(java.lang.Object):java.lang.Object");
            }
        }, 405), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 909), 405));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }
}
