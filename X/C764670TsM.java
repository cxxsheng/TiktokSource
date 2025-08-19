package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeConfig;

@SettingsKey("compile_probe_config_v3")
/* renamed from: X.0TsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764670TsM {
    public static CompileProbeConfig LIZ() {
        return (CompileProbeConfig) SettingsManager.getInstance().getValueSafely("compile_probe_config_v3", CompileProbeConfig.class, null);
    }
}
