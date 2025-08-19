package X;

import Y.ACListenerS26S0200000_13;
import Y.ACListenerS50S0100000_13;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import com.ss.android.ugc.exview.ExTextView;
import java.util.List;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIP, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MIP extends BasicViewHolder<C0MKB> {
    public IMUser M4;
    public Long N4;
    public AvatarImageView O4;
    public InterceptTouchLinearLayout P4;
    public DmtTextView Q4;
    public DuxImageView R4;
    public ExTextView S4;
    public TextView T4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean P2() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final int S2() {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sg__res_0x7f0a7a16);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.O4 = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.P4 = (InterceptTouchLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.shb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.Q4 = dmtTextView;
        ExTextView exTextView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameTv");
            dmtTextView = null;
        }
        dmtTextView.setFontType("medium");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.shd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        ExTextView exTextView2 = (ExTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.S4 = exTextView2;
        if (exTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roleTv");
        } else {
            exTextView = exTextView2;
        }
        exTextView.setFontType("medium");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sha);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.T4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.shc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.R4 = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MIP(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void L3(ChatRoomState chatRoomState) {
        boolean z;
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        super.L3(chatRoomState);
        InterceptTouchLinearLayout interceptTouchLinearLayout = this.P4;
        if (interceptTouchLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            interceptTouchLinearLayout = null;
        }
        if (chatRoomState != ChatRoomState.NORMAL) {
            z = true;
        } else {
            z = false;
        }
        interceptTouchLinearLayout.setIntercept(z);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new C0MYZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx splitDataEx, int i, List payloads) {
        C0MKB item = (C0MKB) splitDataEx;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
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
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(this, 380));
        OfficialIdentityInfoContent officialIdentityInfoContent = (OfficialIdentityInfoContent) item.LIZIZ;
        AvatarImageView avatarImageView = null;
        if (officialIdentityInfoContent != null) {
            ExTextView exTextView = this.S4;
            if (exTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                exTextView = null;
            }
            C1707880uR5.LIZLLL(exTextView);
            DuxImageView duxImageView = this.R4;
            if (duxImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                duxImageView = null;
            }
            C1707880uR5.LJFF(duxImageView);
            switch (officialIdentityInfoContent.getType()) {
                case 10300:
                    ExTextView exTextView2 = this.S4;
                    if (exTextView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                        exTextView2 = null;
                    }
                    exTextView2.setText(officialIdentityInfoContent.getRole());
                    TextView textView = this.T4;
                    if (textView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView = null;
                    }
                    textView.setText(officialIdentityInfoContent.getIntro());
                    TextView textView2 = this.T4;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView2 = null;
                    }
                    textView2.setVisibility(0);
                    Drawable drawable = ResUtilKt.getDrawable(R.drawable.__res_0x7f08284f);
                    DuxImageView duxImageView2 = this.R4;
                    if (duxImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                        duxImageView2 = null;
                    }
                    duxImageView2.setBackground(drawable);
                    break;
                case 10301:
                    ExTextView exTextView3 = this.S4;
                    if (exTextView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                        exTextView3 = null;
                    }
                    exTextView3.setText(officialIdentityInfoContent.getRole());
                    TextView textView3 = this.T4;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView3 = null;
                    }
                    textView3.setVisibility(8);
                    Drawable drawable2 = ResUtilKt.getDrawable(R.drawable.im_common_feed_enterprise_verify_blue_icon);
                    DuxImageView duxImageView3 = this.R4;
                    if (duxImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                        duxImageView3 = null;
                    }
                    duxImageView3.setBackground(drawable2);
                    break;
                case 10302:
                    ServiceChatManager.LIZIZ(this.M4, new ALambdaS1000S0100000_13(this, 8));
                    break;
                default:
                    ExTextView exTextView4 = this.S4;
                    if (exTextView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("roleTv");
                        exTextView4 = null;
                    }
                    exTextView4.setVisibility(8);
                    TextView textView4 = this.T4;
                    if (textView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("infoTv");
                        textView4 = null;
                    }
                    textView4.setVisibility(8);
                    DuxImageView duxImageView4 = this.R4;
                    if (duxImageView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
                        duxImageView4 = null;
                    }
                    duxImageView4.setVisibility(8);
                    break;
            }
        }
        DuxImageView duxImageView5 = this.R4;
        if (duxImageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("nameRoleIv");
            duxImageView5 = null;
        }
        BaseContent baseContent = (BaseContent) item.LIZIZ;
        if (baseContent != null) {
            int type = baseContent.getType();
            if (type != 10301) {
                if (type == 10302) {
                    AvatarImageView avatarImageView2 = this.O4;
                    if (avatarImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("avatarIv");
                    } else {
                        avatarImageView = avatarImageView2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(avatarImageView, new ACListenerS26S0200000_13(this, item, 37));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView5, new ACListenerS50S0100000_13(this, 137));
                    return;
                }
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView5, new ACListenerS50S0100000_13(this, 136));
        }
    }
}
