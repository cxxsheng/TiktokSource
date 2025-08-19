package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.proto.GroupRole;
import com.ss.android.ugc.aweme.im.abtest.ABServiceAcbSceneUnify;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.BaseActionbarDataConfig;
import com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.dataconfig.FansGroupActionbarDataConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ul6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720290ul6 implements InterfaceC1720270ul4 {
    public final Map<String, InterfaceC1720270ul4> LIZIZ;
    public final C1720260ul3 LIZJ;

    public C1720290ul6() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        this.LIZJ = new C1720260ul3();
        InterfaceC1720270ul4 interfaceC1720270ul4 = new InterfaceC1720270ul4() { // from class: X.0ul7
            @Override // X.InterfaceC1720270ul4
            public final BaseActionbarDataConfig LIZ(GroupSessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if (!sessionInfo.isInValid() && sessionInfo.getGroupRole() == GroupRole.OWNER.getValue()) {
                    return new FansGroupActionbarDataConfig(sessionInfo);
                }
                return this.LIZIZ.LIZJ.LIZ(sessionInfo);
            }
        };
        linkedHashMap.put("creator_fans", interfaceC1720270ul4);
        linkedHashMap.put("live_vip", interfaceC1720270ul4);
        linkedHashMap.put("fans", interfaceC1720270ul4);
        linkedHashMap.put("interest_group", interfaceC1720270ul4);
        linkedHashMap.put("mlbb", interfaceC1720270ul4);
    }

    @Override // X.InterfaceC1720270ul4
    public final BaseActionbarDataConfig LIZ(GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (C966310b90.LIZ(conversationLJII) && ((conversationLJII != null && !ConversationExtKt.LLILL(conversationLJII)) || ABServiceAcbSceneUnify.LIZ())) {
            return new FansGroupActionbarDataConfig(sessionInfo);
        }
        InterfaceC1720270ul4 interfaceC1720270ul4 = (InterfaceC1720270ul4) ((LinkedHashMap) this.LIZIZ).get(sessionInfo.getGroupType());
        if (interfaceC1720270ul4 == null) {
            return this.LIZJ.LIZ(sessionInfo);
        }
        return interfaceC1720270ul4.LIZ(sessionInfo);
    }
}
