package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;

/* renamed from: X.0upK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722910upK {
    public static boolean LIZ(Message message) {
        EmojiContent emojiContentLJFF;
        if (message == null) {
            return false;
        }
        if ((message.getMsgType() != 5 && message.getMsgType() != 51) || message.isSelf() || LightCameraInteractiveHelper.LJIIIIZZ(message) || CommonExtKt.LJJJLL(message) || C1731290v2q.LJIIL(message)) {
            return false;
        }
        if ((message.getMsgType() == 5 && (emojiContentLJFF = C1731120v2Z.LJFF(null, message)) != null && emojiContentLJFF.getType() == 514) || C1709040uSx.LJIILL(message)) {
            return false;
        }
        return true;
    }
}
