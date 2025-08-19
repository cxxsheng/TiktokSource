package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1866790yZO extends AbstractC1866800yZP {
    @Override // com.bytedance.im.core.model.IMessageFilter
    public final boolean filter(Message message) {
        Integer numValueOf;
        if (message == null || message.getContent() == null) {
            return false;
        }
        BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
        if (baseContentLJLIL != null) {
            numValueOf = Integer.valueOf(baseContentLJLIL.getType());
        } else {
            numValueOf = null;
        }
        if (!(baseContentLJLIL instanceof GroupNoticeContent) || !Intrinsics.areEqual(numValueOf, LIZ())) {
            return false;
        }
        return ((GroupNoticeContent) baseContentLJLIL).isPassive();
    }
}
