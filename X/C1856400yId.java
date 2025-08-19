package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856400yId {
    public static final /* synthetic */ int LIZ = 0;

    public static C1856410yIe LIZ(List list) {
        FastShareTarget fastShareTarget;
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(list, "list");
        if (!IMFeedShareGuideBarExperiment.LIZJ() || (fastShareTarget = (FastShareTarget) CollectionsKt___CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        IMContact iMContact = fastShareTarget.LIZ;
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        if ((iMContact instanceof IMConversation) && (iMConversation = (IMConversation) iMContact) != null && IMEnum.ConversationType.GROUP_CHAT == iMConversation.getConversationType()) {
            return new C1856410yIe("group", iMContact.getSingleId(), null, fastShareTarget.LIZIZ(), fastShareTarget.LIZJ());
        }
        return new C1856410yIe("private", null, iMContact.getSingleId(), fastShareTarget.LIZIZ(), fastShareTarget.LIZJ());
    }

    public static Map LIZIZ(C1856410yIe c1856410yIe) {
        Object obj;
        if (c1856410yIe == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = c1856410yIe.LIZ;
        if (str != null) {
            linkedHashMap.put("chat_type", str);
        }
        String str2 = c1856410yIe.LIZIZ;
        if (str2 != null) {
            linkedHashMap.put("to_conversation_id", str2);
        }
        String str3 = c1856410yIe.LIZJ;
        if (str3 != null) {
            linkedHashMap.put("to_user_id", str3);
        }
        Boolean bool = c1856410yIe.LIZLLL;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            String str4 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_red_packet_show", obj);
            if (!Intrinsics.areEqual(c1856410yIe.LJ, Boolean.TRUE)) {
                str4 = "0";
            }
            linkedHashMap.put("is_invite_user", str4);
        }
        return linkedHashMap;
    }
}
