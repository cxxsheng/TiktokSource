package X;

import Y.AObjectS828S0100000_40;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService;
import com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Css, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248551Css implements IPadBusinessFeedService {
    public static final C2248551Css LIZIZ = new C2248551Css();
    public final /* synthetic */ IPadBusinessFeedService LIZ = PadBusinessFeedServiceImpl.LJIIZILJ();

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LIZ() {
        this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LIZIZ(Fragment feedRecommendFragment) {
        Intrinsics.checkNotNullParameter(feedRecommendFragment, "feedRecommendFragment");
        this.LIZ.LIZIZ(feedRecommendFragment);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final Object LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final QUIModule LIZLLL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        return this.LIZ.LIZLLL(rootView);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final QUIModule LJFF() {
        return this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJI(Context context, View view, Aweme aweme, Video video, int i, int i2, C1665370tKW c1665370tKW, OcrLocation ocrLocation, int i3, int i4, String str, AObjectS828S0100000_40 resizeViewFunc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resizeViewFunc, "resizeViewFunc");
        return this.LIZ.LJI(context, view, aweme, video, i, i2, c1665370tKW, ocrLocation, i3, i4, str, resizeViewFunc);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final Pair<Integer, Integer> LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LJIIIZ(int i) {
        this.LIZ.LJIIIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final int LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final void LJIIJJI(View view, Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        this.LIZ.LJIIJJI(view, configuration);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final Function4<Boolean, String, Object, Function4<? super String, ? super Boolean, ? super Boolean, ? super Integer, Unit>, Unit> LJIIL(int i) {
        return this.LIZ.LJIIL(i);
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final boolean LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.business.feed.IPadBusinessFeedService
    public final QUIModule LJIILLIIL(View mLandscapeEnterContainer, View mLeftAboveView, View mBarrageContainer) {
        Intrinsics.checkNotNullParameter(mLandscapeEnterContainer, "mLandscapeEnterContainer");
        Intrinsics.checkNotNullParameter(mLeftAboveView, "mLeftAboveView");
        Intrinsics.checkNotNullParameter(mBarrageContainer, "mBarrageContainer");
        return this.LIZ.LJIILLIIL(mLandscapeEnterContainer, mLeftAboveView, mBarrageContainer);
    }
}
