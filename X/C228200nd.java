package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_novel_pre_transcode_timeout_limit")
/* renamed from: X.00nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C228200nd {
    public static final int LIZ = SettingsManager.getInstance().getIntValue("search_novel_pre_transcode_timeout_limit", 7000);
}
