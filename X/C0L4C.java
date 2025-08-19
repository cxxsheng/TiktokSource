package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.settings.PlaylistVideoPublishingSettingsStruct;

@SettingsKey("music_playlist_publish_toast")
/* renamed from: X.0L4C, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4C {
    public static final PlaylistVideoPublishingSettingsStruct LIZ = new PlaylistVideoPublishingSettingsStruct();

    public static PlaylistVideoPublishingSettingsStruct LIZ() {
        PlaylistVideoPublishingSettingsStruct playlistVideoPublishingSettingsStruct = (PlaylistVideoPublishingSettingsStruct) SettingsManager.getInstance().getValueSafely("music_playlist_publish_toast", PlaylistVideoPublishingSettingsStruct.class, null);
        if (playlistVideoPublishingSettingsStruct == null) {
            return LIZ;
        }
        return playlistVideoPublishingSettingsStruct;
    }
}
