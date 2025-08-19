package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("concern_fans_feedback_config")
/* renamed from: X.01GT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GT {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C01GT();
        SettingsManager.getInstance().getValueSafely("concern_fans_feedback_config", C01GS.class, new C01GS(14, 14, 14));
    }
}
