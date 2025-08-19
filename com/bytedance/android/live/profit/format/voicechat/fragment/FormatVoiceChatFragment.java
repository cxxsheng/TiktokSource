package com.bytedance.android.live.profit.format.voicechat.fragment;

import X.C04YA;
import X.C0P9R;
import X.C0QE9;
import X.C10791043u;
import X.C1456850nuC;
import X.C1456860nuD;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1638160scd;
import X.C17O0;
import X.C21044217Gr;
import X.C21233017wL;
import X.C21240717xa;
import X.C21241417xh;
import X.C21241917xm;
import X.C21242217xp;
import X.C21243217xz;
import X.C21248617yr;
import X.C2276508pE;
import X.C550670Lby;
import X.DialogInterfaceOnShowListenerC1458320nwZ;
import X.InterfaceC1650890sxA;
import X.InterfaceC21242017xn;
import X.InterfaceC21243017xx;
import X.InterfaceC21243817y5;
import X.InterfaceC550660Lbx;
import X.InterfaceC831990Wde;
import Y.ACListenerS52S0100000_15;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS563S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.format.voicechat.dialog.VoiceChatMicPermissionDialog;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatBootConfig;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartButton;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatPrivilegeSource;
import com.bytedance.android.live.profit.format.voicechat.model.VoiceChatState;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import com.bytedance.android.live.profit.format.voicechat.view.AlphaMaskView;
import com.bytedance.android.live.profit.format.voicechat.view.BlurBackgroundImageView;
import com.bytedance.android.live.profit.format.voicechat.view.CircleProgressView;
import com.bytedance.android.live.profit.format.voicechat.view.OperationTipView;
import com.bytedance.android.live.profit.format.voicechat.view.VoiceChatActionView;
import com.bytedance.android.live.profit.format.voicechat.view.VoiceChatAvatarView;
import com.bytedance.android.live.profit.format.voicechat.view.VoiceChatButtonView;
import com.bytedance.android.live.profit.format.voicechat.viewmodel.VoiceChatViewModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdkapi.service.IMiddlewareInnerLiveFloatWindowService;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.SingleSubject;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS266S0300000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS63S0010000_22;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes39.dex */
public final class FormatVoiceChatFragment extends C04YA {
    public ViewGroup d;
    public TextView e;
    public TextView f;
    public InterfaceC21243817y5 g;
    public VoiceChatAvatarView h;
    public VoiceChatButtonView j;
    public VoiceChatActionView k;
    public AlphaMaskView l;

