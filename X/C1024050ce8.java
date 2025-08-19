package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

@SettingsKey("familiar_feed_preload_outside_settings")
/* renamed from: X.0ce8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024050ce8 {
    public static final C1024070ceA LIZ;

    static {
        C1024070ceA c1024070ceA = new C1024070ceA(3, 1440, 1, 600, Boolean.TRUE, Integer.valueOf(UserPublishActiveness.INVALID_VALUE));
        C1024070ceA c1024070ceA2 = (C1024070ceA) SettingsManager.getInstance().getValueSafely("familiar_feed_preload_outside_settings", C1024070ceA.class, c1024070ceA);
        if (c1024070ceA2 != null) {
            c1024070ceA = c1024070ceA2;
        }
        LIZ = c1024070ceA;
    }
}
