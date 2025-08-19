package X;

import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855840yHj {
    public static final ChatRelation LIZ(C1855900yHp c1855900yHp) {
        Intrinsics.checkNotNullParameter(c1855900yHp, "<this>");
        ChatRelation chatRelation = new ChatRelation();
        chatRelation.setRelationId(c1855900yHp.LIZIZ);
        chatRelation.setConversationId(c1855900yHp.LIZ);
        chatRelation.setConversationShortId(c1855900yHp.LIZJ);
        chatRelation.setCreateTime(c1855900yHp.LIZLLL);
        chatRelation.setRelationStatus(c1855900yHp.LJFF);
        chatRelation.setInviterIdentityId(c1855900yHp.LJ);
        chatRelation.setIdentityList(new ArrayList());
        chatRelation.setUsedQuota(c1855900yHp.LJII);
        chatRelation.setLastUpdateTime(c1855900yHp.LJIIIZ);
        chatRelation.setQuota(c1855900yHp.LJI);
        boolean z = true;
        if (c1855900yHp.LJIIIIZZ != 1) {
            z = false;
        }
        chatRelation.setGroupChat(z);
        chatRelation.setIndicatorInfo(c1855900yHp.LJIIJ);
        return chatRelation;
    }

    public static final C1855900yHp LIZIZ(ChatRelation chatRelation) {
        Intrinsics.checkNotNullParameter(chatRelation, "<this>");
        C1855900yHp c1855900yHp = new C1855900yHp();
        String relationId = chatRelation.getRelationId();
        String str = "";
        if (relationId == null) {
            relationId = "";
        }
        c1855900yHp.LIZIZ = relationId;
        String conversationId = chatRelation.getConversationId();
        if (conversationId != null) {
            str = conversationId;
        }
        c1855900yHp.LIZ = str;
        c1855900yHp.LIZJ = chatRelation.getConversationShortId();
        c1855900yHp.LIZLLL = chatRelation.getCreateTime();
        c1855900yHp.LJFF = chatRelation.getRelationStatus();
        c1855900yHp.LJ = chatRelation.getInviterIdentityId();
        c1855900yHp.LJII = chatRelation.getUsedQuota();
        c1855900yHp.LJI = chatRelation.getQuota();
        c1855900yHp.LJIIIZ = chatRelation.getLastUpdateTime();
        c1855900yHp.LJIIIIZZ = chatRelation.isGroupChat() ? 1 : 0;
        c1855900yHp.LJIIJ = chatRelation.getIndicatorInfo();
        return c1855900yHp;
    }
}
