package X;

import Y.ACListenerS26S0200000_13;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.feature.follow.FollowTopBarApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.ServiceInfoViewStub;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MOH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MOH extends BasicViewHolder<C0MON> {
    public IMUser M4;
    public Long N4;
    public AvatarImageView O4;
    public DuxImageView P4;
    public DmtTextView Q4;
    public DuxImageView R4;
    public ServiceInfoViewStub S4;
    public AnonymousClass1636 T4;
    public AnonymousClass1636 U4;
    public final FollowTopBarApi V4;
    public final AObjectS151S0100000_13 W4;
    public boolean X4;
    public Boolean Y4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int S2() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        MutableLiveData<Boolean> mutableLiveDataCanShowFollowBtn;
        super.onDetachedFromWindow();
        FollowTopBarApi followTopBarApi = this.V4;
        if (followTopBarApi != null && (mutableLiveDataCanShowFollowBtn = followTopBarApi.canShowFollowBtn()) != null) {
            mutableLiveDataCanShowFollowBtn.removeObserver(this.W4);
        }
    }

    public final void o4() {
        if (!this.X4 && Intrinsics.areEqual(this.Y4, Boolean.FALSE)) {
            DuxImageView duxImageView = this.P4;
            DuxImageView duxImageView2 = null;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followIv");
                duxImageView = null;
            }
            duxImageView.setVisibility(0);
            DuxImageView duxImageView3 = this.P4;
            if (duxImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followIv");
                duxImageView3 = null;
            }
            duxImageView3.setBackground(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_icon_service_follow));
            DuxImageView duxImageView4 = this.P4;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("followIv");
            } else {
                duxImageView2 = duxImageView4;
            }
            duxImageView2.setAlpha(1.0f);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        String str;
        List<Long> roleIds;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        MutableLiveData<Boolean> mutableLiveDataCanShowFollowBtn;
        super.onAttachedToWindow();
        FollowTopBarApi followTopBarApi = this.V4;
        if (followTopBarApi != null && (mutableLiveDataCanShowFollowBtn = followTopBarApi.canShowFollowBtn()) != null) {
            mutableLiveDataCanShowFollowBtn.observeForever(this.W4);
        }
        ServiceInfoViewStub serviceInfoViewStub = this.S4;
        if (serviceInfoViewStub != null && serviceInfoViewStub.getVisibility() == 0 && (maxLinesEllipsizeEndTextView = serviceInfoViewStub.a) != null && maxLinesEllipsizeEndTextView.getMisLongDesc()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C1866710yZG.LJFF("im_c2b_brandinfo_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_button", str)));
        IMUser iMUser = this.M4;
        if (iMUser != null) {
            roleIds = iMUser.getRoleIds();
        } else {
            roleIds = null;
        }
        C1866710yZG.LJFF("C_normal_card_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("to_role_ids", String.valueOf(roleIds))));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sg__res_0x7f0a7a16);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.O4 = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jcn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.P4 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.shb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.Q4 = dmtTextView;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameTv");
            dmtTextView = null;
        }
        dmtTextView.setFontType("medium");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.shc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.R4 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xuu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.S4 = new ServiceInfoViewStub((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ish);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.T4 = new AnonymousClass1636((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xk0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.U4 = new AnonymousClass1636((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MOH(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.V4 = (FollowTopBarApi) RipsDslKt.getRipsService(context, FollowTopBarApi.class, RipsScene.ChatRoom);
        this.W4 = new AObjectS151S0100000_13(this, 68);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        IMUser singleChatFromUser;
        UrlModel avatarThumb;
        List<AnonymousClass1639> listLIZIZ;
        List<AnonymousClass1639> listLIZ;
        String str;
        List<String> listLIZJ;
        C0MON item = (C0MON) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        SessionInfo sessionInfo = this.n4;
        DuxImageView duxImageView = null;
        if (sessionInfo != null) {
            singleChatFromUser = sessionInfo.getSingleChatFromUser();
        } else {
            singleChatFromUser = null;
        }
        this.M4 = singleChatFromUser;
        AvatarImageView avatarImageView = this.O4;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
            avatarImageView = null;
        }
        IMUser iMUser = this.M4;
        if (iMUser != null) {
            avatarThumb = iMUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImFrescoHelper.LJFF(avatarImageView, avatarThumb, ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.im_ic_img_signin_defaultavatar), "ImFrescoHelper.bindAvatarWithFailure1");
        C0FF8 c0ff8 = new C0FF8();
        String strValueOf = String.valueOf(item.LIZ.getSender());
        if (strValueOf == null) {
            strValueOf = "";
        }
        c0ff8.LIZ.LIZ = strValueOf;
        c0ff8.LIZ.LIZIZ = item.LIZ.getSecSender();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "OfficialIdentityInfoViewHolder-bindCommon";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 381));
        OfficialIdentityInfoContent officialIdentityInfoContent = (OfficialIdentityInfoContent) item.LIZIZ;
        if (officialIdentityInfoContent != null) {
            ServiceInfoViewStub serviceInfoViewStub = this.S4;
            if (serviceInfoViewStub != null) {
                long msgId = item.LIZ.getMsgId();
                C0MOR expression = officialIdentityInfoContent.getExpression();
                if (expression != null && (listLIZJ = expression.LIZJ()) != null) {
                    str = listLIZJ.get(0);
                } else {
                    str = null;
                }
                serviceInfoViewStub.LIZJ(msgId, str);
            }
            AnonymousClass1636 anonymousClass1636 = this.T4;
            if (anonymousClass1636 != null) {
                C0MOR expression2 = officialIdentityInfoContent.getExpression();
                if (expression2 != null) {
                    listLIZ = expression2.LIZ();
                } else {
                    listLIZ = null;
                }
                anonymousClass1636.LIZJ(listLIZ);
            }
            AnonymousClass1636 anonymousClass16362 = this.U4;
            if (anonymousClass16362 != null) {
                C0MOR expression3 = officialIdentityInfoContent.getExpression();
                if (expression3 != null) {
                    listLIZIZ = expression3.LIZIZ();
                } else {
                    listLIZIZ = null;
                }
                anonymousClass16362.LIZJ(listLIZIZ);
            }
        }
        AvatarImageView avatarImageView2 = this.O4;
        if (avatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
            avatarImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView2, new ACListenerS26S0200000_13(this, item, 38));
        DuxImageView duxImageView2 = this.R4;
        if (duxImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roleIv");
            duxImageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS50S0100000_13(this, 138));
        DuxImageView duxImageView3 = this.P4;
        if (duxImageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("followIv");
        } else {
            duxImageView = duxImageView3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS50S0100000_13(this, 139));
    }
}
