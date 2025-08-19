package X;

import Y.ACallableS399S0100000_12;
import Y.ARunnableS348S0100000_12;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.List;
import java.util.Map;

/* renamed from: X.0KnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C532230KnK {
    public static void LIZ(List<Message> list) {
        BaseContent baseContentLJLIL;
        if (list != null && !list.isEmpty()) {
            if (list.size() == 1) {
                Message message = list.get(0);
                if (message.getMsgType() != 7 || (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) == null || baseContentLJLIL.getType() != 770) {
                    return;
                }
            }
            ImTask.callInBackground("PersonalInfoHelper_onReceiveMsg", new ACallableS399S0100000_12(new ARunnableS348S0100000_12(list, 4), 49));
        }
    }

    public static void LIZIZ(BaseContent baseContent, String str) {
        Map<String, String> localExt;
        Conversation conversationLJII;
        if (baseContent == null) {
            return;
        }
        if (!TextUtils.isEmpty(str) && (conversationLJII = C1723450uqC.LIZ().LJII(str)) != null) {
            localExt = conversationLJII.getLocalExt();
        } else {
            localExt = null;
        }
        if (localExt != null && !localExt.isEmpty()) {
            String str2 = localExt.get("commercialize.personal_info_count");
            if (!TextUtils.isEmpty(str2)) {
                try {
                    Integer numValueOf = Integer.valueOf(Integer.parseInt(str2));
                    if (numValueOf != null) {
                        if (numValueOf.intValue() > 0) {
                            baseContent.setType(771);
                        }
                        int iIntValue = numValueOf.intValue() - 1;
                        if (iIntValue > 0) {
                            localExt.put("commercialize.personal_info_count", Integer.toString(iIntValue));
                        } else {
                            localExt.remove("commercialize.personal_info_count");
                        }
                        if (!TextUtils.isEmpty(str)) {
                            C1754620veT.LIZ(str).LJJ(localExt, null);
                        }
                    }
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.com1.per47", "gper5icou", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
