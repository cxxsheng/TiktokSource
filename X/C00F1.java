package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("im_max_picture_pinchsize_setting")
/* renamed from: X.00F1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00F1 {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("im_max_picture_pinchsize_setting", 3);
}
