package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatRipsOptExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722070uny extends BaseReplyMsgViewRightLayout {
    public static final /* synthetic */ int h = 0;
    public RemoteImageView d;
    public TextView e;
    public View f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d17ca;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void onShow() {
        String str;
        Context context;
        GifRecomReplyApi gifRecomReplyApi;
        Context context2;
        GifRecomReplyApi gifRecomReplyApi2;
        if (this.g) {
            if (ImEnterChatRipsOptExp.LIZ()) {
                View parentView = getParentView();
                if (parentView != null && (context2 = parentView.getContext()) != null && (gifRecomReplyApi2 = (GifRecomReplyApi) RipsDslKt.getRipsService(context2, GifRecomReplyApi.class, RipsScene.ChatRoom)) != null) {
                    gifRecomReplyApi2.logDirectLightInteractionBtnEvent("show", this.a);
                }
            } else {
                View parentView2 = getParentView();
                if (parentView2 != null && (context = parentView2.getContext()) != null && (gifRecomReplyApi = (GifRecomReplyApi) InjectionViewModelKt.LIZIZ(context, "gif_recomm_reply_api")) != null) {
                    gifRecomReplyApi.logDirectLightInteractionBtnEvent("show", this.a);
                }
            }
            IMInternalProxy.get().getMiscService().forceRefreshActionBar();
        }
        Message message = this.a;
        if (message != null) {
            if (C20456814uR.LIZIZ(message)) {
                str = "group";
            } else {
                str = "private";
            }
            C1848800y6N.LJZ(String.valueOf(message.getSender()), str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout
    public final void LJ() {
        Context context;
        TextView textView;
        View realView = getRealView();
        if (realView != null && (context = realView.getContext()) != null) {
            if (this.g) {
                Message message = this.a;
                if (message != null) {
                    String conversationId = message.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    C1722030unu.LIZIZ(conversationId, true);
                    LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                    Boolean bool = Boolean.TRUE;
                    lightInteractionService.getClass();
                    BaseInteractionMessageConf baseInteractionMessageConfLIZIZ = C1735120v91.LIZIZ(LightInteractionService.LJIIJJI(bool, null, message), true, null, 4);
                    RemoteImageView remoteImageView = this.d;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(0);
                    }
                    if (baseInteractionMessageConfLIZIZ != null) {
                        String strLIZIZ = baseInteractionMessageConfLIZIZ.LIZIZ();
                        if (strLIZIZ != null) {
                            C555440Ljf c555440Ljf = new C555440Ljf(this.d);
                            c555440Ljf.LIZ.LIZLLL = strLIZIZ;
                            c555440Ljf.LIZ("cause_GifRecomReplyMsgViewRightLayout");
                            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                        }
                        String strLIZ = baseInteractionMessageConfLIZIZ.LIZ();
                        if (strLIZ != null && (textView = this.e) != null) {
                            textView.setText(strLIZ);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            RemoteImageView remoteImageView2 = this.d;
            if (remoteImageView2 != null) {
                remoteImageView2.setVisibility(0);
            }
            RemoteImageView remoteImageView3 = this.d;
            if (remoteImageView3 != null) {
                remoteImageView3.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.im_ic_sticker_ui_opt));
            }
            TextView textView2 = this.e;
            if (textView2 == null) {
                return;
            }
            textView2.setText(R.string.__res_0x7f113ba0);
        }
    }

    public C1722070uny(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.backreply.BaseReplyMsgViewRightLayout, com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.laz);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1720800ulv.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.v1__res_0x7f0a9042);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.v2m);
        View view = this.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS26S0200000_13(this, parentView, 36));
        }
    }
}
