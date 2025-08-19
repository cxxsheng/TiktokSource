package X;

import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.replay_api.ReplayExternalBaseServiceKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.jvm.JvmStatic;

/* renamed from: X.06mS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1749706mS {
    @JvmStatic
    public static final boolean LIZ() {
        if (!new SSettingKey<Boolean>() { // from class: X.06mT
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            return false;
        }
        VSDataContext.f6253m.getClass();
        VSDataContext vSDataContextLIZ = C1566805y3.LIZ();
        if (vSDataContextLIZ != null) {
            if (vSDataContextLIZ.cl1().getValue().booleanValue()) {
                return false;
            }
        } else if (ReplayExternalBaseServiceKt.replayExternalBaseDataContext(null) != null) {
            return false;
        }
        return true;
    }
}
