package X;

import android.view.View;
import com.bytedance.android.live.profit.scoreboard.ScoreboardBannerView;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21211017sn {
    public final View LIZ;
    public final ScoreboardBannerView LIZIZ;
    public final InterfaceC21211717su LIZJ;
    public final View LIZLLL;
    public final C21211317sq<C21210917sm> LJ;
    public final CompositeDisposable LJFF;

    public C21211017sn(View root, ScoreboardBannerView bannerView, C21210817sl bannerInterface, View regionA, C21211317sq regionManager) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(bannerView, "bannerView");
        Intrinsics.checkNotNullParameter(bannerInterface, "bannerInterface");
        Intrinsics.checkNotNullParameter(regionA, "regionA");
        Intrinsics.checkNotNullParameter(regionManager, "regionManager");
        this.LIZ = root;
        this.LIZIZ = bannerView;
        this.LIZJ = bannerInterface;
        this.LIZLLL = regionA;
        this.LJ = regionManager;
        this.LJFF = new CompositeDisposable();
    }
}
