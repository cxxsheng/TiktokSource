package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736150vAg implements InterfaceC1736540vBJ<Message> {
    @Override // X.InterfaceC1736540vBJ
    public final boolean LIZ(SpecialEmojiType specialEmojiType, List mutableList) throws NumberFormatException {
        long j;
        Intrinsics.checkNotNullParameter(mutableList, "mutableList");
        Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(null);
        if (conversationLJII == null) {
            IMLog.i("SpecialResManager", "MixMessageIndexChecker conversation == null");
            return true;
        }
        long jLongValue = ((Number) C785120UkF.LIZ(null).getFirst()).longValue();
        Map<String, String> localExt = conversationLJII.getLocalExt();
        if (localExt == null) {
            localExt = new LinkedHashMap<>();
        }
        String str = localExt.get("a:last_show_continuous_combine_emoji_index");
        long j2 = 0;
        if (str != null) {
            j = Long.parseLong(str);
        } else {
            j = 0;
        }
        if (specialEmojiType == SpecialEmojiType.COMBINE) {
            String str2 = localExt.get("a:last_show_two_combine_emoji_index");
            if (str2 != null) {
                j2 = Long.parseLong(str2);
            }
            Iterator it = mutableList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Message message = (Message) it.next();
                if (message.getOrderIndex() <= j) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MixMessageIndexChecker, ");
                    sb.append(specialEmojiType);
                    sb.append(" is continuous old msg");
                    IMLog.i("SpecialResManager", StringBuilderCache.release(sb));
                    return false;
                }
                if (message.getOrderIndex() <= j2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MixMessageIndexChecker, ");
                    sb2.append(specialEmojiType);
                    sb2.append(" is combine old msg");
                    IMLog.i("SpecialResManager", StringBuilderCache.release(sb2));
                    return false;
                }
                if (message.getOrderIndex() > jLongValue) {
                    z = true;
                }
            }
            if (!z) {
                return false;
            }
        } else if (specialEmojiType == SpecialEmojiType.SINGLE) {
            Iterator it2 = mutableList.iterator();
            while (it2.hasNext()) {
                if (((Message) it2.next()).getOrderIndex() <= jLongValue) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("MixMessageIndexChecker ");
                    sb3.append(specialEmojiType);
                    sb3.append(" ,is old msg");
                    IMLog.i("SpecialResManager", StringBuilderCache.release(sb3));
                    return false;
                }
            }
        } else if (specialEmojiType == SpecialEmojiType.CONTINUOUS) {
            Iterator it3 = mutableList.iterator();
            boolean z2 = false;
            while (it3.hasNext()) {
                Message message2 = (Message) it3.next();
                if (message2.getOrderIndex() <= j) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("MixMessageIndexChecker ");
                    sb4.append(specialEmojiType);
                    sb4.append(" ,is continuous old msg");
                    IMLog.i("SpecialResManager", StringBuilderCache.release(sb4));
                    return false;
                }
                if (message2.getOrderIndex() > jLongValue) {
                    z2 = true;
                }
            }
            if (!z2) {
                return false;
            }
        }
        return true;
    }
}
