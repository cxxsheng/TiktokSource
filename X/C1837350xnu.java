package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveFansGroupOwnerInviteContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837350xnu extends BasicViewHolder<C0MTO> {
    public String M4;
    public AvatarImageView N4;
    public AppCompatCheckBox O4;
    public AppCompatCheckBox P4;
    public AppCompatCheckBox Q4;
    public AppCompatCheckBox R4;
    public DmtTextView S4;
    public ImageView T4;
    public int U4;
    public Message V4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        C1866710yZG.onEventV3("livesdk_fansgroup_anchorinvitecard_show");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        View itemView = this.y;
        if (itemView == null) {
            itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hzz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.N4 = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o_f_res_0x7f0a65d1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.O4 = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j1__res_0x7f0a443c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.P4 = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0jx_res_0x7f0aacf5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.Q4 = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oq6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.R4 = (AppCompatCheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l7e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.S4 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.T4 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        AvatarImageView avatarImageView = this.N4;
        ImageView imageView = null;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            avatarImageView = null;
        }
        avatarImageView.getHierarchy().setPlaceholderImage(R.drawable.im_ic_img_avatar_default);
        View viewH2 = H2(R.id.container);
        if (viewH2 != null) {
            viewH2.setBackgroundResource(R.drawable.im_bg_invite_password_round_opt);
        }
        DmtTextView dmtTextView = this.S4;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS73S0100000_36(this, 20));
        AppCompatCheckBox appCompatCheckBox = this.O4;
        if (appCompatCheckBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoomManagerCb");
            appCompatCheckBox = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xnz
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.o4(z);
            }
        });
        AppCompatCheckBox appCompatCheckBox2 = this.P4;
        if (appCompatCheckBox2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGiftTwentyCb");
            appCompatCheckBox2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xo0
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.o4(z);
            }
        });
        AppCompatCheckBox appCompatCheckBox3 = this.Q4;
        if (appCompatCheckBox3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTimeTwentyCb");
            appCompatCheckBox3 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox3, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xo1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.o4(z);
            }
        });
        AppCompatCheckBox appCompatCheckBox4 = this.R4;
        if (appCompatCheckBox4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLevelTwentyCb");
            appCompatCheckBox4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(appCompatCheckBox4, new CompoundButton.OnCheckedChangeListener() { // from class: X.0xo2
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.a.o4(z);
            }
        });
        ImageView imageView2 = this.T4;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCloseIv");
        } else {
            imageView = imageView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2438));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1837350xnu(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void o4(boolean z) {
        int i;
        boolean z2 = true;
        if (z) {
            i = this.U4 + 1;
        } else {
            i = this.U4 - 1;
        }
        this.U4 = i;
        DmtTextView dmtTextView = this.S4;
        DmtTextView dmtTextView2 = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView = null;
        }
        if (this.U4 <= 0) {
            z2 = false;
        }
        dmtTextView.setEnabled(z2);
        DmtTextView dmtTextView3 = this.S4;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView3 = null;
        }
        if (dmtTextView3.isEnabled()) {
            DmtTextView dmtTextView4 = this.S4;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
                dmtTextView4 = null;
            }
            dmtTextView4.setBackgroundResource(R.drawable.__res_0x7f080181);
            DmtTextView dmtTextView5 = this.S4;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            } else {
                dmtTextView2 = dmtTextView5;
            }
            C1720800ulv.LIZIZ(dmtTextView2);
            return;
        }
        DmtTextView dmtTextView6 = this.S4;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
            dmtTextView6 = null;
        }
        int i2 = C1720800ulv.LIZ;
        if (dmtTextView6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(dmtTextView6, null);
        }
        DmtTextView dmtTextView7 = this.S4;
        if (dmtTextView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
        } else {
            dmtTextView2 = dmtTextView7;
        }
        dmtTextView2.setBackgroundResource(R.drawable.im_bg_radius_2_0fffffff_ripple);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        String conversationId;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        LiveFansGroupOwnerInviteContent liveFansGroupOwnerInviteContent = (LiveFansGroupOwnerInviteContent) item.LIZIZ;
        String str = "";
        if (liveFansGroupOwnerInviteContent == null || (conversationId = liveFansGroupOwnerInviteContent.getConversationId()) == null) {
            conversationId = "";
        }
        this.M4 = conversationId;
        this.V4 = item.LIZ;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        String str2 = this.M4;
        DmtTextView dmtTextView = null;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConversationId");
            str2 = null;
        }
        String strLJJIIJ = C1754270vdu.LIZLLL().LJJIIJ(c20433414qfLIZ.LJII(str2));
        AvatarImageView avatarImageView = this.N4;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            avatarImageView = null;
        }
        C1749930vWu.LIZ(avatarImageView, true);
        AvatarImageView avatarImageView2 = this.N4;
        if (avatarImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAvatarView");
            avatarImageView2 = null;
        }
        if (strLJJIIJ != null) {
            str = strLJJIIJ;
        }
        ImFrescoHelper.LIZIZ(avatarImageView2, str, "LiveFansGroupOwnerInviteViewHolder");
        DmtTextView dmtTextView2 = this.S4;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInviteTxt");
        } else {
            dmtTextView = dmtTextView2;
        }
        dmtTextView.setEnabled(false);
    }
}
