package X;

import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0tOW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1667850tOW extends RelativeLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public final RelativeLayout b;
    public final C1666500tML c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this);
    }

    private final SmartImageView getCoverView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final SmartImageView getIconView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DmtTextView getNameView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final DmtTextView getTitleView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final LottieAnimationView getLoadingView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        RelativeLayout relativeLayout = null;
        if (comment.LIZ == 1) {
            RelativeLayout relativeLayout2 = this.b;
            if (relativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                relativeLayout = relativeLayout2;
            }
            relativeLayout.setVisibility(8);
            return;
        }
        RelativeLayout relativeLayout3 = this.b;
        if (relativeLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            relativeLayout = relativeLayout3;
        }
        relativeLayout.setVisibility(0);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.OldVideoReplyInteractStickerView", "com_ss_android_ugc_aweme_sticker_reply_OldVideoReplyInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1667850tOW(Context context) throws Throwable {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        InteractSceneType interactSceneType = InteractSceneType.VIEW;
        this.c = new C1666500tML();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1006));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1005));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1002));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1003));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1004));
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d445a, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.RelativeLayout");
        this.b = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        ReplyToAwemeStruct replyToAwemeStruct = data.replyToAweme;
        if (replyToAwemeStruct != null) {
            DmtTextView nameView = getNameView();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            sb.append(replyToAwemeStruct.authorNickname);
            nameView.setText(StringBuilderCache.release(sb));
            getTitleView().setText(replyToAwemeStruct.desc);
            TimonTransmit.android_view_View_post(getLoadingView(), new Runnable() { // from class: X.0tOX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.getLoadingView().playAnimation();
                }
            });
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(replyToAwemeStruct.cover));
            lightenImageRequestBuilderLoad.into(getCoverView());
            lightenImageRequestBuilderLoad.display();
            Integer num = replyToAwemeStruct.awemeType;
            if (num != null && num.intValue() == 68) {
                getIconView().setImageResource(R.drawable.__res_0x7f0831fd);
            } else {
                getIconView().setImageResource(R.drawable.__res_0x7f083200);
            }
        }
        if (interactSceneType != InteractSceneType.VIEW) {
            RelativeLayout relativeLayout = this.b;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                relativeLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new ACListenerS6S0300000_4(this, data, interactStickerParams, 77));
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct interactStickerStruct, NormalTrackTimeStamp normalTrackTimeStamp, C1665620tKv c1665620tKv, InteractStickerContainer interactStickerContainer, int i, int i2, Integer num) {
        C1338990kq6.LIZJ(this, interactStickerStruct, normalTrackTimeStamp, c1665620tKv, interactStickerContainer, i, i2);
    }
}
