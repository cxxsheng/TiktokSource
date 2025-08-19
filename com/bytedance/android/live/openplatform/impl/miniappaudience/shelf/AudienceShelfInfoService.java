package com.bytedance.android.live.openplatform.impl.miniappaudience.shelf;

import X.AbstractC1461890o2K;
import X.AbstractC1465370o7w;
import X.C06KA;
import X.C0C2R;
import X.C1461940o2P;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C1469960oFL;
import X.C1470070oFW;
import X.C1470080oFX;
import X.C1470350oFy;
import X.C1470380oG1;
import X.C1470400oG3;
import X.C1470430oG6;
import X.C1470520oGF;
import X.C1471820oIL;
import X.C1471830oIM;
import X.C1471960oIZ;
import X.C1473370oKq;
import X.C1474120oM3;
import X.C1479750oV8;
import X.C1479760oV9;
import X.C1624460sGX;
import X.C1626160sJH;
import X.C1673506aA;
import X.C268930AZc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1478920oTn;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS37S1000000_22;
import android.os.SystemClock;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.base.utils.ImageLoader;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor.EntranceType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceLynxExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar.SnowToolbarContextService;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.MiniAppEntranceApi;
import com.bytedance.android.live.openplatform.impl.miniappcommon.api.response.GetShelfInfoResponse;
import com.bytedance.android.live.openplatform.impl.miniappcommon.monitor.MiniAppMonitor;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.ShelfInfoContextService;
import com.bytedance.android.live.room.api.messagewindow.state.CardAction;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarComponentCheckManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.model.BackendItem;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.ListIterator;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS31S0310000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceShelfInfoService extends ShelfInfoContextService {
    public final EnterRoomShelfInfoStateMachine a;
    public final AudienceShelfInfoService$enterRoomShelfInfoStateListener$1 b;
    public CompositeDisposable c;
    public ShelfInfo d;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        Lazy lazy = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJI(getOpenPlatformContext().c, NewToolbarButtonConstants.MiniApp.LJ);
        CompositeDisposable compositeDisposable = this.c;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    public final void LJI() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        this.d = null;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(null);
        }
        if (C1624460sGX.LIZJ(10)) {
            C1471820oIL c1471820oIL = ((AudienceLynxExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceLynxExplainCardContextService.class)).a;
            if (c1471820oIL != null) {
                C1626160sJH c1626160sJH = c1471820oIL.LIZ;
                c1626160sJH.getClass();
                RxBus.LIZJ().LIZ(new C1471830oIM(CardAction.HIDE, c1626160sJH));
                return;
            }
            return;
        }
        ((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).LJI(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService$enterRoomShelfInfoStateListener$1] */
    public AudienceShelfInfoService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new EnterRoomShelfInfoStateMachine(openPlatformContext);
        this.b = new InterfaceC1478920oTn() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService$enterRoomShelfInfoStateListener$1
            @Override // X.InterfaceC1478920oTn
            public final void LIZIZ() {
                ILiveRoomBackendUtils liveRoomBackendUtils;
                boolean z;
                final AudienceShelfInfoService audienceShelfInfoService = this.LIZ;
                final long j = audienceShelfInfoService.getOpenPlatformContext().f;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start get shelf info from backend, room id: ");
                sb.append(j);
                C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb));
                C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILL();
                final long jUptimeMillis = SystemClock.uptimeMillis();
                audienceShelfInfoService.getOpenPlatformContext().LIZIZ(C1470070oFW.class);
                C1470070oFW.LJIIIIZZ(1, j, 0L, 0L, "begin", "");
                ((C1471960oIZ) audienceShelfInfoService.getOpenPlatformContext().LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf).LJFF.transition(C1479750oV8.LIZ, null);
                audienceShelfInfoService.c = new CompositeDisposable();
                IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
                if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                    long j2 = audienceShelfInfoService.getOpenPlatformContext().f;
                    ALambdaS861S0100000_30 aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(audienceShelfInfoService, 625);
                    Function2<Long, String, Unit> function2 = new Function2<Long, String, Unit>() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService$doSubscribeBackendData$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Long l, String str) {
                            long jLongValue = l.longValue();
                            String str2 = str;
                            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("get shelf info from backend fail, roomId: ");
                            sb2.append(j);
                            sb2.append(", duration: ");
                            sb2.append(jUptimeMillis2);
                            sb2.append(", error code: ");
                            sb2.append(jLongValue);
                            sb2.append(", msg: ");
                            sb2.append(str2);
                            C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb2));
                            audienceShelfInfoService.getOpenPlatformContext().LIZIZ(C1470070oFW.class);
                            C1470070oFW.LJIIIIZZ(3, j, jLongValue, jUptimeMillis2, "fail", str2);
                            return Unit.INSTANCE;
                        }
                    };
                    Function3<GetShelfInfoResponse, BackendGeneratedData, BackendItem, Unit> function3 = new Function3<GetShelfInfoResponse, BackendGeneratedData, BackendItem, Unit>() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService$doSubscribeBackendData$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(3);
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(GetShelfInfoResponse getShelfInfoResponse, BackendGeneratedData backendGeneratedData, BackendItem backendItem) {
                            String str;
                            GetShelfInfoResponse getShelfInfoResponse2 = getShelfInfoResponse;
                            BackendGeneratedData backendGeneratedData2 = backendGeneratedData;
                            BackendItem backendItem2 = backendItem;
                            CompositeDisposable compositeDisposable = audienceShelfInfoService.c;
                            if (compositeDisposable != null) {
                                compositeDisposable.dispose();
                            }
                            if (getShelfInfoResponse2 != null) {
                                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                                if (backendGeneratedData2 != null) {
                                    str = backendGeneratedData2.logId;
                                } else {
                                    str = null;
                                }
                                if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(str) || str == null) {
                                    if (backendItem2 != null) {
                                        str = backendItem2.logId;
                                    } else {
                                        str = null;
                                    }
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("get shelf info from backend success, logId: ");
                                sb2.append(str);
                                sb2.append(", roomId: ");
                                sb2.append(j);
                                sb2.append(", duration ");
                                sb2.append(jUptimeMillis2);
                                C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb2));
                                C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST);
                                c1470080oFXLIZIZ.LJIIL(null, "audience_backend_end");
                                c1470080oFXLIZIZ.LJIILIIL("audience_is_backend_sucess", true);
                                audienceShelfInfoService.getOpenPlatformContext().LIZIZ(C1470070oFW.class);
                                C1470070oFW.LJIIIIZZ(2, j, 0L, jUptimeMillis2, "success", "");
                                EnterRoomShelfInfoStateMachine enterRoomShelfInfoStateMachine = audienceShelfInfoService.a;
                                enterRoomShelfInfoStateMachine.getClass();
                                enterRoomShelfInfoStateMachine.LIZIZ.transition(new C1470380oG1(getShelfInfoResponse2), null);
                            } else {
                                audienceShelfInfoService.a.LIZIZ.transition(C1470400oG3.LIZ, null);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    CompositeDisposable compositeDisposable = audienceShelfInfoService.c;
                    C06KA c06ka = C06KA.LIZ;
                    if (c06ka.getValue().LIZJ() != 1 && !c06ka.getValue().LJ()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, j2, null, GetShelfInfoResponse.class, aLambdaS861S0100000_30, function2, function3, null, null, compositeDisposable, false, z, false, 2754, null);
                }
            }

            @Override // X.InterfaceC1478920oTn
            public final void LIZJ(GetShelfInfoResponse response) {
                ShelfInfo shelfInfo;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.b && (shelfInfo = response.a) != null) {
                    AudienceShelfInfoService audienceShelfInfoService = this.LIZ;
                    audienceShelfInfoService.LJIIL(shelfInfo);
                    audienceShelfInfoService.LJIIJJI(audienceShelfInfoService.d, shelfInfo, false);
                }
            }

            @Override // X.InterfaceC1478920oTn
            public final void LIZ(C1470350oFy toolbarData, boolean z) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
                Object obj = null;
                if (z) {
                    C268930AZc.LIZJ("AudienceShelfInfoService", "get shelf info fallback to request ");
                    C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST);
                    c1470080oFXLIZIZ.LJIIL(null, "audience_backend_end");
                    c1470080oFXLIZIZ.LJIILIIL("audience_is_backend_sucess", false);
                } else {
                    C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIILL();
                }
                AudienceShelfInfoService audienceShelfInfoService = this.LIZ;
                ToolbarMatchInterface toolbarMatchInterface = toolbarData.LIZ;
                Function0<Unit> function0 = toolbarData.LIZIZ;
                Function1<String, Unit> function1 = toolbarData.LIZJ;
                audienceShelfInfoService.getClass();
                try {
                    objCreateFailure = (List) GsonHelper.get().fromJson(toolbarMatchInterface.getComponentExtra(), new TypeToken<List<? extends C0C2R>>() { // from class: X.0oG0
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.she.aud33", "gshe2ifreoen", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                List listEmptyList = (List) obj;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                C0C2R c0c2r = (C0C2R) CollectionsKt___CollectionsKt.lastOrNull(listEmptyList);
                if (c0c2r != null) {
                    if (c0c2r.LJ() == 4) {
                        if (c0c2r.LIZLLL() != 0 && c0c2r.LIZLLL() != 1) {
                            if (c0c2r.LIZLLL() == 3) {
                                MiniAppMonitor.LIZ(MiniAppMonitor.ExceptionType.Room, "room is punished");
                                function1.invoke("room is punished");
                                return;
                            }
                            return;
                        }
                        audienceShelfInfoService.LJII(false, function0, function1);
                        return;
                    }
                    return;
                }
                MiniAppMonitor.LIZ(MiniAppMonitor.ExceptionType.Room, "room stamp is empty");
                function1.invoke("room stamp is empty");
            }

            @Override // X.InterfaceC1478920oTn
            public final void LIZLLL(C1470350oFy toolbarData, GetShelfInfoResponse response, boolean z) {
                Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
                Intrinsics.checkNotNullParameter(response, "response");
                AudienceShelfInfoService audienceShelfInfoService = this.LIZ;
                audienceShelfInfoService.LJIIIZ(false, response, new ALambdaS54S0210000_30(z, audienceShelfInfoService, toolbarData, 16), toolbarData.LIZJ);
            }
        };
    }

    public final void LJIIL(ShelfInfo shelfInfo) {
        ShelfInfo value;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk12.getValue();
        } else {
            value = null;
        }
        this.d = value;
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ2.Zk1()) != null) {
            interfaceC1162704ZyZk1.setValue(shelfInfo);
        }
    }

    public final void LJIIIIZZ(String str, JSONObject jSONObject) {
        ((C1471960oIZ) getOpenPlatformContext().LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf).LIZ(str, jSONObject);
    }

    public final void LJIIJ(int i, long j) {
        String str;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ShelfMicroAppInfo shelfMicroAppInfo;
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        MiniAppEntranceApi miniAppEntranceApi = (MiniAppEntranceApi) C1474120oM3.LIZ().LIZ(MiniAppEntranceApi.class);
        long j2 = getOpenPlatformContext().f;
        AbstractC1461890o2K.d.getClass();
        ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
        if (shelfInfoLIZIZ == null || (shelfMicroAppInfo = shelfInfoLIZIZ.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
            currentUserIdStr = "0";
        }
        Disposable disposableSubscribe = miniAppEntranceApi.visitShelf(j2, str, j, i, jCurrentTimeMillis, currentUserIdStr).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(222), 414), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(223), 414));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        autoDispose(disposableSubscribe);
    }

    public final void LJII(boolean z, Function0<Unit> function0, Function1<? super String, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request shelf/info, isFromIm: ");
        sb.append(z);
        C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb));
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_REQUEST).LJIIL(null, "audience_request_start");
        ((C1471960oIZ) getOpenPlatformContext().LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf).LJFF.transition(C1479750oV8.LIZ, null);
        requestShelfInfo(new ALambdaS31S0310000_30(this, (AudienceShelfInfoService) z, (boolean) function1, (Function1<? super String, Unit>) function0, (Function0<Unit>) 0), new ALambdaS503S0200000_30(this, (AudienceShelfInfoService) function1, (Function1<? super String, Unit>) 101));
    }

    public final void LJIIJJI(ShelfInfo shelfInfo, ShelfInfo shelfInfo2, boolean z) {
        boolean z2;
        List<String> urls;
        C1470520oGF c1470520oGFLIZ = C1470430oG6.LIZ(shelfInfo);
        C1470520oGF c1470520oGFLIZ2 = C1470430oG6.LIZ(shelfInfo2);
        if ((C1469960oFL.LIZJ(shelfInfo) && !C1469960oFL.LIZJ(shelfInfo2)) || (!C1469960oFL.LIZJ(shelfInfo) && C1469960oFL.LIZJ(shelfInfo2))) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = null;
        if (z2 && ((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).b && Intrinsics.areEqual(c1470520oGFLIZ, c1470520oGFLIZ2)) {
            ((AudienceMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShow(MapsKt__MapsKt.emptyMap());
        }
        if (c1470520oGFLIZ2 != null) {
            if (!Intrinsics.areEqual(c1470520oGFLIZ2, c1470520oGFLIZ)) {
                if (!z && !C06KA.LIZ.getValue().LIZLLL()) {
                    ImageLoader.LIZLLL(c1470520oGFLIZ2.LJII);
                    ImageLoader.LIZLLL(c1470520oGFLIZ2.LIZLLL);
                    ImageModel imageModel = c1470520oGFLIZ2.LJ;
                    if (imageModel != null && (urls = imageModel.getUrls()) != null) {
                        str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
                    }
                    ImageLoader.LIZLLL(str);
                }
                AudienceExplainCardContextService.LJIIIZ((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class), shelfInfo2, !z, false, 4);
                return;
            }
            C268930AZc.LIZJ("AudienceShelfInfoService", "explain card info is not changed");
            return;
        }
        ((AudienceExplainCardContextService) getOpenPlatformContext().LIZIZ(AudienceExplainCardContextService.class)).LJI(false);
    }

    public final void LJIIIZ(boolean z, GetShelfInfoResponse getShelfInfoResponse, Function1<? super ShelfInfo, Unit> function1, Function1<? super String, Unit> function12) {
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request shelf/info/ success on enter room, curr time: ");
            sb.append(SystemClock.uptimeMillis());
            C268930AZc.LIZJ("Perf", StringBuilderCache.release(sb));
        }
        ShelfInfo shelfInfo = getShelfInfoResponse.a;
        if (getShelfInfoResponse.b) {
            LJIIIIZZ("entrance disable", null);
            if (function12 != null) {
                function12.invoke("entrance disable");
                return;
            }
            return;
        }
        if (shelfInfo == null) {
            LJIIIIZZ("request shelf/info is empty", null);
            if (function12 == null) {
                return;
            }
            function12.invoke("request shelf/info is empty");
            return;
        }
        long j = shelfInfo.e;
        if (j != 1 && j != 2) {
            if (function12 == null) {
                return;
            }
            function12.invoke("shelf is hide");
            return;
        }
        function1.invoke(shelfInfo);
    }

    public final void LJIILIIL(ShelfInfo shelfInfo, ShelfInfo shelfInfo2, boolean z, Function0<Unit> function0) {
        ShelfCardInfo shelfCardInfoPrevious;
        ShelfCardInfo shelfCardInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        List<ShelfCardInfo> list2;
        if ((C1469960oFL.LIZJ(shelfInfo) && !C1469960oFL.LIZJ(shelfInfo2)) || (!C1469960oFL.LIZJ(shelfInfo) && C1469960oFL.LIZJ(shelfInfo2))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("coexist status changed, has coexist component: ");
            sb.append(C1469960oFL.LIZJ(shelfInfo2));
            C268930AZc.LIZJ("AudienceShelfInfoService", StringBuilderCache.release(sb));
            if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.OPEN_PLATFORM_MINI_APP)) {
                ((SnowToolbarContextService) getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class)).LJIILIIL();
            }
        }
        if (!z || shelfInfo2.e == 1) {
            C1470080oFX c1470080oFXLIZIZ = C1473370oKq.LIZIZ(PerformanceScene.SNOW_FLAKE);
            c1470080oFXLIZIZ.LJIILL();
            c1470080oFXLIZIZ.LJIILIIL("is_from_enter", !z);
            ((C1471960oIZ) getOpenPlatformContext().LIZIZ(C1471960oIZ.class)).LJI(EntranceType.Shelf).LJFF.transition(C1479760oV9.LIZ, null);
        }
        AbstractC1465370o7w abstractC1465370o7wLIZIZ = getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
        C268930AZc.LIZJ("SnowToolbarContextService", "show snow flake");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (list2 = value2.b) != null) {
            ListIterator<ShelfCardInfo> listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    shelfCardInfoPrevious = listIterator.previous();
                    if (shelfCardInfoPrevious.getStatus() == 1) {
                        break;
                    }
                } else {
                    shelfCardInfoPrevious = null;
                    break;
                }
            }
        } else {
            shelfCardInfoPrevious = null;
        }
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
        if (c1469760oF1LIZ2 != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ2.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null) {
            shelfCardInfo = list.get(0);
        } else {
            shelfCardInfo = null;
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS37S1000000_22(((AudienceLaunchContextService) abstractC1465370o7wLIZIZ.getOpenPlatformContext().LIZIZ(AudienceLaunchContextService.class)).getLaunchSchema(MountedMiniAppSource.ExplainCard), 0)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        KtExtensionKt.LJFF(observableSubscribeOn, null);
        if (!Intrinsics.areEqual(shelfCardInfoPrevious, shelfCardInfo) && shelfCardInfo != null) {
            Observable observableSubscribeOn2 = Observable.create(new AOSubscribeS37S1000000_22(((AudienceLaunchContextService) abstractC1465370o7wLIZIZ.getOpenPlatformContext().LIZIZ(AudienceLaunchContextService.class)).getLaunchSchema(shelfCardInfo), 1)).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn2, "subscribeOn(...)");
            KtExtensionKt.LJFF(observableSubscribeOn2, null);
        }
        if (function0 != null) {
            function0.invoke();
        }
    }
}
