package X;

import Y.ACListenerS5S1200000_8;
import android.content.Context;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLabelStruct;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLiveSubscriptionModel;
import java.util.List;

/* renamed from: X.0urj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1724400urj {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ(DmtTextView dmtTextView, IMMember iMMember) {
        String name;
        List<GroupMemberLabelStruct> labels;
        GroupMemberLabelStruct groupMemberLabelStruct;
        if (iMMember == null) {
            return false;
        }
        if (iMMember.getLiveSubscriptionInfo() != null) {
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                GroupMemberLiveSubscriptionModel liveSubscriptionInfo = iMMember.getLiveSubscriptionInfo();
                if (liveSubscriptionInfo != null && (labels = liveSubscriptionInfo.getLabels()) != null && (groupMemberLabelStruct = labels.get(0)) != null) {
                    name = groupMemberLabelStruct.getName();
                } else {
                    name = null;
                }
                dmtTextView.setText(name);
                return true;
            }
            return true;
        }
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        return false;
    }

    public static boolean LIZ(IMMember iMMember, Conversation conversation, TextView textView) {
        String activeTag;
        if (iMMember == null || (activeTag = iMMember.getActiveTag(conversation)) == null) {
            activeTag = "";
        }
        if (activeTag.length() > 0) {
            if (textView != null) {
                textView.setVisibility(0);
                textView.setText(activeTag);
            }
            if (ConversationExtKt.LJLLLL(conversation) && textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS5S1200000_8(conversation, textView, activeTag, 0));
            }
            return true;
        }
        if (textView != null) {
            textView.setVisibility(8);
        }
        return false;
    }

    public static boolean LIZLLL(IMMember iMMember, TextView textView, C1702080uHj c1702080uHj) {
        Integer numValueOf;
        if (iMMember == null) {
            return false;
        }
        Member member = iMMember.getMember();
        CharSequence text = null;
        if (member != null) {
            numValueOf = Integer.valueOf(member.getRole());
        } else {
            numValueOf = null;
        }
        int value = GroupRole.MANAGER.getValue();
        if (numValueOf != null && numValueOf.intValue() == value) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            if (c1702080uHj != null) {
                c1702080uHj.LJJJJ = 0;
            }
            if (C1865790yXm.LJIILJJIL()) {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15"));
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
                }
            } else {
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9"));
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#168EF9");
                }
            }
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.im_bg_fans_group_manager_tag);
            }
            if (c1702080uHj != null) {
                c1702080uHj.LJJJI = R.drawable.im_bg_fans_group_manager_tag;
            }
            if (textView != null) {
                Context context = textView.getContext();
                if (context != null) {
                    text = context.getText(R.string.__res_0x7f114420);
                }
                textView.setText(text);
            }
            if (c1702080uHj != null) {
                c1702080uHj.LJJJ = text;
            }
        } else {
            int value2 = GroupRole.OWNER.getValue();
            if (numValueOf != null && numValueOf.intValue() == value2) {
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJJJ = 0;
                }
                if (textView != null) {
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060156);
                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    if (c1702080uHj != null) {
                        c1702080uHj.LJJJIL = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    }
                }
                if (textView != null) {
                    textView.setBackgroundResource(R.drawable.im_bg_fans_group_ower_tag);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJJI = R.drawable.im_bg_fans_group_ower_tag;
                }
                if (textView != null) {
                    Context context2 = textView.getContext();
                    if (context2 != null) {
                        text = context2.getText(R.string.__res_0x7f1141b5);
                    }
                    textView.setText(text);
                }
                if (c1702080uHj != null) {
                    c1702080uHj.LJJJ = text;
                }
            } else {
                if (textView != null) {
                    textView.setVisibility(8);
                }
                if (c1702080uHj == null) {
                    return false;
                }
                c1702080uHj.LJJJJ = 8;
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x039d A[PHI: r3
      0x039d: PHI (r3v3 java.lang.String) = (r3v2 java.lang.String), (r3v7 java.lang.String) binds: [B:39:0x00bb, B:41:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bd A[PHI: r3
      0x00bd: PHI (r3v7 java.lang.String) = (r3v2 java.lang.String), (r3v8 java.lang.String) binds: [B:39:0x00bb, B:37:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember r16, com.bytedance.im.core.model.Conversation r17, int r18, android.widget.TextView r19, com.ss.android.ugc.aweme.base.ui.RemoteImageView r20, com.ss.android.ugc.aweme.base.ui.RemoteImageView r21, X.C1702080uHj r22) {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1724400urj.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember, com.bytedance.im.core.model.Conversation, int, android.widget.TextView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.ss.android.ugc.aweme.base.ui.RemoteImageView, X.0uHj):void");
    }
}
