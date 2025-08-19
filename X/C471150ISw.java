package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_emoji_frame_cache_setting")
/* renamed from: X.0ISw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471150ISw {
    public static final C471140ISv LIZ;

    static {
        C471140ISv c471140ISv = new C471140ISv(10, 30);
        C471140ISv c471140ISv2 = (C471140ISv) SettingsManager.getInstance().getValueSafely("im_emoji_frame_cache_setting", C471140ISv.class, c471140ISv);
        if (c471140ISv2 != null) {
            c471140ISv = c471140ISv2;
        }
        LIZ = c471140ISv;
    }
}
