package com.bytedance.android.livesdk.chatroom.replay.hdr;

import X.AnonymousClass0701;
import X.AnonymousClass0731;
import X.C0XNL;
import X.C1704406f9;
import X.C1704906fE;
import X.C1721806hx;
import X.C289910BHu;
import X.C907870Zck;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1669606Yx;
import Y.AConsumerS91S0100000_3;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayHDRWidget extends LiveRecyclableWidget implements Observer<KVData>, View.OnClickListener {
    public HSImageView c;
    public boolean d;
    public boolean e;
    public Disposable f;
    public long g;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(114));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(115));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 133));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 135));

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3eb5;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        Disposable disposable2 = this.f;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f) != null) {
            disposable.dispose();
        }
    }

    public final void Kg() {
        Object obj;
        ALogger.d("VSHDRWidget", "playSwitchHDRSuccess");
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            hSImageView.setVisibility(0);
        }
        HSImageView hSImageView2 = this.c;
        if (hSImageView2 != null) {
            Object value = this.i.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            hSImageView2.setController((DraweeController) value);
        }
        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(this.dataCenter);
        HashMap map = new HashMap();
        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
        PluginProperty<Boolean> pluginProperty2 = AnonymousClass0731.LJIIL;
        boolean zBooleanValue = pluginProperty2.LIZ().booleanValue();
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_first_open", obj);
        c1721806hxLIZ.LIZLLL("screen_clarity_hdr_open_success", map, new Object[0]);
        C1721806hx c1721806hxLIZ2 = C1721806hx.LIZ(this.dataCenter);
        HashMap map2 = new HashMap();
        if (!pluginProperty2.LIZ().booleanValue()) {
            str = "0";
        }
        map2.put("is_first_open", str);
        map2.put("duration", String.valueOf(System.currentTimeMillis() - this.g));
        c1721806hxLIZ2.LIZLLL("screen_clarity_hdr_open_time_consum", map2, new Object[0]);
        Boolean bool = Boolean.FALSE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, ReplayHDRWidget.class.getName());
            Ig(this, view);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ImageRequest imageRequestFromUri = ImageRequest.fromUri((String) this.a.getValue());
        ImageRequest imageRequestFromUri2 = ImageRequest.fromUri((String) this.b.getValue());
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        imagePipeline.prefetchToBitmapCache(imageRequestFromUri, null);
        imagePipeline.prefetchToBitmapCache(imageRequestFromUri2, null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Disposable disposableSubscribe;
        Observable<Boolean> observableOnValueChanged;
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.irt);
        this.contentView.setVisibility(8);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_replay_target_resolution", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("replay_switch_resolution_success", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("cmd_replay_cast_screen_switch_resolution", this);
        }
        DataCenter dataCenter4 = this.dataCenter;
        if (dataCenter4 != null) {
            dataCenter4.observe("cmd_replay_cast_screen_switch_resolution_succeess", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        if (dataCenter5 != null) {
            dataCenter5.observe("cmd_video_switch_resolution_success_wait", this);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(this.dataCenter);
        if (interfaceC1162204ZtCastScreenMode != null && (observableOnValueChanged = interfaceC1162204ZtCastScreenMode.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 289), 161));
        } else {
            disposableSubscribe = null;
        }
        this.f = disposableSubscribe;
    }

    public final void Lg(boolean z) {
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        InterfaceC1162304Zu interfaceC1162304Zu;
        this.d = z;
        this.e = false;
        this.g = System.currentTimeMillis();
        this.contentView.setVisibility(0);
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        Boolean boolLIZ = AnonymousClass0731.LJIIL.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        if (boolLIZ.booleanValue()) {
            ALogger.d("VSHDRWidget", "playFirstGuide");
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.G.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[34])) != null) {
                interfaceC1162304Zu.setValue(Boolean.TRUE);
            }
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(this.dataCenter)) != null) {
                iReplayInnerProgressServiceProvideVSProgressService.pause();
            }
            HSImageView hSImageView2 = this.c;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            HSImageView hSImageView3 = this.c;
            if (hSImageView3 != null) {
                Object value = this.h.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                hSImageView3.setController((DraweeController) value);
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        this.dataCenter.lambda$put$1("cmd_video_cast_screen_real_switch_hdr", Boolean.TRUE);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        VideoResolutionItem videoResolutionItem;
        VideoResolutionItem videoResolutionItem2;
        VideoResolutionItem videoResolutionItem3;
        VideoResolutionItem videoResolutionItem4;
        KVData kVData = (KVData) obj;
        if (kVData == null || (key = kVData.getKey()) == null) {
            return;
        }
        switch (key.hashCode()) {
            case -1040507728:
                if (key.equals("cmd_replay_cast_screen_switch_resolution_succeess") && (videoResolutionItem4 = (VideoResolutionItem) kVData.getData()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("target resolution:");
                    sb.append(videoResolutionItem4);
                    ALogger.d("VSHDRWidget", StringBuilderCache.release(sb));
                    if (C907870Zck.LIZJ(videoResolutionItem4.getKey())) {
                        Kg();
                        break;
                    }
                }
                break;
            case 311608503:
                if (key.equals("data_replay_target_resolution") && (videoResolutionItem3 = (VideoResolutionItem) kVData.getData()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("target resolution:");
                    sb2.append(videoResolutionItem3);
                    ALogger.d("VSHDRWidget", StringBuilderCache.release(sb2));
                    if (C907870Zck.LIZJ(videoResolutionItem3.getKey())) {
                        Lg(false);
                        break;
                    } else {
                        PluginProperty<VideoResolutionItem> pluginProperty = AnonymousClass0731.LIZ;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, videoResolutionItem3);
                        break;
                    }
                }
                break;
            case 404958211:
                if (key.equals("replay_switch_resolution_success") && (videoResolutionItem2 = (VideoResolutionItem) kVData.getData()) != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("target resolution:");
                    sb3.append(videoResolutionItem2);
                    ALogger.d("VSHDRWidget", StringBuilderCache.release(sb3));
                    if (C907870Zck.LIZJ(videoResolutionItem2.getKey())) {
                        Kg();
                        break;
                    }
                }
                break;
            case 521855234:
                if (key.equals("cmd_video_switch_resolution_success_wait")) {
                    this.e = true;
                    break;
                }
                break;
            case 1582670865:
                if (key.equals("cmd_replay_cast_screen_switch_resolution") && (videoResolutionItem = (VideoResolutionItem) kVData.getData()) != null) {
                    if (C907870Zck.LIZJ(videoResolutionItem.getKey())) {
                        Lg(true);
                        break;
                    } else {
                        PluginProperty<VideoResolutionItem> pluginProperty2 = AnonymousClass0731.LIZ;
                        pluginProperty2.getClass();
                        C289910BHu.LJ(pluginProperty2, videoResolutionItem);
                        break;
                    }
                }
                break;
        }
    }

    public static AbstractDraweeController Jg(String str, final Function0 function0) {
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.072y
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                AnimatedDrawable2 animatedDrawable2;
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                    final Function0<Unit> function02 = function0;
                    animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.072z
                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            ALogger.d("VSHDRWidget", "onAnimationStop");
                            function02.invoke();
                        }
                    });
                }
            }
        });
        return pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
    }

    public static void Ig(ReplayHDRWidget replayHDRWidget, View view) {
        String simpleName;
        replayHDRWidget.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayHDRWidget.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.hdr.ReplayHDRWidget", "com_bytedance_android_livesdk_chatroom_replay_hdr_ReplayHDRWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
