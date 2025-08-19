package X;

import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0xua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841490xua {
    public static final long LIZ(IMContact iMContact) {
        long jCurrentTimeMillis;
        String string;
        Long longOrNull;
        if (iMContact == null) {
            return 0L;
        }
        if (iMContact.getUserSource() == IMContact.UserSource.Flow) {
            Object extra = iMContact.getExtra(PlatformAbility.LIZIZ.getFlowBiz().LJIIIZ());
            if (extra != null && (string = extra.toString()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(string)) != null) {
                jCurrentTimeMillis = longOrNull.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            return jCurrentTimeMillis * 1000;
        }
        Conversation conversationLIZ = C1841960xvL.LIZ(iMContact);
        if (conversationLIZ == null) {
            return 0L;
        }
        return conversationLIZ.getSortOrder();
    }
}
