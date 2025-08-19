package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.0vSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747340vSj {
    public static void LIZ(Message message) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPushGuideManager set mTextPushGuideMessage ");
        sb.append(message);
        IMLog.i(StringBuilderCache.release(sb));
        C1747320vSh.i = message;
    }
}
