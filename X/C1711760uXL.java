package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711760uXL extends AbstractC1727340uwT {
    public final Conversation LIZ;

    @Override // X.AbstractC1727340uwT
    public final boolean LIZIZ() {
        return false;
    }

    public C1711760uXL(Conversation conversation) {
        this.LIZ = conversation;
    }

    @Override // X.AbstractC1727340uwT, X.InterfaceC1727360uwV
    public final Map<String, String> LIZ(C1727330uwS engine, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        Map<String, String> mapLIZJ = LIZJ(engine, params);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : mapLIZJ.entrySet()) {
            if (!params.containsKey(entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    @Override // X.AbstractC1727340uwT
    public final Map<String, String> LIZJ(C1727330uwS engine, Map<String, String> params) {
        String str;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversation = this.LIZ;
        if (conversation == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (!conversation.isGroupChat()) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("chat_type", "single");
            pairArr[1] = TuplesKt.to("conversation_id", this.LIZ.getConversationId());
            if (C1719990ukc.LIZIZ.LIZIZ().LIZLLL(this.LIZ)) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[2] = TuplesKt.to("is_open_pet_ai", str);
            return MapsKt__MapsKt.mapOf(pairArr);
        }
        Pair[] pairArr2 = new Pair[5];
        pairArr2[0] = TuplesKt.to("chat_type", "group");
        pairArr2[1] = TuplesKt.to("conversation_id", this.LIZ.getConversationId());
        String strLJJJI = ConversationExtKt.LJJJI(this.LIZ);
        String str2 = "";
        if (strLJJJI == null) {
            strLJJJI = "";
        }
        pairArr2[2] = TuplesKt.to("group_category", strLJJJI);
        String strLJJLIIIJLLLLLLLZ = ConversationExtKt.LJJLIIIJLLLLLLLZ(this.LIZ);
        if (strLJJLIIIJLLLLLLLZ != null) {
            str2 = strLJJLIIIJLLLLLLLZ;
        }
        pairArr2[3] = TuplesKt.to("group_create_type_new", str2);
        pairArr2[4] = TuplesKt.to("group_user_cnt", String.valueOf(this.LIZ.getMemberCount()));
        return MapsKt__MapsKt.mapOf(pairArr2);
    }
}
