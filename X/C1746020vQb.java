package X;

import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SelfStoryReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryReplyContent;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746020vQb {
    @JvmStatic
    public static boolean LIZ(BaseContent baseContent) {
        if (!(baseContent instanceof StoryReplyContent) && !(baseContent instanceof SelfStoryReplyContent)) {
            return false;
        }
        return true;
    }
}
