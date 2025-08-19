package com.bytedance.android.livesdk.chatroom.ui.record;

import X.AnonymousClass0701;
import X.C07JV;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C851540XLx;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import Y.ACListenerS1S1200000_3;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS199S0100000_14;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class LandscapeQuickRecordWindow extends PopupWindow {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final VideoViewParams LJ;
    public final View.OnClickListener LJFF;
    public final boolean LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public final View LJIIIZ;
    public final View LJIIJ;
    public boolean LJIIJJI;
    public final FrameLayout LJIIL;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (this.LJIIJJI) {
            return;
        }
        this.LJIIJJI = true;
        ValueAnimator duration = ValueAnimator.ofInt(0, 1).setDuration(150L);
        int[] iArr = new int[2];
        View contentView = getContentView();
        if (contentView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView, iArr);
        }
        duration.addUpdateListener(new AUListenerS199S0100000_14(this, 5));
        duration.start();
    }

    public static void LIZ(LandscapeQuickRecordWindow landscapeQuickRecordWindow) {
        super.dismiss();
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        View view2;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, LandscapeQuickRecordWindow.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        if (!this.LJI && (view2 = this.LJII) != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view2, false);
        }
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.record.LandscapeQuickRecordWindow.showAtLocation.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i4;
                    InterfaceC1162704Zy<Rect> interfaceC1162704ZyLJJIIJ;
                    Rect value;
                    if (LandscapeQuickRecordWindow.this.LJ != null) {
                        final Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = LandscapeQuickRecordWindow.this.LJ.a;
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = LandscapeQuickRecordWindow.this.LJ.b;
                        final Ref.IntRef intRef3 = new Ref.IntRef();
                        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
                        if (c07jvLJIJI != null && (interfaceC1162704ZyLJJIIJ = c07jvLJIJI.LJJIIJ()) != null && (value = interfaceC1162704ZyLJJIIJ.getValue()) != null) {
                            i4 = value.left;
                        } else {
                            i4 = 0;
                        }
                        intRef3.element = i4;
                        final Ref.IntRef intRef4 = new Ref.IntRef();
                        VideoViewParams videoViewParams = LandscapeQuickRecordWindow.this.LJ;
                        intRef4.element = videoViewParams.c + videoViewParams.b;
                        if (intRef.element <= 0 || intRef2.element <= 0) {
                            intRef.element = C1621630sBy.LJIJ();
                            intRef2.element = C1621630sBy.LJIILLIIL();
                            intRef3.element = 0;
                            intRef4.element = C1621630sBy.LJIILLIIL();
                        }
                        int i5 = intRef.element;
                        int i6 = intRef2.element;
                        if (i5 < i6) {
                            i5 = i6;
                        }
                        ValueAnimator duration = ValueAnimator.ofInt(1, 0).setDuration(300L);
                        final float f = LandscapeQuickRecordWindow.this.LIZJ / i5;
                        final Ref.IntRef intRef5 = new Ref.IntRef();
                        final Ref.IntRef intRef6 = new Ref.IntRef();
                        final Ref.FloatRef floatRef = new Ref.FloatRef();
                        final Ref.IntRef intRef7 = new Ref.IntRef();
                        final Ref.IntRef intRef8 = new Ref.IntRef();
                        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                        final float f2 = LandscapeQuickRecordWindow.this.LIZLLL / f;
                        final Ref.IntRef intRef9 = new Ref.IntRef();
                        LandscapeQuickRecordWindow.this.update(0, 0, -1, -1);
                        final LandscapeQuickRecordWindow landscapeQuickRecordWindow = LandscapeQuickRecordWindow.this;
                        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.record.LandscapeQuickRecordWindow.showAtLocation.1.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                View view3;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                floatRef2.element = animation.getAnimatedFraction();
                                Ref.FloatRef floatRef3 = floatRef;
                                float f3 = 1;
                                float f4 = f3 - f;
                                Ref.FloatRef floatRef4 = floatRef2;
                                float f5 = f3 - (f4 * floatRef4.element);
                                floatRef3.element = f5;
                                Ref.IntRef intRef10 = intRef7;
                                intRef10.element = (int) (intRef.element * f5);
                                Ref.IntRef intRef11 = intRef8;
                                intRef11.element = (int) (intRef2.element * f5);
                                intRef9.element = (int) (f2 * f5);
                                Ref.IntRef intRef12 = intRef5;
                                int i7 = intRef3.element;
                                LandscapeQuickRecordWindow landscapeQuickRecordWindow2 = landscapeQuickRecordWindow;
                                float f6 = landscapeQuickRecordWindow2.LIZ - i7;
                                float f7 = floatRef4.element;
                                intRef12.element = (int) (i7 + (f6 * f7));
                                intRef6.element = (int) ((intRef4.element + ((landscapeQuickRecordWindow2.LIZIZ - r2) * f7)) - intRef11.element);
                                View view4 = landscapeQuickRecordWindow2.LJIIJ;
                                if (view4 != null) {
                                    ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    layoutParams.width = intRef10.element;
                                    layoutParams.height = intRef11.element;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
                                }
                                LandscapeQuickRecordWindow landscapeQuickRecordWindow3 = landscapeQuickRecordWindow;
                                if (landscapeQuickRecordWindow3.LJI && (view3 = landscapeQuickRecordWindow3.LJII) != null) {
                                    Ref.IntRef intRef13 = intRef9;
                                    UtilityKotlinExtentionsKt.LJIL(view3);
                                    ViewGroup.LayoutParams layoutParams2 = view3.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    layoutParams2.height = intRef13.element;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams2);
                                }
                                FrameLayout frameLayout = landscapeQuickRecordWindow.LJIIL;
                                Ref.IntRef intRef14 = intRef5;
                                Ref.IntRef intRef15 = intRef6;
                                ViewGroup.LayoutParams layoutParams3 = frameLayout.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                layoutParams3.width = -2;
                                layoutParams3.height = -2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams3);
                                frameLayout.setX(intRef14.element);
                                frameLayout.setY(intRef15.element);
                                if (floatRef2.element == 1.0f) {
                                    Observable<Long> observableTimer = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(landscapeQuickRecordWindow, 534), 332), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(372), 332));
                                }
                            }
                        });
                        duration.setInterpolator(new AccelerateDecelerateInterpolator());
                        duration.start();
                    }
                }
            });
        }
    }

    public static void LIZIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public LandscapeQuickRecordWindow(Activity context, Bitmap quickScreenShot, int i, int i2, float f, float f2, VideoViewParams videoViewParams, ACListenerS1S1200000_3 aCListenerS1S1200000_3, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(quickScreenShot, "quickScreenShot");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = videoViewParams;
        this.LJFF = aCListenerS1S1200000_3;
        this.LJI = z;
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d434e, (ViewGroup) null));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1gz_res_0x7f0ab2d7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIL = frameLayout;
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1hd_res_0x7f0ab2e9);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id.blb);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1g0_res_0x7f0ab2d8);
        this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1hb_res_0x7f0ab2e7);
        this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1hc_res_0x7f0ab2e8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getContentView(), new ACListenerS40S0100000_2(this, 621));
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(quickScreenShot.getWidth(), quickScreenShot.getHeight(), Bitmap.Config.ARGB_4444);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Rect rect = new Rect(0, 0, quickScreenShot.getWidth(), quickScreenShot.getHeight());
        RectF rectF = new RectF(rect);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        float f3 = 20;
        canvas.drawRoundRect(rectF, UtilityKotlinExtentionsKt.LJIIIZ(f3), UtilityKotlinExtentionsKt.LJIIIZ(f3), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(quickScreenShot, rect, rect, paint);
        if (imageView != null) {
            imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 620));
    }
}
