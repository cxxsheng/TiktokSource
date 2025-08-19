package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupNameEditBottomDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ml8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581830Ml8 implements InterfaceC581770Ml2 {
    public final String LIZ = SystemContent.StyleType.NO_ACTION;

    @Override // X.InterfaceC581770Ml2
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC581770Ml2
    public final String LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZLLL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public static String LJIIIZ(Conversation conversation) {
        Integer numValueOf;
        Member member = conversation.getMember();
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.OWNER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            return "owner";
        }
        int value2 = GroupRole.MANAGER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value2) {
            return "admin";
        }
        return "user";
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZIZ(Message msg, SystemContent systemContent) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJIIIIZZ(SystemContent systemContent, RemoteImageView remoteImageView, int i) {
        C581490Mka.LIZ(systemContent, remoteImageView, i);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJFF(SystemContent systemContent, final RemoteImageView iconIv, boolean z) {
        String leftIconUrl;
        Intrinsics.checkNotNullParameter(iconIv, "iconIv");
        if (systemContent != null) {
            leftIconUrl = systemContent.getLeftIconUrl();
        } else {
            leftIconUrl = null;
        }
        C1747390vSo.LIZ(iconIv, leftIconUrl, new InterfaceC1747450vSu() { // from class: X.0Ml9
            @Override // X.InterfaceC1747450vSu
            public final void onFail() {
                RemoteImageView remoteImageView = iconIv;
                remoteImageView.setImageDrawable(ContextCompat.getDrawable(remoteImageView.getContext(), R.drawable.__res_0x7f082809));
            }

            @Override // X.InterfaceC1747450vSu
            public final void LIZ(Drawable drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                iconIv.setImageDrawable(drawable);
            }
        });
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJII(Message msg, SessionInfo sessionInfo, SystemContent systemContent) {
        String conversationId;
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        C1866710yZG.LJFF("change_group_name_notice_show", MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", conversationLJII.getConversationId()), TuplesKt.to("user_role", LJIIIZ(conversationLJII))));
    }

    @Override // X.InterfaceC581770Ml2
    public final void LIZJ(Message msg, SystemContent systemContent, TextView textView, boolean z) {
        String style;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (systemContent != null) {
            style = systemContent.getStyle();
        } else {
            style = null;
        }
        MessageViewHelper.LJIIZILJ(msg, systemContent, textView, style, null);
    }

    @Override // X.InterfaceC581770Ml2
    public final void LJI(Message msg, SystemContent systemContent, Context context, SessionInfo sessionInfo) {
        String conversationId;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        C581490Mka.LIZIZ(msg, context);
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        FragmentManager supportFragmentManager = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII == null) {
            return;
        }
        if (ConversationExtKt.LJI(context, conversationLJII)) {
            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
            if (GroupConfigsManager.LJJJZ(conversationLJII) && GroupConfigsManager.LIZ(conversationLJII)) {
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                }
                InterfaceC1749770vWe interfaceC1749770vWeLJFF = C1838840xqJ.LIZIZ.LJFF();
                String conversationId2 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                GroupNameEditBottomDialog groupNameEditBottomDialogLJIJ = interfaceC1749770vWeLJFF.LJIJ(conversationId2, "notice");
                if (supportFragmentManager != null) {
                    groupNameEditBottomDialogLJIJ.show(supportFragmentManager, "editGroupName");
                }
            } else {
                C1745020vOz.LJII(context, R.string.__res_0x7f113c01, 0, 12);
            }
        }
        C1866710yZG.LJFF("change_group_name_notice_click", MapsKt__MapsKt.mapOf(TuplesKt.to("conversation_id", conversationLJII.getConversationId()), TuplesKt.to("user_role", LJIIIZ(conversationLJII))));
    }
}
