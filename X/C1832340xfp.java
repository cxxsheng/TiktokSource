package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GroupRole;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.GroupCustomServiceBlock;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatFeatureMap;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatLayoutConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatPacketConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.GroupChatUIItemConf;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.IMGroupChatConf;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0xfp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832340xfp implements InterfaceC398910Fdm<C1755170vfM> {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, GroupChatLayoutConf> LIZJ;

    @Override // X.InterfaceC398910Fdm
    public final void LIZ(C1755170vfM rootBlock) {
        Map<String, GroupChatFeatureMap> bundleMap;
        int value;
        String strLJJLIIIJLLLLLLLZ;
        boolean z;
        GroupChatLayoutConf groupChatLayoutConf;
        Map<String, GroupChatFeatureMap> bundleMap2;
        Map<String, GroupChatFeatureConf> mapLIZ;
        GroupChatFeatureConf groupChatFeatureConf;
        List<Integer> showList;
        Member member;
        Intrinsics.checkNotNullParameter(rootBlock, "rootBlock");
        IMGroupChatConf iMGroupChatConfLIZIZ = C1833720xi3.LIZIZ();
        if (iMGroupChatConfLIZIZ != null) {
            bundleMap = iMGroupChatConfLIZIZ.getBundleMap();
        } else {
            bundleMap = null;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ);
        if (conversationLJII != null && (member = conversationLJII.getMember()) != null) {
            value = member.getRole();
        } else {
            value = GroupRole.ORDINARY.getValue();
        }
        String str = "0";
        if (conversationLJII == null || (strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII)) == null) {
            strLJJLIIIJLLLLLLLZ = "0";
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_SETTING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processInternal，convID = ");
        sb.append(this.LIZ);
        sb.append(", groupType = ");
        sb.append(strLJJLIIIJLLLLLLLZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (bundleMap != null && !bundleMap.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            IMLog2.LIZJ(iMModuleTag, "process bundle null");
            return;
        }
        Map<String, GroupChatLayoutConf> map = this.LIZJ;
        if (map == null || map.isEmpty()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("process layout null, conversationID = ");
            sb2.append(conversationLJII);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
            C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
            String conversationId = this.LIZ;
            c561310Lt8.getClass();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            C1720590ula.LIZIZ.getClass();
            C1720590ula.LIZIZ("group_config_fatal", conversationId, "layout_null");
        }
        Map<String, GroupChatLayoutConf> map2 = this.LIZJ;
        if (map2 != null && map2.get(strLJJLIIIJLLLLLLLZ) != null) {
            str = strLJJLIIIJLLLLLLLZ;
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("process layout_group null, use default value, groupType = {");
            sb3.append(strLJJLIIIJLLLLLLLZ);
            sb3.append('}');
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb3));
        }
        Map<String, GroupChatLayoutConf> map3 = this.LIZJ;
        if (map3 == null || (groupChatLayoutConf = map3.get(str)) == null) {
            return;
        }
        GroupChatFeatureMap groupChatFeatureMap = bundleMap.get(str);
        IMGroupChatConf iMGroupChatConfLIZIZ2 = C1833720xi3.LIZIZ();
        if (iMGroupChatConfLIZIZ2 != null && (bundleMap2 = iMGroupChatConfLIZIZ2.getBundleMap()) != null && !bundleMap2.isEmpty()) {
            List<GroupChatPacketConf> listLIZ = groupChatLayoutConf.LIZ();
            if (listLIZ == null) {
                return;
            }
            for (GroupChatPacketConf groupChatPacketConf : listLIZ) {
                List<Integer> showList2 = groupChatPacketConf.getShowList();
                if (showList2 != null && showList2.contains(Integer.valueOf(value)) && C1748690vUu.LIZIZ(groupChatPacketConf.getItemList())) {
                    C1755200vfP c1755200vfPLJJJI = rootBlock.LJJJI();
                    StringBuilder sb4 = new StringBuilder("");
                    List<GroupChatUIItemConf> itemList = groupChatPacketConf.getItemList();
                    if (itemList != null) {
                        for (GroupChatUIItemConf groupChatUIItemConf : itemList) {
                            int packetId = groupChatPacketConf.getPacketId();
                            if (groupChatFeatureMap != null && (mapLIZ = groupChatFeatureMap.LIZ()) != null && (groupChatFeatureConf = mapLIZ.get(groupChatUIItemConf.getFeatureID())) != null && (showList = groupChatFeatureConf.getShowList()) != null && showList.contains(Integer.valueOf(value))) {
                                Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(this.LIZ);
                                String featureId = groupChatUIItemConf.getFeatureID();
                                Map<String, AbstractC1832370xfs> map4 = C1835170xkO.LIZ;
                                Intrinsics.checkNotNullParameter(featureId, "featureId");
                                AbstractC1832370xfs abstractC1832370xfs = (AbstractC1832370xfs) ((LinkedHashMap) C1835170xkO.LIZ).get(featureId);
                                if (abstractC1832370xfs == null || abstractC1832370xfs.LIZIZ(packetId, conversationLJII2, this.LIZ)) {
                                    Block<?> blockLIZIZ = LIZIZ(groupChatUIItemConf, C409640Fv5.LIZ(groupChatUIItemConf, groupChatFeatureMap));
                                    if (blockLIZIZ != null) {
                                        sb4.append(groupChatUIItemConf.getFeatureID());
                                        sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        C1755200vfP.LJJJI(c1755200vfPLJJJI, blockLIZIZ);
                                    }
                                    List<GroupChatUIItemConf> subItemList = groupChatUIItemConf.getSubItemList();
                                    if (subItemList != null) {
                                        for (GroupChatUIItemConf groupChatUIItemConf2 : subItemList) {
                                            C0FQ7 c0fq7LIZ = C409640Fv5.LIZ(groupChatUIItemConf2, groupChatFeatureMap);
                                            c0fq7LIZ.LJ = 1;
                                            Block<?> blockLIZIZ2 = LIZIZ(groupChatUIItemConf2, c0fq7LIZ);
                                            if (blockLIZIZ2 != null) {
                                                sb4.append(groupChatUIItemConf2.getFeatureID());
                                                sb4.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                                C1755200vfP.LJJJI(c1755200vfPLJJJI, blockLIZIZ2);
                                            }
                                        }
                                    }
                                }
                            }
                            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_SETTING;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("feature = ");
                            sb5.append(groupChatUIItemConf.getFeatureTitle());
                            sb5.append(", not valid!");
                            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb5), null);
                        }
                    }
                    String groupTitle = groupChatPacketConf.getGroupTitle();
                    if (groupTitle != null) {
                        C1755220vfR.LIZ(c1755200vfPLJJJI, groupTitle, false);
                    }
                    IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_SETTING;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("add server block, title = ");
                    sb6.append(groupChatPacketConf.getGroupTitle());
                    sb6.append(", featureIds = ");
                    sb6.append((Object) sb4);
                    IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb6), null);
                }
            }
            if (!Intrinsics.areEqual("profile", this.LIZIZ)) {
                return;
            }
            rootBlock.LJJIIZ(new GroupCustomServiceBlock(new C0FQ7(null, null, 0, 63)), true);
            return;
        }
        IMLog2.LIZJ(iMModuleTag, "process bundle null");
    }

    public final Block<?> LIZIZ(GroupChatUIItemConf groupChatUIItemConf, final C0FQ7 c0fq7) {
        Map<String, AbstractC1832370xfs> map = C1835170xkO.LIZ;
        String featureId = groupChatUIItemConf.getFeatureID();
        Intrinsics.checkNotNullParameter(featureId, "featureId");
        AbstractC1832370xfs abstractC1832370xfs = (AbstractC1832370xfs) ((LinkedHashMap) C1835170xkO.LIZ).get(featureId);
        if (abstractC1832370xfs != null) {
            return abstractC1832370xfs.LIZ(c0fq7, this.LIZ);
        }
        String conversationId = this.LIZ;
        String featureId2 = c0fq7.LIZLLL;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(featureId2, "featureId");
        Map mapLIZ = C0FQA.LIZ(conversationId, featureId2);
        if (mapLIZ != null && Intrinsics.areEqual(mapLIZ.get("general_item"), ProfileManager.VERSION) && StringExtKt.isNotNullOrEmpty((String) mapLIZ.get("click_url"))) {
            return new CommonSettingTextBlock<C0FQ9>(c0fq7) { // from class: X.0FQ9
                public static final /* synthetic */ int z = 0;

                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    super.onStateChanged(lifecycleOwner, event);
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock, X.AbstractC1755130vfI
                public final void LJJIIZI() {
                    Integer intOrNull;
                    int iIntValue;
                    super.LJJIIZI();
                    DuxTextView duxTextViewLJJIJL = LJJIJL();
                    if (duxTextViewLJJIJL != null) {
                        ViewExtentionKt.LIZIZ(duxTextViewLJJIJL, StringExtKt.isNotNullOrEmpty(this.s.LIZIZ));
                    }
                    Map mapLIZ2 = C0FQA.LIZ(this.f3733t, this.s.LIZLLL);
                    if (mapLIZ2 != null) {
                        String str = (String) mapLIZ2.get("subtitle_lines");
                        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null && (iIntValue = intOrNull.intValue()) >= 1) {
                            DuxTextView duxTextViewLJJIJL2 = LJJIJL();
                            if (duxTextViewLJJIJL2 != null) {
                                duxTextViewLJJIJL2.setMaxLines(iIntValue);
                                return;
                            }
                            return;
                        }
                        DuxTextView duxTextViewLJJIJL3 = LJJIJL();
                        if (duxTextViewLJJIJL3 == null) {
                            return;
                        }
                        duxTextViewLJJIJL3.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.base.CommonSettingTextBlock
                public final void LJJIZ() {
                    Map mapLIZ2 = C0FQA.LIZ(this.f3733t, this.s.LIZLLL);
                    if (mapLIZ2 != null && StringExtKt.isNotNullOrEmpty((String) mapLIZ2.get("click_url"))) {
                        String str = (String) mapLIZ2.get("click_url");
                        String strReplace$default = null;
                        if (str != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "$CONVERSATION_ID", this.f3733t, false, 4, (Object) null);
                        }
                        C1726060uuP.LIZJ(strReplace$default, "group_manager_setting_page", "smart_router");
                        Map mapLIZ3 = C0FQA.LIZ(this.f3733t, this.s.LIZLLL);
                        if (mapLIZ3 != null) {
                            try {
                                String str2 = (String) mapLIZ3.get("mob_params");
                                if (str2 != null) {
                                    HashMap<String, String> mapLIZIZ = C397001Zl.LIZIZ(new JSONObject(str2));
                                    if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
                                        mapLIZIZ.put("conversation_id", this.f3733t);
                                        C1866710yZG.LJFF("group_setting_item_click", mapLIZIZ);
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.set.it.gro55", "mcelcl", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                            }
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0fq7);
                    Intrinsics.checkNotNullParameter(c0fq7, "data");
                }
            };
        }
        C561310Lt8 c561310Lt8 = C561310Lt8.LIZIZ;
        String featureID = groupChatUIItemConf.getFeatureID();
        String conversationId2 = this.LIZ;
        c561310Lt8.getClass();
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        C1720590ula.LIZIZ.getClass();
        C1720590ula.LIZIZ("group_config_type_error", conversationId2, featureID);
        return null;
    }

    public C1832340xfp(String conversationId, String pageType, Map<String, GroupChatLayoutConf> map) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = conversationId;
        this.LIZIZ = pageType;
        this.LIZJ = map;
    }
}
