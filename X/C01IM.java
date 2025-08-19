package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.ranges.RangesKt___RangesKt;

@SettingsKey("multi_delay_play_duration")
/* renamed from: X.01IM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01IM {
    public static long LIZ() {
        return RangesKt___RangesKt.coerceAtLeast(SettingsManager.getInstance().getIntValue("multi_delay_play_duration", LivePhotoEditExperiments.DEFAULT), 0);
    }
}
