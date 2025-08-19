package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1428370nAG;
import X.C1431240nEt;
import X.C1459310nyA;
import X.C1464590o6g;
import X.C1474860oNF;
import X.C2359291HGy;
import X.C442650HHg;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466620o9x;
import X.InterfaceC1466690oA4;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import Y.ADListenerS434S0200000_30;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.control.report.ReportPicUploader;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialog;
import com.bytedance.android.live.broadcastgame.opengame.dialog.OpenGameReportDialogV1;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.filter.VideoCatcher;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ReportService implements InterfaceC1466690oA4, InterfaceC1466620o9x, InterfaceC1466590o9u {
    public final /* synthetic */ C1428370nAG a;
    public final PluginContext b;
    public final boolean c;
    public final Lazy d;
    public WeakReference<OpenGameReportDialog> e;
    public WeakReference<OpenGameReportDialogV1> f;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCancel() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCreate() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelFromLockScreen() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelInternalDestroy() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
        int i;
        LruCache<String, byte[]> lruCache = ReportPicUploader.LIZ;
        boolean z = this.c;
        ReportPicUploader.LIZJ().clear();
        ReportPicUploader.LIZLLL = "";
        ReportPicUploader.LJ = "";
        if (z) {
            i = C1459310nyA.LIZ.getValue().LIZIZ;
        } else {
            i = C1459310nyA.LIZ.getValue().LIZLLL;
        }
        ReportPicUploader.LIZ = new LruCache<>(i);
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        OpenGameReportDialogV1 openGameReportDialogV1;
        OpenGameReportDialog openGameReportDialog;
        ReportPicUploader.LIZJ().clear();
        ReportPicUploader.LIZLLL = "";
        ReportPicUploader.LJ = "";
        ReportPicUploader.LIZ.evictAll();
        WeakReference<OpenGameReportDialog> weakReference = this.e;
        if (weakReference != null && (openGameReportDialog = weakReference.get()) != null) {
            openGameReportDialog.b = 3;
            openGameReportDialog.finish();
        }
        WeakReference<OpenGameReportDialogV1> weakReference2 = this.f;
        if (weakReference2 != null && (openGameReportDialogV1 = weakReference2.get()) != null) {
            openGameReportDialogV1.setExitCode(3);
            openGameReportDialogV1.finish();
        }
        this.a.LIZIZ();
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
        this.b.getPluginType();
        C1431240nEt c1431240nEt = PluginType.Companion;
    }

    public ReportService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        this.a = new C1428370nAG();
        this.b = pluginContext;
        this.c = pluginContext.isAnchor();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 402));
    }

    public final void LIZ(boolean z) {
        String str;
        Context context;
        WeakReference<AbsLivePlayerView> weakReference;
        AbsLivePlayerView absLivePlayerView;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        final InterfaceC639450Ovs value;
        HashMap map = new HashMap();
        map.put("user_id", String.valueOf(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString()));
        map.put("room_id", String.valueOf(this.b.getPluginInfo().LJIIIZ));
        map.put("program_id", this.b.getPluginInfo().LIZIZ);
        map.put("program_name", this.b.getPluginInfo().LIZIZ(this.c));
        if (this.c) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_open_platform_report_click", map, new Object[0]);
        if (this.b.getPluginType() == PluginType.MINI_APP) {
            Context ctx = this.b.getContext();
            C1464590o6g pluginInfo = this.b.getPluginInfo();
            boolean zIsAnchor = this.b.isAnchor();
            final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 643);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            Intrinsics.checkNotNullParameter(pluginInfo, "pluginInfo");
            C442650HHg.LIZ().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0ny4
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (activity instanceof OpenGameReportDialog) {
                        aLambdaS914S0100000_30.invoke(activity);
                        C442650HHg.LIZ().unregisterActivityLifecycleCallbacks(this);
                    }
                }
            });
            Intent intent = new Intent(ctx, (Class<?>) OpenGameReportDialog.class);
            intent.putExtra("develop", pluginInfo.LJIIJ);
            intent.putExtra("room_id", pluginInfo.LJIIIZ);
            intent.putExtra("is_anchor", zIsAnchor);
            intent.putExtra("plugin_type", pluginInfo.LJII.getValue());
            intent.putExtra(Constants.APP_ID, pluginInfo.LIZIZ);
            intent.putExtra("app_name", pluginInfo.LIZIZ(zIsAnchor));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(ctx, intent);
        } else {
            C1474860oNF c1474860oNF = PanelType.Companion;
            PanelType panelType = this.b.getPanelType();
            c1474860oNF.getClass();
            if (C1474860oNF.LIZ(panelType)) {
                context = this.b.getPanelContext();
            } else {
                context = this.b.getContext();
            }
            OpenGameReportDialogV1 openGameReportDialogV1 = new OpenGameReportDialogV1(context, this.b.getPluginInfo(), this.c, z);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(openGameReportDialogV1, new ADListenerS434S0200000_30(openGameReportDialogV1, this, 4));
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(openGameReportDialogV1);
            this.f = new WeakReference<>(openGameReportDialogV1);
        }
        if (this.c) {
            final AFLambdaS388S0000000_30 aFLambdaS388S0000000_30 = AFLambdaS388S0000000_30.get$arr$(132);
            Bundle bundle = new Bundle();
            bundle.putInt("mode", 1);
            bundle.putBoolean("outputPixelBufferOrigin", false);
            bundle.putBoolean("outputPixelBufferWithEffect", true);
            bundle.putInt("frameCount", 1);
            bundle.putBoolean("keepVideoCatcherAlive", true);
            MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) this.d.getValue();
            if (middlewareRoomContext != null && (liveStream = middlewareRoomContext.getLiveStream()) != null && (value = liveStream.getValue()) != null) {
                value.G(bundle, new ILiveStream.CatchPicCallback() { // from class: com.bytedance.android.live.broadcastgame.opengame.service.ReportService$liveStreamCatchPic$1$1
                    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                    public final void onComplete() {
                    }

                    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                    public final void onError(int i, String str2) {
                    }

                    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchPicCallback
                    public final void onCatchedPic(boolean z2, VideoCatcher catcher) {
                        Intrinsics.checkNotNullParameter(catcher, "catcher");
                        try {
                            ByteBuffer pixelBuffer = catcher.getPixelBuffer();
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(value.y(), value.d0(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(pixelBuffer);
                            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS527S0200000_2((Function1) aFLambdaS388S0000000_30, (Function1<? super Bitmap, Unit>) bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Bitmap) 5));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.se.ReportService$liveStreamCatchPic$1$1", "onCatchedPic", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }

                    @Override // com.ss.avframework.livestreamv2.ILiveStream.CatchMediaDataCallback
                    public final void onCompleteOnce(String str2, long j, long j2, int i, int i2, int i3) {
                        ILiveStream.CatchMediaDataCallback.CC.$default$onCompleteOnce(this, str2, j, j2, i, i2, i3);
                    }
                });
                return;
            }
            return;
        }
        MiddlewareRoomContext middlewareRoomContext2 = (MiddlewareRoomContext) this.d.getValue();
        if (middlewareRoomContext2 == null || (weakReference = middlewareRoomContext2.f6251m) == null || (absLivePlayerView = weakReference.get()) == null) {
            return;
        }
        absLivePlayerView.saveFrame(AFLambdaS388S0000000_30.get$arr$(133));
    }
}
