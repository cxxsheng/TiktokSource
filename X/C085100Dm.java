package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_main_tab_on_page_select_call")
/* renamed from: X.00Dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C085100Dm {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fix_main_tab_on_page_select_call", true);
}
