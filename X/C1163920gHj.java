package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;

@SettingsKey("search_transfer_explore_history_config")
/* renamed from: X.0gHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163920gHj {
    public static final IntermediateSettingsHistory LIZ = (IntermediateSettingsHistory) SettingsManager.getInstance().getValueSafely("search_transfer_explore_history_config", IntermediateSettingsHistory.class, null);
}
