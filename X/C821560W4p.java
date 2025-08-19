package X;

import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import kotlin.Lazy;

/* renamed from: X.0W4p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821560W4p implements InterfaceC1417105Zu {
    public static final C821560W4p LIZ = new C821560W4p();

    @Override // X.InterfaceC1417105Zu
    public final int LIZ() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Number) MusicKVUtils.LIZLLL("my_music_visible", 0)).intValue();
    }

    @Override // X.InterfaceC1417105Zu
    public final int LIZIZ() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Number) MusicKVUtils.LIZLLL("enable_show_my_music_entry", 0)).intValue();
    }

    public final String LIZLLL() {
        C21288818Ct.LIZ.getClass();
        String strLIZJ = C21288818Ct.LIZIZ().LIZJ();
        if (strLIZJ == null) {
            return "";
        }
        return strLIZJ;
    }

    public final int LJ() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Number) MusicKVUtils.LIZLLL("my_playlist_visible", 0)).intValue();
    }

    public final int LJFF() {
        Lazy lazy = MusicKVUtils.LIZ;
        return ((Number) MusicKVUtils.LIZLLL("sync_video_to_luna", 0)).intValue();
    }

    @Override // X.InterfaceC1417105Zu
    public final void LIZJ(int i) {
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(Integer.valueOf(i), "enable_show_my_music_entry");
    }

    public final void LJI(int i) {
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(Integer.valueOf(i), "my_music_visible");
    }

    public final void LJII(int i) {
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(Integer.valueOf(i), "my_playlist_visible");
    }

    public final void LJIIIIZZ(int i) {
        Lazy lazy = MusicKVUtils.LIZ;
        MusicKVUtils.LJI(Integer.valueOf(i), "sync_video_to_luna");
    }
}
