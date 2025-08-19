package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("fix_comment_crop_long_photo_setting")
/* renamed from: X.00Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C081900Cg {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("fix_comment_crop_long_photo_setting", true);
}
