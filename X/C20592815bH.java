package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.memories.cloudalbum.settings.CloudAlbumAgreementConfig;
import kotlin.jvm.JvmStatic;

@SettingsKey("creation_cloud_album_agreement")
/* renamed from: X.15bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20592815bH {

    @Group("默认云相册开通/上传协议")
    public static final CloudAlbumAgreementConfig LIZ;

    static {
        new C20592815bH();
        LIZ = new CloudAlbumAgreementConfig("", "", "", "");
    }

    @JvmStatic
    public static final CloudAlbumAgreementConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        CloudAlbumAgreementConfig cloudAlbumAgreementConfig = LIZ;
        CloudAlbumAgreementConfig cloudAlbumAgreementConfig2 = (CloudAlbumAgreementConfig) settingsManager.getValueSafely("creation_cloud_album_agreement", CloudAlbumAgreementConfig.class, cloudAlbumAgreementConfig);
        if (cloudAlbumAgreementConfig2 != null) {
            return cloudAlbumAgreementConfig2;
        }
        return cloudAlbumAgreementConfig;
    }
}
