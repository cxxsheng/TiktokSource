package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0MZj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574760MZj {
    public static boolean LIZ(Message message) {
        long msgId;
        int iIntValue;
        String localExtValue;
        Integer intOrNull;
        if (message != null) {
            msgId = message.getMsgId();
        } else {
            msgId = 0;
        }
        if (msgId <= 0) {
            return false;
        }
        long jLIZ = C539460Kyz.LIZ() / 1000;
        if (message != null && (localExtValue = message.getLocalExtValue("share_merge_update_time")) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(localExtValue)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (Math.abs(jLIZ - iIntValue) <= ShareMergeDataManager.LIZLLL * 60) {
            return false;
        }
        return true;
    }

    public static List LIZIZ(List msgIds, Message originMsg) {
        Intrinsics.checkNotNullParameter(msgIds, "msgIds");
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        AbstractC574950Ma2 abstractC574950Ma2LIZ = C0MPJ.LIZ(originMsg);
        String mergeShareCardConId = MsgExtKt.getMergeShareCardConId(originMsg);
        if (mergeShareCardConId == null) {
            mergeShareCardConId = "";
        }
        return abstractC574950Ma2LIZ.LIZIZ(Long.valueOf(originMsg.getMsgId()), mergeShareCardConId, msgIds);
    }
}
