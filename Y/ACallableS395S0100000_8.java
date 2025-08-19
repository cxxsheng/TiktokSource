package Y;

import X.C0FF8;
import X.C1723450uqC;
import X.C1748520vUd;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C378700EmH;
import X.C382660Esf;
import X.C382740Esn;
import X.C394430FRu;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.legoImp.task.CoroutineOptTask;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes54.dex */
public class ACallableS395S0100000_8 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            default:
                return null;
        }
    }

    public static final Object call$6(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        return ((CoroutineOptTask) aCallableS395S0100000_8.l0).runInBackground();
    }

    public static final Object call$1(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        C0FF8 c0ff8 = new C0FF8();
        List list = (List) aCallableS395S0100000_8.l0;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String secUid = ((RecommendGroupInviteCardContent.MentionUser) it.next()).getSecUid();
            if (secUid != null) {
                arrayList.add(secUid);
            }
        }
        c0ff8.LIZ.LIZLLL = arrayList;
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "RecommendGroupInviteViewModel";
        return IMUserRepository.LJIJJ(userRequestParam);
    }

    public static final Object call$2(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) aCallableS395S0100000_8.l0).iterator();
        while (it.hasNext()) {
            Conversation conversationLJIILL = C1723450uqC.LIZ().LJIILL((String) it.next(), false);
            if (conversationLJIILL != null) {
                arrayList.add(conversationLJIILL);
            }
        }
        return arrayList;
    }

    public static final Object call$5(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        if (!((List) aCallableS395S0100000_8.l0).isEmpty()) {
            Iterator it = ((ArrayList) C1748520vUd.LJ((List) aCallableS395S0100000_8.l0)).iterator();
            while (it.hasNext()) {
                C394430FRu.LIZ((String) it.next(), "choose_user");
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        ArrayList arrayList = new ArrayList();
        List<IMUser> invalidMembers = ((CheckMsgInfo) aCallableS395S0100000_8.l0).getInvalidMembers();
        if (invalidMembers != null) {
            for (IMUser iMUser : invalidMembers) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = iMUser.getUid();
                c0ff8.LIZ.LIZIZ = iMUser.getSecUid();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "GroupManager-showCreateGroupErrorTips";
                arrayList.add(IMUserRepository.LJJIFFI(userRequestParam));
            }
        }
        return arrayList;
    }

    public static final Object call$4(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        for (Conversation conversation : (List) aCallableS395S0100000_8.l0) {
            String strValueOf = String.valueOf(C1754620veT.LJ(conversation.getConversationId()));
            String strLJIJI = ConversationExtKt.LJIJI(conversation.getConversationId());
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = strValueOf;
            userRequestParam.LIZIZ = strLJIJI;
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "StrangerListAdapter-onRefreshConversation";
            IMUserRepository.LJIILJJIL(userRequestParam2, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C382660Esf) aCallableS395S0100000_8.l0).LIZ);
        sb.append("_observe");
        int iLIZ = C378700EmH.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mutual_follow_count");
        sb2.append(", ");
        sb2.append(((C382660Esf) aCallableS395S0100000_8.l0).LIZ);
        sb2.append(", onChange -> ");
        sb2.append(iLIZ);
        C382740Esn.LIZ(StringBuilderCache.release(sb2));
        return Integer.valueOf(iLIZ);
    }

    public static final Object call$0(ACallableS395S0100000_8 aCallableS395S0100000_8) {
        String strValueOf;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((DanmuEmojiEditDialog) aCallableS395S0100000_8.l0).conversationId);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            strValueOf = String.valueOf(C1754620veT.LJ(((DanmuEmojiEditDialog) aCallableS395S0100000_8.l0).conversationId));
            str = "private";
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = strValueOf;
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(((DanmuEmojiEditDialog) aCallableS395S0100000_8.l0).conversationId);
            c0ff8.LIZ.LJ = "makeExtraParam";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ == null || (string = Integer.valueOf(iMUserLJJ.getFollowStatus()).toString()) == null) {
            }
            String str2 = C1848800y6N.LIZ;
            DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aCallableS395S0100000_8.l0;
            String str3 = danmuEmojiEditDialog.enterFrom;
            String str4 = danmuEmojiEditDialog.enterMethod;
            String str5 = danmuEmojiEditDialog.conversationId;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", str3);
            c1849320y7D.LJJIFFI("enter_method", str4);
            c1849320y7D.LJJIFFI("conversation_id", str5);
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("to_user_id", strValueOf);
            c1849320y7D.LJJIFFI("relation_tag", string);
            C1866710yZG.LJFF("enter_bullet_comment", c1849320y7D.builder());
            return Unit.INSTANCE;
        }
        strValueOf = "0";
        str = "group";
        String string = GeckoXAdapter.INVALID_BUCKET_ID;
        String str22 = C1848800y6N.LIZ;
        DanmuEmojiEditDialog danmuEmojiEditDialog2 = (DanmuEmojiEditDialog) aCallableS395S0100000_8.l0;
        String str32 = danmuEmojiEditDialog2.enterFrom;
        String str42 = danmuEmojiEditDialog2.enterMethod;
        String str52 = danmuEmojiEditDialog2.conversationId;
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_from", str32);
        c1849320y7D2.LJJIFFI("enter_method", str42);
        c1849320y7D2.LJJIFFI("conversation_id", str52);
        c1849320y7D2.LJJIFFI("chat_type", str);
        c1849320y7D2.LJJIFFI("to_user_id", strValueOf);
        c1849320y7D2.LJJIFFI("relation_tag", string);
        C1866710yZG.LJFF("enter_bullet_comment", c1849320y7D2.builder());
        return Unit.INSTANCE;
    }

    public ACallableS395S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
