package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.memories.cloudalbum.settings.CloudAlbumConfig;

@SettingsKey("creation_cloud_album_upload_file_limit")
/* renamed from: X.0Kfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527640Kfv {

    @Group("默认云相册上传文件限制")
    public static final CloudAlbumConfig LIZ = new CloudAlbumConfig(600, 1000, 5120, 999);

    public static CloudAlbumConfig LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        CloudAlbumConfig cloudAlbumConfig = LIZ;
        CloudAlbumConfig cloudAlbumConfig2 = (CloudAlbumConfig) settingsManager.getValueSafely("creation_cloud_album_upload_file_limit", CloudAlbumConfig.class, cloudAlbumConfig);
        if (cloudAlbumConfig2 != null) {
            return cloudAlbumConfig2;
        }
        return cloudAlbumConfig;
    }
}
