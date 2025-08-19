package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C04YG;
import X.C07F3;
import X.C1621630sBy;
import X.C1958007ex;
import X.InterfaceC1163104a2;
import X.InterfaceC1702406ep;
import Y.AObjectS143S0100000_3;
import Y.ATListenerS614S0100000_3;
import Y.AUListenerS191S0100000_3;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeQuickShotObserveWidget;
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LandscapeQuickShotObserveWidget extends LiveRecyclableWidget implements Observer<KVData> {
    public View b;
    public HSImageView c;
    public View d;
    public VideoViewParams e;
    public Room f;
    public Rect g;
    public QuickShotParam h;
    public GestureDetector i;
    public final String a = "LandscapeQuickShotObserveWidget";
    public final ValueAnimator j = ValueAnimator.ofInt(1, 0).setDuration(300L);
    public final ValueAnimator k = ValueAnimator.ofInt(1, 0).setDuration(300L);
    public final ValueAnimator l = ValueAnimator.ofInt(0, 1).setDuration(150L);

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6419m = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(251));
    public final C1958007ex n = new GestureDetector.SimpleOnGestureListener() { // from class: X.07ex
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
            Intrinsics.checkNotNullParameter(e2, "e2");
            if (Math.abs(f) > Math.abs(f2) && f < 0.0f) {
                String str = this.a.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scroll & dismiss ____ distanceX = ");
                sb.append(f);
                sb.append("   +   distanceY = ");
                sb.append(f2);
                sb.append(' ');
                C1484260ocP.LIZLLL(str, StringBuilderCache.release(sb), false);
                this.a.Ig();
            }
            return super.onScroll(motionEvent, e2, f, f2);
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3a76;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        this.dataCenter.lambda$put$1("data_live_quick_shot_layer_hide", Boolean.TRUE);
        int[] iArr = new int[2];
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        this.l.addUpdateListener(new AUListenerS191S0100000_3(this, 33));
        this.l.start();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quickshot_auto_observe");
        if (listMutableListOf != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                this.dataCenter.removeObserver((String) it.next(), this);
            }
        }
    }

    public final void Jg() {
        InterfaceC1702406ep<InterfaceC1163104a2> interfaceC1702406epIm1;
        InterfaceC1163104a2 value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epIm1 = roomContextLIZLLL.Im1()) != null && (value = interfaceC1702406epIm1.getValue()) != null) {
            this.g = value.LIZJ();
        }
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.k;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.l;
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
        View view3 = this.b;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
            view3 = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(view3);
        HSImageView hSImageView = this.c;
        if (hSImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
            hSImageView = null;
        }
        UtilityKotlinExtentionsKt.LJIJI(hSImageView);
        View view4 = this.d;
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

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        List listMutableListOf;
        View viewFindViewById = findViewById(R.id._1g0_res_0x7f0ab2d8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.b = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id._1hd_res_0x7f0ab2e9);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (HSImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.blb);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.d = viewFindViewById3;
        Object obj = this.dataCenter.get("live_render_view_params", (String) new VideoViewParams(0, 0, 0, 0.0f));
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.e = (VideoViewParams) obj;
        TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.07ey
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoViewParams videoViewParams;
                LandscapeQuickShotObserveWidget landscapeQuickShotObserveWidget = this.a;
                DataCenter dataCenter = landscapeQuickShotObserveWidget.dataCenter;
                if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params")) == null) {
                    videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
                }
                landscapeQuickShotObserveWidget.e = videoViewParams;
            }
        });
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quickshot_auto_observe")) != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                dataCenter.observe((String) it.next(), this);
            }
        }
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 112));
        this.f = (Room) this.dataCenter.get("data_room");
        Jg();
        this.i = new GestureDetector(this.context, this.n);
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
            view = null;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS614S0100000_3(this, 14));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String localPath;
        String localPath2;
        int iHeight;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == -391345406 && key.equals("data_live_quickshot_auto_observe")) {
                QuickShotParam quickShotParam = (QuickShotParam) kVData.getData();
                this.h = quickShotParam;
                VideoViewParams videoViewParams = null;
                if (quickShotParam != null) {
                    localPath = quickShotParam.getLocalPath();
                } else {
                    localPath = null;
                }
                if (!TextUtils.isEmpty(localPath)) {
                    Jg();
                    QuickShotParam quickShotParam2 = this.h;
                    if (quickShotParam2 != null && (localPath2 = quickShotParam2.getLocalPath()) != null) {
                        View contentView = this.contentView;
                        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                        UtilityKotlinExtentionsKt.LJIL(contentView);
                        View view = this.b;
                        if (view == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialogContentView");
                            view = null;
                        }
                        UtilityKotlinExtentionsKt.LJIL(view);
                        HSImageView hSImageView = this.c;
                        if (hSImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                            hSImageView = null;
                        }
                        UtilityKotlinExtentionsKt.LJIL(hSImageView);
                        File file = new File(localPath2);
                        HSImageView hSImageView2 = this.c;
                        if (hSImageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                            hSImageView2 = null;
                        }
                        hSImageView2.setImageURI(Uri.fromFile(file).toString());
                        float fLIZIZ = C1621630sBy.LIZIZ(112.0f);
                        Rect rect = this.g;
                        int iWidth = 0;
                        if (rect != null) {
                            iHeight = rect.height();
                        } else {
                            iHeight = 0;
                        }
                        float f = iHeight;
                        float f2 = 2;
                        float fLIZIZ2 = (C1621630sBy.LIZIZ(96.0f) + f) / f2;
                        VideoViewParams videoViewParams2 = this.e;
                        if (videoViewParams2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                            videoViewParams2 = null;
                        }
                        final int i = (int) (fLIZIZ2 - (((fLIZIZ / videoViewParams2.a) * f) / f2));
                        final Ref.FloatRef floatRef = new Ref.FloatRef();
                        Rect rect2 = this.g;
                        if (rect2 != null) {
                            iWidth = rect2.width();
                        }
                        floatRef.element = (iWidth - C1621630sBy.LIZJ(14.0f)) - fLIZIZ;
                        final Ref.IntRef intRef = new Ref.IntRef();
                        VideoViewParams videoViewParams3 = this.e;
                        if (videoViewParams3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                            videoViewParams3 = null;
                        }
                        intRef.element = videoViewParams3.a;
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        VideoViewParams videoViewParams4 = this.e;
                        if (videoViewParams4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                            videoViewParams4 = null;
                        }
                        intRef2.element = videoViewParams4.b;
                        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                        final Ref.IntRef intRef3 = new Ref.IntRef();
                        VideoViewParams videoViewParams5 = this.e;
                        if (videoViewParams5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                        } else {
                            videoViewParams = videoViewParams5;
                        }
                        intRef3.element = videoViewParams.c + C1621630sBy.LJIILLIIL();
                        if (intRef.element <= 0 || intRef2.element <= 0) {
                            intRef.element = C1621630sBy.LJIJ();
                            intRef2.element = C1621630sBy.LJIILLIIL();
                            floatRef2.element = 0.0f;
                            intRef3.element = C1621630sBy.LJIILLIIL();
                        }
                        int i2 = intRef.element;
                        int i3 = intRef2.element;
                        if (i2 < i3) {
                            i2 = i3;
                        }
                        final float fFloatValue = ((Number) this.f6419m.getValue()).floatValue() / i2;
                        final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                        final Ref.IntRef intRef4 = new Ref.IntRef();
                        final Ref.IntRef intRef5 = new Ref.IntRef();
                        final Ref.FloatRef floatRef4 = new Ref.FloatRef();
                        final Ref.IntRef intRef6 = new Ref.IntRef();
                        final Ref.IntRef intRef7 = new Ref.IntRef();
                        floatRef.element = ((C1621630sBy.LJIJ() - UtilityKotlinExtentionsKt.LJIIJ(112)) - UtilityKotlinExtentionsKt.LJIIJ(168)) - UtilityKotlinExtentionsKt.LJIIJ(12);
                        this.j.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07ew
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                floatRef3.element = animation.getAnimatedFraction();
                                Ref.FloatRef floatRef5 = floatRef4;
                                float f3 = 1;
                                float f4 = f3 - fFloatValue;
                                Ref.FloatRef floatRef6 = floatRef3;
                                float f5 = f3 - (f4 * floatRef6.element);
                                floatRef5.element = f5;
                                intRef6.element = (int) (intRef.element * f5);
                                intRef7.element = (int) (intRef2.element * f5);
                                Ref.IntRef intRef8 = intRef4;
                                float f6 = floatRef2.element;
                                float f7 = floatRef6.element;
                                intRef8.element = (int) (f6 + ((((int) floatRef.element) - f6) * f7));
                                intRef5.element = (int) ((intRef3.element + ((i - r2) * f7)) - r5.element);
                                HSImageView hSImageView3 = this.c;
                                if (hSImageView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                                    hSImageView3 = null;
                                }
                                Ref.IntRef intRef9 = intRef6;
                                Ref.IntRef intRef10 = intRef7;
                                ViewGroup.LayoutParams layoutParams = hSImageView3.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                layoutParams.width = intRef9.element;
                                layoutParams.height = intRef10.element;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView3, layoutParams);
                                View view2 = this.contentView;
                                Ref.IntRef intRef11 = intRef4;
                                Ref.IntRef intRef12 = intRef5;
                                ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                layoutParams2.width = -2;
                                layoutParams2.height = -2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                                view2.setX(intRef11.element);
                                view2.setY(intRef12.element);
                            }
                        });
                        this.j.start();
                        TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.07ez
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view2 = this.a.d;
                                if (view2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                    view2 = null;
                                }
                                view2.setVisibility(0);
                                LandscapeQuickShotObserveWidget landscapeQuickShotObserveWidget = this.a;
                                landscapeQuickShotObserveWidget.j.addUpdateListener(new AUListenerS191S0100000_3(landscapeQuickShotObserveWidget, 34));
                            }
                        });
                    }
                }
            }
        }
    }
}
