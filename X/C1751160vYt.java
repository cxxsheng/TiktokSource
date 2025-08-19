package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioContent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.audio.model.EncryptAudioNewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1751160vYt {
    public static C1751260vZ3 LIZ(Message message) {
        IMUrlModel iMUrlModel;
        Intrinsics.checkNotNullParameter(message, "message");
        C1751260vZ3 c1751260vZ3 = null;
        if (!TextUtils.isEmpty(C1746570vRU.LIZJ(message))) {
            return null;
        }
        AudioContent audioContentLIZJ = C577340Mdt.LIZJ(message);
        if (audioContentLIZJ != null && (iMUrlModel = audioContentLIZJ.url) != null) {
            c1751260vZ3 = new C1751260vZ3();
            if (audioContentLIZJ instanceof EncryptAudioContent) {
                c1751260vZ3.LJI(((EncryptAudioContent) audioContentLIZJ).getTkey());
            } else if (audioContentLIZJ instanceof EncryptAudioNewContent) {
                c1751260vZ3.LJI(((EncryptAudioNewContent) audioContentLIZJ).getTkey());
            } else {
                c1751260vZ3.LJI(iMUrlModel.getUri());
            }
            c1751260vZ3.LJ(message.getSecSender());
            c1751260vZ3.LIZLLL(message.getUuid());
            c1751260vZ3.LIZIZ(String.valueOf(message.getMsgId()));
            c1751260vZ3.LIZ(String.valueOf(message.getConversationShortId()));
        }
        return c1751260vZ3;
    }
}
