package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.RemindUpgradeMemberCountLimitDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395900FXl {
    @JvmStatic
    public static boolean LIZIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        int iLJJJJJ = ConversationExtKt.LJJJJJ(conversation);
        int memberCount = conversation.getMemberCount();
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("groupMemberLimit: ");
        sb.append(iLJJJJJ);
        sb.append(", currentMemberCount: ");
        sb.append(memberCount);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (iLJJJJJ > 0 && conversation.getMemberCount() >= ConversationExtKt.LJJJJIZL(conversation)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static boolean LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversation);
        if (strLJJLIIIJLLLLLLLZ != null && IMExtensionsKt.isNonNullOrEmpty(strLJJLIIIJLLLLLLLZ)) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group type is ");
            sb.append(strLJJLIIIJLLLLLLLZ);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            GroupChatFeatureConf groupChatFeatureConfLIZJ = C1833720xi3.LIZJ(strLJJLIIIJLLLLLLLZ, "41");
            if (groupChatFeatureConfLIZJ == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("feature config for group type ");
                sb2.append(strLJJLIIIJLLLLLLLZ);
                sb2.append(" not found");
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                return false;
            }
            List<Integer> showList = groupChatFeatureConfLIZJ.getShowList();
            if (showList != null && !showList.contains(Integer.valueOf(GroupRole.OWNER.getValue()))) {
                IMLog2.LIZJ(iMModuleTag, "show list doesn't contains owner");
                return false;
            }
            int iLJJJJJ = GroupConfigsManager.LJJJJJ(conversation);
            int memberCount = conversation.getMemberCount();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("groupUpgradeCount: ");
            sb3.append(iLJJJJJ);
            sb3.append(", currentMemberCount: ");
            sb3.append(memberCount);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
            if (iLJJJJJ <= memberCount) {
                return false;
            }
            return true;
        }
        IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "conversation.ext[\"a:s_group_type\"] is null or empty");
        return false;
    }

    @JvmStatic
    public static boolean LIZJ(FragmentActivity activity, Conversation conversation) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (conversation == null) {
            return false;
        }
        if (!ConversationExtKt.LLILZ(conversation) && !ConversationExtKt.LLJJ(conversation)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "conversation is neither public group nor social group", null);
            return false;
        }
        if (!LIZIZ(conversation)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "not reach limit", null);
            return false;
        }
        if (!C397250Fb6.LJ(conversation, C0FQE.LIZ())) {
            IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f11414e), null, null, 0, false, null, false, 252, null);
            if (iDuxToastOperationMakeShowSystemToast$default != null) {
                iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
            }
        } else {
            if (LIZ(conversation)) {
                new RemindUpgradeMemberCountLimitDialog(conversation, 1).show(activity.getSupportFragmentManager(), "RemindUpgradeLimitDialog");
                C1866710yZG.LJFF("show_group_member_limit_popup", Collections.emptyMap());
                return true;
            }
            if (ConversationExtKt.LLILZ(conversation)) {
                IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default2 = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f11414e), null, null, 0, false, null, false, 252, null);
                if (iDuxToastOperationMakeShowSystemToast$default2 != null) {
                    iDuxToastOperationMakeShowSystemToast$default2.makeShow(3000, 17);
                    return true;
                }
            } else {
                new RemindUpgradeMemberCountLimitDialog(conversation, 2).show(activity.getSupportFragmentManager(), "RemindUpgradeLimitDialog");
                C1866710yZG.LJFF("show_group_member_limit_popup", Collections.emptyMap());
                return true;
            }
        }
        return true;
    }
}
