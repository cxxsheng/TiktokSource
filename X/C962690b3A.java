package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

@SettingsKey("input_block_monitor_config")
/* renamed from: X.0b3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C962690b3A {

    @Group(isDefault = true)
    public static final C959610ayC LIZ = new C959610ayC(300, LivePhotoEditExperiments.DEFAULT, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
}
