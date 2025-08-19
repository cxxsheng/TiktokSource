package Y;

import X.C0LKR;
import X.C1720320ul9;
import X.C1723450uqC;
import X.C1740710vI2;
import android.app.Application;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;

/* loaded from: classes29.dex */
public class AContinuationS49S1000000_34 implements Continuation {
    public final int $t;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public AContinuationS49S1000000_34(String str, int i) {
        this.$t = i;
        this.s0 = str;
    }

    public static final Object then$1(AContinuationS49S1000000_34 aContinuationS49S1000000_34, Task task) {
        EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar_from_user_action", aContinuationS49S1000000_34.s0, true, false, null, false, 48));
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS49S1000000_34 aContinuationS49S1000000_34, Task task) throws Exception {
        if (task.getError() == null) {
            C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
            c0lkr.LIZIZ = ((IMUser) task.getResult()).getUid();
            c0lkr.LIZJ = ((IMContact) task.getResult()).getSecUid();
            c0lkr.LIZLLL = aContinuationS49S1000000_34.s0;
            c0lkr.LJI = "message";
            c0lkr.LJII = "click_online_board_cell";
            EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(aContinuationS49S1000000_34.s0);
            SessionInfo.Companion companion = SessionInfo.Companion;
            Application applicationLIZIZ = C1740710vI2.LIZIZ();
            IMUser iMUser = (IMUser) task.getResult();
            companion.getClass();
            return SessionInfo.Companion.LIZJ(applicationLIZIZ, enterChatParamsV2LIZ, iMUser, conversationLJII);
        }
        throw task.getError();
    }
}
