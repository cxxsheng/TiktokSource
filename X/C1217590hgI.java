package X;

import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import com.ss.android.ugc.aweme.discover.ui.episode.ui.SelectEpisodesContainerFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217590hgI {
    public static SelectEpisodesContainerFragment LIZ(int i, InterfaceC1217560hgF cardListener, InterfaceC1217630hgM interfaceC1217630hgM, boolean z, boolean z2, int i2, String albumId, boolean z3, boolean z4, int i3, EpisodeData episodeData, int i4, int i5, String alasrc, boolean z5) {
        int i6;
        Intrinsics.checkNotNullParameter(cardListener, "cardListener");
        Intrinsics.checkNotNullParameter(albumId, "albumId");
        Intrinsics.checkNotNullParameter(alasrc, "alasrc");
        SelectEpisodesContainerFragment selectEpisodesContainerFragment = new SelectEpisodesContainerFragment();
        selectEpisodesContainerFragment.f9498t = cardListener;
        selectEpisodesContainerFragment.u = interfaceC1217630hgM;
        selectEpisodesContainerFragment.g = albumId;
        selectEpisodesContainerFragment.h = i2;
        selectEpisodesContainerFragment.v = i;
        selectEpisodesContainerFragment.B = z4;
        selectEpisodesContainerFragment.j = i3;
        selectEpisodesContainerFragment.k = i5;
        selectEpisodesContainerFragment.f3083m = z3;
        selectEpisodesContainerFragment.l = i4;
        selectEpisodesContainerFragment.n = alasrc;
        selectEpisodesContainerFragment.o = z5;
        if (z4) {
            i6 = 50;
        } else {
            i6 = 12;
        }
        SelectEpisodesContainerFragment.D = i6;
        return selectEpisodesContainerFragment;
    }
}
