package X;

import android.content.res.Resources;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatAlbumListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatMemberListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupChatShareAwemeListBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupCustomServiceBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupDissolveAndExitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupExitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupInformationBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupNumAndQrBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupQrBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupSettingItem;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.MessageConfManager;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xfq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832350xfq {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC398910Fdm LIZ(final String conversationID) {
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        final Map groupConfigMap = null;
        if (LIZIZ(conversationID)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "create processor Dynamic - Profile", null);
            IMGroupChatConf iMGroupChatConfLIZIZ = C1833720xi3.LIZIZ();
            if (iMGroupChatConfLIZIZ != null) {
                groupConfigMap = iMGroupChatConfLIZIZ.getSettingPageLayout();
            }
            return new C1832340xfp(conversationID, "profile", groupConfigMap);
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_SETTING, "create processor Old - Profile", null);
        GroupConfig groupConfigLIZIZ = MessageConfManager.LIZIZ();
        if (groupConfigLIZIZ != null) {
            groupConfigMap = groupConfigLIZIZ.getGroupConfigMap();
        }
        return new InterfaceC398910Fdm<C1755170vfM>(conversationID, groupConfigMap) { // from class: X.0xkM
            public final String LIZ;
            public final Map<String, GroupSettingConfig> LIZIZ;

            @Override // X.InterfaceC398910Fdm
            public final void LIZ(C1755170vfM rootBlock) throws Resources.NotFoundException {
                Integer numValueOf;
                GroupSettingConfig groupSettingConfig;
                Map<String, GroupSettingItem> configItemMap;
                C1755200vfP c1755200vfPLJJJI;
                int role;
                Member member;
                Block block;
                Block block2;
                GroupSettingConfig groupSettingConfig2;
                Map<String, GroupSettingItem> configItemMap2;
                Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
                String strLJJJJ = ConversationExtKt.LJJJJ(C1723450uqC.LIZ().LJII(this.LIZ));
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("processInternal，convID = ");
                sb.append(this.LIZ);
                sb.append(", groupType = ");
                sb.append(strLJJJJ);
                sb.append(" dataSize = ");
                Map<String, GroupSettingConfig> map = this.LIZIZ;
                if (map != null && (groupSettingConfig2 = map.get(strLJJJJ)) != null && (configItemMap2 = groupSettingConfig2.getConfigItemMap()) != null) {
                    numValueOf = Integer.valueOf(configItemMap2.size());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                Map<String, GroupSettingConfig> map2 = this.LIZIZ;
                if (map2 != null && (groupSettingConfig = map2.get(strLJJJJ)) != null && (configItemMap = groupSettingConfig.getConfigItemMap()) != null) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
                    C1755200vfP.LJJJI(rootBlock.LJJJI(), new GroupChatMemberListBlock(new C0FQ7(null, null, 0, 63)));
                    C1755200vfP c1755200vfPLJJJI2 = rootBlock.LJJJI();
                    C1755200vfP.LJJJI(c1755200vfPLJJJI2, new GroupInformationBlock(new C0FQ7("群资料", null, 0, 62)));
                    if (GroupConfigsManager.LL(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI2, new C0FYW(C1835160xkN.LIZ("2", configItemMap)));
                    }
                    if (GroupConfigsManager.LLFZ(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI2, new C0FPZ(C1835160xkN.LIZ("3", configItemMap)));
                    }
                    if (ConversationExtKt.LLILLIZIL(conversationLJII)) {
                        C1755200vfP c1755200vfPLJJJI3 = rootBlock.LJJJI();
                        C1755200vfP.LJJJI(c1755200vfPLJJJI3, new C393810FPk(C1835160xkN.LIZ("15", configItemMap)));
                        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                        if (GroupConfigsManager.LJIJJ(conversationLJII, configItemMap)) {
                            C1755200vfP.LJJJI(c1755200vfPLJJJI3, new C395740FWv(C1835160xkN.LIZ("70", configItemMap)));
                        }
                    } else {
                        C1755200vfP c1755200vfPLJJJI4 = rootBlock.LJJJI();
                        GroupConfigsManager groupConfigsManager2 = GroupConfigsManager.LIZ;
                        if (GroupConfigsManager.LJIJJ(conversationLJII, configItemMap)) {
                            C1755200vfP.LJJJI(c1755200vfPLJJJI4, new C395740FWv(C1835160xkN.LIZ("70", configItemMap)));
                        }
                    }
                    C1755200vfP c1755200vfPLJJJI5 = rootBlock.LJJJI();
                    GroupConfigsManager groupConfigsManager3 = GroupConfigsManager.LIZ;
                    if (GroupConfigsManager.LJIILJJIL(conversationLJII)) {
                        if (GroupConfigsManager.LLI(conversationLJII)) {
                            C1755200vfP.LJJJI(c1755200vfPLJJJI5, new GroupNumAndQrBlock(new C0FQ7("群号和二维码", null, 0, 62)));
                        } else {
                            C1755200vfP.LJJJI(c1755200vfPLJJJI5, new GroupQrBlock(new C0FQ7("群二维码", null, 0, 62)));
                        }
                    }
                    if (GroupConfigsManager.LLIIIL(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI5, new C393830FPm(C1835160xkN.LIZ("8", configItemMap)));
                    }
                    if (GroupConfigsManager.LJIJ(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI5, new C1832440xfz(C1835160xkN.LIZ("29", configItemMap)));
                    }
                    if (!C1730240v19.LIZIZ(null) && (!C1730140v0z.LIZIZ(null)) && GroupConfigsManager.LJLLLLLL(conversationLJII)) {
                        c1755200vfPLJJJI = rootBlock.LJJJI();
                        Object objLJIL = C20553215Nv.LIZIZ.LJIL();
                        if ((objLJIL instanceof Block) && (block2 = (Block) objLJIL) != null) {
                            C1755200vfP.LJJJI(c1755200vfPLJJJI, block2);
                        }
                    } else {
                        c1755200vfPLJJJI = null;
                    }
                    if (C1730240v19.LIZ(null) && GroupConfigsManager.LJLLLLLL(conversationLJII)) {
                        Object objLJIIJJI = C1839270xr0.LIZIZ.LJIIJJI(C1835160xkN.LIZ("60", configItemMap));
                        if ((objLJIIJJI instanceof Block) && (block = (Block) objLJIIJJI) != null) {
                            if (c1755200vfPLJJJI == null) {
                                c1755200vfPLJJJI = rootBlock.LJJJI();
                            }
                            C1755200vfP.LJJJI(c1755200vfPLJJJI, block);
                        }
                    }
                    C1755200vfP c1755200vfPLJJJI6 = rootBlock.LJJJI();
                    if (GroupConfigsManager.LLIIIILZ(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI6, new C1755100vfF(C1835160xkN.LIZ("4", configItemMap)));
                    }
                    if (ConversationExtKt.LLJILLL(conversationLJII)) {
                        C1755200vfP.LJJJI(rootBlock.LJJJI(), new GroupChatAlbumListBlock(new C0FQ7("聊天相册", null, 0, 62)));
                        C1755200vfP.LJJJI(rootBlock.LJJJI(), new GroupChatShareAwemeListBlock(new C0FQ7("分享内容", null, 0, 62)));
                    }
                    C1755200vfP c1755200vfPLJJJI7 = rootBlock.LJJJI();
                    if (!ConversationExtKt.LLJILLL(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI7, new C562410Luu(new C0FQ7("消息免打扰", null, 0, 62)));
                    } else {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI7, new C1755030vf8(new C0FQ7("消息免打扰", null, 0, 62)));
                    }
                    C1755200vfP.LJJJI(c1755200vfPLJJJI7, new C1835210xkS(new C0FQ7("折叠群聊", null, 0, 62)));
                    if (GroupConfigsManager.LLIIIZ(conversationLJII)) {
                        C1755200vfP.LJJJI(c1755200vfPLJJJI7, new C1755080vfD(C1835160xkN.LIZ(GeckoXAdapter.DEFAULT_BUCKET_ID, configItemMap)));
                    }
                    if (GroupConfigsManager.LLIIJI(conversationLJII)) {
                        C1755200vfP.LJJJI(rootBlock.LJJJI(), new C0FSZ(new C0FQ7("设置当前聊天背景", null, 0, 62)));
                    }
                    if (GroupConfigsManager.LLIIII(conversationLJII)) {
                        C1755200vfP.LJJJI(rootBlock.LJJJI(), new C0FRR(C1835160xkN.LIZ("10", configItemMap)));
                    }
                    if (GroupConfigsManager.LJZI(conversationLJII)) {
                        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
                            role = member.getRole();
                        } else {
                            role = -1;
                        }
                        if (GroupConfigsManager.LIZLLL(conversationLJII, role)) {
                            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113bc3);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            C1755200vfP.LJJJI(rootBlock.LJJJI(), new GroupDissolveAndExitBlock(new C0FQ7(string, null, 0, 62)));
                        } else {
                            C1755200vfP.LJJJI(rootBlock.LJJJI(), new GroupExitBlock(C1835160xkN.LIZ("11", configItemMap)));
                        }
                    }
                    rootBlock.LJJIIZ(new GroupCustomServiceBlock(new C0FQ7(null, null, 0, 63)), true);
                }
            }

            {
                Intrinsics.checkNotNullParameter(conversationID, "conversationId");
                this.LIZ = conversationID;
                this.LIZIZ = groupConfigMap;
            }
        };
    }

    public static boolean LIZIZ(String str) {
        String conversationId;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
        boolean zLLILL = GroupConfigsManager.LLILL(conversationLJII);
        if (C1748690vUu.LIZ(ConversationExtKt.LJJJI(conversationLJII)) && C1748690vUu.LIZ(ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII)) && !zLLILL) {
            C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
            if (conversationLJII == null || (conversationId = conversationLJII.getConversationId()) == null) {
                conversationId = "0";
            }
            c561310Lt8.getClass();
            C1720590ula.LIZIZ.getClass();
            C1720590ula.LIZIZ("group_config_fatal", conversationId, "bundle_null");
        }
        return zLLILL;
    }
}
