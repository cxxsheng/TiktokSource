package X;

import com.ss.android.ugc.aweme.music.MusicServiceController;
import com.ss.android.ugc.aweme.search.music.SearchChooseMusicViewHandler;
import com.ss.android.ugc.aweme.search.music.choose.bullet.SearchMusicBulletPlayerHelper;
import com.ss.android.ugc.aweme.search.music.player.SearchChooseMusicPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZGN, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZGN {
    public static SearchChooseMusicPlayer LIZ;
    public static C873610Y8u LIZIZ;
    public static SearchMusicBulletPlayerHelper LIZJ;
    public static SearchChooseMusicViewHandler LIZLLL;

    public static void LIZIZ() {
        SearchChooseMusicPlayer searchChooseMusicPlayer = LIZ;
        if (searchChooseMusicPlayer != null) {
            searchChooseMusicPlayer.LIZJ();
            searchChooseMusicPlayer.LIZ().LJIIJ();
            MusicServiceController musicServiceControllerLIZ = searchChooseMusicPlayer.LIZ();
            C900990ZGc listener = searchChooseMusicPlayer.LJFF;
            musicServiceControllerLIZ.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            InterfaceC2194661Ao9 interfaceC2194661Ao9LJ = musicServiceControllerLIZ.LJ();
            if (interfaceC2194661Ao9LJ != null) {
                interfaceC2194661Ao9LJ.LJJJJZ(listener);
            }
        }
        LIZLLL = null;
        LIZJ = null;
        SearchChooseMusicPlayer searchChooseMusicPlayer2 = LIZ;
        if (searchChooseMusicPlayer2 != null) {
            searchChooseMusicPlayer2.LIZLLL = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.music.model.Music r6, boolean r7, java.lang.Long r8, X.InterfaceC2199161AvP r9) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZGN.LIZ(com.ss.android.ugc.aweme.music.model.Music, boolean, java.lang.Long, X.1AvP):boolean");
    }
}
