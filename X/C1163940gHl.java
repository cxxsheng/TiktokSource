package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.jvm.JvmStatic;

@SettingsKey("dynamic_config_search_transfer_profile")
/* renamed from: X.0gHl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1163940gHl {
    @JvmStatic
    public static final FeedModel LIZ() {
        return C898090Z4y.LIZ((FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_profile", FeedModel.class, null), "profile");
    }
}
