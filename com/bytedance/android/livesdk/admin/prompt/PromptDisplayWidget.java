package com.bytedance.android.livesdk.admin.prompt;

import X.C066Z;
import X.C0XNL;
import X.C1627510sLS;
import X.C1639706Nk;
import X.C183P;
import X.C1870907Ei;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1702306eo;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS210S0200000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.livesdk.admin.prompt.PromptDisplayWidget;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class PromptDisplayWidget extends LiveWidget implements View.OnClickListener {
    public Disposable b;
    public C1870907Ei c;
    public final CompositeDisposable a = new CompositeDisposable();
    public final Lazy d = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 55));

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3abb;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    public final PrompterDataContext Kg() {
        return (PrompterDataContext) this.d.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Set<C1639706Nk> set;
        super.onDestroy();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("PrompterDataContext");
        if (!(c1627510sLSLJFF instanceof PrompterDataContext)) {
            c1627510sLSLJFF = null;
        }
        PrompterDataContext prompterDataContext = (PrompterDataContext) c1627510sLSLJFF;
        if (prompterDataContext != null && (set = prompterDataContext.d) != null) {
            for (C1639706Nk c1639706Nk : set) {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                C066Z c066z = PrompterDataContext.f;
                User user = c1639706Nk.LIZIZ;
                c066z.getClass();
                iLiveLoggerLIZLLL.sendLogAsync("livesdk_valid_prompter", C066Z.LIZIZ(user), Room.class, C274780Aj3.class);
            }
        }
        this.a.clear();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super.onCreate();
        C1627510sLS c1627510sLS = null;
        Lg(null);
        Disposable disposableSubscribe = Kg().Zk1().onValueChanged().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 154), 74));
        if (disposableSubscribe != null) {
            this.a.add(disposableSubscribe);
        }
        if (this.isViewValid) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.containerView);
        }
        PrompterDataContext prompterDataContextKg = Kg();
        prompterDataContextKg.getClass();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(RoomContext.class);
        if (c1627510sLSLJFF instanceof RoomContext) {
            c1627510sLS = c1627510sLSLJFF;
        }
        MiddlewareRoomContext middlewareRoomContext = (MiddlewareRoomContext) c1627510sLS;
        if (middlewareRoomContext != null && (interfaceC1702306eoIsAnchor = middlewareRoomContext.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            middlewareRoomContext.LJIIL().LIZ(new ALambdaS887S0100000_3(prompterDataContextKg, 155));
        }
        this.contentView.setPivotX(this.containerView.getWidth() / 2.0f);
        this.contentView.setPivotY(this.containerView.getHeight() / 2.0f);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Ig(this, view);
        } else {
            OperateMonitor.onClick(view, PromptDisplayWidget.class.getName());
            Ig(this, view);
        }
    }

    public final void Jg(C1870907Ei c1870907Ei) {
        TextView textView = (TextView) findViewById(R.id._21o_res_0x7f0abc68);
        if (textView != null) {
            textView.setText(c1870907Ei.b.getRealNickName());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        TextView textView2 = (TextView) findViewById(R.id._21m_res_0x7f0abc66);
        if (textView2 != null) {
            textView2.setText(c1870907Ei.a);
        }
        View viewFindViewById = findViewById(R.id.iv_close);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        }
        if (c1870907Ei.c <= 0) {
            c1870907Ei.c = 10;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prompt duration <= 0, force changed to ");
            sb.append(c1870907Ei.c);
            ALogger.w("PromptDisplayWidget", StringBuilderCache.release(sb));
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = Observable.timer(c1870907Ei.c, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 153), 74));
        Kg().al1("livesdk_prompt_panel_show");
    }

    public final void Lg(C1870907Ei c1870907Ei) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prompt update: ");
        sb.append(this.c);
        sb.append(" -> ");
        sb.append(c1870907Ei);
        ALogger.i("PromptDisplayWidget", StringBuilderCache.release(sb));
        C1870907Ei c1870907Ei2 = this.c;
        if (this.isViewValid && (c1870907Ei2 != null || c1870907Ei != null)) {
            if (this.containerView.getChildCount() <= 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.contentView.getContext()), R.layout.__res_0x7f0d3abb, this.containerView, false);
                this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.containerView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            if (c1870907Ei2 == null) {
                if (c1870907Ei != null) {
                    this.contentView.setScaleX(0.0f);
                    this.contentView.setScaleY(0.0f);
                    this.contentView.setVisibility(0);
                    View contentView = this.contentView;
                    Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                    AnimatorSet animatorSetScaleAnimatorOf = AnimatorUtilsKt.scaleAnimatorOf(contentView, 1.0f);
                    animatorSetScaleAnimatorOf.setDuration(250L);
                    animatorSetScaleAnimatorOf.start();
                    Jg(c1870907Ei);
                }
            } else if (c1870907Ei == null) {
                this.contentView.setScaleX(1.0f);
                this.contentView.setScaleY(1.0f);
                View contentView2 = this.contentView;
                Intrinsics.checkNotNullExpressionValue(contentView2, "contentView");
                AnimatorSet animatorSetScaleAnimatorOf2 = AnimatorUtilsKt.scaleAnimatorOf(contentView2, 0.0f);
                animatorSetScaleAnimatorOf2.setDuration(250L);
                TimonTransmit.android_animation_Animator_addListener(animatorSetScaleAnimatorOf2, new AnimatorListenerAdapter() { // from class: X.06GO
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PromptDisplayWidget promptDisplayWidget = this.a;
                        if (promptDisplayWidget.isViewValid) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(promptDisplayWidget.containerView);
                        }
                    }
                });
                animatorSetScaleAnimatorOf2.start();
            } else {
                final View view = this.contentView;
                final int height = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._21m_res_0x7f0abc66).getHeight();
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.contentView.getContext()), R.layout.__res_0x7f0d3abb, this.containerView, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setAlpha(0.0f);
                this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                this.containerView.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                Jg(c1870907Ei);
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new Runnable() { // from class: X.06V9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._21m_res_0x7f0abc66).getHeight();
                        if (height != height2) {
                            ValueAnimator duration = ObjectAnimator.ofInt(view.getHeight(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.getHeight()).setDuration(150L);
                            duration.addUpdateListener(new AUListenerS210S0200000_3(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, 0));
                            duration.start();
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._21m_res_0x7f0abc66);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTranslationY(height2);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2.setAlpha(1.0f);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().translationYBy(-height2).setDuration(150L).start();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._21m_res_0x7f0abc66).animate().translationYBy(-height).setDuration(150L).start();
                    }
                });
                view.animate().alpha(0.0f).setDuration(200L).setListener(new AnimatorListenerAdapter() { // from class: X.068A
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        ViewGroup viewGroup;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PromptDisplayWidget promptDisplayWidget = this.a;
                        if (promptDisplayWidget.isViewValid && (viewGroup = promptDisplayWidget.containerView) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        }
                    }
                }).start();
            }
        }
        this.c = c1870907Ei;
    }

    public static void Ig(PromptDisplayWidget promptDisplayWidget, View v) {
        promptDisplayWidget.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        User user = null;
        if (v.getId() == R.id._21o_res_0x7f0abc68) {
            C1870907Ei value = promptDisplayWidget.Kg().Zk1().getValue();
            if (value != null) {
                user = value.b;
            }
            if (user != null) {
                promptDisplayWidget.dataCenter.lambda$put$1("cmd_show_user_profile", new UserProfileEvent(user));
            }
        } else if (v.getId() == R.id.iv_close) {
            Disposable disposable = promptDisplayWidget.b;
            if (disposable != null) {
                disposable.dispose();
            }
            promptDisplayWidget.Lg(null);
            PrompterDataContext prompterDataContextKg = promptDisplayWidget.Kg();
            prompterDataContextKg.al1("livesdk_prompt_panel_close");
            prompterDataContextKg.bl1(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + promptDisplayWidget.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.admin.pro245.PromptDisplayWidget", "com_bytedance_android_livesdk_admin_prompt_PromptDisplayWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
