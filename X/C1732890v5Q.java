package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;

/* renamed from: X.0v5Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732890v5Q {
    public static final boolean LIZ(Message message) {
        if (message == null) {
            return false;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null && (contentObj = C576640Mcl.LIZ(message)) == null) {
            return false;
        }
        if (contentObj instanceof ShareAwemeContent) {
            Boolean aigcEffct = ((ShareAwemeContent) contentObj).getAigcEffct();
            if (aigcEffct == null) {
                return false;
            }
            return aigcEffct.booleanValue();
        }
        if (contentObj instanceof StoryVideoContent) {
            return ((StoryVideoContent) contentObj).isAigc();
        }
        if (!(contentObj instanceof StoryPictureContent)) {
            return false;
        }
        return ((StoryPictureContent) contentObj).isAigc();
    }
}
