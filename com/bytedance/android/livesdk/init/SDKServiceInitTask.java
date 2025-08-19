package com.bytedance.android.livesdk.init;

import X.C1482060oYr;
import X.C1486070ofK;
import X.C1GJY;
import X.C937400aON;
import X.InterfaceC1486080ofL;
import X.InterfaceC302240BmF;
import X.InterfaceC500720Jdb;
import X.InterfaceC937410aOO;
import Y.AConsumerS197S0000000_50;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.IInnerSDKCore;
import com.bytedance.android.live.core.InnerSDKCore;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.monitor.LiveColdStartMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.provideservices.LiveServiceApiImpl;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.utility.Logger;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Task(businessInfo = "WTO_SDKServiceInitTask", value = 32)
/* loaded from: classes47.dex */
public class SDKServiceInitTask extends AbsTask {
    public InterfaceC1486080ofL mHostService;

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public int getTaskId() {
        return 0;
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        LiveColdStartMonitor.monitorStartTime();
        if (RxJavaPlugins.LIZIZ() == null && !isDebug(this.mHostService)) {
            RxJavaPlugins.LIZLLL(new AConsumerS197S0000000_50(0));
        }
        TTLiveSDKContext.registerService(ILiveService.class, new LiveServiceApiImpl());
        TTLiveSDKContext.registerService(IMiddlewareLiveService.class, new LiveServiceApiImpl());
        TTLiveSDKContext.registerService(InterfaceC1486080ofL.class, this.mHostService);
        InterfaceC937410aOO interfaceC937410aOO = new InterfaceC937410aOO() { // from class: X.1GJF
            @Override // X.InterfaceC937410aOO
            public final <T> T LIZ(Class<T> cls) {
                if (cls == InterfaceC936930aNc.class) {
                    return (T) new InterfaceC936930aNc() { // from class: X.1GJT
                        @Override // X.InterfaceC936930aNc
                        public final String get() {
                            IUser curUser = ((IHostUser) TTLiveService.getService(IHostUser.class)).getCurUser();
                            if (curUser == null) {
                                return "";
                            }
                            return curUser.getIdString();
                        }
                    };
                }
                if (cls == InterfaceC936960aNf.class) {
                    return (T) this.LIZ.mHostService.monitor();
                }
                return (T) TTLiveService.getService(cls);
            }
        };
        synchronized (C937400aON.class) {
            C937400aON.LIZ = interfaceC937410aOO;
        }
        TTLiveService.setSDKContext(new C1GJY() { // from class: X.1GJP
            @Override // com.bytedance.android.livesdkapi.ITTLiveSDKProxyMiddleWare
            public final IMiddlewareLiveService getMiddlewareLiveService() {
                return TTLiveSDKContext.getLiveService();
            }
        });
        TTLiveServiceMiddleware.setSDKContext(new C1GJY() { // from class: X.1GJP
            @Override // com.bytedance.android.livesdkapi.ITTLiveSDKProxyMiddleWare
            public final IMiddlewareLiveService getMiddlewareLiveService() {
                return TTLiveSDKContext.getLiveService();
            }
        });
        InnerSDKCore.setLiveSDKCore(new IInnerSDKCore() { // from class: X.1ERA
            @Override // com.bytedance.android.live.core.IInnerSDKCore
            public final String getChannel() {
                return this.LIZ.mHostService.appContext().getChannel();
            }

            @Override // com.bytedance.android.live.core.IInnerSDKCore
            public final Context getContext() {
                return this.LIZ.mHostService.appContext().context();
            }
        });
        if (ServiceManager.getService(ILiveDouPlusService.class) == null) {
            ServiceManager.registerService(ILiveDouPlusService.class, new ILiveDouPlusService() { // from class: X.07Cw
                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void adLiveOpenSuccess(String str, long j) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void douPlusMonitor(String str, int i, JSONObject jSONObject) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final JSONObject getClientDouPlusPopupSettings() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void getDouLiveIndicatorStatus(String str, long j, boolean z, InterfaceC1698806eF<C1698606eD> interfaceC1698806eF) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final String getDouPlusLiveEntryPath() {
                    return "";
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final int getDouPlusLogoResId(boolean z, boolean z2) {
                    return 0;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final int getDouPlusPreviewLogoResId() {
                    return 0;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final C1484910odS getEnterRoomClickTrackUrlList(long j) {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final String getLocalPromotionIdentity() {
                    return "2";
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final boolean getRenQiBaoSwitch(String str) {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final boolean hasLiveAdDialogShowing() {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final boolean isLiveDouShopClickItemCheckEnabled() {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final boolean isNeedDouPlusEntry() {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void logEvent(boolean z, String str, String str2, Map<String, String> map) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void notifyAdxCoinTaskCompleted() {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void onLiveEnd() {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void onLivePagePause() {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final Dialog onLocalPromotionClick(View view, String str, boolean z, InterfaceC20721915w6 interfaceC20721915w6) {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void sendThirdTrack(String str, C1484910odS c1484910odS, Long l, String str2) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final boolean shouldBlockEcpLiveEntry() {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final boolean shouldShowLocalPromotion() {
                    return false;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void showDialogContent(Dialog dialog, boolean z) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final Dialog showDouPlusDialog(Context context, Map<String, String> map, String str, InterfaceC20721915w6 interfaceC20721915w6) {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void showDouPlusLiveEntry(String str, long j, String str2, InterfaceC1698806eF<DouPlusEntry> interfaceC1698806eF) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final Dialog showLocalAdsDialog(Context context, Map<String, String> map, String str, InterfaceC20721915w6 interfaceC20721915w6) {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void showLocalPromotion(View view) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void showOrders(Context context, String str) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final Disposable showVSDouPlusDialog(Context context, Map<String, String> map, Map<String, String> map2, InterfaceC20721915w6 interfaceC20721915w6) {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void tryAddBackThirdAppBtn(View view, Bundle bundle) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final InterfaceC1801606up getEcpService() {
                    return new InterfaceC1801606up() { // from class: X.06uq
                        @Override // X.InterfaceC1801606up
                        public final Pair<Integer, String> LIZ() {
                            return new Pair<>(0, "");
                        }
                    };
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveDouPlusService
                public final void fetchDouLiveCouponToast(InterfaceC1698806eF<String> interfaceC1698806eF) {
                    interfaceC1698806eF.onChanged("Stub!");
                }
            });
        }
        if (ServiceManager.getService(InterfaceC500720Jdb.class) == null) {
            ServiceManager.registerService(InterfaceC500720Jdb.class, new InterfaceC500720Jdb() { // from class: X.0Jda
                @Override // X.InterfaceC500720Jdb
                public final void logEvent(boolean z, String event, String label, Map<String, String> extra) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    Intrinsics.checkNotNullParameter(label, "label");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                }
            });
        }
        if (ServiceManager.getService(ILiveRenQiBaoService.class) == null) {
            ServiceManager.registerService(ILiveRenQiBaoService.class, new ILiveRenQiBaoService() { // from class: X.06v7
                @Override // com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService
                public final void renQiBaoMonitor(String str, int i, JSONObject jSONObject) {
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService
                public final void showDialogContent(Dialog renQiBaoDialog, boolean z) {
                    Intrinsics.checkNotNullParameter(renQiBaoDialog, "renQiBaoDialog");
                }

                @Override // com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService
                public final Dialog showRenQiBaoDialog(Context ctx, Map<String, String> params, String schemaPath, InterfaceC20721315w0 interfaceC20721315w0) {
                    Intrinsics.checkNotNullParameter(ctx, "ctx");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(schemaPath, "schemaPath");
                    return null;
                }
            });
        }
        if (ServiceManager.getService(InterfaceC302240BmF.class) == null) {
            ServiceManager.registerService(InterfaceC302240BmF.class, new InterfaceC302240BmF() { // from class: X.0BmG
                @Override // X.InterfaceC302240BmF
                public final JSONObject LJJLL(String cid) {
                    Intrinsics.checkNotNullParameter(cid, "cid");
                    return null;
                }
            });
        }
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJII.LIZIZ) {
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ.LJIILLIIL().O2(C1482060oYr.LIZIZ());
        }
    }

    public SDKServiceInitTask(InterfaceC1486080ofL interfaceC1486080ofL) {
        this.mHostService = interfaceC1486080ofL;
    }

    public static boolean isDebug(InterfaceC1486080ofL interfaceC1486080ofL) {
        return Logger.debug();
    }

    public static /* synthetic */ void lambda$run$0(Throwable th) {
        if (th == null) {
            th = new UnknownError("unknown error");
        }
        if (th.getStackTrace() != null) {
            for (int i = 0; i < th.getStackTrace().length; i++) {
            }
        }
    }
}
