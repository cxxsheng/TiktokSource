package X;

import Y.AConsumerS117S0100000_30;
import android.animation.Animator;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.os.Message;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.info.WidgetInfo;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.disposables.CompositeDisposable;
import t.TimonTransmit;

/* renamed from: X.0oZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482160oZ1 extends LiveRecyclableWidget implements WeakHandler.IHandler {
    public View a;
    public LottieAnimationView b;
    public TextView c;
    public AlphaAnimation d;
    public RunnableC1482180oZ3 e;
    public AlphaAnimation f;
    public final WeakHandler g;
    public float h;
    public float i;
    public int[] j;
    public boolean k;
    public final CompositeDisposable l;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37a9;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a140";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1482160oZ1() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "TaskFinishAnimationWidget_<init>_mHandler");
        this.g = weakHandler;
        this.h = 245.0f;
        this.i = -546.0f;
        this.j = null;
        this.k = false;
        this.l = new CompositeDisposable();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable = this.l;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        AlphaAnimation alphaAnimation = this.f;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
            this.f = null;
        }
        AlphaAnimation alphaAnimation2 = this.d;
        if (alphaAnimation2 != null) {
            alphaAnimation2.cancel();
            this.d = null;
        }
        if (this.e != null) {
            this.e = null;
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        InterfaceC1451880nmB lottiePlayService;
        if (message != null && message.what == 100 && (message.obj instanceof C1775590wCI) && (lottiePlayService = ((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).getLottiePlayService()) != null) {
            this.b.setVisibility(0);
            lottiePlayService.startLotteryFullAnimation((C1775590wCI) message.obj, this.b, true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = findViewById(R.id.z1n);
        this.c = (TextView) findViewById(R.id._08x_res_0x7f0ab0f5);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id._08w_res_0x7f0ab0f4);
        this.b = lottieAnimationView;
        lottieAnimationView.setVisibility(4);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.l.add(RxBus.LIZJ().LIZIZ(C1481620oY9.class).subscribe(new AConsumerS117S0100000_30(this, 219)));
        this.b.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0oZ2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                UIUtils.setViewVisibility(this.a.c, 8);
                C1482160oZ1 c1482160oZ1 = this.a;
                if (c1482160oZ1.k) {
                    UIUtils.setViewVisibility(c1482160oZ1.c, 8);
                    UIUtils.setViewVisibility(this.a.b, 8);
                    C1482160oZ1 c1482160oZ12 = this.a;
                    c1482160oZ12.a.setTranslationX(0.0f);
                    c1482160oZ12.a.setTranslationY(0.0f);
                    c1482160oZ12.a.setScaleX(1.0f);
                    c1482160oZ12.a.setScaleY(1.0f);
                    c1482160oZ12.a.setAlpha(1.0f);
                }
            }

            /* JADX WARN: Type inference failed for: r0v6, types: [X.0oZ3] */
            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                C1482160oZ1 c1482160oZ1 = this.a;
                if (c1482160oZ1.k) {
                    WidgetInfo widgetInfo = c1482160oZ1.getWidgetInfo(((IRoomService) ServiceManager.getService(IRoomService.class)).getTopRightBannerWidgetClass());
                    if (widgetInfo != null) {
                        int[] locationOnScreen = widgetInfo.getLocationOnScreen();
                        if (c1482160oZ1.j == null) {
                            int[] iArr = new int[2];
                            c1482160oZ1.j = iArr;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1482160oZ1.a, iArr);
                        }
                        c1482160oZ1.h = (locationOnScreen[0] + (widgetInfo.getContentViewWidth() * 0.75f)) - (c1482160oZ1.j[0] + ((c1482160oZ1.a.getWidth() * 1.0f) / 2.0f));
                        c1482160oZ1.i = (locationOnScreen[1] + ((widgetInfo.getContentViewHeight() * 1.0f) / 2.0f)) - (c1482160oZ1.j[1] + ((c1482160oZ1.b.getHeight() * 1.0f) / 2.0f));
                    }
                    PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("translationX", 0.0f, c1482160oZ1.h);
                    PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("translationY", 0.0f, c1482160oZ1.i);
                    PropertyValuesHolder propertyValuesHolderOfFloat3 = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.0f);
                    PropertyValuesHolder propertyValuesHolderOfFloat4 = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.0f);
                    Keyframe keyframeOfFloat = Keyframe.ofFloat(0.0f, 1.0f);
                    Keyframe keyframeOfFloat2 = Keyframe.ofFloat(0.6875f, 1.0f);
                    Keyframe keyframeOfFloat3 = Keyframe.ofFloat(1.0f, 0.0f);
                    keyframeOfFloat3.setInterpolator(new C1576205zZ());
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(c1482160oZ1.a, propertyValuesHolderOfFloat3, propertyValuesHolderOfFloat4, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2, PropertyValuesHolder.ofKeyframe("alpha", keyframeOfFloat, keyframeOfFloat2, keyframeOfFloat3));
                    objectAnimatorOfPropertyValuesHolder.setInterpolator(new C1576205zZ());
                    objectAnimatorOfPropertyValuesHolder.setDuration(640L);
                    objectAnimatorOfPropertyValuesHolder.setStartDelay(4300L);
                    objectAnimatorOfPropertyValuesHolder.start();
                    return;
                }
                UIUtils.setViewVisibility(c1482160oZ1.c, 0);
                final C1482160oZ1 c1482160oZ12 = this.a;
                c1482160oZ12.getClass();
                c1482160oZ12.f = new AlphaAnimation(0.0f, 1.0f);
                c1482160oZ12.d = new AlphaAnimation(1.0f, 0.0f);
                c1482160oZ12.f.setDuration(200L);
                c1482160oZ12.d.setDuration(200L);
                c1482160oZ12.e = new Runnable() { // from class: X.0oZ3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (c1482160oZ12.isViewValid()) {
                            C1482160oZ1 c1482160oZ13 = c1482160oZ12;
                            c1482160oZ13.c.startAnimation(c1482160oZ13.d);
                        }
                    }
                };
                C1482160oZ1 c1482160oZ13 = this.a;
                c1482160oZ13.c.startAnimation(c1482160oZ13.f);
                C1482160oZ1 c1482160oZ14 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1482160oZ14.c, c1482160oZ14.e, 1700L);
            }
        });
    }
}
