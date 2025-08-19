package X;

import android.util.LruCache;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImAwemeStateExperimentV2;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;

/* renamed from: X.0uwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727220uwH extends ViewModel {
    public static final float b = ((Number) ImAwemeStateExperimentV2.LIZ.getValue()).floatValue();
    public final LruCache<String, Boolean> a = new LruCache<>(50);

    public final void Yk1(Message message) {
        String strLJIIIIZZ;
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(message, "message");
        float f = b;
        if (f <= 0.0f) {
            return;
        }
        C1732790v5G.LIZ.getClass();
        Integer numLIZIZ = C1732790v5G.LIZIZ(message);
        if ((numLIZIZ != null && numLIZIZ.intValue() == 0 && RandomKt.Random(System.currentTimeMillis()).nextFloat() >= f) || (strLJIIIIZZ = C1729600v07.LJIIIIZZ(message)) == null) {
            return;
        }
        Boolean bool = this.a.get(strLJIIIIZZ);
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        this.a.put(strLJIIIIZZ, bool2);
        String conversationId = message.getConversationId();
        long msgId = message.getMsgId();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJI(numLIZIZ, "aweme_state");
        c1849320y7D.LJJIFFI("aweme_id", strLJIIIIZZ);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJIJJLI(msgId, "message_id");
        C1847680y4Z c1847680y4Z = C1847680y4Z.LIZIZ;
        Integer numValueOf = Integer.valueOf(message.getMsgType());
        Object contentObj = message.getContentObj();
        if (contentObj instanceof BaseContent) {
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        if (c1847680y4Z.LJII(numValueOf, baseContent)) {
            c1849320y7D.LJI(bool2, "is_share_video");
        }
        C1866710yZG.LJFF("rd_im_aweme_state", c1849320y7D.builder());
    }
}
