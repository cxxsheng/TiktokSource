package X;

import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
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
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IAVServiceProxy;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import com.ss.ugc.aweme.ReplyToCommentStruct;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0tPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1668610tPk extends LinearLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public final Lazy b;
    public final LinearLayout c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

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

    private final SmartImageView getAvatarView() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DmtTextView getCommentEmojiText() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final SimpleDraweeView getCommentEmojiView() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    private final DmtTextView getCommentTextView() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final SmartImageView getCoverView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    private final DmtTextView getReplyTextView() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final LinearLayout getTextLayout() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    public final InterfaceC2148408Nb getController() {
        return (InterfaceC2148408Nb) this.b.getValue();
    }

    public final LottieAnimationView getLoadingView() {
        Object value = this.e.getValue();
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

    private final void setAvatarImage(UrlModel urlModel) {
        if (urlModel == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.into(getAvatarView());
        lightenImageRequestBuilderLoad.display();
    }

    private final void setCoverView(UrlModel urlModel) {
        TimonTransmit.android_view_View_post(getLoadingView(), new Runnable() { // from class: X.0tPl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getLoadingView().playAnimation();
            }
        });
        if (urlModel != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.into(getCoverView());
            lightenImageRequestBuilderLoad.display();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        LinearLayout linearLayout = null;
        if (comment.LIZ == 1) {
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
            } else {
                linearLayout = linearLayout2;
            }
            linearLayout.setVisibility(8);
            return;
        }
        LinearLayout linearLayout3 = this.c;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            linearLayout = linearLayout3;
        }
        linearLayout.setVisibility(0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.rep5.ReplyInteractStickerViewV2", "com_ss_android_ugc_aweme_sticker_reply_ReplyInteractStickerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAuthorName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intrinsics.checkNotNull(str);
        if (str.length() >= 3) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            str = StringBuilderCache.release(sb);
        }
        getReplyTextView().setText(getContext().getResources().getString(R.string.__res_0x7f1175fa, str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1668610tPk(Context context) throws Throwable {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        InteractSceneType interactSceneType = InteractSceneType.VIEW;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1021));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1022));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1023));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1018));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1017));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1020));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1024));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1025));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 1019));
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) systemService, R.layout.__res_0x7f0d1d6b, this, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1665500tKj
    public final void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        ReplyToAwemeStruct replyToAwemeStruct = data.replyToAweme;
        if (replyToAwemeStruct != null) {
            setAvatarImage(replyToAwemeStruct.authorAvatar);
            if (TextUtils.isEmpty(replyToAwemeStruct.desc)) {
                getCommentTextView().setVisibility(8);
            } else {
                getCommentTextView().setText(replyToAwemeStruct.desc);
                IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
                if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin.getUiService() != null) {
                    EmojiViewHelper.checkEmoji(getCommentTextView());
                }
                setImportantForAccessibility(1);
            }
            Boolean bool = replyToAwemeStruct.isAvailable;
            if (bool != null && !bool.booleanValue()) {
                getLoadingView().setVisibility(8);
                getCoverView().setVisibility(8);
            } else {
                setCoverView(replyToAwemeStruct.cover);
            }
            getReplyTextView().setText(replyToAwemeStruct.authorNickname);
        } else {
            ReplyToCommentStruct replyToCommentStruct = data.replyToComment;
            if (replyToCommentStruct != null) {
                FrescoHelper.LIZJ(getAvatarView(), replyToCommentStruct.commentAuthorAvatar);
                if (TextUtils.isEmpty(replyToCommentStruct.commentText) && ((urlModel = replyToCommentStruct.commentSticker) == null || (urlList2 = urlModel.getUrlList()) == null || urlList2.isEmpty())) {
                    getCommentTextView().setVisibility(8);
                } else {
                    getCommentTextView().setText(replyToCommentStruct.commentText);
                    IAVServiceProxy iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin2 = AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false);
                    if (iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin2 != null && iAVServiceProxyCreateIAVServiceProxybyMonsterPlugin2.getUiService() != null) {
                        EmojiViewHelper.checkEmoji(getCommentTextView());
                    }
                    setImportantForAccessibility(1);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getResources().getString(R.string.__res_0x7f110128));
                    sb.append(replyToCommentStruct.commentText);
                    setContentDescription(StringBuilderCache.release(sb));
                }
                setCoverView(replyToCommentStruct.awemeCover);
                UrlModel urlModel2 = replyToCommentStruct.commentSticker;
                if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null && !urlList.isEmpty()) {
                    getCommentTextView().setMaxLines(1);
                    getCommentEmojiText().setVisibility(0);
                }
                setAuthorName(replyToCommentStruct.commentAuthorNickname);
            }
        }
        if (interactSceneType != InteractSceneType.VIEW) {
            LinearLayout linearLayout = this.c;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentView");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS6S0300000_4(this, data, interactStickerParams, 79));
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct interactStickerStruct, NormalTrackTimeStamp normalTrackTimeStamp, C1665620tKv c1665620tKv, InteractStickerContainer interactStickerContainer, int i, int i2, Integer num) {
        C1338990kq6.LIZJ(this, interactStickerStruct, normalTrackTimeStamp, c1665620tKv, interactStickerContainer, i, i2);
    }
}
