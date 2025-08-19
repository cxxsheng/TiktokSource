package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.experiments.PreviewExtendType;
import kotlin.jvm.JvmStatic;

@SettingsKey("live_preview_intro_config")
/* renamed from: X.0Zzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922200Zzr {

    @Group(isDefault = true)
    public static final PreviewExtendType LIZ;

    static {
        PreviewExtendType previewExtendType;
        if (AppContextManager.INSTANCE.isDouyinLite()) {
            previewExtendType = new PreviewExtendType(0, 1);
        } else {
            previewExtendType = new PreviewExtendType(1, 1);
        }
        LIZ = previewExtendType;
    }

    @JvmStatic
    public static final PreviewExtendType LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        PreviewExtendType previewExtendType = LIZ;
        PreviewExtendType previewExtendType2 = (PreviewExtendType) settingsManager.getValueSafely("live_preview_intro_config", PreviewExtendType.class, previewExtendType);
        if (previewExtendType2 != null) {
            return previewExtendType2;
        }
        return previewExtendType;
    }
}
