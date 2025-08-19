package X;

import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.servicechat.ServiceChatManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0un9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721560un9 {
    public static C1721570unA LIZ(SingleSessionInfo sessionInfo) {
        String roleTag;
        List<Long> roleIds;
        Pair pair;
        AbstractC1721600unD c1721580unB;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        IMUser fromUser = sessionInfo.getFromUser();
        if (fromUser != null) {
            roleTag = fromUser.getRoleTag();
        } else {
            roleTag = null;
        }
        int iLIZ = C1709920uUN.LIZ(sessionInfo.getFromUser());
        if (roleTag == null || roleTag.length() == 0 || (ConversationExtKt.LLJJJ(sessionInfo) && IMAbAIChatFoundationSetting.LIZJ().LJFF() == 1)) {
            Triple tripleLIZJ = ServiceChatManager.LIZJ(sessionInfo.getSingleChatFromUser());
            Object first = tripleLIZJ.getFirst();
            tripleLIZJ.getSecond();
            Object third = tripleLIZJ.getThird();
            if (first != null) {
                pair = TuplesKt.to(first, third);
            } else {
                IMUser fromUser2 = sessionInfo.getFromUser();
                if (fromUser2 != null && (roleIds = fromUser2.getRoleIds()) != null && roleIds.contains(1003L)) {
                    pair = TuplesKt.to(1003L, null);
                }
                c1721580unB = C1721610unE.LIZ;
            }
            if (pair == null || (c1721580unB = new C1721580unB(((Number) pair.getFirst()).longValue(), (Integer) pair.getSecond())) == null) {
                c1721580unB = C1721610unE.LIZ;
            }
        } else {
            c1721580unB = new C1721590unC(roleTag, iLIZ);
        }
        return new C1721570unA(c1721580unB);
    }
}
