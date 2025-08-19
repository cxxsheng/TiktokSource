package X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMNewSafe;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CheckMsg;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.Map;

/* renamed from: X.0ue6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715950ue6 {
    public static void LIZ(Message message) throws Resources.NotFoundException {
        Map<String, String> localExt;
        CheckMsg checkMsg;
        boolean z;
        if (message != null && (localExt = message.getLocalExt()) != null && !localExt.isEmpty()) {
            int msgStatus = message.getMsgStatus();
            if (localExt.containsKey("s:send_response_check_msg")) {
                try {
                    checkMsg = (CheckMsg) GsonUtil.LJ(CheckMsg.class, localExt.get("s:send_response_check_msg"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ut.mes.mes42", "verme", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                    checkMsg = null;
                }
                if (msgStatus == 3) {
                    boolean z2 = true;
                    if (checkMsg != null && (checkMsg.getStatusCode() == 7396 || checkMsg.getStatusCode() == 7400 || checkMsg.getStatusCode() == 8201 || checkMsg.getStatusCode() == 8402)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (((Boolean) ABIMNewSafe.LIZ.getValue()).booleanValue()) {
                        if (checkMsg == null || TextUtils.isEmpty(checkMsg.getDecisionConf())) {
                            z2 = z;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("verify by new safe strategy, result:");
                        sb.append(z2);
                        CrashlyticsWrapper.log(4, "CheckCodeManager", StringBuilderCache.release(sb));
                        z = z2;
                    }
                    if (z) {
                        if (C1856930yJU.LIZIZ == null) {
                            synchronized (C1856930yJU.class) {
                                if (C1856930yJU.LIZIZ == null) {
                                    C1856930yJU.LIZIZ = new C1856930yJU();
                                }
                            }
                        }
                        C1856930yJU.LIZIZ.LIZIZ(message, checkMsg);
                    }
                }
            }
        }
    }
}
