package X;

import Y.AObserverS256S0100000_26;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAiVoiceInputExperiment;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputImageModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiPageState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.voice.VoiceInputMode$updateAiAsrState$1;
import com.ss.android.ugc.aweme.search.asr.ability.AbsAsrAbility;
import com.ss.android.ugc.aweme.search.asr.ability.AsrSignalEnum;
import com.ss.android.ugc.aweme.search.asr.ui.AsrVisualizerView;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.state.InputMode;
import com.ss.android.ugc.aweme.search.component.ui.input.state.VoiceInputEndEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceBoardCloseEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceBoardShowEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceBoardTimeEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceButtonClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceWindowClickEvent;
import com.ss.android.ugc.aweme.search.component.ui.mob.AiVoiceWindowShowEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201690hGe {
    public final FragmentActivity LIZ;
    public final SearchAIInputEditBar LIZIZ;
    public final ConstraintLayout LIZJ;
    public final FrameLayout LIZLLL;
    public final TextView LJ;
    public final View LJFF;
    public final SearchAiVoiceInputExperiment.Config LJI;
    public final View LJII;
    public final View LJIIIIZZ;
    public final LottieAnimationView LJIIIZ;
    public final View LJIIJ;
    public final LottieAnimationView LJIIJJI;
    public final AsrVisualizerView LJIIL;
    public final View LJIILIIL;
    public final ViewGroup LJIILJJIL;
    public final View LJIILL;
    public final View LJIILLIIL;
    public C10867046s LJIIZILJ;
    public final View LJIJ;
    public final String LJIJI;
    public final FrameLayout LJIJJ;
    public final C1201380hG9 LJIJJLI;
    public final RunnableC10868046t LJIL;
    public String LJJ;
    public String LJJI;
    public String LJJIFFI;
    public String LJJII;
    public String LJJIII;
    public long LJJIIJ;
    public final C1201720hGh LJJIIJZLJL;
    public final C1201710hGg LJJIIZ;

    public final SearchAiViewModel LIZJ() {
        return C517580KBl.LIZ(this.LIZ);
    }

    public final String LIZIZ() {
        InputMode value;
        NextLiveData<InputMode> nextLiveData;
        if (this.LJI.getEnablePressInputboxStartAsr()) {
            SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
            if (searchAiViewModelLIZJ != null && (nextLiveData = searchAiViewModelLIZJ.r) != null) {
                value = nextLiveData.getValue();
            } else {
                value = null;
            }
            if (value == InputMode.MANUAL) {
                return "ai_chat_keyboard";
            }
            return "ai_chat_vioce_button";
        }
        return "";
    }

    public final void LIZLLL() {
        LinearLayout linearLayout;
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ;
        LinearLayout linearLayout2;
        View view = this.LJIILLIIL;
        if (view != null) {
            view.setVisibility(8);
        }
        ViewGroup viewGroup = this.LJIILJJIL;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIIZILJ);
        }
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ2 = this.LIZIZ.LJIIIIZZ();
        if (searchAIInputImageModuleLJIIIIZZ2 != null && (linearLayout = searchAIInputImageModuleLJIIIIZZ2.LJIILIIL) != null && linearLayout.getVisibility() == 8 && this.LIZIZ.LJII() && (searchAIInputImageModuleLJIIIIZZ = this.LIZIZ.LJIIIIZZ()) != null && (linearLayout2 = searchAIInputImageModuleLJIIIIZZ.LJIILIIL) != null) {
            linearLayout2.setVisibility(0);
        }
    }

    public final void LJ() {
        NextLiveData<Boolean> nextLiveData;
        if (C0X3B.LIZ()) {
            this.LJIJJ.setBackgroundResource(R.drawable.__res_0x7f08532a);
            this.LJIIJJI.setBackgroundResource(R.drawable.__res_0x7f080a38);
            this.LJIIL.setBackgroundResource(R.drawable.__res_0x7f080a38);
            C10867046s c10867046s = this.LJIIZILJ;
            if (c10867046s != null) {
                c10867046s.setAlpha(1.0f);
            }
            this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060198));
        } else {
            this.LJIIJJI.setBackgroundResource(R.drawable.__res_0x7f080a37);
            this.LJIIL.setBackgroundResource(R.drawable.__res_0x7f080a37);
        }
        this.LJ.setText(R.string.__res_0x7f117838);
        SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
        if (searchAiViewModelLIZJ != null && (nextLiveData = searchAiViewModelLIZJ.s) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            C1381930lxM.LIZ(this.LIZ, 50L);
        }
    }

    public final void LJFF() {
        NextLiveData<Boolean> nextLiveData;
        if (C0X3B.LIZ()) {
            this.LJIJJ.setBackgroundResource(R.drawable.__res_0x7f08532a);
            this.LJIIJJI.setBackgroundResource(R.drawable.__res_0x7f080a3a);
            this.LJIIL.setBackgroundResource(R.drawable.__res_0x7f080a3a);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMoveOutside: ");
            sb.append(System.currentTimeMillis() - this.LJJIIJ);
            C1200500hEj.LIZIZ("VoiceInputMode", StringBuilderCache.release(sb));
            C10867046s c10867046s = this.LJIIZILJ;
            if (c10867046s != null) {
                c10867046s.setAlpha(0.65f);
            }
            this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f061bb8));
        } else {
            this.LJIIJJI.setBackgroundResource(R.drawable.__res_0x7f080a39);
            this.LJIIL.setBackgroundResource(R.drawable.__res_0x7f080a39);
        }
        this.LJ.setText(R.string.__res_0x7f117839);
        SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
        if (searchAiViewModelLIZJ != null && (nextLiveData = searchAiViewModelLIZJ.s) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
            C1381930lxM.LIZ(this.LIZ, 50L);
        }
    }

    public final void LJI() {
        String enterFrom;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        String enterFrom2;
        String str;
        String str2;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        boolean z;
        float f;
        SearchAIInputEditBar searchAIInputEditBar;
        C1203550hJe c1203550hJe;
        C1203580hJh c1203580hJh;
        NextLiveData<Boolean> nextLiveData;
        LinearLayout linearLayout;
        SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ;
        LinearLayout linearLayout2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(TeaAgent.getServerDeviceId());
        this.LJJ = StringBuilderCache.release(sb);
        this.LJJIFFI = this.LJIJI;
        AFLambdaS384S0000000_26 aFLambdaS384S0000000_26 = AFLambdaS384S0000000_26.get$arr$(80);
        SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
        if (searchAiViewModelLIZJ != null) {
            aFLambdaS384S0000000_26.invoke(searchAiViewModelLIZJ);
        }
        this.LJIJJLI.LIZ.LJIIL(this.LJJ);
        if (C0X3B.LIZ()) {
            View view = this.LJIILL;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.LJIJ;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            SearchAIInputImageModule searchAIInputImageModuleLJIIIIZZ2 = this.LIZIZ.LJIIIIZZ();
            if (searchAIInputImageModuleLJIIIIZZ2 != null && (linearLayout = searchAIInputImageModuleLJIIIIZZ2.LJIILIIL) != null && linearLayout.getVisibility() == 0 && (searchAIInputImageModuleLJIIIIZZ = this.LIZIZ.LJIIIIZZ()) != null && (linearLayout2 = searchAIInputImageModuleLJIIIIZZ.LJIILIIL) != null) {
                linearLayout2.setVisibility(8);
            }
        }
        LJI();
        String str3 = null;
        if (this.LJIJJLI.LIZ.LJIIZILJ() && this.LJIJJLI.LIZIZ) {
            SearchAiViewModel searchAiViewModelLIZJ2 = LIZJ();
            if (searchAiViewModelLIZJ2 != null && (nextLiveData = searchAiViewModelLIZJ2.s) != null) {
                nextLiveData.setValue(Boolean.TRUE);
            }
            this.LJJIIJ = System.currentTimeMillis();
            this.LIZLLL.setVisibility(4);
            this.LJFF.setVisibility(0);
            this.LJ.setVisibility(0);
            this.LJ.setText(R.string.__res_0x7f117838);
            if (C0X3B.LIZ()) {
                this.LJ.setBackgroundResource(R.drawable.__res_0x7f080a36);
            }
            boolean z2 = C0X3B.LIZ;
            if (z2) {
                SearchAiViewModel searchAiViewModelLIZJ3 = LIZJ();
                if (searchAiViewModelLIZJ3 != null && (searchAIInputEditBar = searchAiViewModelLIZJ3.E) != null && (c1203550hJe = searchAIInputEditBar.LJJIII) != null && (c1203580hJh = c1203550hJe.LJIIL) != null && c1203580hJh.LIZIZ == 2) {
                    z = true;
                } else {
                    z = false;
                }
                View view3 = this.LJIILLIIL;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                View view4 = this.LJIILLIIL;
                if (view4 != null) {
                    view4.setAlpha(1.0f);
                }
                ViewGroup viewGroup = this.LJIILJJIL;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJIIZILJ);
                }
                C10867046s c10867046s = new C10867046s(this.LIZ);
                this.LJIIZILJ = c10867046s;
                ViewGroup viewGroup2 = this.LJIILJJIL;
                if (z) {
                    f = 0.25f;
                } else {
                    f = 0.45f;
                }
                if (viewGroup2 != null && (viewGroup2 instanceof ConstraintLayout) && viewGroup2.indexOfChild(c10867046s) == -1) {
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                    layoutParams.startToStart = 0;
                    layoutParams.endToEnd = 0;
                    layoutParams.topToTop = 0;
                    layoutParams.bottomToBottom = 0;
                    layoutParams.verticalBias = f;
                    viewGroup2.addView(c10867046s, layoutParams);
                }
            }
            if (this.LJI.enableAudioVisualizer()) {
                this.LJIIL.setVisibility(0);
                if (C0X3B.LIZ()) {
                    this.LJIJJ.setBackgroundResource(R.drawable.__res_0x7f08532a);
                    this.LJIIL.setBackgroundResource(R.drawable.__res_0x7f080a38);
                } else {
                    this.LJIIL.setBackgroundResource(R.drawable.__res_0x7f080a37);
                }
            } else {
                this.LJIIJJI.setVisibility(0);
                this.LJIIJJI.playAnimation();
                if (C0X3B.LIZ()) {
                    this.LJIJJ.setBackgroundResource(R.drawable.__res_0x7f08532a);
                    this.LJIIJJI.setBackgroundResource(R.drawable.__res_0x7f080a38);
                } else {
                    this.LJIIJJI.setBackgroundResource(R.drawable.__res_0x7f080a37);
                }
            }
            AiVoiceBoardShowEvent aiVoiceBoardShowEvent = new AiVoiceBoardShowEvent();
            SearchAiViewModel searchAiViewModelLIZJ4 = LIZJ();
            if (searchAiViewModelLIZJ4 != null && (c1202560hI32 = searchAiViewModelLIZJ4.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
                enterFrom2 = enterMobParams2.getEnterFrom();
            } else {
                enterFrom2 = null;
            }
            aiVoiceBoardShowEvent.LJJIJIIJI(enterFrom2);
            aiVoiceBoardShowEvent.LJJJLL(LIZIZ());
            SearchAiViewModel searchAiViewModelLIZJ5 = LIZJ();
            if (searchAiViewModelLIZJ5 != null) {
                str = searchAiViewModelLIZJ5.N;
            } else {
                str = null;
            }
            aiVoiceBoardShowEvent.LJLJLJ(str);
            if (z2) {
                str2 = "fluid_board";
            } else {
                str2 = "blank_board";
            }
            aiVoiceBoardShowEvent.LJLJL(str2);
            aiVoiceBoardShowEvent.post();
        }
        C1381930lxM.LIZ(this.LIZ, 50L);
        AiVoiceButtonClickEvent aiVoiceButtonClickEvent = new AiVoiceButtonClickEvent();
        SearchAiViewModel searchAiViewModelLIZJ6 = LIZJ();
        if (searchAiViewModelLIZJ6 != null && (c1202560hI3 = searchAiViewModelLIZJ6.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom = enterMobParams.getEnterFrom();
        } else {
            enterFrom = null;
        }
        aiVoiceButtonClickEvent.LJJIJIIJI(enterFrom);
        SearchAiViewModel searchAiViewModelLIZJ7 = LIZJ();
        if (searchAiViewModelLIZJ7 != null) {
            str3 = searchAiViewModelLIZJ7.N;
        }
        aiVoiceButtonClickEvent.LJLJLJ(str3);
        aiVoiceButtonClickEvent.post();
        VoiceInputMode$updateAiAsrState$1 voiceInputMode$updateAiAsrState$1 = new VoiceInputMode$updateAiAsrState$1(true);
        SearchAiViewModel searchAiViewModelLIZJ8 = LIZJ();
        if (searchAiViewModelLIZJ8 != null) {
            voiceInputMode$updateAiAsrState$1.invoke(searchAiViewModelLIZJ8);
        }
    }

    public final void LIZ(VoiceInputEndEvent voiceInputEndEvent) {
        long jCurrentTimeMillis;
        String enterFrom;
        String str;
        String str2;
        String enterFrom2;
        C1202560hI3 c1202560hI3;
        EnterMobParams enterMobParams;
        C1202560hI3 c1202560hI32;
        EnterMobParams enterMobParams2;
        NextLiveData<Boolean> nextLiveData;
        if (C0X3B.LIZ()) {
            View view = this.LJIILL;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = this.LJIJ;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            this.LIZJ.setBackgroundResource(R.drawable.__res_0x7f080a34);
            this.LJ.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060198));
        }
        int i = C1201630hGY.LIZ[voiceInputEndEvent.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        LIZLLL();
                        LIZ();
                        LJ();
                        this.LJJIIZ.LJ();
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    LIZLLL();
                    LJII();
                }
            } else {
                LIZLLL();
                LJII();
                String string = this.LIZ.getString(R.string.__res_0x7f11783a);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToastV2.INSTANCE.LJFF(this.LIZ, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        } else {
            LIZ();
            C1381930lxM.LIZ(this.LIZ, 50L);
            this.LJJI = this.LJJ;
            this.LJJII = this.LJJIFFI;
            this.LJJIII = LIZIZ();
        }
        SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
        if (searchAiViewModelLIZJ != null && (nextLiveData = searchAiViewModelLIZJ.s) != null) {
            nextLiveData.setValue(Boolean.FALSE);
        }
        QmiHandler.removeCallbacks2(SearchTool.LJII(), this.LJIL);
        this.LIZLLL.setVisibility(0);
        this.LJFF.setVisibility(4);
        this.LJ.setVisibility(8);
        this.LJIJJ.setBackgroundResource(R.drawable.__res_0x7f085326);
        if (this.LJI.enableAudioVisualizer()) {
            this.LJIIL.setVisibility(4);
            this.LJIIL.setAudioData(new byte[0]);
        } else {
            this.LJIIJJI.setVisibility(4);
            this.LJIIJJI.cancelAnimation();
        }
        if (this.LJJIIJ > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIIJ;
        } else {
            jCurrentTimeMillis = 0;
        }
        AiVoiceBoardCloseEvent aiVoiceBoardCloseEvent = new AiVoiceBoardCloseEvent();
        aiVoiceBoardCloseEvent.LJJI("biz_type", LiveAudienceAvatarConfig.DEFAULT);
        SearchAiViewModel searchAiViewModelLIZJ2 = LIZJ();
        String str3 = null;
        if (searchAiViewModelLIZJ2 != null && (c1202560hI32 = searchAiViewModelLIZJ2.a) != null && (enterMobParams2 = c1202560hI32.LIZ) != null) {
            enterFrom = enterMobParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        aiVoiceBoardCloseEvent.LJJIJIIJI(enterFrom);
        aiVoiceBoardCloseEvent.LJJJLL(LIZIZ());
        SearchAiViewModel searchAiViewModelLIZJ3 = LIZJ();
        if (searchAiViewModelLIZJ3 != null) {
            str = searchAiViewModelLIZJ3.N;
        } else {
            str = null;
        }
        aiVoiceBoardCloseEvent.LJLJLJ(str);
        aiVoiceBoardCloseEvent.LJJI("vos_id", this.LJJ);
        aiVoiceBoardCloseEvent.LJJI("vos_touch_type", this.LJJIFFI);
        aiVoiceBoardCloseEvent.LJJI("has_search", "0");
        boolean z = C0X3B.LIZ;
        String str4 = "fluid_board";
        if (z) {
            str2 = "fluid_board";
        } else {
            str2 = "blank_board";
        }
        aiVoiceBoardCloseEvent.LJLJL(str2);
        aiVoiceBoardCloseEvent.post();
        AiVoiceBoardTimeEvent aiVoiceBoardTimeEvent = new AiVoiceBoardTimeEvent();
        SearchAiViewModel searchAiViewModelLIZJ4 = LIZJ();
        if (searchAiViewModelLIZJ4 != null && (c1202560hI3 = searchAiViewModelLIZJ4.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
            enterFrom2 = enterMobParams.getEnterFrom();
        } else {
            enterFrom2 = null;
        }
        aiVoiceBoardTimeEvent.LJJIJIIJI(enterFrom2);
        aiVoiceBoardTimeEvent.LJJJLL(LIZIZ());
        SearchAiViewModel searchAiViewModelLIZJ5 = LIZJ();
        if (searchAiViewModelLIZJ5 != null) {
            str3 = searchAiViewModelLIZJ5.N;
        }
        aiVoiceBoardTimeEvent.LJLJLJ(str3);
        if (jCurrentTimeMillis > 0) {
            aiVoiceBoardTimeEvent.LJJI("board_show_time", String.valueOf(jCurrentTimeMillis));
        }
        if (!z) {
            str4 = "blank_board";
        }
        aiVoiceBoardTimeEvent.LJLJL(str4);
        aiVoiceBoardTimeEvent.post();
        this.LJJ = "";
        this.LJJIFFI = "";
        this.LJIJJLI.LIZ.LJIIL("");
        this.LJJIIJ = 0L;
        VoiceInputMode$updateAiAsrState$1 voiceInputMode$updateAiAsrState$1 = new VoiceInputMode$updateAiAsrState$1(false);
        SearchAiViewModel searchAiViewModelLIZJ6 = LIZJ();
        if (searchAiViewModelLIZJ6 != null) {
            voiceInputMode$updateAiAsrState$1.invoke(searchAiViewModelLIZJ6);
        }
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [X.0hGP] */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.046t] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0hGh, android.view.View$OnTouchListener] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0hG9, com.ss.android.ugc.aweme.search.asr.ability.AbsAsrAbility] */
    public C1201690hGe(FragmentActivity activity, SearchAIInputEditBar aiInputEditBar, ConstraintLayout bottomLayout, FrameLayout switchBtnLayout, TextView inputTips, View voiceInputInterceptMask, SearchAiVoiceInputExperiment.Config config) {
        ViewGroup viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1201700hGf c1201700hGf;
        final int i;
        MutableLiveData<AiCardClientDataHolder> mutableLiveData;
        NextLiveData<InputMode> nextLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        NextLiveData<Boolean> nextLiveData2;
        C1202560hI3 c1202560hI3Yk1;
        C1202610hI8 c1202610hI8;
        C1202560hI3 c1202560hI3Yk12;
        C1202610hI8 c1202610hI82;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aiInputEditBar, "aiInputEditBar");
        Intrinsics.checkNotNullParameter(bottomLayout, "bottomLayout");
        Intrinsics.checkNotNullParameter(switchBtnLayout, "switchBtnLayout");
        Intrinsics.checkNotNullParameter(inputTips, "inputTips");
        Intrinsics.checkNotNullParameter(voiceInputInterceptMask, "voiceInputInterceptMask");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = activity;
        this.LIZIZ = aiInputEditBar;
        this.LIZJ = bottomLayout;
        this.LIZLLL = switchBtnLayout;
        this.LJ = inputTips;
        this.LJFF = voiceInputInterceptMask;
        this.LJI = config;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._4z9_res_0x7f0ac8c8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._4z8_res_0x7f0ac8c7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._4z__res_0x7f0ac8c9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIZ = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._4z7_res_0x7f0ac8c6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._4z__res_0x7f0ac8cc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        LottieAnimationView lottieAnimationView = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.LJIIJJI = lottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._40a_res_0x7f0ac8cd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIL = (AsrVisualizerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id.znr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        ViewParent parent = bottomLayout.getParent();
        String str = null;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        this.LJIILJJIL = viewGroup;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j7_);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJIILL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i___res_0x7f0a3fd6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.LJIILLIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id._9f_res_0x7f0a05de);
        this.LJIJI = "press";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bottomLayout, R.id.lwz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.LJIJJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        final ?? r0 = new AbstractC1191560h0J(this) { // from class: X.0hGP
            public final FragmentActivity LJIIIIZZ;
            public final FragmentActivity LJIIIZ;
            public final String LJIIJ;
            public final String LJIIJJI;
            public final long LJIIL;
            public final boolean LJIILIIL;
            public String LJIILJJIL;

            @Override // X.InterfaceC1201170hFo
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1201170hFo
            public final void LJII() {
            }

            @Override // X.InterfaceC1201170hFo
            public final boolean LJIIJ() {
                return this.LJIILIIL;
            }

            @Override // X.InterfaceC1201170hFo
            public final String LJIIJJI() {
                return this.LJIILJJIL;
            }

            @Override // X.InterfaceC1201170hFo
            public final long LJIILL() {
                return this.LJIIL;
            }

            @Override // X.InterfaceC1201170hFo
            public final FragmentActivity getActivity() {
                return this.LJIIIIZZ;
            }

            @Override // X.InterfaceC1201170hFo
            public final String getAppkey() {
                return this.LJIIJJI;
            }

            @Override // X.InterfaceC1201170hFo
            public final LifecycleOwner getLifecycleOwner() {
                return this.LJIIIZ;
            }

            @Override // X.InterfaceC1201170hFo
            public final String getScene() {
                return this.LJIIJ;
            }

            @Override // X.InterfaceC1201170hFo
            public final void LJIILLIIL(String str2) {
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                this.LJIILJJIL = str2;
            }

            {
                FragmentActivity fragmentActivity = this.LIZ;
                this.LJIIIIZZ = fragmentActivity;
                this.LJIIIZ = fragmentActivity;
                this.LJIIJ = "voice_ai_chat";
                String appkey = this.LJI.getAppkey();
                if (appkey == null) {
                    if (C0X3B.LIZ) {
                        appkey = "WcmdHESdzg";
                    } else {
                        appkey = "tWyEnmipoD";
                    }
                }
                this.LJIIJJI = appkey;
                this.LJIIL = this.LJI.getInputTimeoutLimit() * 1000;
                this.LJIILIIL = true;
                this.LJIILJJIL = "";
            }
        };
        ?? r6 = new AbsAsrAbility(r0) { // from class: X.0hG9
            public final SearchAiViewModel LJIIIIZZ() {
                return C517580KBl.LIZ(this.LIZ.getActivity());
            }

            @Override // com.ss.android.ugc.aweme.search.asr.ability.AbsAsrAbility
            public final void LIZJ() {
                AiPageState value;
                NextLiveData<Boolean> nextLiveData3;
                NextLiveData<Boolean> nextLiveData4;
                SearchAiViewModel searchAiViewModelLJIIIIZZ;
                MutableLiveData<AiPageState> mutableLiveData3;
                MutableLiveData<AiPageState> mutableLiveData4;
                SearchAiViewModel searchAiViewModelLJIIIIZZ2 = LJIIIIZZ();
                if (searchAiViewModelLJIIIIZZ2 != null && (mutableLiveData4 = searchAiViewModelLJIIIIZZ2.g) != null) {
                    value = mutableLiveData4.getValue();
                } else {
                    value = null;
                }
                AiPageState aiPageState = AiPageState.CHAT;
                if (value != aiPageState && (searchAiViewModelLJIIIIZZ = LJIIIIZZ()) != null && (mutableLiveData3 = searchAiViewModelLJIIIIZZ.g) != null) {
                    mutableLiveData3.setValue(aiPageState);
                }
                SearchAiViewModel searchAiViewModelLJIIIIZZ3 = LJIIIIZZ();
                if (searchAiViewModelLJIIIIZZ3 != null && (nextLiveData4 = searchAiViewModelLJIIIIZZ3.p) != null) {
                    nextLiveData4.setValue(Boolean.FALSE);
                }
                SearchAiViewModel searchAiViewModelLJIIIIZZ4 = LJIIIIZZ();
                if (searchAiViewModelLJIIIIZZ4 != null && (nextLiveData3 = searchAiViewModelLJIIIIZZ4.p) != null) {
                    nextLiveData3.setValue(Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.search.asr.ability.AbsAsrAbility
            public final void LJ() {
                String enterFrom;
                C1202560hI3 c1202560hI3;
                EnterMobParams enterMobParams;
                AiVoiceWindowShowEvent aiVoiceWindowShowEvent = new AiVoiceWindowShowEvent();
                SearchAiViewModel searchAiViewModelLJIIIIZZ = LJIIIIZZ();
                String str2 = null;
                if (searchAiViewModelLJIIIIZZ != null && (c1202560hI3 = searchAiViewModelLJIIIIZZ.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                    enterFrom = enterMobParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                aiVoiceWindowShowEvent.LJJIJIIJI(enterFrom);
                SearchAiViewModel searchAiViewModelLJIIIIZZ2 = LJIIIIZZ();
                if (searchAiViewModelLJIIIIZZ2 != null) {
                    str2 = searchAiViewModelLJIIIIZZ2.N;
                }
                aiVoiceWindowShowEvent.LJLJLJ(str2);
                aiVoiceWindowShowEvent.post();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(r0);
                Intrinsics.checkNotNullParameter(r0, "asrContext");
            }

            @Override // com.ss.android.ugc.aweme.search.asr.ability.AbsAsrAbility
            public final void LIZLLL(boolean z) {
                String enterFrom;
                String str2;
                C1202560hI3 c1202560hI3;
                EnterMobParams enterMobParams;
                this.LIZJ = false;
                AiVoiceWindowClickEvent aiVoiceWindowClickEvent = new AiVoiceWindowClickEvent();
                SearchAiViewModel searchAiViewModelLJIIIIZZ = LJIIIIZZ();
                String str3 = null;
                if (searchAiViewModelLJIIIIZZ != null && (c1202560hI3 = searchAiViewModelLJIIIIZZ.a) != null && (enterMobParams = c1202560hI3.LIZ) != null) {
                    enterFrom = enterMobParams.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                aiVoiceWindowClickEvent.LJJIJIIJI(enterFrom);
                SearchAiViewModel searchAiViewModelLJIIIIZZ2 = LJIIIIZZ();
                if (searchAiViewModelLJIIIIZZ2 != null) {
                    str3 = searchAiViewModelLJIIIIZZ2.N;
                }
                aiVoiceWindowClickEvent.LJLJLJ(str3);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                aiVoiceWindowClickEvent.LJJI("allow_voice", str2);
                aiVoiceWindowClickEvent.post();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.aweme.search.asr.ability.AbsAsrAbility
            public final void LJFF(AsrSignalEnum signal) {
                MutableLiveData<C1200360hEV> mutableLiveData3;
                C1200360hEV value;
                MutableLiveData<Boolean> mutableLiveData4;
                MutableLiveData<C1200360hEV> mutableLiveData5;
                MutableLiveData<Boolean> mutableLiveData6;
                NextLiveData<Boolean> nextLiveData3;
                NextLiveData<Boolean> nextLiveData4;
                NextLiveData<Boolean> nextLiveData5;
                Intrinsics.checkNotNullParameter(signal, "signal");
                int i2 = C1201180hFp.LIZ[signal.ordinal()];
                if (i2 != 4) {
                    if (i2 != 5) {
                        if (i2 == 7 || i2 == 8) {
                            SearchAiViewModel searchAiViewModelLJIIIIZZ = LJIIIIZZ();
                            if (searchAiViewModelLJIIIIZZ != null && (nextLiveData5 = searchAiViewModelLJIIIIZZ.p) != null) {
                                nextLiveData5.setValue(Boolean.FALSE);
                            }
                            String string = this.LIZ.getActivity().getString(R.string.__res_0x7f11783b);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            DuxToastV2.INSTANCE.LJFF(this.LIZ.getActivity(), new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                        }
                    } else {
                        SearchAiViewModel searchAiViewModelLJIIIIZZ2 = LJIIIIZZ();
                        if (searchAiViewModelLJIIIIZZ2 != null && (nextLiveData4 = searchAiViewModelLJIIIIZZ2.p) != null) {
                            nextLiveData4.setValue(Boolean.FALSE);
                        }
                        String string2 = this.LIZ.getActivity().getString(R.string.__res_0x7f11783a);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        DuxToastV2.INSTANCE.LJFF(this.LIZ.getActivity(), new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
                    }
                } else {
                    SearchAiViewModel searchAiViewModelLJIIIIZZ3 = LJIIIIZZ();
                    if (searchAiViewModelLJIIIIZZ3 != null && (nextLiveData3 = searchAiViewModelLJIIIIZZ3.p) != null) {
                        nextLiveData3.setValue(Boolean.FALSE);
                    }
                    SearchAiViewModel searchAiViewModelLJIIIIZZ4 = LJIIIIZZ();
                    if (searchAiViewModelLJIIIIZZ4 != null && (mutableLiveData6 = searchAiViewModelLJIIIIZZ4.y) != null) {
                        mutableLiveData6.setValue(Boolean.FALSE);
                    }
                    String str2 = (String) this.LIZ.LIZ().getValue();
                    if (str2 == null) {
                        return;
                    }
                    C1197360h9f c1197360h9f = new C1197360h9f(str2, this.LIZ.getScene(), Type.Voice, null, null, null, null, null, false, null, false, null, 4088);
                    SearchAiViewModel searchAiViewModelLJIIIIZZ5 = LJIIIIZZ();
                    C1200360hEV value2 = null;
                    if (searchAiViewModelLJIIIIZZ5 != null && (mutableLiveData3 = searchAiViewModelLJIIIIZZ5.x) != null && (value = mutableLiveData3.getValue()) != null && value.LIZIZ != null) {
                        c1197360h9f = new C1197360h9f(str2, "ai_pic_text_search", Type.Image, null, null, null, null, null, false, null, false, null, 4088);
                        SearchAiViewModel searchAiViewModelLJIIIIZZ6 = LJIIIIZZ();
                        if (searchAiViewModelLJIIIIZZ6 != null) {
                            searchAiViewModelLJIIIIZZ6.z = "voice_input";
                        }
                        SearchAiViewModel searchAiViewModelLJIIIIZZ7 = LJIIIIZZ();
                        if (searchAiViewModelLJIIIIZZ7 != null && (mutableLiveData5 = searchAiViewModelLJIIIIZZ7.x) != null) {
                            value2 = mutableLiveData5.getValue();
                        }
                        c1197360h9f.LJ = value2;
                        C1201570hGS c1201570hGSLIZ = C0KIM.LIZ(this.LIZ.getActivity());
                        if (c1201570hGSLIZ != null) {
                            c1201570hGSLIZ.Yk1(c1197360h9f, false, true);
                        }
                        SearchAiViewModel searchAiViewModelLJIIIIZZ8 = LJIIIIZZ();
                        if (searchAiViewModelLJIIIIZZ8 != null && (mutableLiveData4 = searchAiViewModelLJIIIIZZ8.y) != null) {
                            mutableLiveData4.setValue(Boolean.TRUE);
                        }
                        LJII();
                    }
                    SearchAiVoiceInputExperiment.Config config2 = SearchAiVoiceInputExperiment.LIZ;
                    if (config2 != null && config2.enableParalinguisticConvey()) {
                        c1197360h9f.LJIIIIZZ = this.LIZ.LJIIJJI();
                        SearchAiViewModel searchAiViewModelLJIIIIZZ9 = LJIIIIZZ();
                        if (searchAiViewModelLJIIIIZZ9 != null) {
                            SearchAiViewModel.dl1(searchAiViewModelLJIIIIZZ9, c1197360h9f, C0KIM.LIZ(this.LIZ.getActivity()));
                        }
                        LJII();
                    }
                }
                super.LJFF(signal);
            }
        };
        this.LJIJJLI = r6;
        this.LJIL = new Runnable() { // from class: X.046t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1201690hGe c1201690hGe = this.a;
                String string = c1201690hGe.LIZ.getString(R.string.__res_0x7f11783c);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToastV2.INSTANCE.LJFF(c1201690hGe.LIZ, new DuxToastContent.DuxToastTextContent(string), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
            }
        };
        this.LJJ = "";
        this.LJJI = "";
        this.LJJIFFI = "";
        this.LJJII = "";
        this.LJJIII = "";
        if (C0X3B.LIZ()) {
            c1201700hGf = new C1201700hGf(this);
        } else {
            c1201700hGf = null;
        }
        ?? r2 = new AbstractViewOnTouchListenerC1201650hGa() { // from class: X.0hGh
            public final int d;

            {
                this.d = this.e.LJI.getPressInterval();
            }

            @Override // X.AbstractViewOnTouchListenerC1201650hGa
            public final void LIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.e.LIZ(VoiceInputEndEvent.TOUCH_CANCEL);
            }

            @Override // X.AbstractViewOnTouchListenerC1201650hGa
            public final void LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.e.LJI();
            }

            @Override // X.AbstractViewOnTouchListenerC1201650hGa
            public final void LIZJ(MotionEvent event) {
                boolean z;
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.getY() >= 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                if (z != this.b) {
                    this.b = z;
                    if (z) {
                        this.e.LJ();
                    } else {
                        this.e.LJFF();
                    }
                }
            }

            @Override // X.AbstractViewOnTouchListenerC1201650hGa
            public final void LIZLLL(MotionEvent event) {
                VoiceInputEndEvent voiceInputEndEvent;
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.b) {
                    if (System.currentTimeMillis() - this.a > this.d) {
                        voiceInputEndEvent = VoiceInputEndEvent.NORMAL;
                    } else {
                        voiceInputEndEvent = VoiceInputEndEvent.TOUCH_INSUFFICIENT;
                    }
                } else {
                    voiceInputEndEvent = VoiceInputEndEvent.TOUCH_OUTSIDE;
                }
                this.e.LIZ(voiceInputEndEvent);
            }
        };
        this.LJJIIJZLJL = r2;
        C1201710hGg c1201710hGg = new C1201710hGg(this);
        this.LJJIIZ = c1201710hGg;
        C1200530hEm c1200530hEmLIZ = C895680YyB.LIZ(activity);
        if (c1200530hEmLIZ != null && (c1202560hI3Yk12 = c1200530hEmLIZ.Yk1()) != null && (c1202610hI82 = c1202560hI3Yk12.LIZJ) != null) {
            str = c1202610hI82.LJIIJJI;
        }
        C1200530hEm c1200530hEmLIZ2 = C895680YyB.LIZ(activity);
        if (c1200530hEmLIZ2 != null && (c1202560hI3Yk1 = c1200530hEmLIZ2.Yk1()) != null && (c1202610hI8 = c1202560hI3Yk1.LIZJ) != null) {
            i = c1202610hI8.LJIIL;
        } else {
            i = 0;
        }
        if (Intrinsics.areEqual(str, "flash") && i > 0) {
            LottieTask<LottieComposition> lottieTaskFromAsset = LottieCompositionFactory.fromAsset(activity, activity.getString(R.string.__res_0x7f117837));
            lottieTaskFromAsset.addListener(new LottieListener() { // from class: X.0hGi
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    this.LIZ.LJIIIIZZ.setVisibility(8);
                    this.LIZ.LJIIIZ.setLayerType(1, null);
                    this.LIZ.LJIIIZ.setVisibility(0);
                    this.LIZ.LJIIIZ.setRepeatCount(i - 1);
                    this.LIZ.LJIIIZ.setComposition((LottieComposition) obj);
                    this.LIZ.LJIIIZ.playAnimation();
                }
            });
            lottieTaskFromAsset.addFailureListener(new LottieListener() { // from class: X.0hGk
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    this.LIZ.LJIIIIZZ.setVisibility(0);
                }
            });
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(voiceInputInterceptMask, new View.OnClickListener() { // from class: X.04jk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1223304jk.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1223304jk viewOnClickListenerC1223304jk, View view) {
                String simpleName;
                viewOnClickListenerC1223304jk.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1223304jk.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.voi.VoiceInputMode$initViews$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_voice_VoiceInputMode$initViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(voiceInputInterceptMask, new View.OnTouchListener() { // from class: X.0hGn
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, r2);
        if (C0X3B.LIZ()) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, c1201700hGf);
            inputTips.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060198));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, c1201710hGg);
        lottieAnimationView.setAnimation("lottie/search_ai_in_voice_input.json");
        InterfaceC1201170hFo interfaceC1201170hFo = r6.LIZ;
        interfaceC1201170hFo.LIZ().observe(interfaceC1201170hFo.getActivity(), new AObserverS256S0100000_26(this, 48));
        r6.LIZ.LJIILJJIL().observe(activity, new C1201740hGj(new ALambdaS910S0100000_26(this, 318)));
        if (config.getEnablePressInputboxStartAsr()) {
            SearchAiViewModel searchAiViewModelLIZJ = LIZJ();
            if (searchAiViewModelLIZJ != null && (nextLiveData2 = searchAiViewModelLIZJ.f12014t) != null) {
                nextLiveData2.observe(activity, new C1201740hGj(new ALambdaS910S0100000_26(this, 319)));
            }
            SearchAiViewModel searchAiViewModelLIZJ2 = LIZJ();
            if (searchAiViewModelLIZJ2 != null && (mutableLiveData2 = searchAiViewModelLIZJ2.f12012O) != null) {
                mutableLiveData2.observe(activity, new C1201740hGj(new ALambdaS910S0100000_26(this, 320)));
            }
            SearchAiViewModel searchAiViewModelLIZJ3 = LIZJ();
            if (searchAiViewModelLIZJ3 != null && (nextLiveData = searchAiViewModelLIZJ3.r) != null) {
                nextLiveData.observe(activity, new C1201740hGj(new ALambdaS910S0100000_26(this, 321)));
            }
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVMLIZ = C888020Ylp.LIZ(activity);
        if (searchAiStreamControlManageVMLIZ != null && (mutableLiveData = searchAiStreamControlManageVMLIZ.c) != null) {
            mutableLiveData.observe(activity, new C1201740hGj(new ALambdaS910S0100000_26(this, 322)));
        }
    }
}
