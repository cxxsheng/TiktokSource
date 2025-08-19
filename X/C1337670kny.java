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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1337670kny implements InterfaceC1337680knz {
    public static final C1337670kny LIZIZ = new C1337670kny();
    public final /* synthetic */ InterfaceC1337680knz LIZ = C1337690ko0.LIZIZ.LIZJ();

    @Override // X.InterfaceC1337680knz
    public final void LIZ(Music music, MusicDetailFragmentData musicPageData, String str) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicPageData, "musicPageData");
        this.LIZ.LIZ(music, musicPageData, str);
    }

    @Override // X.InterfaceC1337680knz
    public final void LIZIZ(FragmentActivity context, MatchedSongStruct matchedSongStruct, MusicDetailFragmentData pageData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.LIZ.LIZIZ(context, matchedSongStruct, pageData);
    }

    @Override // X.InterfaceC1337680knz
    public final InterfaceC1668680tPr LIZJ(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LIZJ(feedParam, bundle);
    }

    @Override // X.InterfaceC1337680knz
    public final Fragment LIZLLL(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return this.LIZ.LIZLLL(bundle);
    }

    @Override // X.InterfaceC1337680knz
    public final boolean LJ(C0LMC panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        return this.LIZ.LJ(panel);
    }

    @Override // X.InterfaceC1337680knz
    public final InterfaceC545930LMm LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // X.InterfaceC1337680knz
    public final MusicAwemeList LJI(int i, String str) {
        return this.LIZ.LJI(i, str);
    }

    @Override // X.InterfaceC1337680knz
    public final void LJII(Context context, Music music, MusicDetailFragmentData pageData, EnterMiniMethod enterMiniMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(enterMiniMethod, "enterMiniMethod");
        this.LIZ.LJII(context, music, pageData, enterMiniMethod);
    }

    @Override // X.InterfaceC1337680knz
    public final MusicPerformanceResponse LJIIIIZZ(int i, String str, String str2, String cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        return this.LIZ.LJIIIIZZ(i, str, str2, cursor);
    }

    @Override // X.InterfaceC1337680knz
    public final void LJIIIZ(Activity activity, Fragment fragment, Music music, Aweme aweme, FeedParam feedParam, Bundle bundle, int i, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.LJIIIZ(activity, fragment, music, aweme, feedParam, bundle, i, str);
    }

    @Override // X.InterfaceC1337680knz
    public final OriginalMusicList LJIIJ(String str, String str2, String loadOptions) {
        Intrinsics.checkNotNullParameter(loadOptions, "loadOptions");
        return this.LIZ.LJIIJ(str, str2, loadOptions);
    }

    @Override // X.InterfaceC1337680knz
    public final void LJIIJJI(Music music, MusicDetailFragmentData musicPageData, String str) {
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(musicPageData, "musicPageData");
        this.LIZ.LJIIJJI(music, musicPageData, str);
    }

    @Override // X.InterfaceC1337680knz
    public final boolean LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIL(activity);
    }

    @Override // X.InterfaceC1337680knz
    public final void LJIILIIL(Aweme aweme) {
        this.LIZ.LJIILIIL(aweme);
    }

    @Override // X.InterfaceC1337680knz
    public final void LJIILJJIL(FragmentActivity context, Music music, GuideUseLunaScene oldUserScene, GuideUseLunaScene newUserScene, MusicDetailFragmentData pageData, C1345790l14 c1345790l14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(music, "music");
        Intrinsics.checkNotNullParameter(oldUserScene, "oldUserScene");
        Intrinsics.checkNotNullParameter(newUserScene, "newUserScene");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        this.LIZ.LJIILJJIL(context, music, oldUserScene, newUserScene, pageData, c1345790l14);
    }

    @Override // X.InterfaceC1337680knz
    public final InterfaceC1668680tPr LJIILL(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return this.LIZ.LJIILL(feedParam, bundle);
    }

    @Override // X.InterfaceC1337680knz
    public final IMusicRecordService getRecordService() {
        return this.LIZ.getRecordService();
    }
}
