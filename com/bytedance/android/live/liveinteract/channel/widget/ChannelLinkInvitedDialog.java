package com.bytedance.android.live.liveinteract.channel.widget;

import X.C05F3;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C212638183d;
import X.C212667184g;
import X.InterfaceC212637183c;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.text.SimpleDateFormat;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ChannelLinkInvitedDialog extends CommonStandardBottomDialog {
    public static final C212638183d Companion = new Object() { // from class: X.183d
    };
    public Animation animation;
    public InterfaceC212637183c callback;
    public CompositeDisposable compositionDisposable;
    public boolean hasReply;
    public IBaseUser inviterUser;
    public Animation mUserAnimation;
    public Animation mUserAnimationOut;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d411c;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public boolean shouldDisableSlide() {
        return true;
    }

    private final void initStyle() {
        if (PadConfigUtils.LIZJ()) {
            findViewById(R.id.container).setBackgroundResource(R.drawable.__res_0x7f086142);
        } else {
            findViewById(R.id.container).setBackgroundResource(R.drawable.__res_0x7f086141);
        }
    }

    public final void accept() {
        InterfaceC212637183c interfaceC212637183c = this.callback;
        IBaseUser iBaseUser = null;
        if (interfaceC212637183c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            interfaceC212637183c = null;
        }
        IBaseUser iBaseUser2 = this.inviterUser;
        if (iBaseUser2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviterUser");
        } else {
            iBaseUser = iBaseUser2;
        }
        interfaceC212637183c.LIZ(iBaseUser.getIdString());
        this.hasReply = true;
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (!this.hasReply) {
            InterfaceC212637183c interfaceC212637183c = this.callback;
            IBaseUser iBaseUser = null;
            if (interfaceC212637183c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("callback");
                interfaceC212637183c = null;
            }
            IBaseUser iBaseUser2 = this.inviterUser;
            if (iBaseUser2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("inviterUser");
            } else {
                iBaseUser = iBaseUser2;
            }
            interfaceC212637183c.LIZIZ(iBaseUser.getIdString());
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositionDisposable.dispose();
        Animation animation = this.mUserAnimation;
        Animation animation2 = null;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimation");
            animation = null;
        }
        animation.cancel();
        Animation animation3 = this.mUserAnimationOut;
        if (animation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimationOut");
            animation3 = null;
        }
        animation3.cancel();
        Animation animation4 = this.animation;
        if (animation4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
        } else {
            animation2 = animation4;
        }
        animation2.cancel();
    }

    public final void reject() {
        InterfaceC212637183c interfaceC212637183c = this.callback;
        IBaseUser iBaseUser = null;
        if (interfaceC212637183c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            interfaceC212637183c = null;
        }
        IBaseUser iBaseUser2 = this.inviterUser;
        if (iBaseUser2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviterUser");
        } else {
            iBaseUser = iBaseUser2;
        }
        interfaceC212637183c.LIZIZ(iBaseUser.getIdString());
        this.hasReply = true;
        dismiss();
    }

    private final void initAnimParams() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010367);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation, "loadAnimation(...)");
        this.animation = animationLoadAnimation;
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010368);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation2, "loadAnimation(...)");
        this.mUserAnimation = animationLoadAnimation2;
        Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(getContext(), R.anim.__res_0x7f010369);
        Intrinsics.checkNotNullExpressionValue(animationLoadAnimation3, "loadAnimation(...)");
        this.mUserAnimationOut = animationLoadAnimation3;
        Animation animation = this.mUserAnimation;
        Animation animation2 = null;
        if (animation == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimation");
            animation = null;
        }
        animation.setRepeatCount(-1);
        Animation animation3 = this.animation;
        if (animation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            animation3 = null;
        }
        animation3.setInterpolator(new LinearInterpolator());
        Animation animation4 = this.mUserAnimation;
        if (animation4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimation");
        } else {
            animation2 = animation4;
        }
        animation2.setInterpolator(new LinearInterpolator());
    }

    private final void initView() {
        ImageView imageView = (ImageView) findViewById(R.id.l8o);
        IBaseUser iBaseUser = this.inviterUser;
        Animation animation = null;
        if (iBaseUser == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviterUser");
            iBaseUser = null;
        }
        ImageUtil.LJIIL(imageView, iBaseUser.getAvatarThumb());
        TextView textView = (TextView) findViewById(R.id.l8p);
        SimpleDateFormat simpleDateFormat = C212667184g.LIZ;
        IBaseUser iBaseUser2 = this.inviterUser;
        if (iBaseUser2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviterUser");
            iBaseUser2 = null;
        }
        String nickName = iBaseUser2.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        if (nickName.length() > 12) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = nickName.substring(0, 12);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            nickName = StringBuilderCache.release(sb);
        }
        textView.setText(nickName);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qr), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 97)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.vu5), C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 98)));
        ((TextView) findViewById(R.id.vu5)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11ae25, "10"));
        this.compositionDisposable.add(C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(11L).map(new AFunctionS475S0100000_43((Function1) AFLambdaS385S0000000_27.get$arr$(2), 16)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 99), 93)));
        View viewFindViewById = findViewById(R.id.awc);
        Animation animation2 = this.animation;
        if (animation2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("animation");
            animation2 = null;
        }
        viewFindViewById.startAnimation(animation2);
        View viewFindViewById2 = findViewById(R.id.l8o);
        Animation animation3 = this.mUserAnimation;
        if (animation3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimation");
            animation3 = null;
        }
        viewFindViewById2.startAnimation(animation3);
        Animation animation4 = this.mUserAnimation;
        if (animation4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimation");
            animation4 = null;
        }
        animation4.setAnimationListener(new Animation.AnimationListener() { // from class: X.183a
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation5) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation5) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation5) {
                View viewFindViewById3 = this.a.findViewById(R.id.l8o);
                Animation animation6 = this.a.mUserAnimationOut;
                if (animation6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserAnimationOut");
                    animation6 = null;
                }
                viewFindViewById3.startAnimation(animation6);
            }
        });
        Animation animation5 = this.mUserAnimationOut;
        if (animation5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUserAnimationOut");
        } else {
            animation = animation5;
        }
        animation.setAnimationListener(new Animation.AnimationListener() { // from class: X.183b
            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationRepeat(Animation animation6) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationStart(Animation animation6) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public final void onAnimationEnd(Animation animation6) {
                View viewFindViewById3 = this.a.findViewById(R.id.l8o);
                Animation animation7 = this.a.mUserAnimation;
                if (animation7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUserAnimation");
                    animation7 = null;
                }
                viewFindViewById3.startAnimation(animation7);
            }
        });
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        initAnimParams();
        initView();
        initStyle();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelLinkInvitedDialog(Context context) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.compositionDisposable = new CompositeDisposable();
    }
}
