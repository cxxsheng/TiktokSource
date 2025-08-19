package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("post_keep_data_when_has_more")
/* renamed from: X.00Cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C082900Cq {
    public static final boolean LIZ = SettingsManager.getInstance().getBooleanValue("post_keep_data_when_has_more", true);
}
