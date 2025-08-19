package com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle;

import X.C1621630sBy;
import X.C1E1J;
import X.C1E1S;
import X.C1E2I;
import X.C2278741E1d;
import X.C2279051E2i;
import X.C506010Jm8;
import X.C714000Rsp;
import X.InterfaceC1728110uxi;
import X.InterfaceC2279041E2h;
import X.InterfaceC2279161E2t;
import X.InterpolatorC300840Bjz;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveStatusTagApi;
import com.bytedance.android.formatapi.typer.TyperScene;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatLiveExplainSubtitleUI extends RipsUI<FormatLiveExplainSubtitleLogic, C1E1J> {
    public static final C1E1S Companion = new Object() { // from class: X.1E1S
    };
    public ConstraintLayout clContainer;
    public String curExplainSubtitle;
    public boolean hasChanged;
    public boolean isExplain;
    public boolean isLoadingShow;
    public final String loadingAnimUrl;
    public SimpleDraweeView sdvLoading;
    public String subtitleId;
    public TextView tvExplainSubtitle;
    public final Lazy typerService$delegate;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b86;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final InterfaceC2279041E2h getTyperService() {
        return (InterfaceC2279041E2h) this.typerService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C1E1J initialState() {
        return new C1E1J(new C714000Rsp("", 2), false, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public FormatLiveExplainSubtitleLogic provideLogic() {
        return new FormatLiveExplainSubtitleLogic(getInjectionAware());
    }

    public final void changeSubtitleMaxWidth() {
        int viewWidth;
        if (this.hasChanged) {
            return;
        }
        Context context = getMyView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IFormatLiveStatusTagApi iFormatLiveStatusTagApi = (IFormatLiveStatusTagApi) RipsDslKt.getRipsService(context, IFormatLiveStatusTagApi.class, RipsScene.FamiliarList);
        if (iFormatLiveStatusTagApi != null && (viewWidth = iFormatLiveStatusTagApi.getViewWidth()) > 0) {
            int screenWidth = ((ScreenUtils.getScreenWidth() - C1621630sBy.LIZJ(74.0f)) - C1621630sBy.LIZJ(20.0f)) - viewWidth;
            ConstraintLayout constraintLayout = this.clContainer;
            if (constraintLayout != null) {
                constraintLayout.setMaxWidth(screenWidth);
            }
            TextView textView = this.tvExplainSubtitle;
            if (textView != null) {
                textView.setMaxWidth(screenWidth - C1621630sBy.LIZJ(28.0f));
            }
            this.hasChanged = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveExplainSubtitleUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("http://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/format-client-resource/format_live_explain_subtitle_loading_anim.webp");
        this.loadingAnimUrl = StringBuilderCache.release(sb);
        this.curExplainSubtitle = "";
        this.subtitleId = "";
        this.typerService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(1));
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.clContainer = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.doz);
        this.tvExplainSubtitle = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id._1_w_res_0x7f0ab78c);
        this.sdvLoading = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.wz7);
        return viewOnCreateView;
    }

    public final void setLoadingVisibility(boolean z) {
        DraweeController controller;
        Animatable animatable;
        DraweeController controller2;
        Animatable animatable2;
        boolean z2 = this.isLoadingShow;
        if (z2 && z) {
            TextView textView = this.tvExplainSubtitle;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (!z2) {
            if (!z) {
                TextView textView2 = this.tvExplainSubtitle;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                    return;
                }
                return;
            }
        } else if (!z) {
            SimpleDraweeView simpleDraweeView = this.sdvLoading;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
            }
            TextView textView3 = this.tvExplainSubtitle;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            SimpleDraweeView simpleDraweeView2 = this.sdvLoading;
            if (simpleDraweeView2 != null && (controller = simpleDraweeView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
                animatable.stop();
            }
            this.isLoadingShow = false;
            return;
        }
        this.isLoadingShow = true;
        TextView textView4 = this.tvExplainSubtitle;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
        SimpleDraweeView simpleDraweeView3 = this.sdvLoading;
        if (simpleDraweeView3 != null) {
            simpleDraweeView3.setVisibility(0);
        }
        SimpleDraweeView simpleDraweeView4 = this.sdvLoading;
        if (simpleDraweeView4 == null || (controller2 = simpleDraweeView4.getController()) == null || (animatable2 = controller2.getAnimatable()) == null) {
            return;
        }
        animatable2.start();
    }

    public final void startAnimation(boolean z) {
        if (z) {
            changeSubtitleMaxWidth();
            ConstraintLayout constraintLayout = this.clContainer;
            if (constraintLayout != null) {
                TimonTransmit.android_view_View_postDelayed(constraintLayout, new Runnable() { // from class: X.0ho7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ConstraintLayout constraintLayout2 = this.a.clContainer;
                        if (constraintLayout2 != null) {
                            constraintLayout2.setVisibility(0);
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a.clContainer, "alpha", 0.0f, 1.0f);
                        objectAnimatorOfFloat.setDuration(230L);
                        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f));
                        objectAnimatorOfFloat.start();
                    }
                }, 330L);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.clContainer;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.clContainer, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(230L);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.42f, 0.0f, 0.58f, 1.0f));
        objectAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View myView) {
        Intrinsics.checkNotNullParameter(myView, "myView");
        super.onViewCreated(myView);
        SimpleDraweeView simpleDraweeView = this.sdvLoading;
        if (simpleDraweeView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(this.loadingAnimUrl);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainSubtitleUI.onViewCreated.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1E1J) obj).b);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506010Jm8(new ALambdaS933S0100000_49(this, 57)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainSubtitleUI.onViewCreated.3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1E1J) obj).c);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506010Jm8(new ALambdaS933S0100000_49(this, 58)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.explainsubtitle.FormatLiveExplainSubtitleUI.onViewCreated.5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C1E1J) obj).a;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506010Jm8(new ALambdaS933S0100000_49(this, 59)));
        TimonTransmit.android_view_View_postDelayed(myView, new Runnable() { // from class: X.1E1O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.changeSubtitleMaxWidth();
            }
        }, 1000L);
    }

    public final void typerSubtitle(String str, String str2) {
        InterfaceC2279041E2h typerService = getTyperService();
        if (typerService != null) {
            typerService.LJ(new C2278741E1d(str2, TyperScene.FORMAT_LIVE), new C2279051E2i(new C1E2I(50L, false)));
        }
        InterfaceC2279041E2h typerService2 = getTyperService();
        if (typerService2 != null) {
            typerService2.LIZJ(str2, new InterfaceC2279161E2t() { // from class: X.1E1G
                @Override // X.InterfaceC2279161E2t
                public final void LIZJ() {
                }

                @Override // X.InterfaceC2279161E2t
                public final void LIZ() {
                    this.LIZ.getLogic().mobSubtitleStart();
                }

                @Override // X.InterfaceC2279161E2t
                public final void LIZIZ() {
                    this.LIZ.getLogic().mobSubtitleEnd();
                }

                @Override // X.InterfaceC2279161E2t
                public final void LIZLLL(C1746880vRz data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    TextView textView = this.LIZ.tvExplainSubtitle;
                    if (textView != null) {
                        textView.setText(data.LIZ);
                    }
                }
            });
        }
        InterfaceC2279041E2h typerService3 = getTyperService();
        if (typerService3 != null) {
            typerService3.LJI(str2, str, true);
        }
    }

    public final void handleNewExplainSubtitle(final String str, final String str2, boolean z) {
        long j;
        TextView textView = this.tvExplainSubtitle;
        if (textView != null) {
            Runnable runnable = new Runnable() { // from class: X.1E1N
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.typerSubtitle(str, str2);
                }
            };
            if (z) {
                j = 0;
            } else {
                j = 330;
            }
            TimonTransmit.android_view_View_postDelayed(textView, runnable, j);
        }
    }
}
