package X;

import Y.AContinuationS49S1000000_34;
import bolts.Task;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ulC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720350ulC {
    public static String LIZ = "";

    @JvmStatic
    public static final void LIZ(Message message) {
        String str;
        if (message != null && !message.isSelf()) {
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{8, 168, 12, 77}).contains(Integer.valueOf(message.getMsgType()))) {
                str = "feed_video_viewed";
            } else {
                str = "im_video_viewed";
            }
            if (Intrinsics.areEqual(str, LIZ)) {
                return;
            }
            if (IMExtensionsKt.isNonNullOrEmpty(LIZ)) {
                EventBusWrapper.post(new C1720320ul9("key_refresh_actionbar_from_user_action", str, true, false, null, false, 48));
            } else {
                Task.delay(1500L).continueWith(new AContinuationS49S1000000_34(str, 1));
            }
            LIZ = str;
        }
    }
}
