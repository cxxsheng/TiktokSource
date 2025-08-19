package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.basic.experiment.setting.UploadConfig;

@SettingsKey("nearby_impression_msg_upload_config")
/* renamed from: X.0LST, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LST {
    public static final UploadConfig LIZ;

    static {
        UploadConfig uploadConfig = new UploadConfig(C0LSU.LIZ, Integer.valueOf(C0LSU.LIZIZ));
        UploadConfig uploadConfig2 = (UploadConfig) SettingsManager.getInstance().getValueSafely("nearby_impression_msg_upload_config", UploadConfig.class, uploadConfig);
        if (uploadConfig2 != null) {
            uploadConfig = uploadConfig2;
        }
        LIZ = uploadConfig;
    }
}
