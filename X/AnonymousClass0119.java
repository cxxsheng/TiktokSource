package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fans_threshold_of_searchbar_show")
/* renamed from: X.0119, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0119 {
    public static final AnonymousClass0119 LIZ = new AnonymousClass0119();
    public static final int LIZIZ = SettingsManager.getInstance().getIntValue("fans_threshold_of_searchbar_show", 5000);
}
