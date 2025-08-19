package com.bytedance.android.livesdk.chatroom.vs_impl.widget;

import X.AnonymousClass0701;
import X.C07JV;
import X.C0APP;
import X.C1602640rhL;
import X.C1637570sbg;
import X.C1696306dq;
import X.C847640X6x;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vs_impl.widget.BusinessScreenBarWidget;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessResourceConfigure;
import com.bytedance.android.livesdkapi.depend.model.live.vs.BusinessScreenBarConfigure;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class BusinessScreenBarWidget extends LiveRecyclableWidget {
    public HSImageView a;
    public FrameLayout b;
    public TextView c;
    public ViewGroup d;
    public LinkedList<BusinessConfigure> e;
    public boolean f;
    public ObjectAnimator h;
    public ObjectAnimator i;
    public Disposable j;
    public BusinessConfigure k;
    public boolean n;
    public CompositeDisposable g = new CompositeDisposable();
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS169S0100000_32 f6403m = new AObjectS169S0100000_32(this, 10);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38bc;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1162204Zt<MutableLiveData<Boolean>> interfaceC1162204ZtJ5;
        MutableLiveData<Boolean> value;
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
        if (c07jvLJIJI != null && (interfaceC1162204ZtJ5 = c07jvLJIJI.j5()) != null && (value = interfaceC1162204ZtJ5.getValue()) != null) {
            value.removeObserver(this.f6403m);
        }
        this.e = null;
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setController(null);
        }
        HSImageView hSImageView2 = this.a;
        if (hSImageView2 != null) {
            hSImageView2.setBackground(null);
        }
        th(0.0f, 8);
        this.g.dispose();
    }

    public final void Lg() {
        Integer numValueOf;
        ViewGroup.LayoutParams layoutParams;
        int iLIZLLL;
        this.n = PadConfigUtils.LIZJ();
        boolean zLJIIL = OrientationUtils.LJIIL();
        Boolean boolValueOf = null;
        if (this.n) {
            if (zLJIIL) {
                iLIZLLL = C847640X6x.LIZJ();
            } else {
                iLIZLLL = C847640X6x.LIZLLL();
            }
            numValueOf = Integer.valueOf(iLIZLLL);
        } else {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                numValueOf = Integer.valueOf(viewGroup.getWidth());
            }
            MatchRoomLandScapeAnimUtil.addOtherContainer$default(MatchRoomLandScapeAnimUtil.LIZ, "screenBar", this.containerView, false, true, true, 4, null);
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            HSImageView hSImageView = this.a;
            if (hSImageView != null && (layoutParams = hSImageView.getLayoutParams()) != null) {
                layoutParams.width = iIntValue;
                layoutParams.height = (int) (iIntValue * 0.16f);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initScreenBarSize, screen orientation ");
                DataCenter dataCenter = this.dataCenter;
                if (dataCenter != null) {
                    boolValueOf = Boolean.valueOf(DataCenterExtensionsKt.LIZLLL(dataCenter, true));
                }
                sb.append(boolValueOf);
                sb.append("screen bar width ");
                sb.append(layoutParams.width);
                sb.append(", height ");
                sb.append(layoutParams.height);
                ALogger.i("BusinessConfigure", StringBuilderCache.release(sb));
                HSImageView hSImageView2 = this.a;
                if (hSImageView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams);
                }
            }
        }
        MatchRoomLandScapeAnimUtil.addOtherContainer$default(MatchRoomLandScapeAnimUtil.LIZ, "screenBar", this.containerView, false, true, true, 4, null);
    }

    public final void Jg() {
        LinkedList<BusinessConfigure> linkedList;
        final BusinessConfigure businessConfigurePollFirst;
        BusinessScreenBarConfigure businessScreenBarConfigure;
        IImageModel iImageModel;
        List<String> urls;
        String str;
        String str2;
        IImageModel iImageModel2;
        IImageModel iImageModel3;
        BusinessScreenBarConfigure businessScreenBarConfigure2;
        BusinessResourceConfigure businessResourceConfigure;
        BusinessScreenBarConfigure businessScreenBarConfigure3;
        String str3;
        String str4;
        BusinessScreenBarConfigure businessScreenBarConfigure4;
        BusinessScreenBarConfigure businessScreenBarConfigure5;
        BusinessScreenBarConfigure businessScreenBarConfigure6;
        LinkedList<BusinessConfigure> linkedList2;
        InterfaceC1702406ep<C0APP> interfaceC1702406epLJJJJ;
        C0APP value;
        if (this.e == null) {
            C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.dataCenter, null);
            if (c07jvLJIJI != null && (interfaceC1702406epLJJJJ = c07jvLJIJI.LJJJJ()) != null && (value = interfaceC1702406epLJJJJ.getValue()) != null) {
                linkedList2 = value.LIZJ;
            } else {
                linkedList2 = null;
            }
            this.e = linkedList2;
        }
        LinkedList<BusinessConfigure> linkedList3 = this.e;
        if (linkedList3 != null && !linkedList3.isEmpty() && !this.f && (linkedList = this.e) != null && (businessConfigurePollFirst = linkedList.pollFirst()) != null) {
            BusinessResourceConfigure businessResourceConfigure2 = businessConfigurePollFirst.resourceConfig;
            if (businessResourceConfigure2 != null && (businessScreenBarConfigure = businessResourceConfigure2.screenBarConfigure) != null && (iImageModel = businessScreenBarConfigure.b) != null && (urls = iImageModel.getUrls()) != null && !urls.isEmpty() && !C1602640rhL.LIZLLL(businessConfigurePollFirst) && C1602640rhL.LIZ(businessConfigurePollFirst, C1696306dq.LIZ().getCurrentUserId())) {
                BusinessResourceConfigure businessResourceConfigure3 = businessConfigurePollFirst.resourceConfig;
                if (businessResourceConfigure3 != null && (businessScreenBarConfigure6 = businessResourceConfigure3.screenBarConfigure) != null) {
                    str = businessScreenBarConfigure6.d;
                } else {
                    str = null;
                }
                this.l = str;
                HSImageView hSImageView = this.a;
                if (hSImageView != null) {
                    hSImageView.setController(null);
                }
                HSImageView hSImageView2 = this.a;
                if (hSImageView2 != null) {
                    hSImageView2.setBackground(null);
                }
                Disposable disposable = this.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.j = null;
                FrameLayout frameLayout = this.b;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                ViewGroup viewGroup = this.d;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                BusinessResourceConfigure businessResourceConfigure4 = businessConfigurePollFirst.resourceConfig;
                if (businessResourceConfigure4 != null && (businessScreenBarConfigure5 = businessResourceConfigure4.screenBarConfigure) != null) {
                    str2 = businessScreenBarConfigure5.e;
                } else {
                    str2 = null;
                }
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                if (str2 != null && str2.length() > 0 && (businessResourceConfigure = businessConfigurePollFirst.resourceConfig) != null && (businessScreenBarConfigure3 = businessResourceConfigure.screenBarConfigure) != null && (str3 = businessScreenBarConfigure3.d) != null && str3.length() > 0) {
                    TextView textView = this.c;
                    if (textView != null) {
                        BusinessResourceConfigure businessResourceConfigure5 = businessConfigurePollFirst.resourceConfig;
                        if (businessResourceConfigure5 != null && (businessScreenBarConfigure4 = businessResourceConfigure5.screenBarConfigure) != null) {
                            str4 = businessScreenBarConfigure4.e;
                        } else {
                            str4 = null;
                        }
                        textView.setText(str4);
                    }
                    ViewGroup viewGroup2 = this.d;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                }
                BusinessResourceConfigure businessResourceConfigure6 = businessConfigurePollFirst.resourceConfig;
                if (businessResourceConfigure6 != null) {
                    BusinessScreenBarConfigure businessScreenBarConfigure7 = businessResourceConfigure6.screenBarConfigure;
                    if (businessScreenBarConfigure7 != null && businessScreenBarConfigure7.c == 2) {
                        this.k = businessConfigurePollFirst;
                        th(1.0f, 0);
                        HSImageView hSImageView3 = this.a;
                        if (hSImageView3 != null) {
                            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                            BusinessResourceConfigure businessResourceConfigure7 = businessConfigurePollFirst.resourceConfig;
                            if (businessResourceConfigure7 != null && (businessScreenBarConfigure2 = businessResourceConfigure7.screenBarConfigure) != null) {
                                iImageModel3 = businessScreenBarConfigure2.b;
                            } else {
                                iImageModel3 = null;
                            }
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(ImageLoader.LJIIZILJ(iImageModel3, null, null, false));
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
                            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0rkv
                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFailure(String str5, Throwable th) {
                                    IImageModel iImageModel4;
                                    BusinessScreenBarConfigure businessScreenBarConfigure8;
                                    this.LIZ.th(0.0f, 8);
                                    this.LIZ.Jg();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("load dynamic screen bar ");
                                    BusinessResourceConfigure businessResourceConfigure8 = businessConfigurePollFirst.resourceConfig;
                                    String message = null;
                                    if (businessResourceConfigure8 != null && (businessScreenBarConfigure8 = businessResourceConfigure8.screenBarConfigure) != null) {
                                        iImageModel4 = businessScreenBarConfigure8.b;
                                    } else {
                                        iImageModel4 = null;
                                    }
                                    sb.append(iImageModel4);
                                    sb.append(" fail, reason ");
                                    if (th != null) {
                                        message = th.getMessage();
                                    }
                                    sb.append(message);
                                    ALogger.e("BusinessConfigure", StringBuilderCache.release(sb));
                                }

                                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                                public final void onFinalImageSet(String str5, Object obj, Animatable animatable) {
                                    AnimatedDrawable2 animatedDrawable2;
                                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                        final BusinessScreenBarWidget businessScreenBarWidget = this.LIZ;
                                        final BusinessConfigure businessConfigure = businessConfigurePollFirst;
                                        animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0rkw
                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                                            }

                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                                            }

                                            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                                            public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                                                BusinessScreenBarConfigure businessScreenBarConfigure8;
                                                businessScreenBarWidget.Kg(true);
                                                IImageModel iImageModel4 = null;
                                                C1602640rhL.LIZJ("activity_ad_show", "video_bottom", businessScreenBarWidget.k, null);
                                                businessScreenBarWidget.Ig(Integer.valueOf(businessConfigure.displaySecond));
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("start show dynamic screen bar ");
                                                BusinessResourceConfigure businessResourceConfigure8 = businessConfigure.resourceConfig;
                                                if (businessResourceConfigure8 != null && (businessScreenBarConfigure8 = businessResourceConfigure8.screenBarConfigure) != null) {
                                                    iImageModel4 = businessScreenBarConfigure8.b;
                                                }
                                                sb.append(iImageModel4);
                                                ALogger.i("BusinessConfigure", StringBuilderCache.release(sb));
                                            }
                                        });
                                    }
                                }
                            });
                            hSImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                            return;
                        }
                        return;
                    }
                    BusinessScreenBarConfigure businessScreenBarConfigure8 = businessResourceConfigure6.screenBarConfigure;
                    if (businessScreenBarConfigure8 == null || (iImageModel2 = businessScreenBarConfigure8.b) == null) {
                        return;
                    }
                    Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel2);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    RxUtilKt.LIZIZ(observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, businessConfigurePollFirst, 89), BalanceExecutionNormalLow.ID), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, businessConfigurePollFirst, 90), BalanceExecutionNormalLow.ID)), this.g);
                    return;
                }
                return;
            }
            Jg();
        }
    }

    public final void Kg(boolean z) {
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        if (z) {
            this.j = Observable.timer(200L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 248), BalanceExecutionNormalLow.ID));
            return;
        }
        FrameLayout frameLayout = this.b;
        if (frameLayout == null) {
            return;
        }
        frameLayout.setVisibility(0);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        ALogger.i("BusinessConfigure", String.valueOf(this.n));
        super.onConfigurationChanged(newConfig);
        if (this.f) {
            th(0.0f, 8);
        }
        Lg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.g = new CompositeDisposable();
        th(0.0f, 8);
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0rkx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1162204Zt<MutableLiveData<Boolean>> interfaceC1162204ZtJ5;
                    MutableLiveData<Boolean> value;
                    this.a.Lg();
                    this.a.Jg();
                    C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(this.a.dataCenter, null);
                    if (c07jvLJIJI != null && (interfaceC1162204ZtJ5 = c07jvLJIJI.j5()) != null && (value = interfaceC1162204ZtJ5.getValue()) != null) {
                        value.observeForever(this.a.f6403m);
                    }
                }
            });
        }
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS41S0100000_3(this, 163));
        }
    }

    public final void Ig(Integer num) {
        if (num != null && num.intValue() > 0) {
            RxUtilKt.LIZIZ(Observable.timer(num.intValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 247), BalanceExecutionNormalLow.ID)), this.g);
            return;
        }
        ObjectAnimator objectAnimator = this.h;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.i;
        if (objectAnimator2 == null) {
            return;
        }
        objectAnimator2.start();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        HSImageView hSImageView;
        FrameLayout frameLayout;
        TextView textView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0rkz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.th(1.0f, 0);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.f = true;
            }
        });
        this.h = objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.contentView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat2.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0rky
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.f = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.th(0.0f, 8);
                BusinessScreenBarWidget businessScreenBarWidget = this.a;
                businessScreenBarWidget.f = false;
                HSImageView hSImageView2 = businessScreenBarWidget.a;
                if (hSImageView2 != null) {
                    hSImageView2.setBackground(null);
                }
                this.a.Jg();
            }
        });
        this.i = objectAnimatorOfFloat2;
        ViewGroup viewGroup = this.containerView;
        ViewGroup viewGroup2 = null;
        if (viewGroup != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ctg);
        } else {
            hSImageView = null;
        }
        this.a = hSImageView;
        ViewGroup viewGroup3 = this.containerView;
        if (viewGroup3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.wx3);
        } else {
            frameLayout = null;
        }
        this.b = frameLayout;
        ViewGroup viewGroup4 = this.containerView;
        if (viewGroup4 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._1tn_res_0x7f0ab4d8);
        } else {
            textView = null;
        }
        this.c = textView;
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.wx2);
        }
        this.d = viewGroup2;
    }

    public final void th(float f, int i) {
        boolean z;
        View view = this.contentView;
        if (view != null) {
            view.setVisibility(i);
        }
        HSImageView hSImageView = this.a;
        if (hSImageView != null) {
            hSImageView.setVisibility(i);
        }
        View view2 = this.contentView;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }
}
