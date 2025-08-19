package Y;

import X.C0FF8;
import X.C1723450uqC;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.Callable;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public class ACallableS1S2100000_8 implements Callable {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS1S2100000_8 aCallableS1S2100000_8) throws JSONException {
        try {
            JSONObject jSONObject = (JSONObject) aCallableS1S2100000_8.l2;
            String str = aCallableS1S2100000_8.s0;
            String str2 = aCallableS1S2100000_8.s1;
            jSONObject.put("at_scene", str);
            jSONObject.put("enter_from", str2);
            C1866710yZG.LJI("streak_monster_ai_chat_at_pet", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.petai.PetAIMsgAtUtil$mobAtPetAI$1$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("mobAtPetAI fail, e is " + e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S2100000_8 aCallableS1S2100000_8) {
        String strValueOf;
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((DanmuEmojiEditDialog) aCallableS1S2100000_8.l2).conversationId);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            strValueOf = String.valueOf(C1754620veT.LJ(((DanmuEmojiEditDialog) aCallableS1S2100000_8.l2).conversationId));
            str = "private";
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = strValueOf;
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(((DanmuEmojiEditDialog) aCallableS1S2100000_8.l2).conversationId);
            c0ff8.LIZ.LJ = "makeExtraParam";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUser iMUserLJJ = IMUserRepository.LJJ(c0ff8.LIZ);
            if (iMUserLJJ == null || (string = Integer.valueOf(iMUserLJJ.getFollowStatus()).toString()) == null) {
            }
            String str2 = C1848800y6N.LIZ;
            DanmuEmojiEditDialog danmuEmojiEditDialog = (DanmuEmojiEditDialog) aCallableS1S2100000_8.l2;
            String str3 = danmuEmojiEditDialog.enterFrom;
            String str4 = aCallableS1S2100000_8.s0;
            String str5 = danmuEmojiEditDialog.conversationId;
            String str6 = aCallableS1S2100000_8.s1;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", str3);
            c1849320y7D.LJJIFFI("enter_method", str4);
            c1849320y7D.LJJIFFI("conversation_id", str5);
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("to_user_id", strValueOf);
            c1849320y7D.LJJIFFI("relation_tag", string);
            c1849320y7D.LJJIFFI("bullet_comment_type", str6);
            C1866710yZG.LJFF("edit_bullet_comment", c1849320y7D.builder());
            return Unit.INSTANCE;
        }
        strValueOf = "0";
        str = "group";
        String string = GeckoXAdapter.INVALID_BUCKET_ID;
        String str22 = C1848800y6N.LIZ;
        DanmuEmojiEditDialog danmuEmojiEditDialog2 = (DanmuEmojiEditDialog) aCallableS1S2100000_8.l2;
        String str32 = danmuEmojiEditDialog2.enterFrom;
        String str42 = aCallableS1S2100000_8.s0;
        String str52 = danmuEmojiEditDialog2.conversationId;
        String str62 = aCallableS1S2100000_8.s1;
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("enter_from", str32);
        c1849320y7D2.LJJIFFI("enter_method", str42);
        c1849320y7D2.LJJIFFI("conversation_id", str52);
        c1849320y7D2.LJJIFFI("chat_type", str);
        c1849320y7D2.LJJIFFI("to_user_id", strValueOf);
        c1849320y7D2.LJJIFFI("relation_tag", string);
        c1849320y7D2.LJJIFFI("bullet_comment_type", str62);
        C1866710yZG.LJFF("edit_bullet_comment", c1849320y7D2.builder());
        return Unit.INSTANCE;
    }

    public ACallableS1S2100000_8(Object obj, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
    }
}