    /* renamed from: m, reason: collision with root package name */
    public BlurBackgroundImageView f6045m;
    public View n;
    public FrameLayout o;
    public View p;
    public LiveDoubleColorBallAnimationView q;
    public OperationTipView r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f6046t;
    public boolean w;
    public Animator x;
    public Disposable y;
    public static final long z = ((Number) C0QE9.LJ.getValue(null, C0QE9.LIZ[3])).longValue();
    public static final int A = C1621630sBy.LJ(R.color.__res_0x7f061f5c);
    public static final int B = C1621630sBy.LJ(R.color.__res_0x7f061f5d);
    public static final int C = C1621630sBy.LJ(R.color.__res_0x7f061f5a);
    public static final int D = C1621630sBy.LJ(R.color.__res_0x7f061f5b);
    public static final int E = C1621630sBy.LJ(R.color.__res_0x7f061f58);
    public static final int F = C1621630sBy.LJ(R.color.__res_0x7f061f59);
    public final Lazy c = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(VoiceChatViewModel.class), new ALambdaS857S0100000_26(new ALambdaS874S0100000_43((Fragment) this, 35), 2), null);
    public final C21240717xa u = new C21240717xa();
    public final long v = System.currentTimeMillis();

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/profit/format/voicechat/fragment/FormatVoiceChatFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FormatVoiceChatFragment";
    }

    public final VoiceChatViewModel vV() {
        return (VoiceChatViewModel) this.c.getValue();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        Window window;
        super.onDestroyView();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 128);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0P9R.LIZ(this, "on page pause");
        C21242217xp c21242217xp = vV().b;
        c21242217xp.LJ = true;
        if (c21242217xp.LIZLLL != null) {
            c21242217xp.LIZ.LJII();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0P9R.LIZ(this, "on page resume");
        C21242217xp c21242217xp = vV().b;
        if (c21242217xp.LJ && c21242217xp.LIZLLL != null && !c21242217xp.LJIIIIZZ) {
            c21242217xp.LIZ.LJFF();
        }
        c21242217xp.LJ = false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        this.u.LIZ("format_call_page_exit", new ALambdaS835S0100000_4(this, 38));
        C21243217xz.LIZ = false;
        InterfaceC21243817y5 interfaceC21243817y5 = this.g;
        if (interfaceC21243817y5 != null) {
            interfaceC21243817y5.release();
        }
        VoiceChatAvatarView voiceChatAvatarView = this.h;
        if (voiceChatAvatarView != null) {
            HSImageView hSImageView = voiceChatAvatarView.d;
            if (hSImageView != null) {
                hSImageView.setVisibility(8);
            }
            CircleProgressView circleProgressView = voiceChatAvatarView.c;
            if (circleProgressView != null) {
                circleProgressView.setProgress(0.0f);
            }
            Disposable disposable = voiceChatAvatarView.e;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        Animator animator = this.x;
        if (animator != null) {
            animator.cancel();
        }
        Disposable disposable2 = this.y;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void zV() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final SingleSubject singleSubject = new SingleSubject();
        C1456850nuC c1456850nuC = new C1456850nuC(contextRequireContext, 2);
        c1456850nuC.LJI(R.string.__res_0x7f119780);
        c1456850nuC.LIZIZ(R.string.__res_0x7f11977f);
        DialogInterfaceOnShowListenerC1458320nwZ dialogInterfaceOnShowListenerC1458320nwZ = new DialogInterface.OnShowListener() { // from class: X.0nwZ
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                RoomCenterDialog roomCenterDialog;
                View rootView;
                if ((dialogInterface instanceof RoomCenterDialog) && (roomCenterDialog = (RoomCenterDialog) dialogInterface) != null && (rootView = roomCenterDialog.getRootView()) != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(-1);
                    gradientDrawable.setCornerRadius(C1621630sBy.LIZJ(16.0f));
                    rootView.setBackground(gradientDrawable);
                }
            }
        };
        C1456860nuD c1456860nuD = c1456850nuC.LIZ;
        c1456860nuD.LJIJ = dialogInterfaceOnShowListenerC1458320nwZ;
        c1456860nuD.LJII = 17;
        c1456850nuC.LIZJ(R.string.__res_0x7f11977d, new ACListenerS554S0100000_30(singleSubject, 1));
        c1456850nuC.LJ(R.string.__res_0x7f11977e, new ACListenerS554S0100000_30(singleSubject, 2));
        c1456850nuC.LIZ.LJIILLIIL = new DialogInterface.OnCancelListener() { // from class: X.0mvY
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                singleSubject.onSuccess(Boolean.FALSE);
            }
        };
        c1456850nuC.LJIIIZ();
        RxUtilKt.LIZIZ(singleSubject.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 141), 113), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(91), 113)), vV().c);
    }

    public static final class CancelThrowable extends Throwable {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CancelThrowable(String msg) {
            super(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
        }
    }

    public final void showLoading(boolean z2) {
        if (z2) {
            View view = this.p;
            if (view != null) {
                C1638160scd.LJ(view);
            }
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = this.q;
            if (liveDoubleColorBallAnimationView != null) {
                liveDoubleColorBallAnimationView.startAnimate();
                return;
            }
            return;
        }
        View view2 = this.p;
        if (view2 != null) {
            C1638160scd.LIZLLL(view2);
        }
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView2 = this.q;
        if (liveDoubleColorBallAnimationView2 == null) {
            return;
        }
        liveDoubleColorBallAnimationView2.stopAnimate();
    }

    public final void wV(Throwable th) {
        String str;
        C0P9R.LIZIZ(this, "send gift failed!", null, th);
        this.s = false;
        if (th instanceof CancelThrowable) {
            str = "sendGiftCancel";
        } else {
            str = "sendGiftFailed";
        }
        C17O0.LIZ("format_call_close", MapsKt__MapsKt.plus(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, str)), C21233017wL.LIZIZ));
    }

    public final void uV(VoiceChatState state) {
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on chat state change: ");
        sb.append(state);
        C0P9R.LIZ(this, StringBuilderCache.release(sb));
        VoiceChatActionView voiceChatActionView = this.k;
        if (voiceChatActionView != null) {
            voiceChatActionView.LIZIZ(state);
        }
        OperationTipView operationTipView = this.r;
        if (operationTipView != null) {
            operationTipView.LIZJ(state);
        }
        VoiceChatAvatarView voiceChatAvatarView = this.h;
        if (voiceChatAvatarView != null) {
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == VoiceChatState.SPEAKING) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                HSImageView hSImageView = voiceChatAvatarView.d;
                if (hSImageView != null) {
                    hSImageView.setVisibility(0);
                }
            } else {
                HSImageView hSImageView2 = voiceChatAvatarView.d;
                if (hSImageView2 != null) {
                    hSImageView2.setVisibility(8);
                }
            }
            if (state == VoiceChatState.THINKING) {
                HSImageView hSImageView3 = voiceChatAvatarView.g;
                if (hSImageView3 != null) {
                    hSImageView3.setVisibility(0);
                    return;
                }
                return;
            }
            HSImageView hSImageView4 = voiceChatAvatarView.g;
            if (hSImageView4 == null) {
                return;
            }
            hSImageView4.setVisibility(8);
        }
    }

    public final void xV(IGift iGift) {
        C0P9R.LIZ(this, "real start chat");
        this.u.LIZ("format_call_charge_success", AFLambdaS309S0000000_12.get$arr$(3));
        VoiceChatActionView voiceChatActionView = this.k;
        if (voiceChatActionView != null) {
            voiceChatActionView.LIZIZ(VoiceChatState.CONNECTING);
        }
        InterfaceC21243817y5 interfaceC21243817y5 = this.g;
        if (interfaceC21243817y5 != null) {
            interfaceC21243817y5.LIZ(iGift);
        }
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable<Long> observableTimer = Observable.timer(((Number) C0QE9.LIZLLL.getValue(null, C0QE9.LIZ[2])).longValue(), TimeUnit.SECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        this.y = RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 134), 113));
    }

    public final void BV(long j) {
        Animator animatorLIZ;
        Animator animatorLIZ2;
        Animator animatorLIZIZ;
        Animator animatorLIZIZ2;
        Animator animatorLIZ3;
        Drawable background;
        VoiceChatButtonView voiceChatButtonView = this.j;
        if (voiceChatButtonView != null) {
            voiceChatButtonView.LIZ(0L, false).start();
        }
        Animator animator = this.x;
        if (animator != null) {
            animator.cancel();
        }
        Animator[] animatorArr = new Animator[6];
        AlphaMaskView alphaMaskView = this.l;
        Animator animatorLIZ4 = null;
        if (alphaMaskView != null) {
            animatorLIZ = alphaMaskView.LIZ(j, true);
        } else {
            animatorLIZ = null;
        }
        animatorArr[0] = animatorLIZ;
        VoiceChatActionView voiceChatActionView = this.k;
        if (voiceChatActionView != null) {
            animatorLIZ2 = voiceChatActionView.LIZ(j, true);
        } else {
            animatorLIZ2 = null;
        }
        animatorArr[1] = animatorLIZ2;
        TextView textView = this.e;
        if (textView != null) {
            animatorLIZIZ = C10791043u.LIZIZ(A, B, j, textView);
        } else {
            animatorLIZIZ = null;
        }
        animatorArr[2] = animatorLIZIZ;
        TextView textView2 = this.f;
        if (textView2 != null) {
            animatorLIZIZ2 = C10791043u.LIZIZ(C, D, j, textView2);
        } else {
            animatorLIZIZ2 = null;
        }
        animatorArr[3] = animatorLIZIZ2;
        View view = this.n;
        if (view != null && (background = view.getBackground()) != null) {
            animatorLIZ3 = C10791043u.LIZ(E, F, j, background);
        } else {
            animatorLIZ3 = null;
        }
        animatorArr[4] = animatorLIZ3;
        VoiceChatAvatarView voiceChatAvatarView = this.h;
        if (voiceChatAvatarView != null) {
            String str = VoiceChatAvatarView.h;
            animatorLIZ4 = voiceChatAvatarView.LIZ(j, true, true);
        }
        animatorArr[5] = animatorLIZ4;
        long j2 = z;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(CollectionsKt___CollectionsKt.toList(ArraysKt___ArraysKt.filterNotNull(animatorArr)));
        animatorSet.setStartDelay(j2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.17xw
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                Intrinsics.checkNotNullParameter(animator2, "animator");
                VoiceChatViewModel voiceChatViewModelVV = this.a.vV();
                Context contextRequireContext = this.a.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                voiceChatViewModelVV.bl1(contextRequireContext);
            }
        });
        animatorSet.start();
        this.x = animatorSet;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C21240717xa c21240717xa = this.u;
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        c21240717xa.getClass();
        String string = arguments.getString("format_owner_id", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        c21240717xa.LIZIZ = string;
        c21240717xa.LIZ.put("format_owner_id", string);
        c21240717xa.LIZ.put("format_id", arguments.getString("format_id", ""));
        c21240717xa.LIZ.put("enter_from", arguments.getString("enter_from", ""));
        c21240717xa.LIZ.put("enter_method", arguments.getString("enter_method", ""));
        c21240717xa.LIZ.put("format_digital_human_id", arguments.getString("format_digital_human_id", ""));
        c21240717xa.LIZ.put("chat_id", arguments.getString("chat_id", ""));
        Map<String, String> params = this.u.LIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        C21233017wL.LIZ = "";
        Map<String, String> map = C21233017wL.LIZIZ;
        ((LinkedHashMap) map).clear();
        map.putAll(params);
        vV().init(this.u.LIZIZ);
        RxUtilKt.LIZIZ(C21243217xz.LIZIZ.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 133), 113)), vV().c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4, types: [io.reactivex.Single, java.lang.Object] */
    public final void AV(IVoiceChatBootConfig iVoiceChatBootConfig, IVoiceChatStartButton iVoiceChatStartButton) {
        SingleSubject singleSubject;
        if (this.s) {
            C0P9R.LIZIZ(this, "start chat failed, isChatting!!", null, null);
            return;
        }
        this.s = true;
        this.u.LIZ("format_call_charge", AFLambdaS309S0000000_12.get$arr$(3));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before chat start, privilege source: ");
        sb.append(iVoiceChatStartButton.getPrivilegeSource());
        C0P9R.LIZLLL(this, StringBuilderCache.release(sb), null);
        if (iVoiceChatStartButton.getPrivilegeSource() == VoiceChatPrivilegeSource.GIFT.getType()) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            long giftDiamond = iVoiceChatBootConfig.getGiftDiamond();
            if (((Boolean) C21044217Gr.LIZIZ.getValue(null, C21044217Gr.LIZ[0])).booleanValue()) {
                ?? Just = Single.just(Boolean.TRUE);
                Intrinsics.checkNotNullExpressionValue(Just, "just(...)");
                singleSubject = Just;
            } else {
                final SingleSubject singleSubject2 = new SingleSubject();
                String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119783, Long.valueOf(giftDiamond));
                C1456850nuC c1456850nuC = new C1456850nuC(contextRequireContext, 2);
                c1456850nuC.LJI(R.string.__res_0x7f119784);
                C1456860nuD c1456860nuD = c1456850nuC.LIZ;
                c1456860nuD.LJI = strLJJIIJ;
                c1456860nuD.LJIJ = new DialogInterface.OnShowListener() { // from class: X.0nwY
                    @Override // android.content.DialogInterface.OnShowListener
                    public final void onShow(DialogInterface dialogInterface) {
                        RoomCenterDialog roomCenterDialog;
                        View rootView;
                        if ((dialogInterface instanceof RoomCenterDialog) && (roomCenterDialog = (RoomCenterDialog) dialogInterface) != null && (rootView = roomCenterDialog.getRootView()) != null) {
                            GradientDrawable gradientDrawable = new GradientDrawable();
                            gradientDrawable.setColor(-1);
                            gradientDrawable.setCornerRadius(C1621630sBy.LIZJ(16.0f));
                            rootView.setBackground(gradientDrawable);
                        }
                    }
                };
                c1456860nuD.LJII = 17;
                c1456850nuC.LIZJ(R.string.__res_0x7f119781, new ACListenerS554S0100000_30(singleSubject2, 0));
                c1456850nuC.LJ(R.string.__res_0x7f119782, new ACListenerS563S0100000_43(singleSubject2, 0));
                c1456850nuC.LIZ.LJIILLIIL = new DialogInterface.OnCancelListener() { // from class: X.0mvX
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        singleSubject2.onSuccess(Boolean.FALSE);
                    }
                };
                c1456850nuC.LJIIIZ();
                singleSubject = singleSubject2;
            }
            Single singleFlatMap = singleSubject.flatMap(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(this, 142), 21));
            Intrinsics.checkNotNullExpressionValue(singleFlatMap, "flatMap(...)");
            Disposable disposableSubscribe = RxUtilKt.LJFF(singleFlatMap).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 143), 113), new AConsumerS130S0100000_43((Function1) new FormatVoiceChatFragment$startChat$3(this), 113));
            RxUtilKt.LIZIZ(disposableSubscribe, vV().c);
            Intrinsics.checkNotNull(disposableSubscribe);
            return;
        }
        IGift iGift = (IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class));
        iGift.setId(iVoiceChatBootConfig.getGiftId());
        iGift.setName("");
        iGift.setPrimaryEffectId(iVoiceChatBootConfig.getEffectId());
        iGift.setType(2);
        xV(iGift);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment$onViewCreated$4$2] */
    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        TextView textView2;
        AlphaMaskView alphaMaskView;
        BlurBackgroundImageView blurBackgroundImageView;
        VoiceChatAvatarView voiceChatAvatarView;
        VoiceChatButtonView voiceChatButtonView;
        VoiceChatActionView voiceChatActionView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView;
        FrameLayout frameLayout;
        OnBackPressedDispatcher onBackPressedDispatcher;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Drawable background;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ViewGroup viewGroup = this.d;
        OperationTipView operationTipView = null;
        if (viewGroup != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4zb_res_0x7f0ac8a6);
        } else {
            textView = null;
        }
        this.e = textView;
        ViewGroup viewGroup2 = this.d;
        if (viewGroup2 != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4y__res_0x7f0ac8a3);
        } else {
            textView2 = null;
        }
        this.f = textView2;
        ViewGroup viewGroup3 = this.d;
        if (viewGroup3 != null) {
            alphaMaskView = (AlphaMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.mask_view);
        } else {
            alphaMaskView = null;
        }
        this.l = alphaMaskView;
        ViewGroup viewGroup4 = this.d;
        if (viewGroup4 != null) {
            blurBackgroundImageView = (BlurBackgroundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id._4yr_res_0x7f0ac88e);
        } else {
            blurBackgroundImageView = null;
        }
        this.f6045m = blurBackgroundImageView;
        ViewGroup viewGroup5 = this.d;
        if (viewGroup5 != null) {
            voiceChatAvatarView = (VoiceChatAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id._4ys_res_0x7f0ac88f);
        } else {
            voiceChatAvatarView = null;
        }
        this.h = voiceChatAvatarView;
        ViewGroup viewGroup6 = this.d;
        if (viewGroup6 != null) {
            voiceChatButtonView = (VoiceChatButtonView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id._4yw_res_0x7f0ac893);
        } else {
            voiceChatButtonView = null;
        }
        this.j = voiceChatButtonView;
        ViewGroup viewGroup7 = this.d;
        if (viewGroup7 != null) {
            voiceChatActionView = (VoiceChatActionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id._4yo_res_0x7f0ac88b);
        } else {
            voiceChatActionView = null;
        }
        this.k = voiceChatActionView;
        ViewGroup viewGroup8 = this.d;
        if (viewGroup8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id._4y7_res_0x7f0ac89e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup9 = this.d;
        if (viewGroup9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id._4y1_res_0x7f0ac898);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup10 = this.d;
        if (viewGroup10 != null) {
            liveDoubleColorBallAnimationView = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id._4y3_res_0x7f0ac89a);
        } else {
            liveDoubleColorBallAnimationView = null;
        }
        this.q = liveDoubleColorBallAnimationView;
        ViewGroup viewGroup11 = this.d;
        if (viewGroup11 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup11, R.id.j1s);
        } else {
            frameLayout = null;
        }
        this.o = frameLayout;
        ViewGroup viewGroup12 = this.d;
        if (viewGroup12 != null) {
            operationTipView = (OperationTipView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup12, R.id.smc);
        }
        this.r = operationTipView;
        View view2 = this.n;
        if (view2 != null && (background = view2.getBackground()) != null) {
            background.mutate();
        }
        showLoading(true);
        ViewGroup viewGroup13 = this.d;
        if (viewGroup13 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup13, R.id._4y__res_0x7f0ac8a1)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            layoutParams.height = ImmersionBar.getStatusBarHeight(requireActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.transparentStatusBar();
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 128);
        }
        View view3 = this.n;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS52S0100000_15(this, 4));
        }
        VoiceChatButtonView voiceChatButtonView2 = this.j;
        if (voiceChatButtonView2 != null) {
            voiceChatButtonView2.setButtonClickListener(new InterfaceC831990Wde() { // from class: X.17xr
                @Override // X.InterfaceC831990Wde
                public final void onClickExit() {
                    FragmentActivity activity2 = this.LIZ.getActivity();
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }

                @Override // X.InterfaceC831990Wde
                public final void LIZ() throws JSONException {
                    FormatVoiceChatFragment formatVoiceChatFragment = this.LIZ;
                    formatVoiceChatFragment.getClass();
                    String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    int iNextInt = new SecureRandom().nextInt(1000);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(currentUserId);
                    sb.append(jCurrentTimeMillis);
                    sb.append(iNextInt);
                    String strRelease = StringBuilderCache.release(sb);
                    C21233017wL.LIZ = strRelease;
                    C21233017wL.LIZIZ.put("trace_id", strRelease);
                    C21233017wL.LIZIZ(VoiceChatTraceStep.CLICK_START, UtilityKotlinExtentionsKt.json(), UtilityKotlinExtentionsKt.json(), 0);
                    IVoiceChatBootConfig iVoiceChatBootConfig = (IVoiceChatBootConfig) formatVoiceChatFragment.vV().i.getValue();
                    IVoiceChatStartButton iVoiceChatStartButton = (IVoiceChatStartButton) formatVoiceChatFragment.vV().k.getValue();
                    if (iVoiceChatBootConfig != null && iVoiceChatStartButton != null) {
                        boolean zIsInAvCallFloatWindow = ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).isInAvCallFloatWindow();
                        IMiddlewareInnerLiveFloatWindowService iMiddlewareInnerLiveFloatWindowService = (IMiddlewareInnerLiveFloatWindowService) ServiceManager.getService(IMiddlewareInnerLiveFloatWindowService.class);
                        if ((iMiddlewareInnerLiveFloatWindowService != null && iMiddlewareInnerLiveFloatWindowService.floatWindowIsShowing()) || zIsInAvCallFloatWindow) {
                            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11977b), 0);
                            return;
                        }
                        C1304404wp c1304404wp = VoiceChatMicPermissionDialog.Companion;
                        Context contextRequireContext = formatVoiceChatFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                        c1304404wp.getClass();
                        TokenCert tokenCert = VoiceChatMicPermissionDialog.CERT;
                        if (C197309121o.LIZIZ(contextRequireContext, tokenCert)) {
                            formatVoiceChatFragment.AV(iVoiceChatBootConfig, iVoiceChatStartButton);
                            return;
                        }
                        Context contextRequireContext2 = formatVoiceChatFragment.requireContext();
                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                        final ALambdaS266S0300000_43 aLambdaS266S0300000_43 = new ALambdaS266S0300000_43(formatVoiceChatFragment, iVoiceChatBootConfig, iVoiceChatStartButton, 10);
                        Activity activityLIZ = C1295704vQ.LIZ(contextRequireContext2);
                        SettingKey<Boolean> settingKey = C0WW3.LIZ;
                        C21244117y8 c21244117y8 = new C21244117y8(activityLIZ);
                        c21244117y8.LIZJ = new C0WW4() { // from class: X.04wq
                            @Override // X.C0WW4
                            public final void LIZ(Activity context, InterfaceC1304604wr interfaceC1304604wr, String[] strArr) {
                                C1304404wp c1304404wp2 = VoiceChatMicPermissionDialog.Companion;
                                Intrinsics.checkNotNull(context);
                                ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(interfaceC1304604wr, 52);
                                c1304404wp2.getClass();
                                Intrinsics.checkNotNullParameter(context, "context");
                                VoiceChatMicPermissionDialog voiceChatMicPermissionDialog = new VoiceChatMicPermissionDialog(context);
                                voiceChatMicPermissionDialog.permissionCallback = aLambdaS886S0100000_2;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(voiceChatMicPermissionDialog);
                            }
                        };
                        c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0BUD
                            @Override // X.InterfaceC1774330wAG
                            public final void LIZ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                aLambdaS266S0300000_43.invoke(Boolean.FALSE);
                            }

                            @Override // X.InterfaceC1774330wAG
                            public final void LIZJ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                aLambdaS266S0300000_43.invoke(Boolean.TRUE);
                            }
                        }, null, tokenCert, "android.permission.RECORD_AUDIO");
                        return;
                    }
                    C0P9R.LIZIZ(formatVoiceChatFragment, "on click start, boot config is null!", null, null);
                }
            });
        }
        VoiceChatActionView voiceChatActionView2 = this.k;
        if (voiceChatActionView2 != null) {
            voiceChatActionView2.setActionListener(new InterfaceC550660Lbx() { // from class: com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment.onViewCreated.3
                @Override // X.InterfaceC550660Lbx
                public final void LIZ(VoiceChatActionView.VoiceChatAction action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    int i = C550670Lby.LIZ[action.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                FormatVoiceChatFragment.this.u.LIZ("format_call_interrupt", AFLambdaS309S0000000_12.get$arr$(3));
                                InterfaceC21243017xx interfaceC21243017xx = FormatVoiceChatFragment.this.vV().b.LIZ;
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(UtilityKotlinExtentionsKt.LJIILL(TuplesKt.to("type", "interrupt")));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                interfaceC21243017xx.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                return;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        FormatVoiceChatFragment.this.zV();
                        return;
                    }
                    VoiceChatViewModel voiceChatViewModelVV = FormatVoiceChatFragment.this.vV();
                    MutableLiveData<Boolean> mutableLiveData = voiceChatViewModelVV.p;
                    Boolean value = mutableLiveData.getValue();
                    Boolean bool = Boolean.TRUE;
                    mutableLiveData.setValue(Boolean.valueOf(true ^ Intrinsics.areEqual(value, bool)));
                    C21242217xp c21242217xp = voiceChatViewModelVV.b;
                    boolean zAreEqual = Intrinsics.areEqual(voiceChatViewModelVV.q.getValue(), bool);
                    c21242217xp.LJIIIIZZ = zAreEqual;
                    if (zAreEqual) {
                        c21242217xp.LIZ.LJII();
                    } else {
                        c21242217xp.LIZ.LJFF();
                    }
                    FormatVoiceChatFragment.this.u.LIZ("format_call_mute", new ALambdaS63S0010000_22(Intrinsics.areEqual(FormatVoiceChatFragment.this.vV().q.getValue(), Boolean.FALSE), 13));
                }
            });
        }
        InterfaceC1650890sxA interfaceC1650890sxA = (InterfaceC1650890sxA) C1486800ogV.LIZ(InterfaceC1650890sxA.class);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C21241417xh c21241417xhLLILZLL = interfaceC1650890sxA.LLILZLL(contextRequireContext, true);
        c21241417xhLLILZLL.getView();
        FrameLayout frameLayout2 = this.o;
        if (frameLayout2 != null) {
            frameLayout2.addView(c21241417xhLLILZLL, new FrameLayout.LayoutParams(-1, -1, 80));
        }
        c21241417xhLLILZLL.LIZLLL(new InterfaceC21242017xn() { // from class: com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment$onViewCreated$4$2
            @Override // X.InterfaceC21242017xn
            public final void LIZJ(C21241917xm giftInfo) {
                Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on gift play start, giftInfo:");
                sb.append(giftInfo);
                C0P9R.LIZ(this, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC21242017xn
            public final void LIZ(C21241917xm giftInfo) {
                Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on gift play first frame, giftInfo:");
                sb.append(giftInfo);
                C0P9R.LIZLLL(this, StringBuilderCache.release(sb), null);
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS568S0200000_43(this.LIZ, giftInfo, 11));
            }

            @Override // X.InterfaceC21242017xn
            public final void LIZIZ(C21241917xm giftInfo) throws JSONException {
                Intrinsics.checkNotNullParameter(giftInfo, "giftInfo");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on gift play stop, giftInfo:");
                sb.append(giftInfo);
                C0P9R.LIZ(this, StringBuilderCache.release(sb));
                C21233017wL.LIZIZ(VoiceChatTraceStep.GIFT_ANIM_END, UtilityKotlinExtentionsKt.json(), UtilityKotlinExtentionsKt.json(), 0);
            }
        });
        this.g = c21241417xhLLILZLL;
        vV().i.observe(getViewLifecycleOwner(), new C2276508pE(new ALambdaS927S0100000_43(this, 136)));
        vV().k.observe(getViewLifecycleOwner(), new C2276508pE(new ALambdaS927S0100000_43(this, 137)));
        vV().f6048m.observe(getViewLifecycleOwner(), new C2276508pE(new ALambdaS927S0100000_43(this, 138)));
        vV().o.observe(getViewLifecycleOwner(), new C2276508pE(new ALambdaS927S0100000_43(this, 139)));
        vV().q.observe(getViewLifecycleOwner(), new C2276508pE(new ALambdaS927S0100000_43(this, 140)));
        vV().s.observe(getViewLifecycleOwner(), new C2276508pE(new ALambdaS899S0100000_15(this, 308)));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null && (onBackPressedDispatcher = activity2.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(getViewLifecycleOwner(), new OnBackPressedCallback() { // from class: X.0lR8
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    FormatVoiceChatFragment formatVoiceChatFragment = this.LIZ;
                    if (formatVoiceChatFragment.s) {
                        formatVoiceChatFragment.zV();
                    } else {
                        FragmentActivity activity3 = formatVoiceChatFragment.getActivity();
                        if (activity3 != null) {
                            activity3.finish();
                        }
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.for.voi1.fra.FormatVoiceChatFragment$onViewCreated$11", "com_bytedance_android_live_profit_format_voicechat_fragment_FormatVoiceChatFragment$onViewCreated$11_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    super(true);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ba2, viewGroup, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            viewGroup2 = null;
        }
        this.d = viewGroup2;
        return viewGroup2;
    }
}
