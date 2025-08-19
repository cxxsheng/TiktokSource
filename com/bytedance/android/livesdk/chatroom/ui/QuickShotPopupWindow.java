package com.bytedance.android.livesdk.chatroom.ui;

import X.AnonymousClass0701;
import X.C07JV;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C851540XLx;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC18484075r;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS91S0100000_3;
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
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.ui.QuickShotPopupWindow;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class QuickShotPopupWindow extends PopupWindow implements View.OnTouchListener {
    public final int a;
    public final int b;
    public final long c;
    public final float d;
    public final VideoViewParams e;
    public final HSImageView f;
    public final View g;
    public boolean h;
    public float i;
    public float j;
    public final FrameLayout k;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (this.h) {
            return;
        }
        this.h = true;
        ValueAnimator duration = ValueAnimator.ofInt(0, 1).setDuration(150L);
        int[] iArr = new int[2];
        View contentView = getContentView();
        if (contentView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView, iArr);
        }
        int width = 0;
        final int i = iArr[0];
        View contentView2 = getContentView();
        if (contentView2 != null) {
            width = contentView2.getWidth();
        }
        final int i2 = -width;
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0O3l
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                View contentView3 = this.a.getContentView();
                if (contentView3 != null) {
                    float f = i;
                    contentView3.setX(f + ((i2 - f) * it.getAnimatedFraction()));
                }
                if (it.getAnimatedFraction() == 1.0f) {
                    QuickShotPopupWindow quickShotPopupWindow = this.a;
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        QuickShotPopupWindow.LIZ(quickShotPopupWindow);
                        return;
                    }
                    if (C1261570ipE.LIZIZ()) {
                        C851540XLx.LIZ(quickShotPopupWindow);
                    }
                    QuickShotPopupWindow.LIZ(quickShotPopupWindow);
                }
            }
        });
        duration.start();
    }

    public static void LIZ(QuickShotPopupWindow quickShotPopupWindow) {
        super.dismiss();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf;
        int scrollX;
        View contentView;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.i = motionEvent.getX();
            } else if (numValueOf != null) {
                if (numValueOf.intValue() == 2) {
                    this.j = motionEvent.getX() - this.i;
                    View contentView2 = getContentView();
                    if (contentView2 != null) {
                        contentView2.scrollBy(-((int) this.j), 0);
                    }
                    this.i = motionEvent.getX();
                    View contentView3 = getContentView();
                    if ((contentView3 == null || contentView3.getScrollX() <= 0) && (contentView = getContentView()) != null) {
                        contentView.scrollTo(0, 0);
                        return true;
                    }
                } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                    View contentView4 = getContentView();
                    if (contentView4 != null) {
                        scrollX = contentView4.getScrollX();
                    } else {
                        scrollX = 0;
                    }
                    if (scrollX > C1621630sBy.LIZJ(10.0f)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
                        return true;
                    }
                    View contentView5 = getContentView();
                    if (contentView5 != null) {
                        contentView5.scrollTo(0, 0);
                    }
                    this.i = 0.0f;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, QuickShotPopupWindow.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.QuickShotPopupWindow.showAtLocation.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i4;
                    InterfaceC1162704Zy<Rect> interfaceC1162704ZyLJJIIJ;
                    Rect value;
                    if (QuickShotPopupWindow.this.e != null) {
                        final Ref.IntRef intRef = new Ref.IntRef();
                        intRef.element = QuickShotPopupWindow.this.e.a;
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        intRef2.element = QuickShotPopupWindow.this.e.b;
                        final Ref.IntRef intRef3 = new Ref.IntRef();
                        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(null, null);
                        if (c07jvLJIJI != null && (interfaceC1162704ZyLJJIIJ = c07jvLJIJI.LJJIIJ()) != null && (value = interfaceC1162704ZyLJJIIJ.getValue()) != null) {
                            i4 = value.left;
                        } else {
                            i4 = 0;
                        }
                        intRef3.element = i4;
                        final Ref.IntRef intRef4 = new Ref.IntRef();
                        VideoViewParams videoViewParams = QuickShotPopupWindow.this.e;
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
                        ValueAnimator duration = ValueAnimator.ofInt(1, 0).setDuration(600L);
                        final float f = QuickShotPopupWindow.this.d / i5;
                        final Ref.IntRef intRef5 = new Ref.IntRef();
                        final Ref.IntRef intRef6 = new Ref.IntRef();
                        final Ref.FloatRef floatRef = new Ref.FloatRef();
                        final Ref.IntRef intRef7 = new Ref.IntRef();
                        final Ref.IntRef intRef8 = new Ref.IntRef();
                        final Ref.FloatRef floatRef2 = new Ref.FloatRef();
                        QuickShotPopupWindow.this.update(0, 0, -1, -1);
                        final QuickShotPopupWindow quickShotPopupWindow = QuickShotPopupWindow.this;
                        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.android.livesdk.chatroom.ui.QuickShotPopupWindow.showAtLocation.1.1
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                floatRef2.element = animation.getAnimatedFraction();
                                Ref.FloatRef floatRef3 = floatRef;
                                float f2 = 1;
                                float f3 = f2 - f;
                                Ref.FloatRef floatRef4 = floatRef2;
                                float f4 = f2 - (f3 * floatRef4.element);
                                floatRef3.element = f4;
                                Ref.IntRef intRef9 = intRef7;
                                intRef9.element = (int) (intRef.element * f4);
                                Ref.IntRef intRef10 = intRef8;
                                intRef10.element = (int) (intRef2.element * f4);
                                Ref.IntRef intRef11 = intRef5;
                                int i7 = intRef3.element;
                                QuickShotPopupWindow quickShotPopupWindow2 = quickShotPopupWindow;
                                float f5 = quickShotPopupWindow2.a - i7;
                                float f6 = floatRef4.element;
                                intRef11.element = (int) (i7 + (f5 * f6));
                                intRef6.element = (int) ((intRef4.element + ((quickShotPopupWindow2.b - r2) * f6)) - intRef10.element);
                                View view2 = quickShotPopupWindow2.g;
                                if (view2 != null) {
                                    view2.setAlpha(f2 - f6);
                                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    layoutParams.width = intRef9.element;
                                    layoutParams.height = intRef10.element;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                                    view2.setX(intRef11.element);
                                    view2.setY(r3.element);
                                }
                                HSImageView hSImageView = quickShotPopupWindow.f;
                                if (hSImageView != null) {
                                    Ref.IntRef intRef12 = intRef7;
                                    Ref.IntRef intRef13 = intRef8;
                                    Ref.IntRef intRef14 = intRef5;
                                    Ref.IntRef intRef15 = intRef6;
                                    ViewGroup.LayoutParams layoutParams2 = hSImageView.getLayoutParams();
                                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                    layoutParams2.width = intRef12.element;
                                    layoutParams2.height = intRef13.element;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams2);
                                    hSImageView.setX(intRef14.element);
                                    hSImageView.setY(intRef15.element);
                                }
                                if (floatRef2.element == 1.0f) {
                                    long j = quickShotPopupWindow.c;
                                    InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
                                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("status", ProfileManager.VERSION), TuplesKt.to("sessionId", String.valueOf(j)));
                                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                                    c274780Aj3.LIZ = "live";
                                    c274780Aj3.LJFF = "show";
                                    c274780Aj3.LIZIZ = "live_detail";
                                    interfaceC18484075rLJIIJJI.sendLog("livesdk_quick_shot_anim", mapMapOf, c274780Aj3, IRoom.class);
                                    Observable<Long> observableTimer = Observable.timer(2000L, TimeUnit.MILLISECONDS);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    observableTimer.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(quickShotPopupWindow, 458), 244), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(241), 244));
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

    public QuickShotPopupWindow(Activity context, Bitmap quickScreenShot, int i, int i2, long j, float f, VideoViewParams videoViewParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(quickScreenShot, "quickScreenShot");
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = f;
        this.e = videoViewParams;
        setContentView(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d434f, (ViewGroup) null));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1gz_res_0x7f0ab2d7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.k = frameLayout;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1hd_res_0x7f0ab2e9);
        this.f = hSImageView;
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContentView(), R.id._1he_res_0x7f0ab2ea);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(this, 618));
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66FFFFFF");
        int iLJIIIZ = (int) UtilityKotlinExtentionsKt.LJIIIZ(2.0f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(quickScreenShot.getWidth(), quickScreenShot.getHeight(), Bitmap.Config.ARGB_4444);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Rect rect = new Rect(0, 0, quickScreenShot.getWidth(), quickScreenShot.getHeight());
        RectF rectF = new RectF(rect);
        int i3 = iLJIIIZ * 2;
        RectF rectF2 = new RectF(new Rect(iLJIIIZ, iLJIIIZ, quickScreenShot.getWidth() - i3, quickScreenShot.getHeight() - i3));
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        canvas.drawARGB(0, 0, 0, 0);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        float f2 = 20;
        canvas.drawRoundRect(rectF, UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(quickScreenShot, rect, rect, paint);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        paint2.setStrokeWidth(UtilityKotlinExtentionsKt.LJIIIZ(5));
        canvas.drawRoundRect(rectF2, UtilityKotlinExtentionsKt.LJIIIZ(f2), UtilityKotlinExtentionsKt.LJIIIZ(f2), paint2);
        if (hSImageView != null) {
            hSImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            hSImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hSImageView, this);
        }
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
    }
}
