package X;

import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CreatorBatchManagementInviteFansContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MMO extends BasicViewHolder<C0MMT> {
    public AvatarImageView M4;
    public DmtTextView N4;
    public DmtTextView O4;
    public IMUser P4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return z;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.M4 = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.avatar);
        this.O4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.title);
        this.N4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.uvg);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS50S0100000_13(this, 141));
        }
        this.V1.LJIIL(this.x);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MMO(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(this.u2);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
        }
        DmtTextView dmtTextView = this.O4;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), c0mysLIZ.LJIIJJI));
        }
        DmtTextView dmtTextView2 = this.N4;
        if (dmtTextView2 != null) {
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), c0mysLIZ.LJIIL));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(context, message, baseContent, z) { // from class: X.0MMP
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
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
    public final void r2(SplitDataEx item, int i, List payloads) throws Resources.NotFoundException {
        String strValueOf;
        List<String> urlList;
        SessionInfo sessionInfo;
        IMUser singleChatFromUser;
        IMUser singleChatFromUser2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        CreatorBatchManagementInviteFansContent creatorBatchManagementInviteFansContent = (CreatorBatchManagementInviteFansContent) item.LIZIZ;
        if (creatorBatchManagementInviteFansContent != null) {
            DmtTextView dmtTextView = this.O4;
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
            }
            DmtTextView dmtTextView2 = this.N4;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            DmtTextView dmtTextView3 = this.O4;
            if (dmtTextView3 != null) {
                String title = creatorBatchManagementInviteFansContent.getTitle();
                if (title == null) {
                    title = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113e2a);
                    Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                }
                dmtTextView3.setText(title);
            }
            if (creatorBatchManagementInviteFansContent.getGroupMemberCount() > 99999) {
                strValueOf = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114ac6);
            } else {
                strValueOf = String.valueOf(creatorBatchManagementInviteFansContent.getGroupMemberCount());
            }
            Intrinsics.checkNotNull(strValueOf);
            DmtTextView dmtTextView4 = this.N4;
            if (dmtTextView4 != null) {
                dmtTextView4.setText(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113e29, String.valueOf(creatorBatchManagementInviteFansContent.getGroupCount()), strValueOf));
            }
            String str = null;
            avatarThumb = null;
            UrlModel avatarThumb = null;
            str = null;
            if (!this.u2 && (sessionInfo = this.n4) != null && (singleChatFromUser = sessionInfo.getSingleChatFromUser()) != null && singleChatFromUser.getAvatarThumb() != null) {
                C555440Ljf c555440Ljf = new C555440Ljf(this.M4);
                SessionInfo sessionInfo2 = this.n4;
                if (sessionInfo2 != null && (singleChatFromUser2 = sessionInfo2.getSingleChatFromUser()) != null) {
                    avatarThumb = singleChatFromUser2.getAvatarThumb();
                }
                c555440Ljf.LIZ.setUrlModel(avatarThumb);
                c555440Ljf.LIZ("cause_CreatorBatchInviteFansViewHolder1");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                return;
            }
            if (this.u2) {
                C555440Ljf c555440Ljf2 = new C555440Ljf(this.M4);
                UrlModel avatarThumb2 = C0FQE.LIZIZ().getAvatarThumb();
                if (avatarThumb2 != null && (urlList = avatarThumb2.getUrlList()) != null) {
                    str = urlList.get(0);
                }
                FrescoLoadParams frescoLoadParams = c555440Ljf2.LIZ;
                frescoLoadParams.LIZLLL = str;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                c555440Ljf2.LIZ("cause_CreatorBatchInviteFansViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
                return;
            }
            String userAvatar = creatorBatchManagementInviteFansContent.getUserAvatar();
            if (userAvatar != null && userAvatar.length() > 0) {
                C555440Ljf c555440Ljf3 = new C555440Ljf(this.M4);
                c555440Ljf3.LIZ.LIZLLL = creatorBatchManagementInviteFansContent.getUserAvatar();
                c555440Ljf3.LIZ("cause_CreatorBatchInviteFansViewHolder3");
                c555440Ljf3.LIZ.setConfig(Bitmap.Config.ARGB_8888);
                ImFrescoHelper.loadFresco(c555440Ljf3.LIZ);
                return;
            }
            C555440Ljf c555440Ljf4 = new C555440Ljf(this.M4);
            c555440Ljf4.LIZ.LJ = R.drawable.im_ic_img_signin_defaultavatar;
            c555440Ljf4.LIZ("cause_CreatorBatchInviteFansViewHolder4");
            ImFrescoHelper.loadFresco(c555440Ljf4.LIZ);
        }
    }
}
