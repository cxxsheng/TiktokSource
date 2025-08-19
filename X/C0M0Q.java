package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConversationType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ImFastPublishBlackListSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShootTogetherContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.utils.FriendsDailyUtils;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0M0Q, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0Q {
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        StoryVideoContent storyVideoContent;
        FriendsDailyUtils.INSTANCE.getClass();
        if (FriendsDailyUtils.LIZ() || aweme == null || aweme.getAwemeType() != 6000) {
            return false;
        }
        int iLJIIIIZZ = C21629519e6.LJIIIIZZ(aweme);
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 53, 91, 92, 509}).contains(Integer.valueOf(iLJIIIIZZ))) {
            return false;
        }
        int[] iArr = (int[]) ImFastPublishBlackListSetting.LIZIZ.getValue();
        if (iArr != null && ArraysKt___ArraysKt.contains(iArr, iLJIIIIZZ)) {
            return false;
        }
        List<Integer> list = C575280MaZ.LIZ;
        Message messageLIZJ = C575280MaZ.LIZJ(aweme, false);
        if (messageLIZJ == null || messageLIZJ.getMsgType() == 111 || messageLIZJ.getMsgType() == 116 || messageLIZJ.getMsgType() == 155) {
            return false;
        }
        if (messageLIZJ.isSelf() && (messageLIZJ.getMsgType() == 30 || messageLIZJ.getMsgType() == 27)) {
            return false;
        }
        BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLIZJ);
        if ((baseContentLIZ instanceof StoryVideoContent) && (storyVideoContent = (StoryVideoContent) baseContentLIZ) != null && storyVideoContent.isXAppMsgVideo()) {
            return false;
        }
        if ((baseContentLIZ instanceof RefContent) && baseContentLIZ != null && baseContentLIZ.getType() == 8301) {
            return false;
        }
        if (baseContentLIZ instanceof ShootTogetherContent) {
            return ((ShootTogetherContent) baseContentLIZ).shouldShowPublishInFeedDetail();
        }
        if (!messageLIZJ.isSelf() || baseContentLIZ.isTransMsg() || messageLIZJ.getConversationType() == ConversationType.CONSULT_CHAT.getValue()) {
            return false;
        }
        return true;
    }
}
