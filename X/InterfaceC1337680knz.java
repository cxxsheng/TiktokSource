package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse;
import com.ss.android.ugc.aweme.music.model.OriginalMusicList;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.service.IMusicRecordService;

/* renamed from: X.0knz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1337680knz {
    void LIZ(Music music, MusicDetailFragmentData musicDetailFragmentData, String str);

    void LIZIZ(FragmentActivity fragmentActivity, MatchedSongStruct matchedSongStruct, MusicDetailFragmentData musicDetailFragmentData);

    InterfaceC1668680tPr LIZJ(FeedParam feedParam, Bundle bundle);

    Fragment LIZLLL(Bundle bundle);

    boolean LJ(C0LMC c0lmc);

    InterfaceC545930LMm LJFF();

    MusicAwemeList LJI(int i, String str);

    void LJII(Context context, Music music, MusicDetailFragmentData musicDetailFragmentData, EnterMiniMethod enterMiniMethod);

    MusicPerformanceResponse LJIIIIZZ(int i, String str, String str2, String str3);

    void LJIIIZ(Activity activity, Fragment fragment, Music music, Aweme aweme, FeedParam feedParam, Bundle bundle, int i, String str);

    OriginalMusicList LJIIJ(String str, String str2, String str3);

    void LJIIJJI(Music music, MusicDetailFragmentData musicDetailFragmentData, String str);

    boolean LJIIL(Activity activity);

    void LJIILIIL(Aweme aweme);

    void LJIILJJIL(FragmentActivity fragmentActivity, Music music, GuideUseLunaScene guideUseLunaScene, GuideUseLunaScene guideUseLunaScene2, MusicDetailFragmentData musicDetailFragmentData, C1345790l14 c1345790l14);

    InterfaceC1668680tPr LJIILL(FeedParam feedParam, Bundle bundle);

    IMusicRecordService getRecordService();
}
