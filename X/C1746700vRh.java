package X;

import Y.ACallableS421S0100000_34;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746700vRh {
    public final Message LIZ;
    public final AIPlogMsgContent LIZIZ;
    public final int LIZJ;
    public long LIZLLL;
    public List<PlogElement> LJ;

    public final void LIZ() {
        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
        String uuid = this.LIZ.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        Message messageLJI = messageOperatorImplLIZ.LJI(uuid);
        if (messageLJI != null) {
            Object contentObj = messageLJI.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(messageLJI, true);
            }
            if (!(contentObj instanceof AIPlogMsgContent)) {
                contentObj = null;
            }
            AIPlogMsgContent aIPlogMsgContent = (AIPlogMsgContent) contentObj;
            if (aIPlogMsgContent != null && aIPlogMsgContent.getStreamStatus() == 1) {
                Message message = this.LIZ;
                UpdateMessageParam.LJIIIIZZ.getClass();
                UpdateMessageParam.Builder builder = new UpdateMessageParam.Builder();
                builder.LIZJ = true;
                builder.LJI = true;
                C1736770vBg.LJJIFFI(message, builder.LIZ());
            }
        }
    }

    public C1746700vRh(Message msg, AIPlogMsgContent content) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = msg;
        this.LIZIZ = content;
        this.LIZJ = 1000;
    }

    public final void LIZIZ(String str, List plogElement, boolean z) {
        Intrinsics.checkNotNullParameter(plogElement, "plogElement");
        if (StringExtKt.isNotNullOrEmpty(str)) {
            this.LIZIZ.setSubElementsSign(str);
        }
        this.LIZIZ.setPlogElements(plogElement);
        this.LIZ.updateContent(this.LIZIZ);
        if (z || System.currentTimeMillis() - this.LIZLLL > this.LIZJ) {
            this.LIZLLL = System.currentTimeMillis();
            this.LJ = plogElement;
            if (C470940ISb.LIZ()) {
                ImTask.callInBackground("MessageUpdater_updateIfNeed", new ACallableS421S0100000_34(this, 30));
            } else {
                LIZ();
            }
        }
    }
}
