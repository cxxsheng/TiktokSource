package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836380xmL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AddGroupMemberParams addGroupMemberParams, IMError iMError) {
        CheckMsgInfo checkMsgInfoLIZ;
        JSONObject jSONObject;
        int statusCode;
        if (iMError != null) {
            checkMsgInfoLIZ = C1835800xlP.LIZ(iMError);
        } else {
            checkMsgInfoLIZ = null;
        }
        if (addGroupMemberParams.LJIJ > 0) {
            if (iMError == null || checkMsgInfoLIZ != null) {
                try {
                    jSONObject = new JSONObject();
                    jSONObject.put("conversation_id", addGroupMemberParams.LIZ);
                    List<Long> listLJFF = addGroupMemberParams.LJFF();
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                    Iterator it = ((ArrayList) listLJFF).iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).longValue()));
                    }
                    jSONObject.put("uids", FormatExtensionKtKt.toJSONString(arrayList));
                    if (checkMsgInfoLIZ == null) {
                        statusCode = 0;
                    } else {
                        statusCode = checkMsgInfoLIZ.getStatusCode();
                    }
                    jSONObject.put("status_code", statusCode);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.gr.im.bu.jo.uti.JoinGroupHelperV2", "enqueueEvent", "java/lang/Exception", ProfileManager.VERSION);
                    IMModuleTag iMModuleTag = IMModuleTag.JOIN_GROUP;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enqueueEvent error:");
                    sb.append(e.getMessage());
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    jSONObject = new JSONObject();
                }
                EventCenter.enqueueEvent(new Event("im_join_group_result", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
                IMModuleTag iMModuleTag2 = IMModuleTag.JOIN_GROUP;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enqueueEvent: ");
                sb2.append(jSONObject);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            }
        }
    }

    public static String LIZIZ(AddGroupMemberParams addGroupMemberParams, CheckMsgInfo checkMsgInfo, Conversation conversation) {
        String groupCreateType;
        String str;
        String strLJJIJIIJIL;
        if (checkMsgInfo != null) {
            groupCreateType = checkMsgInfo.getGroupCreateType();
        } else {
            groupCreateType = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(groupCreateType)) {
            if (checkMsgInfo == null) {
                return null;
            }
            return checkMsgInfo.getGroupCreateType();
        }
        if (addGroupMemberParams != null) {
            str = addGroupMemberParams.LJIIJ;
        } else {
            str = null;
        }
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            if (addGroupMemberParams == null) {
                return null;
            }
            return addGroupMemberParams.LJIIJ;
        }
        if (conversation != null && (strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversation)) != null) {
            return strLJJIJIIJIL;
        }
        return "-100";
    }

    public static void LIZJ(boolean z, AddGroupMemberParams addGroupMemberParams, String str, List list, IMError iMError, int i, long j, boolean z2) {
        int size;
        int code;
        CheckMsgInfo checkMsgInfoLIZ;
        String strLJJJLL;
        String groupCategory;
        String groupCreateType;
        String strLJJJJZ;
        String str2;
        String strLIZ;
        Integer numValueOf;
        Integer numValueOf2;
        String statusMsg;
        ConversationCoreInfo coreInfo;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (iMError != null) {
            code = iMError.getCode();
        } else {
            code = 0;
        }
        String str3 = addGroupMemberParams.LJIIJJI;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJJIFFI("group_type", ConversationExtKt.LJJJLZIJ(conversationLJII));
        c1849320y7D.LJIL(size, "add_cnt");
        c1849320y7D.LJIJJLI(jCurrentTimeMillis, "duration");
        c1849320y7D.LJIL(code, "code_common");
        c1849320y7D.LJIL(i, "code_custom");
        c1849320y7D.LJJIFFI("from", str3);
        C1866710yZG.LJFF("add_group_conversation", c1849320y7D.builder());
        Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(str);
        Map<String, String> ext = null;
        if (iMError != null) {
            checkMsgInfoLIZ = C1835800xlP.LIZ(iMError);
        } else {
            checkMsgInfoLIZ = null;
        }
        if (Intrinsics.areEqual(addGroupMemberParams.LJIILLIIL, LiveAudienceAvatarConfig.DEFAULT) && z2) {
            C1836400xmN c1836400xmN = C1836400xmN.LIZIZ;
            String str4 = addGroupMemberParams.LJIIL;
            String strLIZIZ = LIZIZ(addGroupMemberParams, checkMsgInfoLIZ, conversationLJII2);
            c1836400xmN.getClass();
            C1836400xmN.LIZIZ(str, str4, strLIZIZ, LiveAudienceAvatarConfig.DEFAULT, null, null, null, null, null, null, null);
        }
        Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(str);
        IMModuleTag iMModuleTag = IMModuleTag.JOIN_GROUP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is_success: ");
        sb.append(z);
        sb.append(", is_apply:");
        sb.append(z2);
        sb.append(", conversation_id: ");
        sb.append(str);
        sb.append(", ext: ");
        if (conversationLJII3 != null && (coreInfo = conversationLJII3.getCoreInfo()) != null) {
            ext = coreInfo.getExt();
        }
        sb.append(ext);
        sb.append(", error:");
        sb.append(iMError);
        String groupType = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1836400xmN c1836400xmN2 = C1836400xmN.LIZIZ;
        String str5 = addGroupMemberParams.LJIIJJI;
        String str6 = addGroupMemberParams.LJIIL;
        int i2 = addGroupMemberParams.LIZJ;
        String strLIZIZ2 = LIZIZ(addGroupMemberParams, checkMsgInfoLIZ, conversationLJII3);
        if (conversationLJII3 != null) {
            strLJJJLL = ConversationExtKt.LJJJLL(conversationLJII3);
        } else {
            strLJJJLL = null;
        }
        if (checkMsgInfoLIZ != null) {
            groupType = checkMsgInfoLIZ.getGroupType();
            groupCategory = checkMsgInfoLIZ.getGroupCategory();
        } else {
            groupCategory = null;
        }
        String str7 = addGroupMemberParams.LJIIJ;
        if (checkMsgInfoLIZ != null) {
            groupCreateType = checkMsgInfoLIZ.getGroupCreateType();
        } else {
            groupCreateType = null;
        }
        if (conversationLJII3 != null) {
            strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII3);
        } else {
            strLJJJJZ = null;
        }
        String str8 = ProfileManager.VERSION;
        if (!z) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        String str9 = addGroupMemberParams.LJIILLIIL;
        if (!z2) {
            str8 = "0";
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        String strLIZ2 = C01NS.LIZ(addGroupMemberParams.LJFF());
        if (z) {
            List<String> list2 = addGroupMemberParams.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(String.valueOf(((Member) it2.next()).getUid()));
                    }
                    if (arrayList2.contains(next)) {
                    }
                }
                arrayList.add(next);
            }
            Iterator it3 = arrayList.iterator();
            strLIZ = "";
            while (it3.hasNext()) {
                String str10 = (String) it3.next();
                if (strLIZ.length() == 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLIZ);
                    sb2.append(str10);
                    strLIZ = StringBuilderCache.release(sb2);
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strLIZ);
                    sb3.append(',');
                    sb3.append(str10);
                    strLIZ = StringBuilderCache.release(sb3);
                }
            }
        } else {
            strLIZ = C01NS.LIZ(addGroupMemberParams.LJFF());
        }
        if (iMError != null) {
            numValueOf = Integer.valueOf(iMError.getCode());
        } else {
            numValueOf = null;
        }
        String str11 = addGroupMemberParams.LJIIZILJ;
        if (checkMsgInfoLIZ != null && (numValueOf2 = checkMsgInfoLIZ.getStatusCode()) != null) {
            if (iMError != null) {
                statusMsg = iMError.getStatusMsg();
            } else {
                statusMsg = null;
            }
        } else if (iMError != null) {
            numValueOf2 = Integer.valueOf(iMError.getStatus());
            statusMsg = iMError.getStatusMsg();
        } else {
            numValueOf2 = null;
            statusMsg = null;
        }
        String str12 = addGroupMemberParams.LJIILIIL;
        Map<String, String> map = addGroupMemberParams.LJ;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis2);
        c1836400xmN2.getClass();
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_from", str5);
        c1849320y7D2.LJJIFFI("enter_from_merge", str6);
        c1849320y7D2.LJIL(i2, "source_type");
        c1849320y7D2.LJJIFFI("group_create_type", strLIZIZ2);
        c1849320y7D2.LJJIFFI("group_create_source", strLJJJLL);
        c1849320y7D2.LJJIFFI("input_group_create_type", str7);
        c1849320y7D2.LJJIFFI("check_msg_group_create_type", groupCreateType);
        c1849320y7D2.LJJIFFI("conversation_id", str);
        c1849320y7D2.LJJIFFI("owner_id", strLJJJJZ);
        c1849320y7D2.LJJIFFI("add_type", str8);
        c1849320y7D2.LJJIFFI("panel_uuid", str11);
        c1849320y7D2.LJJIFFI("status_message", statusMsg);
        c1849320y7D2.LJJIFFI("is_success", str2);
        c1849320y7D2.LJI(numValueOf2, "status_code");
        c1849320y7D2.LJI(numValueOf, "error_code");
        c1849320y7D2.LJJIFFI("failed_uids", strLIZ);
        c1849320y7D2.LJI(lValueOf, "duration");
        c1849320y7D2.LJJIFFI("scene_type", str9);
        c1849320y7D2.LJJIFFI("add_uids", strLIZ2);
        c1849320y7D2.LJJIFFI("token_type", str12);
        if (groupCategory != null && groupCategory.length() != 0) {
            c1849320y7D2.LJJIFFI("group_category", groupCategory);
        }
        if (groupType != null && groupType.length() != 0) {
            c1849320y7D2.LJJIFFI("group_create_type_new", groupType);
        }
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                c1849320y7D2.LJJIFFI((String) entry.getKey(), (String) entry.getValue());
            }
        }
        c1836400xmN2.LIZ("im_group_monitor_add", str, c1849320y7D2.builder());
    }
}
