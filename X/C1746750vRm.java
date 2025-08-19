package X;

import Y.ACallableS421S0100000_34;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.abtest.IMFormatFpsOptExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746750vRm {
    public final Message LIZ;
    public final TextContent LIZIZ;
    public long LIZJ;
    public String LIZLLL;

    public final void LIZ() {
        Integer streamStatus;
        Message messageLJII = C1745320vPT.LIZ().LJII(this.LIZ.getConversationId(), this.LIZ.getUuid());
        if (messageLJII != null) {
            Object contentObj = messageLJII.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJII, true);
            }
            if (!(contentObj instanceof TextContent)) {
                contentObj = null;
            }
            TextContent textContent = (TextContent) contentObj;
            if (textContent != null && (streamStatus = textContent.getStreamStatus()) != null && streamStatus.intValue() == 1) {
                Message message = this.LIZ;
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZJ = true;
                builder.LJI = true;
                builder.LJII = true ^ ((Boolean) IMFormatFpsOptExp.LIZLLL.getValue()).booleanValue();
                C1736770vBg.LJJIFFI(message, builder.LIZ());
            }
        }
    }

    public C1746750vRm(Message msg, TextContent content) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = msg;
        this.LIZIZ = content;
    }

    public final void LIZIZ(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (Intrinsics.areEqual(text, this.LIZLLL)) {
            return;
        }
        this.LIZIZ.setText(text);
        this.LIZ.updateContent(this.LIZIZ);
        if (z || System.currentTimeMillis() - this.LIZJ > 1000) {
            this.LIZJ = System.currentTimeMillis();
            this.LIZLLL = text;
            if (C470940ISb.LIZ()) {
                ImTask.callInBackground("MessageUpdater_updateIfNeed", new ACallableS421S0100000_34(this, 31));
            } else {
                LIZ();
            }
        }
    }
}
