package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseRedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketFaceToFaceContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketGroupV2Content;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703860uKb {
    public static BaseRedPacketContent LIZ(Message msg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() == 74) {
            return (BaseRedPacketContent) C0K4F.LIZIZ(RedPacketContent.class, msg.getContent());
        }
        if (msg.getMsgType() == 140 && (baseContent = (BaseContent) C0K4F.LIZIZ(BaseRedPacketContent.class, msg.getContent())) != null) {
            if (baseContent.getType() == 14000) {
                return (BaseRedPacketContent) C0K4F.LIZIZ(RedPacketGroupV2Content.class, msg.getContent());
            }
            if (baseContent.getType() == 14002) {
                return (BaseRedPacketContent) C0K4F.LIZIZ(RedPacketFaceToFaceContent.class, msg.getContent());
            }
            return null;
        }
        return null;
    }
}
