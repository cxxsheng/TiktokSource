package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MMW extends BasicViewHolder<C571340MMf> {
    public RemoteImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public DmtTextView P4;
    public View Q4;
    public DmtTextView R4;
    public final AdapterController<Message> S4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C571770MNw O3() {
        return new C571770MNw(R.id.content, false, false, 6);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        this.M4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon_iv);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fw7);
        this.P4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vj3);
        this.Q4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5w);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jev);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 148));
        }
        DmtTextView dmtTextView = this.R4;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS50S0100000_13(this, 149));
        }
        this.V1.LJIIL(this.x);
        this.V1.LJIIJ(this.R4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        ShareUserContent shareUserContent;
        String str;
        String source;
        String str2;
        ShareUserContent shareUserContent2;
        super.onAttachedToWindow();
        T t2 = this.v2;
        if (t2 != 0 && (shareUserContent2 = (ShareUserContent) t2.LIZIZ) != null) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            String ecomShareTrackParams = shareUserContent2.getEcomShareTrackParams();
            platformAbility.getShopping().LJJIFFI();
            int conversationType = Z2().getConversationType();
            String conversationId = Z2().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, ecomShareTrackParams, "personal_detail", conversationId);
        }
        BaseContent baseContent = this.C1;
        if ((baseContent instanceof ShareUserContent) && (shareUserContent = (ShareUserContent) baseContent) != null) {
            if (Z2().isSelf()) {
                str = "sender";
            } else {
                str = "receiver";
            }
            String source2 = shareUserContent.getSource();
            if (source2 != null && source2.length() != 0) {
                source = shareUserContent.getSource();
            } else {
                source = "others";
            }
            InterfaceC1847830y4o relation = PlatformAbility.LIZIZ.getRelation();
            BaseContent baseContent2 = this.C1;
            if (baseContent2 != null && baseContent2.getType() == 2502) {
                str2 = "ai_role";
            } else {
                str2 = "page";
            }
            relation.LJIILL(str, source, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, str2)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MMW(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.S4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
    }

    public final String o4(ShareUserContent shareUserContent) {
        String strLIZ = C571310MMc.LIZ(Z2());
        if (strLIZ == null) {
            if (shareUserContent != null) {
                return shareUserContent.getName();
            }
            return null;
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.N4;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.O4;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
            }
            DmtTextView dmtTextView3 = this.P4;
            if (dmtTextView3 != null) {
                dmtTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), c0mysLIZ.LJIILIIL));
            }
            View view = this.Q4;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), c0mysLIZ.LJIILJJIL));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMZ
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return C231900oE.LIZ;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return C231900oE.LIZ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, message, baseContent, z);
                Intrinsics.checkNotNull(context);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        RoundingParams roundingParams;
        UrlModel avatar;
        String uid;
        IMUser iMUser;
        String signature;
        BaseContent baseContent;
        DmtTextView dmtTextView;
        GenericDraweeHierarchy hierarchy;
        GenericDraweeHierarchy hierarchy2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        DmtTextView dmtTextView2 = this.N4;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(o4((ShareUserContent) item.LIZIZ));
        }
        DmtTextView dmtTextView3 = this.P4;
        if (dmtTextView3 != null) {
            dmtTextView3.setText(R.string.__res_0x7f114ca6);
        }
        RemoteImageView remoteImageView = this.M4;
        String signature2 = null;
        if (remoteImageView != null && (hierarchy2 = remoteImageView.getHierarchy()) != null) {
            roundingParams = hierarchy2.getRoundingParams();
        } else {
            roundingParams = null;
        }
        if (roundingParams != null) {
            roundingParams.setRoundAsCircle(true);
        }
        RemoteImageView remoteImageView2 = this.M4;
        if (remoteImageView2 != null && (hierarchy = remoteImageView2.getHierarchy()) != null) {
            hierarchy.setRoundingParams(roundingParams);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
        ShareUserContent shareUserContent = (ShareUserContent) item.LIZIZ;
        if (shareUserContent != null) {
            avatar = shareUserContent.getAvatar();
        } else {
            avatar = null;
        }
        c555440Ljf.LIZ.setUrlModel(avatar);
        c555440Ljf.LIZ("cause_ShareUserSimpleViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        ShareUserContent shareUserContent2 = (ShareUserContent) item.LIZIZ;
        Lazy lazy = RealTimeUpdateUtil.LIZ;
        if (shareUserContent2 != null) {
            uid = shareUserContent2.getUid();
        } else {
            uid = null;
        }
        Object objLIZIZ = RealTimeUpdateUtil.LIZIZ(uid);
        if (objLIZIZ instanceof IMUser) {
            iMUser = (IMUser) objLIZIZ;
        } else {
            iMUser = null;
        }
        if (RealTimeUpdateSetting.LIZ() && shareUserContent2 != null) {
            if (iMUser == null) {
                IMLog.i("tryUpdateUserInfo2", "imUser == null");
            } else {
                if (o4(shareUserContent2) != null && iMUser.getNickName() != null && !Intrinsics.areEqual(o4(shareUserContent2), iMUser.getNickName()) && (dmtTextView = this.N4) != null) {
                    dmtTextView.setText(iMUser.getNickName());
                }
                C571310MMc.LIZIZ(Z2(), shareUserContent2, iMUser);
                if (iMUser.getAvatarThumb() == null && shareUserContent2.getType() != 2502) {
                    C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                    c555440Ljf2.LIZ.LJ = R.drawable.__res_0x7f082893;
                    c555440Ljf2.LIZ("cause_ShareUserSimpleViewHolder2");
                    ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                } else if (!RealTimeUpdateUtil.LJFF(shareUserContent2.getAvatar(), iMUser.getAvatarThumb())) {
                    RemoteImageView remoteImageView3 = this.M4;
                    UrlModel avatarThumb = iMUser.getAvatarThumb();
                    if (avatarThumb == null) {
                        avatarThumb = shareUserContent2.getAvatar();
                    }
                    ImFrescoHelper.LIZ(remoteImageView3, avatarThumb, "ShareUserSimpleViewHolder3");
                }
            }
        }
        if (this.R4 == null || ((baseContent = (BaseContent) item.LIZIZ) != null && baseContent.getType() == 2502)) {
            DmtTextView dmtTextView4 = this.R4;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(8);
            }
        } else {
            ShareUserContent shareUserContent3 = (ShareUserContent) item.LIZIZ;
            if (shareUserContent3 != null) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = shareUserContent3.getUid();
                c0ff8.LIZ.LIZIZ = shareUserContent3.getSecUid();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "ShareUserMultiReceiveViewHolder-bind2";
                IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 387));
            }
        }
        ShareUserContent shareUserContent4 = (ShareUserContent) item.LIZIZ;
        if (shareUserContent4 != null && (signature = shareUserContent4.getSignature()) != null && signature.length() != 0) {
            DmtTextView dmtTextView5 = this.O4;
            if (dmtTextView5 != null) {
                ShareUserContent shareUserContent5 = (ShareUserContent) item.LIZIZ;
                if (shareUserContent5 != null) {
                    signature2 = shareUserContent5.getSignature();
                }
                dmtTextView5.setText(signature2);
            }
            DmtTextView dmtTextView6 = this.O4;
            if (dmtTextView6 != null) {
                dmtTextView6.setVisibility(0);
                return;
            }
            return;
        }
        DmtTextView dmtTextView7 = this.O4;
        if (dmtTextView7 == null) {
            return;
        }
        dmtTextView7.setVisibility(8);
    }
}
