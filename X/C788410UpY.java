package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("ec_search_event_hook_config")
/* renamed from: X.0UpY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788410UpY {
    public static final C788400UpX LIZ;

    static {
        C788400UpX c788400UpX;
        C788400UpX c788400UpX2 = new C788400UpX();
        Object valueSafely = SettingsManager.getInstance().getValueSafely("ec_search_event_hook_config", C788400UpX.class, c788400UpX2);
        if ((valueSafely instanceof C788400UpX) && (c788400UpX = (C788400UpX) valueSafely) != null) {
            c788400UpX2 = c788400UpX;
        }
        LIZ = c788400UpX2;
    }
}
