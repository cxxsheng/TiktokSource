package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;

/* renamed from: X.0702, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0702 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        float fLIZ = AnonymousClass0701.LJIILJJIL().LIZ();
        if (fLIZ > 0.0f && fLIZ < VSSettingKeys.LIVE_VS_INSIDE_RECORD_PERFORMANCE_LIMIT.getValue().floatValue()) {
            return false;
        }
        return true;
    }
}
