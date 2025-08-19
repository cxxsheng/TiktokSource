package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("collection_red_dot_no_cache_opt")
/* renamed from: X.011C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011C {
    public static final C011C LIZ = new C011C();
    public static final boolean LIZIZ = SettingsManager.getInstance().getBooleanValue("collection_red_dot_no_cache_opt", true);
}
