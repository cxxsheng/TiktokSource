package X;

import X.AnonymousClass0701;
import X.C1637570sbg;
import X.C1958807f5;
import X.C945080aal;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S1200000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS143S0100000_3;
import Y.AUListenerS210S0200000_3;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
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
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.facebook.drawee.drawable.RoundedBitmapDrawable;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.07f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1958807f5 extends LiveRecyclableWidget implements Observer<KVData> {
    public View a;
    public ImageView b;
    public View c;
    public VideoViewParams d;
    public Bitmap e;
    public IRoom f;
    public final ValueAnimator g = ValueAnimator.ofInt(1, 0).setDuration(300L);
    public final ValueAnimator h = ValueAnimator.ofInt(1, 0).setDuration(300L);
    public final ValueAnimator i = ValueAnimator.ofInt(0, 1).setDuration(150L);

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4353;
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
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.h;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.i;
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
        this.i.addUpdateListener(new AUListenerS210S0200000_3(bitmap, this, 4));
        this.i.start();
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
        TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: X.07f7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoViewParams videoViewParams;
                C1958807f5 c1958807f5 = this.a;
                DataCenter dataCenter = c1958807f5.dataCenter;
                if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params")) == null) {
                    videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
                }
                c1958807f5.d = videoViewParams;
            }
        });
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("data_live_quick_shot_bitmap", "data_live_quick_shot_path", "data_live_quick_record_start", "data_live_quick_record_finish")) != null) {
            Iterator it = listMutableListOf.iterator();
            while (it.hasNext()) {
                dataCenter.observe((String) it.next(), this);
            }
        }
        C07F3.LIZLLL().LIZ.observe(this, new AObjectS143S0100000_3(this, 109));
        this.f = (IRoom) this.dataCenter.get("data_room");
        Jg();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoViewParams videoViewParams;
        int i;
        int i2;
        int i3;
        int i4;
        InterfaceC1162704Zy<Rect> interfaceC1162704ZyLJJIIJ;
        Rect value;
        InterfaceC1162704Zy<Rect> interfaceC1162704ZyLJJIIJ2;
        Rect value2;
        QuickShotParam quickShotParam;
        final String localPath;
        View view;
        IRoomAuthStatus roomAuthStatus;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            switch (key.hashCode()) {
                case -1956533084:
                    if (key.equals("data_live_quick_record_start")) {
                        Jg();
                        break;
                    }
                    break;
                case -1210674534:
                    if (key.equals("data_live_quick_shot_path") && (quickShotParam = (QuickShotParam) kVData.getData()) != null && (localPath = quickShotParam.getLocalPath()) != null) {
                        final Bitmap shareBitmap = quickShotParam.getShareBitmap();
                        IRoom iRoom = this.f;
                        if (iRoom != null && (roomAuthStatus = iRoom.getRoomAuthStatus()) != null && roomAuthStatus.enableVerticalScreenShare()) {
                            TimonTransmit.android_view_View_post(this.contentView, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.widget.PortraitQuickShotLayerWidget$playBtnExtendAnim$4
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (Intrinsics.areEqual(AnonymousClass0701.LJIIL().allowQuickShotShare(), Boolean.TRUE)) {
                                        View view2 = this.c;
                                        if (view2 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                            view2 = null;
                                        }
                                        view2.setVisibility(0);
                                        final C1958807f5 c1958807f5 = this;
                                        ValueAnimator valueAnimator = c1958807f5.h;
                                        final Bitmap bitmap = shareBitmap;
                                        final String str = localPath;
                                        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.widget.PortraitQuickShotLayerWidget$playBtnExtendAnim$4.1
                                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                            public final void onAnimationUpdate(ValueAnimator it) {
                                                Intrinsics.checkNotNullParameter(it, "it");
                                                if (!Intrinsics.areEqual(bitmap, c1958807f5.e)) {
                                                    return;
                                                }
                                                View view3 = c1958807f5.c;
                                                View view4 = null;
                                                if (view3 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                                    view3 = null;
                                                }
                                                view3.setAlpha(it.getAnimatedFraction());
                                                if (it.getAnimatedFraction() == 1.0f) {
                                                    C1958807f5 c1958807f52 = c1958807f5;
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1958807f52.contentView, new ACListenerS1S1200000_3(bitmap, c1958807f52, str, 4));
                                                    Observable<Long> observableTimer = Observable.timer(1500L, TimeUnit.MILLISECONDS);
                                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                                    observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(bitmap, c1958807f5, 97), 461), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(447), 461));
                                                }
                                                View view5 = c1958807f5.c;
                                                if (view5 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("btnShareView");
                                                } else {
                                                    view4 = view5;
                                                }
                                                UtilityKotlinExtentionsKt.LJIL(view4);
                                            }
                                        });
                                        this.h.setInterpolator(new AccelerateDecelerateInterpolator());
                                        this.h.start();
                                        return;
                                    }
                                    Bitmap bitmap2 = shareBitmap;
                                    if (bitmap2 == null) {
                                        return;
                                    }
                                    this.Ig(bitmap2);
                                }
                            });
                            break;
                        } else {
                            if (shareBitmap != null && (view = this.contentView) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, shareBitmap, 131));
                            }
                            Observable<Long> observableTimer = Observable.timer(1500L, TimeUnit.MILLISECONDS);
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(shareBitmap, this, 96), 461), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(446), 461));
                            break;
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
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter == null || (videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params")) == null) {
                            videoViewParams = new VideoViewParams(0, 0, 0, 0.0f);
                        }
                        this.d = videoViewParams;
                        this.dataCenter.lambda$put$1("data_live_quick_shot_layer_show", Boolean.TRUE);
                        QuickShotParam quickShotParam2 = (QuickShotParam) kVData.getData();
                        if (quickShotParam2 != null && quickShotParam2.getShareBitmap() != null) {
                            AnonymousClass0701.LJIIL().logQuickShotShareDialogShow(quickShotParam2.getClickTime());
                            Jg();
                            this.e = quickShotParam2.getShareBitmap();
                            Bitmap shareBitmap2 = quickShotParam2.getShareBitmap();
                            if (shareBitmap2 != null) {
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
                                RoundedBitmapDrawable roundedBitmapDrawable = new RoundedBitmapDrawable(C1621630sBy.LJIJI(), shareBitmap2);
                                float fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(6);
                                roundedBitmapDrawable.setRadii(new float[]{fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ, fLJIIIZ});
                                imageView2.setImageDrawable(roundedBitmapDrawable);
                                final Ref.IntRef intRef = new Ref.IntRef();
                                VideoViewParams videoViewParams2 = this.d;
                                if (videoViewParams2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                                    videoViewParams2 = null;
                                }
                                intRef.element = videoViewParams2.a;
                                final Ref.IntRef intRef2 = new Ref.IntRef();
                                VideoViewParams videoViewParams3 = this.d;
                                if (videoViewParams3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("videoParam");
                                    videoViewParams3 = null;
                                }
                                intRef2.element = videoViewParams3.b;
                                final Ref.IntRef intRef3 = new Ref.IntRef();
                                C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, this);
                                if (c07jvLJIJI != null && (interfaceC1162704ZyLJJIIJ2 = c07jvLJIJI.LJJIIJ()) != null && (value2 = interfaceC1162704ZyLJJIIJ2.getValue()) != null) {
                                    i = value2.left;
                                } else {
                                    i = 0;
                                }
                                intRef3.element = i;
                                final Ref.IntRef intRef4 = new Ref.IntRef();
                                C07JV c07jvLJIJI2 = AnonymousClass0701.LJIJI(null, this);
                                if (c07jvLJIJI2 != null && (interfaceC1162704ZyLJJIIJ = c07jvLJIJI2.LJJIIJ()) != null && (value = interfaceC1162704ZyLJJIIJ.getValue()) != null) {
                                    i2 = value.top;
                                } else {
                                    i2 = 0;
                                }
                                intRef4.element = i2;
                                if (intRef.element <= 0 || intRef2.element <= 0) {
                                    intRef.element = C1621630sBy.LJIJ();
                                    intRef2.element = C1621630sBy.LJIILLIIL();
                                    intRef3.element = 0;
                                    intRef4.element = 0;
                                }
                                int i5 = intRef.element;
                                int i6 = intRef2.element;
                                if (i5 >= i6) {
                                    i3 = i5;
                                } else {
                                    i3 = i6;
                                }
                                if (i5 >= i6) {
                                    i4 = 100;
                                } else {
                                    i4 = 178;
                                }
                                float fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(i4);
                                ValueAnimator duration = ValueAnimator.ofInt(1, 0).setDuration(300L);
                                final float f = fLJIIIZ2 / i3;
                                float f2 = 12;
                                float fLJIIIZ3 = UtilityKotlinExtentionsKt.LJIIIZ(f2);
                                int bottom = this.containerView.getBottom() - ((int) ((intRef2.element * f) + UtilityKotlinExtentionsKt.LJIIIZ(60)));
                                final float f3 = fLJIIIZ3 - intRef3.element;
                                final int i7 = bottom - intRef4.element;
                                final Ref.IntRef intRef5 = new Ref.IntRef();
                                final Ref.IntRef intRef6 = new Ref.IntRef();
                                final Ref.FloatRef floatRef = new Ref.FloatRef();
                                final Ref.IntRef intRef7 = new Ref.IntRef();
                                final Ref.IntRef intRef8 = new Ref.IntRef();
                                float f4 = bottom;
                                float fLJIIIZ4 = (intRef.element * f) + UtilityKotlinExtentionsKt.LJIIIZ(f2);
                                float fLJIIIZ5 = (intRef2.element * f) + UtilityKotlinExtentionsKt.LJIIIZ(44);
                                Context context = this.context;
                                if (context instanceof Activity) {
                                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                                    if (((Activity) context).getWindow() != null) {
                                        Context context2 = this.context;
                                        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context2).getWindow()) != null && fLJIIIZ4 > 0.0f && fLJIIIZ5 > 0.0f) {
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) fLJIIIZ4, (int) fLJIIIZ5, Bitmap.Config.ARGB_8888);
                                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                            canvas.translate(-fLJIIIZ3, (-f4) - C1503405np.LIZ(this.context));
                                            Context context3 = this.context;
                                            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context3).getWindow()).draw(canvas);
                                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), Bitmap.Config.ARGB_8888);
                                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                                            C1766370vxQ.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, 150);
                                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                            View view3 = this.contentView;
                                            RoundedBitmapDrawable roundedBitmapDrawable2 = new RoundedBitmapDrawable(C1621630sBy.LJIJI(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                                            roundedBitmapDrawable2.setBorder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1AFFFFFF"), 1.0f);
                                            float fLJIIIZ6 = UtilityKotlinExtentionsKt.LJIIIZ(f2);
                                            roundedBitmapDrawable2.setRadii(new float[]{fLJIIIZ6, fLJIIIZ6, fLJIIIZ6, fLJIIIZ6, fLJIIIZ6, fLJIIIZ6, fLJIIIZ6, fLJIIIZ6});
                                            view3.setBackground(roundedBitmapDrawable2);
                                        }
                                    }
                                }
                                duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.07f6
                                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                                    public final void onAnimationUpdate(ValueAnimator animation) {
                                        float fLJIIIZ7;
                                        IRoomAuthStatus roomAuthStatus2;
                                        Intrinsics.checkNotNullParameter(animation, "animation");
                                        float animatedFraction = animation.getAnimatedFraction();
                                        Ref.FloatRef floatRef2 = floatRef;
                                        float f5 = 1;
                                        float f6 = f5 - ((f5 - f) * animatedFraction);
                                        floatRef2.element = f6;
                                        intRef7.element = (int) (intRef.element * f6);
                                        intRef8.element = (int) (intRef2.element * f6);
                                        intRef5.element = (int) (intRef3.element + (f3 * animatedFraction));
                                        intRef6.element = (int) (intRef4.element + (i7 * animatedFraction));
                                        ImageView imageView3 = this.b;
                                        if (imageView3 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("dialogContainerImageView");
                                            imageView3 = null;
                                        }
                                        Ref.IntRef intRef9 = intRef7;
                                        Ref.IntRef intRef10 = intRef8;
                                        imageView3.getLayoutParams().width = intRef9.element;
                                        imageView3.getLayoutParams().height = intRef10.element;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, imageView3.getLayoutParams());
                                        C1958807f5 c1958807f5 = this;
                                        View view4 = c1958807f5.contentView;
                                        Ref.IntRef intRef11 = intRef7;
                                        Ref.IntRef intRef12 = intRef8;
                                        Ref.IntRef intRef13 = intRef5;
                                        Ref.IntRef intRef14 = intRef6;
                                        float f7 = 12;
                                        view4.getLayoutParams().width = (int) (intRef11.element + UtilityKotlinExtentionsKt.LJIIIZ(f7));
                                        ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                                        float f8 = intRef12.element;
                                        IRoom iRoom2 = c1958807f5.f;
                                        if (iRoom2 != null && (roomAuthStatus2 = iRoom2.getRoomAuthStatus()) != null && roomAuthStatus2.enableVerticalScreenShare()) {
                                            fLJIIIZ7 = UtilityKotlinExtentionsKt.LJIIIZ(52);
                                        } else {
                                            fLJIIIZ7 = UtilityKotlinExtentionsKt.LJIIIZ(f7);
                                        }
                                        layoutParams.height = (int) (f8 + fLJIIIZ7);
                                        view4.setX(intRef13.element);
                                        view4.setY(intRef14.element);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, view4.getLayoutParams());
                                    }
                                });
                                duration.setInterpolator(new AccelerateDecelerateInterpolator());
                                duration.start();
                                break;
                            }
                        }
                    }
                    break;
            }
        }
    }
}
