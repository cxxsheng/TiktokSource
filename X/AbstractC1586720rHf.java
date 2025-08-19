package X;

import com.bytedance.android.live.base.model.message.IAIAutoReplyMessage;

/* renamed from: X.0rHf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1586720rHf extends AbstractC1586930rI0 {
    public final IAIAutoReplyMessage LJIIJJI;

    public AbstractC1586720rHf(IAIAutoReplyMessage iAIAutoReplyMessage) {
        Long lValueOf;
        String messageMethod;
        this.LJIIJJI = iAIAutoReplyMessage;
        if (iAIAutoReplyMessage != null) {
            lValueOf = Long.valueOf(iAIAutoReplyMessage.getMessageId());
        } else {
            lValueOf = null;
        }
        this.LJ = lValueOf;
        if (iAIAutoReplyMessage != null) {
            messageMethod = iAIAutoReplyMessage.getMessageMethod();
        } else {
            messageMethod = null;
        }
        this.LJFF = messageMethod;
        this.LJI = iAIAutoReplyMessage != null ? Long.valueOf(iAIAutoReplyMessage.getTimestamp()) : null;
    }
}
