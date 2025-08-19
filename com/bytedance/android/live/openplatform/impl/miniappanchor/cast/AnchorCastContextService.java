package com.bytedance.android.live.openplatform.impl.miniappanchor.cast;

import X.AbstractC1468530oD2;
import X.AbstractC1468660oDF;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1467170oAq;
import X.C1467180oAr;
import X.C1468370oCm;
import X.C1468540oD3;
import X.C1468580oD7;
import X.C1468590oD8;
import X.C1606010rmm;
import X.C1631590sS2;
import X.C268930AZc;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462230o2s;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS87S1100000_22;
import android.os.Bundle;
import android.util.Log;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.model.LinkScreenCastType;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.miniappanchor.cast.AnchorCastContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.cast.strategy.LiveCastEventHelper;
import com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.depend.livead.ILiveMiniAppService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnchorCastContextService extends AbstractC1468530oD2 {
    public static final /* synthetic */ int e = 0;
    public Disposable b;
    public C1467180oAr c;
    public C1467170oAq d;

    public final synchronized AbstractC1468660oDF LJII() {
        return LJIIJ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
    }

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        this.a = null;
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        synchronized (this) {
            this.c = null;
            this.d = null;
        }
    }

    public static void LJI() {
        String str;
        InterfaceC1462230o2s interfaceC1462230o2s;
        InterfaceC1462230o2s interfaceC1462230o2s2;
        synchronized (C1468590oD8.class) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearSwitchingState lock:");
            sb.append(C1468590oD8.LIZJ);
            sb.append(" lockId:");
            C1468540oD3 c1468540oD3 = C1468590oD8.LIZJ;
            if (c1468540oD3 != null) {
                str = c1468540oD3.LIZ;
            } else {
                str = null;
            }
            sb.append(str);
            C268930AZc.LIZJ("LiveCastSwitcher", StringBuilderCache.release(sb));
            C1468540oD3 c1468540oD32 = C1468590oD8.LIZJ;
            if (c1468540oD32 != null && (interfaceC1462230o2s2 = c1468540oD32.LIZIZ) != null) {
                interfaceC1462230o2s2.LIZ();
            }
            C1468540oD3 c1468540oD33 = C1468590oD8.LIZJ;
            if (c1468540oD33 != null && (interfaceC1462230o2s = c1468540oD33.LIZJ) != null) {
                interfaceC1462230o2s.LIZ();
            }
            C1468590oD8.LIZJ = null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorCastContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0oAr] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0oAq] */
    public final synchronized AbstractC1468660oDF LJIIJ(int i) {
        if (i == 0) {
            C1467170oAq c1467170oAq = this.d;
            C1467170oAq c1467170oAq2 = c1467170oAq;
            if (c1467170oAq == null) {
                final OpenPlatformContext openPlatformContext = getOpenPlatformContext();
                ?? r1 = new AbstractC1468660oDF(openPlatformContext) { // from class: X.0oAq
                    public static final /* synthetic */ int LIZIZ = 0;

                    @Override // X.AbstractC1468660oDF
                    public final boolean LIZ() {
                        return ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).isCasting();
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LJI() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sendLiveCastError errMsg:");
                        sb.append("");
                        C268930AZc.LIZJ("SingleCastStrategy", StringBuilderCache.release(sb));
                        ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).stopCast(0);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(openPlatformContext);
                        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LJFF(LinkScreenCastType castType, String appId) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(castType, "castType");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("resumeLiveCast appId:");
                        sb.append(appId);
                        C268930AZc.LIZJ("SingleCastStrategy", StringBuilderCache.release(sb));
                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0mpC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).resumeCast(0);
                            }
                        });
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LIZIZ(String appId, String appName, boolean z) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(appName, "appName");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("logLiveCastButtonClick appId:");
                        sb.append(appId);
                        sb.append(" cancel:");
                        sb.append(z);
                        C268930AZc.LIZ("SingleCastStrategy", StringBuilderCache.release(sb));
                        if (z) {
                            LiveCastEventHelper.LIZIZ(this.LIZ, LiveCastEventHelper.CastScene.SINGLE);
                        }
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LJIIIIZZ(LinkScreenCastType castType, String appId, boolean z) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(castType, "castType");
                        C268930AZc.LIZJ("SingleCastStrategy", "request stopLiveCast");
                        ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).stopCast(0);
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LIZJ(String appId, String appName, boolean z) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(appName, "appName");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("logLiveCastButtonShow appId:");
                        sb.append(appId);
                        sb.append(" cancel:");
                        sb.append(z);
                        C268930AZc.LIZ("SingleCastStrategy", StringBuilderCache.release(sb));
                        if (!z) {
                            OpenPlatformContext openPlatformContext2 = this.LIZ;
                            LiveCastEventHelper.CastScene castScene = LiveCastEventHelper.CastScene.SINGLE;
                            Intrinsics.checkNotNullParameter(openPlatformContext2, "openPlatformContext");
                            Intrinsics.checkNotNullParameter(castScene, "castScene");
                            LiveCastEventHelper.LIZJ("livesdk_anchor_screenprojection_to_liveroom_button_show", LiveCastEventHelper.LIZ(openPlatformContext2, castScene));
                        }
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LIZLLL(String appId, String appName, String action) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(appName, "appName");
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (Intrinsics.areEqual(action, "start_cast_btn_click")) {
                            OpenPlatformContext openPlatformContext2 = this.LIZ;
                            LiveCastEventHelper.CastScene castScene = LiveCastEventHelper.CastScene.SINGLE;
                            Intrinsics.checkNotNullParameter(openPlatformContext2, "openPlatformContext");
                            Intrinsics.checkNotNullParameter(castScene, "castScene");
                            LiveCastEventHelper.LIZJ("livesdk_anchor_screenprojection_start_button_click", LiveCastEventHelper.LIZ(openPlatformContext2, castScene));
                            return;
                        }
                        if (!Intrinsics.areEqual(action, "cancel_cast_btn_click")) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("logLiveCastDialogAction appId:");
                        sb.append(appId);
                        sb.append(" action:");
                        sb.append(action);
                        C268930AZc.LIZ("SingleCastStrategy", StringBuilderCache.release(sb));
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LJ(LinkScreenCastType castType, String appId, String str) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(castType, "castType");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("pauseLiveCast appId:");
                        sb.append(appId);
                        C268930AZc.LIZJ("SingleCastStrategy", StringBuilderCache.release(sb));
                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0mpD
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).minimizeCast();
                            }
                        });
                        if (str != null) {
                            if (StringsKt__StringsJVMKt.startsWith$default(str, "capsule_btn", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str, "api-exitMiniProgram", false, 2, null)) {
                                OpenPlatformContext openPlatformContext2 = this.LIZ;
                                LiveCastEventHelper.CastScene castScene = LiveCastEventHelper.CastScene.SINGLE;
                                Intrinsics.checkNotNullParameter(openPlatformContext2, "openPlatformContext");
                                Intrinsics.checkNotNullParameter(castScene, "castScene");
                                LiveCastEventHelper.LIZJ("livesdk_anchor_screenprojection_cancel_button_click", LiveCastEventHelper.LIZ(openPlatformContext2, castScene));
                            }
                        }
                    }

                    @Override // X.AbstractC1468660oDF
                    public final void LJII(final String appId, final int i2, final int i3, LinkScreenCastType castType, boolean z) {
                        Intrinsics.checkNotNullParameter(appId, "appId");
                        Intrinsics.checkNotNullParameter(castType, "castType");
                        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0oAp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str;
                                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                                ShelfInfo value;
                                ShelfMicroAppInfo shelfMicroAppInfo;
                                ImageModel imageModel;
                                List<String> urls;
                                C268930AZc.LIZJ("SingleCastStrategy", "request startLiveCast");
                                C639220OvV c639220OvV = new C639220OvV();
                                String str2 = appId;
                                int i4 = i2;
                                int i5 = i3;
                                final C1467170oAq c1467170oAq3 = this;
                                c639220OvV.LIZ = 2;
                                c639220OvV.LIZJ = str2;
                                c639220OvV.LJII = i4;
                                c639220OvV.LJI = i5;
                                c639220OvV.LJIIIIZZ = c1467170oAq3.LIZ.b;
                                C1462200o2p.o.getClass();
                                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                                if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null && (imageModel = shelfMicroAppInfo.c) != null && (urls = imageModel.getUrls()) != null) {
                                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
                                } else {
                                    str = null;
                                }
                                c639220OvV.LJIIJJI = str;
                                c639220OvV.LJIIIZ = new InterfaceC639290Ovc() { // from class: X.0oCD
                                    @Override // X.InterfaceC639290Ovc
                                    public final void LIZLLL(String str3) {
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void onFrameAvailable(int i6, int i7, int i8, long j) {
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void LIZIZ() {
                                        C268930AZc.LIZJ("SingleCastStrategy", "onStartCast");
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void LJFF() {
                                        C268930AZc.LIZJ("SingleCastStrategy", "onResumeCast");
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void LJI() {
                                        C268930AZc.LIZJ("SingleCastStrategy", "onMinimizeCast");
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void LIZJ() {
                                        C268930AZc.LIZJ("SingleCastStrategy", "onBackCast");
                                        ((LiveAnchorLaunchContextService) c1467170oAq3.LIZ.LIZIZ(LiveAnchorLaunchContextService.class)).openLiveCastingMiniApp();
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void LJ() {
                                        C268930AZc.LIZJ("SingleCastStrategy", "onStopCast");
                                        c1467170oAq3.LIZ.LIZIZ(AnchorCastContextService.class);
                                        AnchorCastContextService.LJIIIZ(null, true, false);
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void LIZ(IInputVideoStream stream) {
                                        Intrinsics.checkNotNullParameter(stream, "stream");
                                    }

                                    @Override // X.InterfaceC639290Ovc
                                    public final void setSurface(Surface surface) {
                                        boolean z2;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("onSurface available: ");
                                        sb.append(surface);
                                        C268930AZc.LIZJ("SingleCastStrategy", StringBuilderCache.release(sb));
                                        AnchorCastContextService anchorCastContextService = (AnchorCastContextService) c1467170oAq3.LIZ.LIZIZ(AnchorCastContextService.class);
                                        if (surface != null) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        anchorCastContextService.LJIIIIZZ(surface, z2);
                                    }
                                };
                                ((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startCast(c639220OvV);
                            }
                        });
                    }
                };
                this.d = r1;
                c1467170oAq2 = r1;
            }
            return c1467170oAq2;
        }
        C1467180oAr c1467180oAr = this.c;
        C1467180oAr c1467180oAr2 = c1467180oAr;
        if (c1467180oAr == null) {
            final OpenPlatformContext openPlatformContext2 = getOpenPlatformContext();
            ?? r12 = new AbstractC1468660oDF(openPlatformContext2) { // from class: X.0oAr
                @Override // X.AbstractC1468660oDF
                public final boolean LIZ() {
                    return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting();
                }

                @Override // X.AbstractC1468660oDF
                public final void LJI() {
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramFrameErr();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(openPlatformContext2);
                    Intrinsics.checkNotNullParameter(openPlatformContext2, "openPlatformContext");
                }

                @Override // X.AbstractC1468660oDF
                public final void LJFF(LinkScreenCastType castType, String appId) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(castType, "castType");
                    GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0ZMU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramShow();
                        }
                    });
                }

                @Override // X.AbstractC1468660oDF
                public final void LIZIZ(String appId, String appName, boolean z) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(appName, "appName");
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).logMiniAppShareIconClick(appId, appName, z);
                    if (z) {
                        LiveCastEventHelper.LIZIZ(this.LIZ, LiveCastEventHelper.CastScene.MULTI);
                    }
                }

                @Override // X.AbstractC1468660oDF
                public final void LJ(LinkScreenCastType castType, String appId, final String str) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(castType, "castType");
                    GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0oAt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str2;
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).onProgramHide();
                            String str3 = str;
                            if ((str3 != null && StringsKt__StringsJVMKt.startsWith$default(str3, "capsule_btn", false, 2, null)) || ((str2 = str) != null && StringsKt__StringsJVMKt.startsWith$default(str2, "api-exitMiniProgram", false, 2, null))) {
                                OpenPlatformContext openPlatformContext3 = this.LIZ;
                                LiveCastEventHelper.CastScene castScene = LiveCastEventHelper.CastScene.MULTI;
                                Intrinsics.checkNotNullParameter(openPlatformContext3, "openPlatformContext");
                                Intrinsics.checkNotNullParameter(castScene, "castScene");
                                LiveCastEventHelper.LIZJ("livesdk_anchor_screenprojection_cancel_button_click", LiveCastEventHelper.LIZ(openPlatformContext3, castScene));
                            }
                        }
                    });
                }

                @Override // X.AbstractC1468660oDF
                public final void LJIIIIZZ(LinkScreenCastType castType, String appId, boolean z) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(castType, "castType");
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).stopLinkCast(LinkScreenCastType.CAST_TYPE_MINI_APP, appId, z);
                }

                @Override // X.AbstractC1468660oDF
                public final void LIZJ(String appId, String appName, boolean z) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(appName, "appName");
                    ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).logMiniAppShareIconShow(appId, appName, z);
                    if (!z) {
                        OpenPlatformContext openPlatformContext3 = this.LIZ;
                        LiveCastEventHelper.CastScene castScene = LiveCastEventHelper.CastScene.MULTI;
                        Intrinsics.checkNotNullParameter(openPlatformContext3, "openPlatformContext");
                        Intrinsics.checkNotNullParameter(castScene, "castScene");
                        LiveCastEventHelper.LIZJ("livesdk_anchor_screenprojection_to_liveroom_button_show", LiveCastEventHelper.LIZ(openPlatformContext3, castScene));
                    }
                }

                @Override // X.AbstractC1468660oDF
                public final void LIZLLL(String appId, String appName, String action) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(appName, "appName");
                    Intrinsics.checkNotNullParameter(action, "action");
                    if (Intrinsics.areEqual(action, "start_cast_btn_click")) {
                        OpenPlatformContext openPlatformContext3 = this.LIZ;
                        LiveCastEventHelper.CastScene castScene = LiveCastEventHelper.CastScene.MULTI;
                        Intrinsics.checkNotNullParameter(openPlatformContext3, "openPlatformContext");
                        Intrinsics.checkNotNullParameter(castScene, "castScene");
                        LiveCastEventHelper.LIZJ("livesdk_anchor_screenprojection_start_button_click", LiveCastEventHelper.LIZ(openPlatformContext3, castScene));
                        return;
                    }
                    Intrinsics.areEqual(action, "cancel_cast_btn_click");
                }

                @Override // X.AbstractC1468660oDF
                public final void LJII(final String appId, final int i2, final int i3, LinkScreenCastType castType, final boolean z) {
                    Intrinsics.checkNotNullParameter(appId, "appId");
                    Intrinsics.checkNotNullParameter(castType, "castType");
                    GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0oAs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str;
                            InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                            ShelfInfo value;
                            ShelfMicroAppInfo shelfMicroAppInfo;
                            ImageModel imageModel;
                            List<String> urls;
                            IInteractService iInteractService = (IInteractService) ServiceManager.LJIIJ(IInteractService.class);
                            LinkScreenCastType linkScreenCastType = LinkScreenCastType.CAST_TYPE_MINI_APP;
                            String str2 = appId;
                            int i4 = i2;
                            int i5 = i3;
                            C1462200o2p.o.getClass();
                            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                            if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (shelfMicroAppInfo = value.a) != null && (imageModel = shelfMicroAppInfo.c) != null && (urls = imageModel.getUrls()) != null) {
                                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
                            } else {
                                str = null;
                            }
                            iInteractService.startLinkCast(linkScreenCastType, str2, i4, i5, null, str, z);
                        }
                    });
                }
            };
            this.c = r12;
            c1467180oAr2 = r12;
        }
        return c1467180oAr2;
    }

    public final void LJIIJJI(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        this.a = new C1468580oD7(appId, "", MapsKt__MapsKt.emptyMap());
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 860), 382), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(87), 382), new Action() { // from class: X.0oD6
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    public final void LJIIIIZZ(Surface surface, boolean z) {
        String str;
        String str2;
        InterfaceC1462230o2s interfaceC1462230o2s;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyMiniAppStartLinkCastResult stack trace:");
        sb.append(Log.getStackTraceString(new Throwable()));
        C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb));
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
            str = "";
        }
        AbstractC1468660oDF abstractC1468660oDFLJII = LJII();
        synchronized (C1468590oD8.class) {
            if (C1468590oD8.LIZJ == null) {
                IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
                Bundle bundle = new Bundle();
                bundle.putBoolean("key_is_success", z);
                if (surface != null) {
                    bundle.putParcelable("key_surface", surface);
                }
                if (!z) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "start liveCast error");
                    bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(str, "command_live_cast_start", bundle);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("shouldCustomerStartResult success:");
            sb2.append(z);
            sb2.append(" surface:");
            sb2.append(surface);
            sb2.append(" lockId:");
            C1468540oD3 c1468540oD3 = C1468590oD8.LIZJ;
            if (c1468540oD3 != null) {
                str2 = c1468540oD3.LIZ;
            } else {
                str2 = null;
            }
            sb2.append(str2);
            C268930AZc.LIZJ("LiveCastSwitcher", StringBuilderCache.release(sb2));
            C1468540oD3 c1468540oD32 = C1468590oD8.LIZJ;
            if (c1468540oD32 != null && (interfaceC1462230o2s = c1468540oD32.LIZJ) != null) {
                interfaceC1462230o2s.LIZ();
            }
            Observable observableSubscribeOn = Observable.create(new AOSubscribeS87S1100000_22(surface, str, 3)).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            KtExtensionKt.LJFF(observableSubscribeOn, null);
            ILiveMiniAppService iLiveMiniAppService = (ILiveMiniAppService) ServiceManager.getService(ILiveMiniAppService.class);
            if (iLiveMiniAppService == null || !iLiveMiniAppService.getMiniAppActivityState()) {
                abstractC1468660oDFLJII.LJ(LinkScreenCastType.CAST_TYPE_MINI_APP, str, "liveRoom switched");
            }
            C1468590oD8.LIZJ = null;
            C268930AZc.LIZJ("AnchorCastContextService", "LiveCastSwitcher customer start result");
        }
    }

    public final void LJIIL(LinkScreenCastType castType, String appId, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(castType, "castType");
        if (C1468590oD8.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live cast switching source:");
            sb.append(str);
            C1468370oCm.LIZIZ(appId, StringBuilderCache.release(sb));
            ToastUtil.centerToast("直播间切换中，请勿手动关闭投屏");
            return;
        }
        AbstractC1468660oDF abstractC1468660oDFLJII = LJII();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("stopLiveCast by Strategy:");
        sb2.append(abstractC1468660oDFLJII);
        sb2.append(" source:");
        sb2.append(str);
        C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb2));
        abstractC1468660oDFLJII.LJIIIIZZ(castType, appId, false);
    }

    public static void LJIIIZ(JSONObject jSONObject, boolean z, boolean z2) {
        InterfaceC1462230o2s interfaceC1462230o2s;
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyMiniAppStopLinkCastResult success:");
        sb.append(z);
        sb.append(" clearSwitchingLock:");
        sb.append(z2);
        sb.append(" param:");
        sb.append(jSONObject);
        C268930AZc.LIZJ("AnchorCastContextService", StringBuilderCache.release(sb));
        if (z2) {
            LJI();
        }
        synchronized (C1468590oD8.class) {
            String str2 = null;
            if (C1468590oD8.LIZJ == null) {
                C268930AZc.LIZJ("AnchorCastContextService", "dispatch MiniApp cast stop result");
                IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
                C1462200o2p.o.getClass();
                C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                    str = "";
                }
                Bundle bundle = new Bundle();
                bundle.putBoolean("key_is_success", z);
                if (jSONObject != null) {
                    bundle.putString("key_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                iHostLiveOpenPlatformLJIJJ.dispatchStaticCommand(str, "command_live_cast_stop", bundle);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CustomerStopResult success:");
            sb2.append(z);
            sb2.append(" extra:");
            sb2.append(jSONObject);
            sb2.append(" lockId:");
            C1468540oD3 c1468540oD3 = C1468590oD8.LIZJ;
            if (c1468540oD3 != null) {
                str2 = c1468540oD3.LIZ;
            }
            sb2.append(str2);
            C268930AZc.LIZJ("LiveCastSwitcher", StringBuilderCache.release(sb2));
            C1468540oD3 c1468540oD32 = C1468590oD8.LIZJ;
            if (c1468540oD32 != null && (interfaceC1462230o2s = c1468540oD32.LIZIZ) != null) {
                if (jSONObject != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                interfaceC1462230o2s.LIZ();
            }
            C268930AZc.LIZJ("AnchorCastContextService", "LiveCastSwitcher customer stop result");
        }
    }
}
