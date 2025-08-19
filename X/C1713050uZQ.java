package X;

import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;

/* renamed from: X.0uZQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713050uZQ {
    public static boolean LIZ(String str) {
        Map<String, String> localExt;
        String str2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && (localExt = conversationLJII.getLocalExt()) != null && (str2 = localExt.get("a:s_awe_birthday_greeting_closed")) != null) {
            try {
                return DateUtils.isToday(Long.parseLong(str2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mes2.bir.bir5", "haclo3", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
