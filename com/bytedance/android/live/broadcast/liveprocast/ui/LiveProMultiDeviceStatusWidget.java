package com.bytedance.android.live.broadcast.liveprocast.ui;

import X.C0PLG;
import X.C0PLU;
import X.C0PLW;
import X.C0XNL;
import X.C2359291HGy;
import X.C647660PLt;
import X.C647710PLy;
import X.InterfaceC2213031Bcg;
import X.InterfaceC647480PLb;
import X.InterfaceC647670PLu;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.liveprocast.service.LiveProGameByteSinkManager;
import com.bytedance.android.live.broadcast.liveprocast.ui.LiveProMultiDeviceStatusWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveProMultiDeviceStatusWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public ImageView a;
    public TextView b;
    public LinearLayout c;
    public boolean f;
    public InterfaceC647670PLu g;
    public boolean d = true;
    public final CompositeDisposable e = new CompositeDisposable();
    public final C647660PLt h = new InterfaceC2213031Bcg() { // from class: X.0PLt
        @Override // X.InterfaceC2213031Bcg
        public final void LIZ(JsonObject jsonObject) {
        }

        @Override // X.InterfaceC2213031Bcg
        public final void onConnected(String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            UtilityKotlinExtentionsKt.LJIIZILJ(1000L, false, false, new ALambdaS846S0100000_15(this.LIZ, 28));
        }

        @Override // X.InterfaceC2213031Bcg
        public final void LIZIZ(int i, String deviceName, String disconnectReason) {
            Intrinsics.checkNotNullParameter(deviceName, "deviceName");
            Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
            ImageView imageView = this.LIZ.a;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f0865e2);
            }
            LiveProMultiDeviceStatusWidget liveProMultiDeviceStatusWidget = this.LIZ;
            liveProMultiDeviceStatusWidget.d = false;
            Context context = liveProMultiDeviceStatusWidget.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
            if (interfaceC647480PLb != null) {
                Context context2 = this.LIZ.context;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                interfaceC647480PLb.LLIIZ(context2, "取消", "连接的手游设备已断开，请重新连接后\n继续直播", new ALambdaS846S0100000_15(this.LIZ, 29), new ALambdaS289S0300000_15(interfaceC647480PLb, supportFragmentManager, this.LIZ, 4));
            }
            this.LIZ.getClass();
            LiveProMultiDeviceStatusWidget.Ig("show", null);
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3864;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ALogger.i("LiveProMultiDeviceStatusWidget", "onDestroy");
        super.onDestroy();
        InterfaceC647670PLu interfaceC647670PLu = this.g;
        if (interfaceC647670PLu != null) {
            interfaceC647670PLu.onDestroy();
        }
        this.e.dispose();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        ALogger.i("LiveProMultiDeviceStatusWidget", "onPause");
        super.onPause();
        InterfaceC647670PLu interfaceC647670PLu = this.g;
        if (interfaceC647670PLu != null) {
            interfaceC647670PLu.onPause();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        ALogger.i("LiveProMultiDeviceStatusWidget", "onResume");
        super.onResume();
        InterfaceC647670PLu interfaceC647670PLu = this.g;
        if (interfaceC647670PLu != null) {
            interfaceC647670PLu.onResume();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C0PLW liveByteCastSinkService;
        ALogger.i("LiveProMultiDeviceStatusWidget", "onUnload");
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJLIIIL("douyin_screencast", this.h);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ALogger.i("LiveProMultiDeviceStatusWidget", "onChanged");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.i("LiveProMultiDeviceStatusWidget", "onInit");
        this.a = (ImageView) findViewById(R.id.mw0);
        this.b = (TextView) findViewById(R.id._170_res_0x7f0ab717);
        this.c = (LinearLayout) findViewById(R.id.gm0);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean zIsConnected;
        String str;
        String currentScene;
        C0PLW liveByteCastSinkService;
        C0PLW liveByteCastSinkService2;
        C0PLW liveByteCastSinkService3;
        C647710PLy c647710PLyLJJLJ;
        C0PLW liveByteCastSinkService4;
        ALogger.i("LiveProMultiDeviceStatusWidget", "onLoad");
        DisposableKt.bind(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 29), 16)), this.e);
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        int i = 0;
        if (iBroadcastService != null && (liveByteCastSinkService4 = iBroadcastService.getLiveByteCastSinkService()) != null) {
            zIsConnected = liveByteCastSinkService4.isConnected();
        } else {
            zIsConnected = false;
        }
        IBroadcastService iBroadcastService2 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        InterfaceC647670PLu interfaceC647670PLuLLLF = null;
        if (iBroadcastService2 != null && (liveByteCastSinkService3 = iBroadcastService2.getLiveByteCastSinkService()) != null && (c647710PLyLJJLJ = liveByteCastSinkService3.LJJLJ()) != null) {
            str = c647710PLyLJJLJ.LIZ;
        } else {
            str = null;
        }
        IBroadcastService iBroadcastService3 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService3 == null || (liveByteCastSinkService2 = iBroadcastService3.getLiveByteCastSinkService()) == null || (currentScene = liveByteCastSinkService2.getCurrentScene()) == null) {
            currentScene = "douyin_screencast";
        }
        View view = this.contentView;
        if (!zIsConnected || TextUtils.isEmpty(str) || !Intrinsics.areEqual(currentScene, "douyin_screencast")) {
            i = 8;
        }
        view.setVisibility(i);
        if (this.contentView.getVisibility() == 0) {
            this.f = true;
            ImageView imageView = this.a;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f0865e1);
            }
            TextView textView = this.b;
            if (textView != null) {
                textView.setText(str);
            }
            IBroadcastService iBroadcastService4 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
            if (iBroadcastService4 != null && (liveByteCastSinkService = iBroadcastService4.getLiveByteCastSinkService()) != null) {
                liveByteCastSinkService.LJJLIL("douyin_screencast", this.h);
            }
        }
        InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
        if (interfaceC647480PLb != null) {
            interfaceC647670PLuLLLF = interfaceC647480PLb.LLLF("game");
        }
        this.g = interfaceC647670PLuLLLF;
        if (interfaceC647670PLuLLLF != null) {
            interfaceC647670PLuLLLF.LIZIZ(new C0PLG() { // from class: X.06KJ
                @Override // X.C0PLG
                public final DataCenter getDataCenter() {
                    return this.LIZ.getDataCenter();
                }

                @Override // X.C0PLG
                public final Context getSceneContext() {
                    return this.LIZ.getContext();
                }

                @Override // X.C0PLG
                public final InterfaceC639450Ovs LJIIIZ() {
                    InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL == null || (liveStream = roomContextLIZLLL.getLiveStream()) == null) {
                        return null;
                    }
                    return liveStream.getValue();
                }
            });
        }
        InterfaceC647670PLu interfaceC647670PLu = this.g;
        if (interfaceC647670PLu != null) {
            interfaceC647670PLu.onCreate();
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new View.OnClickListener() { // from class: com.bytedance.android.live.broadcast.liveprocast.ui.LiveProMultiDeviceStatusWidget$initListener$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, LiveProMultiDeviceStatusWidget$initListener$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(LiveProMultiDeviceStatusWidget$initListener$1 liveProMultiDeviceStatusWidget$initListener$1, View view2) {
                    C0PLW liveByteCastSinkService5;
                    C647710PLy c647710PLyLJJLJ2;
                    InterfaceC647480PLb interfaceC647480PLb2;
                    LiveProMultiDeviceStatusWidget liveProMultiDeviceStatusWidget = liveProMultiDeviceStatusWidget$initListener$1.a;
                    String simpleName = null;
                    if (liveProMultiDeviceStatusWidget.d) {
                        Context context = liveProMultiDeviceStatusWidget.context;
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                        IBroadcastService iBroadcastService5 = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                        if (iBroadcastService5 != null && (liveByteCastSinkService5 = iBroadcastService5.getLiveByteCastSinkService()) != null && (c647710PLyLJJLJ2 = liveByteCastSinkService5.LJJLJ()) != null && (interfaceC647480PLb2 = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class)) != null) {
                            interfaceC647480PLb2.LLL(supportFragmentManager, "PreviewMultiDeviceToolbarItem_ConnectDeviceInfoDialog", c647710PLyLJJLJ2, "douyin_screencast");
                        }
                    } else {
                        Context context2 = liveProMultiDeviceStatusWidget.context;
                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        FragmentManager supportFragmentManager2 = ((FragmentActivity) context2).getSupportFragmentManager();
                        Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
                        InterfaceC647480PLb interfaceC647480PLb3 = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
                        if (interfaceC647480PLb3 != null) {
                            Context context3 = liveProMultiDeviceStatusWidget$initListener$1.a.context;
                            Intrinsics.checkNotNullExpressionValue(context3, "context");
                            interfaceC647480PLb3.LLIIZ(context3, "取消", "连接的手游设备已断开，请重新连接后\n继续直播", new ALambdaS846S0100000_15(liveProMultiDeviceStatusWidget$initListener$1.a, 30), new ALambdaS289S0300000_15(interfaceC647480PLb3, supportFragmentManager2, liveProMultiDeviceStatusWidget$initListener$1.a, 5));
                        }
                        liveProMultiDeviceStatusWidget$initListener$1.a.getClass();
                        LiveProMultiDeviceStatusWidget.Ig("show", null);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveProMultiDeviceStatusWidget$initListener$1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.liveprocast.ui.LiveProMultiDeviceStatusWidget$initListener$1", "com_bytedance_android_live_broadcast_liveprocast_ui_LiveProMultiDeviceStatusWidget$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void Ig(String str, String str2) {
        String str3;
        CopyOnWriteArrayList<LiveProGameByteSinkManager> copyOnWriteArrayList = LiveProGameByteSinkManager.LJIIJ;
        LiveProGameByteSinkManager liveProGameByteSinkManagerLIZIZ = C0PLU.LIZIZ("game");
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("event_type", str);
        pairArr[1] = TuplesKt.to("live_type", "game");
        if (liveProGameByteSinkManagerLIZIZ != null) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("is_live", str3);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (str2 != null) {
            mapMutableMapOf.put("click_area", str2);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_multi_device_live_abnormal_disconnect", mapMutableMapOf, new Object[0]);
    }
}
