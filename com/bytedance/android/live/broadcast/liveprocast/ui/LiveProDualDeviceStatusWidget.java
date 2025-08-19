package com.bytedance.android.live.broadcast.liveprocast.ui;

import X.C0PLG;
import X.C0PLW;
import X.C635100Oor;
import X.C647690PLw;
import X.C647710PLy;
import X.InterfaceC2213031Bcg;
import X.InterfaceC647480PLb;
import X.InterfaceC647670PLu;
import Y.AActionS579S0100000_15;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class LiveProDualDeviceStatusWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public ImageView a;
    public TextView b;
    public boolean d;
    public InterfaceC647670PLu e;
    public final CompositeDisposable c = new CompositeDisposable();
    public final C647690PLw f = new InterfaceC2213031Bcg() { // from class: X.0PLw
        @Override // X.InterfaceC2213031Bcg
        public final void LIZ(JsonObject jsonObject) {
        }

        @Override // X.InterfaceC2213031Bcg
        public final void onConnected(String scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnected ");
            sb.append(scene);
            ALogger.i("LiveProDualDeviceStatusWidget", StringBuilderCache.release(sb));
            UtilityKotlinExtentionsKt.LJIIZILJ(1000L, false, false, new ALambdaS846S0100000_15(this.LIZ, 27));
        }

        @Override // X.InterfaceC2213031Bcg
        public final void LIZIZ(int i, String deviceName, String disconnectReason) {
            Intrinsics.checkNotNullParameter(deviceName, "deviceName");
            Intrinsics.checkNotNullParameter(disconnectReason, "disconnectReason");
            ImageView imageView = this.LIZ.a;
            if (imageView != null) {
                imageView.setBackgroundResource(R.drawable.__res_0x7f0865e2);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3863;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        ALogger.i("LiveProDualDeviceStatusWidget", "onPause");
        super.onPause();
        InterfaceC647670PLu interfaceC647670PLu = this.e;
        if (interfaceC647670PLu != null) {
            interfaceC647670PLu.onPause();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        ALogger.i("LiveProDualDeviceStatusWidget", "onResume");
        super.onResume();
        InterfaceC647670PLu interfaceC647670PLu = this.e;
        if (interfaceC647670PLu != null) {
            interfaceC647670PLu.onResume();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C0PLW liveByteCastSinkService;
        ALogger.i("LiveProDualDeviceStatusWidget", "onUnload");
        IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
        if (iBroadcastService != null && (liveByteCastSinkService = iBroadcastService.getLiveByteCastSinkService()) != null) {
            liveByteCastSinkService.LJLIIIL("douyin_camera", this.f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ALogger.i("LiveProDualDeviceStatusWidget", "onDestroy");
        super.onDestroy();
        if (C635100Oor.LIZ.getValue().booleanValue()) {
            InterfaceC647670PLu interfaceC647670PLu = this.e;
            if (interfaceC647670PLu != null) {
                Completable.fromAction(new AActionS579S0100000_15(interfaceC647670PLu, 0)).subscribeOn(Schedulers.io()).subscribe();
            }
        } else {
            InterfaceC647670PLu interfaceC647670PLu2 = this.e;
            if (interfaceC647670PLu2 != null) {
                interfaceC647670PLu2.onDestroy();
            }
        }
        this.c.dispose();
        this.e = null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ALogger.i("LiveProDualDeviceStatusWidget", "onChanged");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.i("LiveProDualDeviceStatusWidget", "onInit");
        this.a = (ImageView) findViewById(R.id.mw0);
        this.b = (TextView) findViewById(R.id._170_res_0x7f0ab717);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean zIsConnected;
        String str;
        String currentScene;
        InterfaceC647670PLu interfaceC647670PLu;
        C0PLW liveByteCastSinkService;
        C0PLW liveByteCastSinkService2;
        C0PLW liveByteCastSinkService3;
        C647710PLy c647710PLyLJJLJ;
        C0PLW liveByteCastSinkService4;
        ALogger.i("LiveProDualDeviceStatusWidget", "onLoad");
        DisposableKt.bind(RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 28), 15)), this.c);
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
            currentScene = "douyin_camera";
        }
        View view = this.contentView;
        if (!zIsConnected || TextUtils.isEmpty(str) || !Intrinsics.areEqual(currentScene, "douyin_camera")) {
            i = 8;
        }
        view.setVisibility(i);
        if (this.contentView.getVisibility() == 0) {
            this.d = true;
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
                liveByteCastSinkService.LJJLIL("douyin_camera", this.f);
            }
        }
        InterfaceC647480PLb interfaceC647480PLb = (InterfaceC647480PLb) ServiceManager.getService(InterfaceC647480PLb.class);
        if (interfaceC647480PLb != null) {
            interfaceC647670PLuLLLF = interfaceC647480PLb.LLLF(UGCMonitor.TYPE_VIDEO);
        }
        this.e = interfaceC647670PLuLLLF;
        if (interfaceC647670PLuLLLF != null) {
            interfaceC647670PLuLLLF.LIZIZ(new C0PLG() { // from class: X.06KI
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
        if (C635100Oor.LIZ.getValue().booleanValue() && (interfaceC647670PLu = this.e) != null) {
            Completable.fromAction(new AActionS579S0100000_15(interfaceC647670PLu, 1)).subscribeOn(Schedulers.io()).subscribe();
        }
        InterfaceC647670PLu interfaceC647670PLu2 = this.e;
        if (interfaceC647670PLu2 != null) {
            interfaceC647670PLu2.onCreate();
        }
    }
}
