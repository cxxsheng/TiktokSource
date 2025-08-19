package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.vision.settings.PhotoSearchSkeletonConfig;

@SettingsKey("photo_search_skeleton_config")
/* renamed from: X.0S5H, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S5H {
    public static final PhotoSearchSkeletonConfig LIZ;

    static {
        PhotoSearchSkeletonConfig photoSearchSkeletonConfig = new PhotoSearchSkeletonConfig();
        PhotoSearchSkeletonConfig photoSearchSkeletonConfig2 = (PhotoSearchSkeletonConfig) SettingsManager.getInstance().getValueSafely("photo_search_skeleton_config", PhotoSearchSkeletonConfig.class, photoSearchSkeletonConfig);
        if (photoSearchSkeletonConfig2 != null) {
            photoSearchSkeletonConfig = photoSearchSkeletonConfig2;
        }
        LIZ = photoSearchSkeletonConfig;
    }
}
