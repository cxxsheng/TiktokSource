package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("ad_share_panel_bubble")
/* renamed from: X.14SA, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14SA {

    @Group(isDefault = true)
    public static final C14SB LIZ = new C14SB();
    public static C14SB LIZIZ;

    @JvmStatic
    public static final C14SB LIZ() {
        C14SB c14sb = LIZIZ;
        if (c14sb == null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C14SB c14sb2 = LIZ;
            C14SB c14sb3 = (C14SB) settingsManager.getValueSafely("ad_share_panel_bubble", C14SB.class, c14sb2);
            LIZIZ = c14sb3;
            if (c14sb3 != null) {
                return c14sb3;
            }
            return c14sb2;
        }
        Intrinsics.checkNotNull(c14sb, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.feed.AdSharePanelBubbleModel");
        return c14sb;
    }
}
