package X;

import X.C1D95;
import X.C1D9I;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter;
import com.ss.android.ugc.aweme.im.quickshare.data.IFeedGuideShareDataFetcher;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D95, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1D95 implements C1D9D {
    public final String LIZ;
    public final C1849340y7F LIZIZ;
    public C1D9I LIZJ;

    @Override // X.C1D9D
    public void LIZ() {
    }

    @Override // X.C1D9D
    public boolean LJ() {
        return false;
    }

    public Map<String, String> LJII(Aweme aweme) {
        return null;
    }

    @Override // X.C1D9D
    public void reset() {
    }

    public IFeedGuideShareDataFetcher LJI() {
        return this.LIZIZ;
    }

    public final VideoItemParams LJIIIIZZ() {
        C1D9I c1d9i = this.LIZJ;
        if (c1d9i != null) {
            return c1d9i.getVideoItemParams();
        }
        return null;
    }

    public C1D95() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.LIZ = simpleName;
        this.LIZIZ = new C1849340y7F();
    }

    @Override // X.C1D9D
    public void LJFF() {
        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": onEnterPage");
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        if (LJIIJ()) {
            LJIIIZ(this, "enter_page", Boolean.FALSE, null, 8);
        }
    }

    public final boolean LJIIJ() {
        String aid;
        Aweme aweme;
        String str = this.LIZ;
        VideoItemParams videoItemParamsLJIIIIZZ = LJIIIIZZ();
        if (videoItemParamsLJIIIIZZ != null && (aweme = videoItemParamsLJIIIIZZ.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        String strLIZ = C1849430y7O.LIZ(str, aid);
        boolean zLIZ = C2248961CtX.LIZ(strLIZ);
        IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(": shouldShowAfterUnbind: ");
        sb.append(strLIZ);
        sb.append('=');
        sb.append(zLIZ);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        return zLIZ;
    }

    @Override // X.C1D9D
    public boolean LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    @Override // X.C1D9D
    public final void LIZLLL(FeedGuideShareBtnBizPresenter btnShower) {
        Intrinsics.checkNotNullParameter(btnShower, "btnShower");
        this.LIZJ = btnShower;
    }

    @Override // X.C1D9D
    public void LIZIZ(QContext qContext, Fragment fragment, FeedItemFragmentVM feedItemViewModel) {
        Intrinsics.checkNotNullParameter(qContext, "qContext");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(feedItemViewModel, "feedItemViewModel");
    }

    public static void LJIIIZ(final C1D95 c1d95, final String source, Boolean bool, Function0 function0, int i) {
        final boolean z;
        boolean zLIZJ;
        final Function0 function02 = function0;
        Boolean boolValueOf = null;
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            function02 = null;
        }
        c1d95.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        final VideoItemParams videoItemParamsLJIIIIZZ = c1d95.LJIIIIZZ();
        if (videoItemParamsLJIIIIZZ != null) {
            C1D9I c1d9i = c1d95.LIZJ;
            if (c1d9i != null) {
                String str = c1d95.LIZ;
                if (bool != null) {
                    zLIZJ = bool.booleanValue();
                } else {
                    zLIZJ = c1d95.LIZJ(videoItemParamsLJIIIIZZ);
                }
                boolValueOf = Boolean.valueOf(c1d9i.LJIILJJIL(str, zLIZJ));
            }
            if (C098S.LIZIZ(boolValueOf) && c1d95.shouldShow(videoItemParamsLJIIIIZZ)) {
                final Aweme aweme = videoItemParamsLJIIIIZZ.getAweme();
                IFeedGuideShareDataFetcher iFeedGuideShareDataFetcherLJI = c1d95.LJI();
                if (iFeedGuideShareDataFetcherLJI != null) {
                    iFeedGuideShareDataFetcherLJI.LIZIZ(aweme, new Function1<List<? extends FastShareTarget>, Unit>() { // from class: com.ss.android.ugc.aweme.im.quickshare.logic.BaseFeedGuideShareLogic$prepareShow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends FastShareTarget> list) {
                            String aid;
                            Aweme aweme2;
                            List<? extends FastShareTarget> data = list;
                            Intrinsics.checkNotNullParameter(data, "data");
                            if (data.isEmpty()) {
                                Object obj = FeedImShareGuideStatistics.LIZ;
                                VideoItemParams videoItemParams = videoItemParamsLJIIIIZZ;
                                if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                                    aid = aweme2.getAid();
                                } else {
                                    aid = null;
                                }
                                FeedImShareGuideStatistics.LIZ("empty_share", aid, null, null, null, c1d95.getClass().getSimpleName(), 24);
                            } else {
                                C1D95 c1d952 = c1d95;
                                C1D9I c1d9i2 = c1d952.LIZJ;
                                if (c1d9i2 != null) {
                                    boolean z2 = z;
                                    String str2 = c1d952.LIZ;
                                    String str3 = source;
                                    Map<String, String> mapLJII = c1d952.LJII(aweme);
                                    ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(function02, (Function0<Unit>) 204);
                                    AFLambdaS346S0000000_48.get$arr$(236);
                                    c1d9i2.LJLJL(data, z2, str2, str3, mapLJII, aLambdaS879S0100000_48);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, AFLambdaS383S0000000_25.get$arr$(411));
                }
            }
        }
    }
}
