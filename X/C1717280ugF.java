package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ugF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717280ugF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        if (C1754270vdu.LJI().isSupportImEnterpriseMode()) {
            if (C1754270vdu.LJI().LJIIIIZZ()) {
                return ProfileManager.VERSION;
            }
            return "2";
        }
        return "0";
    }

    public static Map LIZIZ(String str) {
        Long longOrNull;
        boolean z;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("en_mode", LIZ());
        if (C1748690vUu.LIZ(str) && str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0) {
            boolean zIsEnterpriseVerified = PlatformAbility.LIZIZ.getEnterprise().isEnterpriseVerified(C0FQE.LIZIZ());
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "chat-buildB2CMob";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            int i = 1;
            if (iMUserLJJ != null && iMUserLJJ.isEnterprise()) {
                z = true;
            } else {
                z = false;
            }
            if (zIsEnterpriseVerified) {
                if (!z) {
                    i = 2;
                }
            } else if (!z) {
                i = 0;
            } else {
                i = 3;
            }
            linkedHashMap.put("en_identity", String.valueOf(i));
        }
        return linkedHashMap;
    }

    public static Map LIZJ(Conversation conversation) {
        String string;
        String string2;
        List<Long> roleIds;
        if (conversation == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (conversation.isSingleChat()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String strValueOf = String.valueOf(C1754620veT.LJ(conversation.getConversationId()));
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = strValueOf;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "chat-businessMob";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            String str = "";
            if (iMUserLJJ == null || (roleIds = iMUserLJJ.getRoleIds()) == null || (string = roleIds.toString()) == null) {
                string = "";
            }
            linkedHashMap.put("a:to_role_ids", string);
            List<Long> roleIds2 = C0FQE.LIZIZ().getRoleIds();
            if (roleIds2 != null && (string2 = roleIds2.toString()) != null) {
                str = string2;
            }
            linkedHashMap.put("a:from_role_ids", str);
            return linkedHashMap;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public static Map LIZLLL(String toUserId) {
        String string;
        String string2;
        List<Long> roleIds;
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(toUserId);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "chat-businessMob";
        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
        String str = "";
        if (iMUserLJJ == null || (roleIds = iMUserLJJ.getRoleIds()) == null || (string = roleIds.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("a:to_role_ids", string);
        List<Long> roleIds2 = C0FQE.LIZIZ().getRoleIds();
        if (roleIds2 != null && (string2 = roleIds2.toString()) != null) {
            str = string2;
        }
        linkedHashMap.put("a:from_role_ids", str);
        return linkedHashMap;
    }

    public static Map LJ(Conversation conversation) {
        String str;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        int conversationType = conversation.getConversationType();
        if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            Map mapLJI = LJI(String.valueOf(C1754620veT.LJ(conversation.getConversationId())));
            mapLJI.put("chat_type", "private");
            return mapLJI;
        }
        if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("chat_type", "group");
            pairArr[1] = TuplesKt.to("group_create_type", ConversationExtKt.LJJJJ(conversation));
            if (C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds())) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("is_in_service_mode", str);
            return MapsKt__MapsKt.mutableMapOf(pairArr);
        }
        return new LinkedHashMap();
    }

    public static Map LJI(String str) {
        Object obj;
        Object obj2;
        List<Long> roleIds;
        Map mapLJFF = LJFF(str);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "chat-businessMob";
        IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
        LinkedHashMap linkedHashMap = (LinkedHashMap) mapLJFF;
        Object obj3 = linkedHashMap.get("if_business_chat_c");
        String str2 = ProfileManager.VERSION;
        if (!Intrinsics.areEqual(obj3, ProfileManager.VERSION) && !Intrinsics.areEqual(linkedHashMap.get("if_business_chat_b"), ProfileManager.VERSION)) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        mapLJFF.put("is_service_private", obj);
        if (!C1748700vUv.LJIJJLI(C0FQE.LIZIZ().getRoleIds())) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        mapLJFF.put("is_in_service_mode", obj2);
        if (iMUserLJJ != null) {
            roleIds = iMUserLJJ.getRoleIds();
        } else {
            roleIds = null;
        }
        if (!C1748700vUv.LJIJJLI(roleIds)) {
            str2 = "0";
        }
        mapLJFF.put("is_peer_service_mode", str2);
        return mapLJFF;
    }

    public static Map LJFF(String str) {
        Long longOrNull;
        List<Long> roleIds;
        String string;
        List<Long> roleIds2;
        String string2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (C1748690vUu.LIZ(str) && str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null && longOrNull.longValue() > 0) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = str;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "chat-businessMob";
            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
            if (iMUserLJJ != null) {
                roleIds = iMUserLJJ.getRoleIds();
            } else {
                roleIds = null;
            }
            String str2 = "";
            if (C1748700vUv.LJIJJLI(roleIds)) {
                linkedHashMap.put("if_business_chat_c", ProfileManager.VERSION);
                linkedHashMap.put("if_business_chat_b", "0");
                if (iMUserLJJ != null && (roleIds2 = iMUserLJJ.getRoleIds()) != null && (string2 = roleIds2.toString()) != null) {
                    str2 = string2;
                }
                linkedHashMap.put("business_type_c", str2);
            } else {
                User userLIZIZ = C0FQE.LIZIZ();
                if (C1748700vUv.LJIJJLI(userLIZIZ.getRoleIds())) {
                    linkedHashMap.put("if_business_chat_c", "0");
                    linkedHashMap.put("if_business_chat_b", ProfileManager.VERSION);
                    List<Long> roleIds3 = userLIZIZ.getRoleIds();
                    if (roleIds3 != null && (string = roleIds3.toString()) != null) {
                        str2 = string;
                    }
                    linkedHashMap.put("business_type_b", str2);
                    return linkedHashMap;
                }
            }
        }
        return linkedHashMap;
    }
}
