package Y;

import X.C1754050vdY;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.model.GreetEmojiList;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes29.dex */
public class AContinuationS270S0000000_34 implements Continuation {
    public final int $t;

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

    public AContinuationS270S0000000_34(int i) {
        this.$t = i;
    }

    public static final Object then$1(AContinuationS270S0000000_34 aContinuationS270S0000000_34, Task task) {
        return C1754050vdY.LJ().LJIJJ();
    }

    public static final Object then$0(AContinuationS270S0000000_34 aContinuationS270S0000000_34, Task task) {
        if (task.isCompleted() && task.getResult() != null) {
            List<Emoji> emojiList = ((GreetEmojiList) task.getResult()).getEmojiList();
            if (emojiList != null && !emojiList.isEmpty()) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.getClass();
                if (emojiList.size() != 0) {
                    try {
                        HashSet hashSet = new HashSet();
                        for (int i = 0; i < emojiList.size(); i++) {
                            hashSet.add(GsonUtil.LJIIJJI(emojiList.get(i)));
                        }
                        c1754050vdYLJ.LIZ.storeStringSet("group_greet_msg", hashSet);
                        return emojiList;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "segrgrems", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return emojiList;
                    }
                }
                return emojiList;
            }
            return emojiList;
        }
        return C1754050vdY.LJ().LJIJJ();
    }
}
