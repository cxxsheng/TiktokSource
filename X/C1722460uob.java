package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.config.PrivateConfigManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722460uob {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(SessionInfo sessionInfo) {
        if (!C1754270vdu.LIZ().LIZ().enableMediaRecord()) {
            return false;
        }
        if (!PrivateConfigManager.LIZLLL(sessionInfo)) {
            if (sessionInfo == null) {
                return false;
            }
            if (true != sessionInfo.isGroupChat() && true != sessionInfo.isThreadChat()) {
                return false;
            }
        }
        return true;
    }

    public static void LIZIZ(Context context, SessionInfo sessionInfo, String str, String str2, String str3, Message message, C1732900v5R c1732900v5R, String str4, int i) {
        String str5 = str4;
        C1732900v5R c1732900v5R2 = c1732900v5R;
        Message message2 = message;
        if ((i & 64) != 0) {
            message2 = null;
        }
        if ((i & 128) != 0) {
            c1732900v5R2 = null;
        }
        if ((i & 256) != 0) {
            str5 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (sessionInfo != null) {
            PlatformAbility.LIZIZ.getCamera().LJIILLIIL(context, sessionInfo.getCorrectSessionInfo(), str, str2, str3, null, message2, c1732900v5R2, str5);
        }
    }
}
