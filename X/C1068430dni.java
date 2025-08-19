package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("setting_search_ai_original_page_comment_list_preload")
/* renamed from: X.0dni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068430dni {
    public static final C1068440dnj LIZ;

    static {
        C1068440dnj c1068440dnj = new C1068440dnj();
        C1068440dnj c1068440dnj2 = (C1068440dnj) SettingsManager.getInstance().getValueSafely("setting_search_ai_original_page_comment_list_preload", C1068440dnj.class, c1068440dnj);
        if (c1068440dnj2 != null) {
            c1068440dnj = c1068440dnj2;
        }
        LIZ = c1068440dnj;
    }
}
