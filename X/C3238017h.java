package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("notice_preload_list_expired_time")
/* renamed from: X.017h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3238017h {
    public static final C3238017h LIZ = new C3238017h();
    public static final float LIZIZ = SettingsManager.getInstance().getFloatValue("notice_preload_list_expired_time", 5.0f);
}
