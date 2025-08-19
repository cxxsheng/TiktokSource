package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vSz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747500vSz {
    public static final C562950Lvm LIZ = new C562950Lvm("im_pet_space_accept", true);
    public static final C562950Lvm LIZIZ = new C562950Lvm("im_pet_space_invite", true);

    public static final boolean LIZLLL(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        return Intrinsics.areEqual(LIZJ(conversation), "2");
    }

    public static final Map<String, String> LIZ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        C1737540vCv.LIZ();
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null) {
            return coreInfo.getExt();
        }
        return null;
    }

    public static final int LIZIZ(Conversation conversation) {
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        String str;
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null && (str = ext.get("a:pet_elf_widget")) != null) {
            return C0G0H.LIZ(str);
        }
        return 1;
    }

    public static final String LIZJ(Conversation conversation) {
        String string;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        String str;
        JSONObject jSONObjectOrNull;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        try {
            coreInfo = conversation.getCoreInfo();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.ut.ext49.con15", "getPetSpaceStatus", "org/json/JSONException", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cid: ");
            sb.append(conversation.getConversationId());
            sb.append(", getPetSpaceStatus: ");
            sb.append(e.getMessage());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        }
        if (coreInfo != null && (ext = coreInfo.getExt()) != null && (str = ext.get("a:pet_space_invite")) != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str)) != null) {
            string = JSONObjectProtectorUtils.getString(jSONObjectOrNull, "status");
        } else {
            string = null;
        }
        IMLog2.LJIIJ(IMModuleTag.STREAK_PET_SPACE, "cid: " + conversation.getConversationId() + ", getPetSpaceStatus: " + string, null);
        return string;
    }

    public static final boolean LJ(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if (!ConversationExtKt.LLJILLL(conversation)) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isGroupPetSpaceEnableAccept]cid: ");
            sb.append(conversation.getConversationId());
            sb.append(", not social group");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        String str = (String) GroupOwnerABConstantsKt.LIZJ(conversation, LIZ);
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET_SPACE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[isGroupPetSpaceEnableAccept]cid: ");
            sb2.append(conversation.getConversationId());
            sb2.append(", space exp: ");
            sb2.append(str);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        return true;
    }

    public static final boolean LJFF(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        if (!ConversationExtKt.LLJILLL(conversation)) {
            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET_SPACE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[isGroupPetSpaceEnableInvite]cid: ");
            sb.append(conversation.getConversationId());
            sb.append(", not social group");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return false;
        }
        String str = (String) GroupOwnerABConstantsKt.LIZJ(conversation, LIZIZ);
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET_SPACE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[isGroupPetSpaceEnableInvite]cid: ");
            sb2.append(conversation.getConversationId());
            sb2.append(", space exp: ");
            sb2.append(str);
            IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
            return false;
        }
        return true;
    }
}
