package com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component;

import X.C049J;
import X.C05HC;
import X.C1322390kPK;
import X.C1E0C;
import X.C1E11;
import X.C1E23;
import X.C506020Jm9;
import X.C969780bEb;
import X.InterfaceC1728110uxi;
import X.InterpolatorC300840Bjz;
import Y.AUListenerS231S0100000_49;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.format.ui.FormatHeadLineTextView;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsLiveDataDslKt;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class FormatLiveComponentContentPlayerUI extends RipsUI<FormatLiveComponentContentPlayerLogic, C969780bEb> {
    public static final C1E11 Companion = new Object() { // from class: X.1E11
    };
    public HybridCard coverCard;
    public FrameLayout coverCardContainer;
    public final Lazy formatOuterService$delegate;
    public FormatHeadLineTextView headLineTv;
    public ViewGroup openingChatArea;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b81;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final IFormatOuterService getFormatOuterService() {
        return (IFormatOuterService) this.formatOuterService$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C969780bEb initialState() {
        return new C969780bEb(0);
    }

    public final void updateOpenChatNickName(String str) {
        ViewGroup viewGroup;
        TextView textView;
        if (StringExtKt.isNotNullOrEmpty(str) && (viewGroup = this.openingChatArea) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._w_res_0x7f0a0691)) != null) {
            textView.setText(str);
        }
    }

    public final void updateOpenChatVisible(boolean z) {
        if (z) {
            ViewGroup viewGroup = this.openingChatArea;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.openingChatArea;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveComponentContentPlayerUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.formatOuterService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(28));
    }

    public final void updateOpenAvatarUri(String str) {
        ImageView imageView;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            ViewGroup viewGroup = this.openingChatArea;
            if (viewGroup != null) {
                imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a8z);
            } else {
                imageView = null;
            }
            ImageUtil.LJIIL(imageView, new ImageModel(str, CollectionsKt__CollectionsJVMKt.listOf(str)));
        }
    }

    public final void updateCoverCardVisible(boolean z) {
        String str;
        String strContainerId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ui change visible ");
        sb.append(z);
        C1322390kPK.LIZ("VIEW_ACT", StringBuilderCache.release(sb));
        HybridCard hybridCard = this.coverCard;
        if (hybridCard != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("show", Boolean.valueOf(z));
            C969780bEb value = getUiState().getValue();
            if (value != null && value.b) {
                str = "fade";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            pairArr[1] = TuplesKt.to("animation_type", str);
            HybridCard hybridCard2 = this.coverCard;
            if (hybridCard2 != null) {
                strContainerId = hybridCard2.containerId();
            } else {
                strContainerId = null;
            }
            pairArr[2] = TuplesKt.to("container_id", strContainerId);
            hybridCard.sendJsEvent("format_live_banner_show", MapsKt__MapsKt.mapOf(pairArr));
        }
    }

    public final void updateHeaderTv(boolean z) {
        if (z) {
            FormatHeadLineTextView formatHeadLineTextView = this.headLineTv;
            if (formatHeadLineTextView != null) {
                formatHeadLineTextView.setVisibility(0);
            }
            FormatHeadLineTextView formatHeadLineTextView2 = this.headLineTv;
            if (formatHeadLineTextView2 != null) {
                formatHeadLineTextView2.setAlpha(1.0f);
                return;
            }
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC300840Bjz(0.84f, 0.0f, 0.16f, 1.0f));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.1E0z
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                FormatHeadLineTextView formatHeadLineTextView3 = this.a.headLineTv;
                if (formatHeadLineTextView3 != null) {
                    formatHeadLineTextView3.setVisibility(8);
                }
            }
        });
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS231S0100000_49(this, 1));
        valueAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) throws Resources.NotFoundException {
        String strLJII;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float dimension;
        int navigationBarHeight;
        Resources resources;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        this.coverCardContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.fa3);
        this.openingChatArea = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.sln);
        this.headLineTv = (FormatHeadLineTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.kmt);
        FrameLayout frameLayout = this.coverCardContainer;
        if (frameLayout != null && (strLJII = C1E0C.LIZ().LJII()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLJII);
            sb.append("&animation_type=fade");
            this.coverCard = C05HC.LIZ(frameLayout, StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                Context context = viewOnCreateView.getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    dimension = resources.getDimension(R.dimen.__res_0x7f07032d);
                } else {
                    dimension = 0.0f;
                }
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                Context context2 = viewOnCreateView.getContext();
                if ((context2 instanceof Activity) && context2 != null) {
                    navigationBarHeight = DeviceUtils.getNavigationBarHeight(context2);
                } else {
                    navigationBarHeight = 0;
                }
                marginLayoutParams.topMargin = (int) (dimension - navigationBarHeight);
            }
        }
        return viewOnCreateView;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onViewCreated(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FormatHeadLineTextView formatHeadLineTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view);
        IFormatOuterService formatOuterService = getFormatOuterService();
        if (formatOuterService != null) {
            String strLJFF = formatOuterService.LJFF();
            if (C049J.LIZ(strLJFF) && (formatHeadLineTextView = this.headLineTv) != null) {
                C049J.LIZIZ(formatHeadLineTextView, strLJFF);
            }
        }
        ViewGroup viewGroup = this.openingChatArea;
        if (viewGroup != null) {
            final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.dfb);
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.a8z);
            final TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._w_res_0x7f0a0691);
            getLogic().setOpeningChatView(new C1E23() { // from class: X.1E0v
                @Override // X.C1E23
                public final void LIZJ() {
                }

                @Override // X.C1E23
                public final void LIZLLL(float f) {
                }

                @Override // X.C1E23
                public final void LJFF() {
                }

                @Override // X.C1E23
                public final void setVisible(boolean z) {
                }

                @Override // X.C1E23
                public final C1E26 LIZ() {
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    Intrinsics.checkNotNull(view2);
                    return new C2278681E0x(view2);
                }

                @Override // X.C1E23
                public final C1E26 LIZIZ() {
                    TextView textView3 = textView;
                    Intrinsics.checkNotNull(textView3);
                    return new C2278681E0x(textView3);
                }

                @Override // X.C1E23
                public final C1E26 LJ() {
                    TextView textView3 = textView2;
                    Intrinsics.checkNotNull(textView3);
                    return new C2278681E0x(textView3);
                }

                @Override // X.C1E23
                public final void LJI(String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    ViewGroup viewGroup2 = this.LIZ.openingChatArea;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    TextView textView3 = textView;
                    if (textView3 != null) {
                        textView3.setText(content);
                    }
                }
            });
        }
        final FormatHeadLineTextView formatHeadLineTextView2 = this.headLineTv;
        if (formatHeadLineTextView2 != null) {
            ViewGroup.LayoutParams layoutParams = formatHeadLineTextView2.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = DuxUnitExtensionKt.dp2px(369);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(formatHeadLineTextView2, marginLayoutParams);
            }
            getLogic().setHeadLineView(new C1E23() { // from class: X.1E0y
                @Override // X.C1E23
                public final C1E26 LIZ() {
                    return null;
                }

                @Override // X.C1E23
                public final C1E26 LIZIZ() {
                    return null;
                }

                @Override // X.C1E23
                public final void LIZJ() {
                }

                @Override // X.C1E23
                public final void LIZLLL(float f) {
                }

                @Override // X.C1E23
                public final C1E26 LJ() {
                    return null;
                }

                @Override // X.C1E23
                public final void LJFF() {
                }

                @Override // X.C1E23
                public final void setVisible(boolean z) {
                }

                @Override // X.C1E23
                public final void LJI(String content) {
                    Intrinsics.checkNotNullParameter(content, "content");
                    if (content.length() == 0) {
                        this.LIZ.updateHeaderTv(false);
                        return;
                    }
                    this.LIZ.updateHeaderTv(true);
                    FormatHeadLineTextView formatHeadLineTextView3 = formatHeadLineTextView2;
                    formatHeadLineTextView3.getClass();
                    formatHeadLineTextView3.setText(content, TextView.BufferType.NORMAL);
                }
            });
        }
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI.onViewCreated.4
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969780bEb) obj).d;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506020Jm9(new ALambdaS933S0100000_49(this, 63)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI.onViewCreated.6
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C969780bEb) obj).a);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506020Jm9(new ALambdaS933S0100000_49(this, 64)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI.onViewCreated.8
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C969780bEb) obj).e);
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506020Jm9(new ALambdaS933S0100000_49(this, 65)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI.onViewCreated.10
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969780bEb) obj).h;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506020Jm9(new ALambdaS933S0100000_49(this, 61)));
        RipsLiveDataDslKt.LIZIZ(getUiState(), new PropertyReference1Impl() { // from class: com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.component.FormatLiveComponentContentPlayerUI.onViewCreated.12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C969780bEb) obj).i;
            }
        }).observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C506020Jm9(new ALambdaS933S0100000_49(this, 62)));
    }
}
