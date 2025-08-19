package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("disable_fill_life_homepage_fresh_type")
/* renamed from: X.011A, reason: invalid class name */
/* loaded from: classes.dex */
public final class C011A {
    public static final C011A LIZ = new C011A();
    public static final boolean LIZIZ = SettingsManager.getInstance().getBooleanValue("disable_fill_life_homepage_fresh_type", false);
}
