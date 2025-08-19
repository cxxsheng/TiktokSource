package X;

import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.t;
import com.ss.android.ugc.aweme.search.components.media.SearchAutoPlayScrollStateObserver;
import com.ss.android.ugc.aweme.search.mob.VideoPerformanceEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ybc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881690Ybc extends a0 {
    public int LJIIJJI;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final boolean LIZLLL() {
        boolean z = C222200mf.LIZ;
        return C222200mf.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final int LJIIIIZZ() {
        int i = C222000md.LIZ;
        return C222000md.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final ScrollStateObserver LJFF() {
        C868780Xvt c868780XvtLIZ;
        VideoPerformanceEvent videoPerformanceEvent;
        ScrollStateObserver scrollStateObserverLJI = LJI(false);
        if (scrollStateObserverLJI != null && (c868780XvtLIZ = C868320Xv9.LIZ(LJIIJJI())) != null && (videoPerformanceEvent = c868780XvtLIZ.a) != null) {
            videoPerformanceEvent.LJJIFFI = SystemClock.uptimeMillis();
        }
        return scrollStateObserverLJI;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final boolean LJIILIIL(ScrollStateObserver scrollStateObserver) {
        if (AnonymousClass0131.LIZ > 0 && (scrollStateObserver instanceof SearchAutoPlayScrollStateObserver)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.a0
    public final boolean LIZJ(int i, ScrollStateObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        long j = AnonymousClass0131.LIZ;
        if (j > 0 && (observer instanceof SearchAutoPlayScrollStateObserver)) {
            ((SearchAutoPlayScrollStateObserver) observer).LJJIIZ(i, j);
            return true;
        }
        return false;
    }

    public C881690Ybc(boolean z, AppBarLayout appBarLayout, RecyclerView recyclerView) {
        super(recyclerView, (t) null, (a0.c) null);
        if (z && appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0Ybl
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    C881690Ybc c881690Ybc = this.a;
                    int i2 = c881690Ybc.LJIIJJI - i;
                    c881690Ybc.LJIIJJI = i;
                    Intrinsics.checkNotNull(appBarLayout2);
                    if (!C881880Ybv.LIZ(appBarLayout2) && i2 > 0) {
                        this.a.LJIIZILJ(0, i2);
                    }
                }
            });
        }
    }
}
