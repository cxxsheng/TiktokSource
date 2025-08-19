package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.AnonymousClass0701;
import X.C07F3;
import X.C07JV;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1163104a2;
import X.InterfaceC1702406ep;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S1200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AUListenerS210S0200000_3;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget;
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LandscapeQuickShotLayerWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public View a;
    public ImageView b;
    public View c;
    public VideoViewParams d;
    public Bitmap e;
    public IRoom f;
    public Rect g;
    public long h;
    public final ValueAnimator i = ValueAnimator.ofInt(1, 0).setDuration(300L);
    public final ValueAnimator j = ValueAnimator.ofInt(1, 0).setDuration(300L);
    public final ValueAnimator k = ValueAnimator.ofInt(0, 1).setDuration(150L);
    public final Lazy l = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(250));

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4351;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quick_shot_bitmap", "data_live_quick_shot_path", "data_live_quick_record_start", "data_live_quick_record_finish");
        if (listMutableListOf != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                this.dataCenter.removeObserver((String) it.next(), this);
            }
        }
    }

    public final void Jg() {
        InterfaceC1702406ep<InterfaceC1163104a2> interfaceC1702406epLJJIZ;
        InterfaceC1163104a2 value;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, this);
        if (c07jvLJIJI != null && (interfaceC1702406epLJJIZ = c07jvLJIJI.LJJIZ()) != null && (value = interfaceC1702406epLJJIZ.getValue()) != null) {
            this.g = value.LIZJ();
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.j;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.k;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        View view = this.contentView;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = this.contentView;
        if (view2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        View view3 = this.a;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
            view3 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(view3);
        ImageView imageView = this.b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
            imageView = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(imageView);
        View view4 = this.c;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
            view4 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(view4);
        View view5 = this.contentView;
        if (view5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, null);
        }
    }

    public final void Ig(Bitmap bitmap) {
        this.dataCenter.lambda$put$1("data_live_quick_shot_layer_hide", Boolean.TRUE);
        int[] iArr = new int[2];
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        this.k.addUpdateListener(new AUListenerS210S0200000_3(bitmap, this, 5));
        this.k.start();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        List listMutableListOf;
        View viewFindViewById = findViewById(R.id._1g0_res_0x7f0ab2d8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.a = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._1hd_res_0x7f0ab2e9);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.b = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.blb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.c = viewFindViewById3;
        Object obj = this.dataCenter.get("live_render_view_params", (String) new VideoViewParams(0, 0, 0, 0.0f));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.d = (VideoViewParams) obj;
        TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.07f3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoViewParams videoViewParams;
                LandscapeQuickShotLayerWidget landscapeQuickShotLayerWidget = this.a;
                DataCenter dataCenter = landscapeQuickShotLayerWidget.dataCenter;
                if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params")) == null) {
                    videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
                }
                landscapeQuickShotLayerWidget.d = videoViewParams;
            }
        });
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quick_shot_bitmap", "data_live_quick_shot_path", "data_live_quick_record_start", "data_live_quick_record_finish")) != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                dataCenter.observe((String) it.next(), this);
            }
        }
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 111));
        this.f = (IRoom) this.dataCenter.get("data_room");
        Jg();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Number numberValueOf;
        final String localPath;
        IRoomAuthStatus roomAuthStatus;
        int iHeight;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            int iWidth = 0;
            switch (key.hashCode()) {
                case -1956533084:
                    if (key.equals("data_live_quick_record_start")) {
                        Jg();
                        break;
                    }
                    break;
                case -1210674534:
                    if (key.equals("data_live_quick_shot_path")) {
                        QuickShotParam quickShotParam = (QuickShotParam) kVData.getData();
                        long j = this.h;
                        if (quickShotParam != null) {
                            numberValueOf = Long.valueOf(quickShotParam.getClickTime());
                        } else {
                            numberValueOf = 0;
                        }
                        if ((numberValueOf instanceof Long) && j == numberValueOf.longValue() && quickShotParam != null) {
                            quickShotParam.getLocalPath();
                        }
                        if (quickShotParam != null && (localPath = quickShotParam.getLocalPath()) != null) {
                            final Bitmap shareBitmap = quickShotParam.getShareBitmap();
                            IRoom iRoom = this.f;
                            if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.enableLandscapeScreenShare()) {
                                TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget$playBtnExtendAnim$4
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (Intrinsics.areEqual(AnonymousClass0701.LJIIL().allowQuickShotShare(), Boolean.TRUE)) {
                                            View view = this.c;
                                            if (view == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                                view = null;
                                            }
                                            view.setVisibility(0);
                                            final LandscapeQuickShotLayerWidget landscapeQuickShotLayerWidget = this;
                                            ValueAnimator valueAnimator = landscapeQuickShotLayerWidget.j;
                                            final Bitmap bitmap = shareBitmap;
                                            final String str = localPath;
                                            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotLayerWidget$playBtnExtendAnim$4.1
                                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                                public final void onAnimationUpdate(ValueAnimator it) {
                                                    Intrinsics.checkNotNullParameter(it, "it");
                                                    if (!Intrinsics.areEqual(bitmap, landscapeQuickShotLayerWidget.e)) {
                                                        return;
                                                    }
                                                    View view2 = landscapeQuickShotLayerWidget.c;
                                                    View view3 = null;
                                                    if (view2 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                                        view2 = null;
                                                    }
                                                    view2.setAlpha(it.getAnimatedFraction());
                                                    if (it.getAnimatedFraction() == 1.0f) {
                                                        LandscapeQuickShotLayerWidget landscapeQuickShotLayerWidget2 = landscapeQuickShotLayerWidget;
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(landscapeQuickShotLayerWidget2.contentView, new ACListenerS1S1200000_3(bitmap, landscapeQuickShotLayerWidget2, str, 5));
                                                        Observable<Long> observableTimer = Observable.timer(1500L, TimeUnit.MILLISECONDS);
                                                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                                                        observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(landscapeQuickShotLayerWidget, bitmap, 99), 470), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(450), 470));
                                                    }
                                                    View view4 = landscapeQuickShotLayerWidget.c;
                                                    if (view4 == null) {
                                                        Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                                    } else {
                                                        view3 = view4;
                                                    }
                                                    UtilityKotlinExtentionsKt.LJIL(view3);
                                                }
                                            });
                                            this.j.setInterpolator(new AccelerateDecelerateInterpolator());
                                            this.j.start();
                                            return;
                                        }
                                        this.Ig(shareBitmap);
                                    }
                                });
                                break;
                            } else {
                                View view = this.contentView;
                                if (view != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, shareBitmap, 132));
                                }
                                Observable<Long> observableTimer = Observable.timer(1500L, TimeUnit.MILLISECONDS);
                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, shareBitmap, 98), 470), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(449), 470));
                                break;
                            }
                        }
                    }
                    break;
                case -904942447:
                    if (key.equals("data_live_quick_record_finish")) {
                        Jg();
                        break;
                    }
                    break;
                case 84498020:
                    if (key.equals("data_live_quick_shot_bitmap")) {
                        this.dataCenter.lambda$put$1("data_live_quick_shot_layer_show", Boolean.TRUE);
                        QuickShotParam quickShotParam2 = (QuickShotParam) kVData.getData();
                        VideoViewParams videoViewParams = null;
                        if (quickShotParam2 != null && quickShotParam2.getShareBitmap() != null && quickShotParam2.getTriggerView() != null) {
                            AnonymousClass0701.LJIIL().logQuickShotShareDialogShow(quickShotParam2.getClickTime());
                            Jg();
                            this.e = quickShotParam2.getShareBitmap();
                            this.h = quickShotParam2.getClickTime();
                            View triggerView = quickShotParam2.getTriggerView();
                            Intrinsics.checkNotNull(triggerView);
                            final Bitmap shareBitmap2 = quickShotParam2.getShareBitmap();
                            Intrinsics.checkNotNull(shareBitmap2);
                            View contentView = this.contentView;
                            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                            UtilityKotlinExtentionsKt.LJIL(contentView);
                            View view2 = this.a;
                            if (view2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
                                view2 = null;
                            }
                            UtilityKotlinExtentionsKt.LJIL(view2);
                            ImageView imageView = this.b;
                            if (imageView == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                                imageView = null;
                            }
                            UtilityKotlinExtentionsKt.LJIL(imageView);
                            ImageView imageView2 = this.b;
                            if (imageView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                                imageView2 = null;
                            }
                            imageView2.setImageBitmap(shareBitmap2);
                            float fLIZIZ = C1621630sBy.LIZIZ(112.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(triggerView, new int[2]);
                            Rect rect = this.g;
                            if (rect != null) {
                                iHeight = rect.height();
                            } else {
                                iHeight = 0;
                            }
                            float f = iHeight;
                            float f2 = 2;
                            float fLIZIZ2 = (C1621630sBy.LIZIZ(96.0f) + f) / f2;
                            VideoViewParams videoViewParams2 = this.d;
                            if (videoViewParams2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                                videoViewParams2 = null;
                            }
                            final int i = (int) (fLIZIZ2 - (((fLIZIZ / videoViewParams2.a) * f) / f2));
                            Rect rect2 = this.g;
                            if (rect2 != null) {
                                iWidth = rect2.width();
                            }
                            final float width = ((iWidth - triggerView.getWidth()) - C1621630sBy.LIZJ(14.0f)) - fLIZIZ;
                            final Ref.IntRef intRef = new Ref.IntRef();
                            VideoViewParams videoViewParams3 = this.d;
                            if (videoViewParams3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                                videoViewParams3 = null;
                            }
                            intRef.element = videoViewParams3.a;
                            final Ref.IntRef intRef2 = new Ref.IntRef();
                            VideoViewParams videoViewParams4 = this.d;
                            if (videoViewParams4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                                videoViewParams4 = null;
                            }
                            intRef2.element = videoViewParams4.b;
                            final Ref.FloatRef floatRef = new Ref.FloatRef();
                            final Ref.IntRef intRef3 = new Ref.IntRef();
                            VideoViewParams videoViewParams5 = this.d;
                            if (videoViewParams5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                            } else {
                                videoViewParams = videoViewParams5;
                            }
                            intRef3.element = videoViewParams.c + C1621630sBy.LJIILLIIL();
                            if (intRef.element <= 0 || intRef2.element <= 0) {
                                intRef.element = C1621630sBy.LJIJ();
                                intRef2.element = C1621630sBy.LJIILLIIL();
                                floatRef.element = 0.0f;
                                intRef3.element = C1621630sBy.LJIILLIIL();
                            }
                            int i2 = intRef.element;
                            int i3 = intRef2.element;
                            if (i2 < i3) {
                                i2 = i3;
                            }
                            final float fFloatValue = ((Number) this.l.getValue()).floatValue() / i2;
                            final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                            final Ref.IntRef intRef4 = new Ref.IntRef();
                            final Ref.IntRef intRef5 = new Ref.IntRef();
                            final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                            final Ref.IntRef intRef6 = new Ref.IntRef();
                            final Ref.IntRef intRef7 = new Ref.IntRef();
                            this.i.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07f2
                                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                public final void onAnimationUpdate(ValueAnimator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    if (!Intrinsics.areEqual(shareBitmap2, this.e)) {
                                        return;
                                    }
                                    floatRef2.element = animation.getAnimatedFraction();
                                    Ref.FloatRef floatRef4 = floatRef3;
                                    float f3 = 1;
                                    float f4 = f3 - fFloatValue;
                                    Ref.FloatRef floatRef5 = floatRef2;
                                    float f5 = f3 - (f4 * floatRef5.element);
                                    floatRef4.element = f5;
                                    intRef6.element = (int) (intRef.element * f5);
                                    intRef7.element = (int) (intRef2.element * f5);
                                    Ref.IntRef intRef8 = intRef4;
                                    float f6 = floatRef.element;
                                    float f7 = floatRef5.element;
                                    intRef8.element = (int) (f6 + ((((int) width) - f6) * f7));
                                    intRef5.element = (int) ((intRef3.element + ((i - r2) * f7)) - r5.element);
                                    ImageView imageView3 = this.b;
                                    if (imageView3 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                                        imageView3 = null;
                                    }
                                    Ref.IntRef intRef9 = intRef6;
                                    Ref.IntRef intRef10 = intRef7;
                                    ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    layoutParams.width = intRef9.element;
                                    layoutParams.height = intRef10.element;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams);
                                    View view3 = this.contentView;
                                    Ref.IntRef intRef11 = intRef4;
                                    Ref.IntRef intRef12 = intRef5;
                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    layoutParams2.width = -2;
                                    layoutParams2.height = -2;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                                    view3.setX(intRef11.element);
                                    view3.setY(intRef12.element);
                                }
                            });
                            this.i.start();
                            break;
                        }
                    }
                    break;
            }
        }
    }
}
