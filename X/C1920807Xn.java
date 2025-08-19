package X;

import Y.AConsumerS91S0100000_3;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.AnchorStatusViewModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.WidgetVisibilityChangeEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1920807Xn extends LiveRecyclableWidget {
    public TextView a;
    public HSImageView b;
    public View c;
    public View d;
    public ImageView e;
    public ImageView f;
    public ImageView g;
    public ImageView h;
    public HSImageView i;
    public Float j;
    public Animator k;
    public Animator l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f1270m = new CompositeDisposable();
    public final int n = 28;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d37b4;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        CompositeDisposable compositeDisposable = this.f1270m;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public static ShapeDrawable Ig(final int[] iArr) {
        RoundRectShape roundRectShape = new RoundRectShape(new float[]{30.0f, 30.0f, 0.0f, 0.0f, 0.0f, 0.0f, 30.0f, 30.0f}, new RectF(3.0f, 3.0f, 0.0f, 3.0f), new float[]{27.0f, 27.0f, 0.0f, 0.0f, 0.0f, 0.0f, 27.0f, 27.0f});
        ShapeDrawable.ShaderFactory shaderFactory = new ShapeDrawable.ShaderFactory() { // from class: X.07Xp
            @Override // android.graphics.drawable.ShapeDrawable.ShaderFactory
            public final Shader resize(int i, int i2) {
                int[] iArr2 = iArr;
                Intrinsics.checkNotNull(iArr2);
                return new LinearGradient(0.0f, 0.0f, i, 0.0f, iArr2, (float[]) null, Shader.TileMode.CLAMP);
            }
        };
        ShapeDrawable shapeDrawable = new ShapeDrawable(roundRectShape);
        shapeDrawable.setShaderFactory(shaderFactory);
        return shapeDrawable;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = findViewById(R.id.htl);
        this.a = (TextView) findViewById(R.id.htw);
        this.b = (HSImageView) findViewById(R.id.iv_left_icon);
        this.d = findViewById(R.id.hts);
        this.e = (ImageView) findViewById(R.id.m_u_res_0x7f0a594a);
        this.f = (ImageView) findViewById(R.id.m_9_res_0x7f0a5909);
        this.g = (ImageView) findViewById(R.id.no__res_0x7f0a5be0);
        this.h = (ImageView) findViewById(R.id.htd);
        this.i = (HSImageView) findViewById(R.id.htf);
        TextView textView = this.a;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.requestFocus();
        }
        TextView textView3 = this.a;
        if (textView3 != null) {
            textView3.setSelected(true);
        }
        TextView textView4 = this.a;
        if (textView4 != null) {
            textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061e17));
        }
        TextView textView5 = this.a;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new View.OnClickListener() { // from class: X.06Nh
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1639406Nh.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1639406Nh viewOnClickListenerC1639406Nh, View view) {
                    viewOnClickListenerC1639406Nh.getClass();
                    C07X7.LIZ();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.fl1(new C1639606Nj());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1639406Nh.toString());
                            sb.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ent.AnchorStatusPanelEntranceWidget$onInit$1", "com_bytedance_android_live_broadcast_entrance_AnchorStatusPanelEntranceWidget$onInit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.06Ni
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC1639506Ni.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1639506Ni viewOnClickListenerC1639506Ni, View view2) {
                    viewOnClickListenerC1639506Ni.getClass();
                    C07X7.LIZ();
                    String simpleName = null;
                    AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
                    if (anchorStatusViewModelLIZ != null) {
                        anchorStatusViewModelLIZ.fl1(new C1639606Nj());
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1639506Ni.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ent.AnchorStatusPanelEntranceWidget$onInit$3", "com_bytedance_android_live_broadcast_entrance_AnchorStatusPanelEntranceWidget$onInit$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFFFF")};
        View view2 = this.d;
        if (view2 != null) {
            view2.setBackground(Ig(iArr));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        int iLIZJ;
        float fLJIIJJI;
        InterfaceC1162204Zt<InterfaceC1920907Xo> interfaceC1162204ZtCl1;
        Observable<InterfaceC1920907Xo> observableOnValueChanged;
        Disposable disposableSubscribe;
        TextPaint paint;
        this.j = Float.valueOf(UtilityKotlinExtentionsKt.LJIIJJI(ScreenUtils.getScreenWidth()) - 168);
        View view = this.c;
        if (view != null) {
            iLIZJ = view.getWidth();
        } else {
            iLIZJ = C1621630sBy.LIZJ(28.0f);
        }
        TextView textView = this.a;
        if (textView != null && (paint = textView.getPaint()) != null) {
            fLJIIJJI = UtilityKotlinExtentionsKt.LJIIJJI(paint.measureText("直播状态"));
        } else {
            fLJIIJJI = 0.0f;
        }
        float f = this.n + fLJIIJJI + 2;
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        this.k = Jg(this.c, iLIZJ, (int) C1621630sBy.LIZIZ(f));
        this.l = Jg(this.d, iLIZJ, (int) C1621630sBy.LIZIZ(f));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(this.k, this.l);
        animatorSet.setDuration(100L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.bytedance.android.live.broadcast.entrance.AnchorStatusPanelEntranceWidget$initEntrance$1$1
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ String b = "直播状态";

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                this.a.getClass();
                TextView textView2 = this.a.a;
                if (textView2 != null) {
                    textView2.setText(this.b);
                }
            }
        });
        animatorSet.start();
        AnchorStatusViewModel anchorStatusViewModelLIZ = C1902007Qh.LIZ(C04YG.LIZLLL(RoomContext.R9, null, 0L, 3));
        if (anchorStatusViewModelLIZ != null && (interfaceC1162204ZtCl1 = anchorStatusViewModelLIZ.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 4), 4))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f1270m);
        }
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(WidgetVisibilityChangeEvent.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS906S0100000_22(this, 55), 4));
        if (disposableSubscribe2 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.f1270m);
        }
    }

    public static ValueAnimator Jg(View view, int i, int i2) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i, i2);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(view, 24));
        return valueAnimatorOfInt;
    }
}
