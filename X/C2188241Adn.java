package X;

import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;

/* renamed from: X.1Adn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188241Adn {
    public static boolean LIZ(C2194521Anv c2194521Anv) {
        MDMusic music;
        MusicPermission permission;
        Boolean playlistAvailable;
        Boolean playlistAvailable2;
        if (c2194521Anv != null) {
            MusicPermission musicPermission = c2194521Anv.LJIJJ;
            if (musicPermission != null && (playlistAvailable2 = musicPermission.getPlaylistAvailable()) != null) {
                return playlistAvailable2.booleanValue();
            }
            MDMediaStruct mDMediaStruct = c2194521Anv.LIZ;
            if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null && (permission = music.getPermission()) != null && (playlistAvailable = permission.getPlaylistAvailable()) != null) {
                return playlistAvailable.booleanValue();
            }
            return false;
        }
        return false;
    }
}
