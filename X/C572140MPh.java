package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C572140MPh {
    public static int LIZ = 1;
    public static final int LIZIZ;

    static {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C8226033d c8226033d = C8227033e.LIZ;
        C8226033d c8226033d2 = (C8226033d) settingsManager.getValueSafely("meesage_dismiss_time_setting", C8226033d.class, c8226033d);
        if (c8226033d2 != null) {
            c8226033d = c8226033d2;
        }
        LIZIZ = c8226033d.LIZ() * 60 * 1000;
    }

    public static void LIZ(Message message, SessionInfo sessionInfo) {
        Map<String, String> localExt;
        if (message != null && sessionInfo != null && CommonExtKt.LJJJ(message) && !TextUtils.isEmpty(sessionInfo.getSessionPageId()) && (localExt = message.getLocalExt()) != null) {
            String str = localExt.get("local_sys_msg_read_key");
            if (TextUtils.isEmpty(localExt.get("local_sys_msg_read_key")) || !Intrinsics.areEqual(str, sessionInfo.getSessionPageId())) {
                localExt.put("local_sys_msg_read_key", sessionInfo.getSessionPageId());
                UpdateMessageParam.LJIIIIZZ.getClass();
                CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
            }
        }
    }
}
