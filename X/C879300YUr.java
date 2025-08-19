package X;

import android.app.Activity;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.commercialize.search.ICommercializeFlowFeedCallback;
import com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C879300YUr implements ICommercialFlowFeedDepend {
    public static final C879300YUr LIZIZ = new C879300YUr();
    public final /* synthetic */ ICommercialFlowFeedDepend LIZ = CommercialFlowFeedDependImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final C0YGE LIZLLL(C1554520qRj params, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        return this.LIZ.LIZLLL(params, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJFF(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJFF(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJI(Activity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJI(activity, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final InterfaceC879330YUu LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean LJIIIIZZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIIIZZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIIIZ(Aweme aweme) {
        this.LIZ.LJIIIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean LJIIJ(Context context, Aweme aweme, ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback, String refer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(refer, "refer");
        return this.LIZ.LJIIJ(context, aweme, iCommercializeFlowFeedCallback, refer);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIIJJI(Context context, C1554520qRj params, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ.LJIIJJI(context, params, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean LJIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJIIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILIIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ.LJIILIIL(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILJJIL(AwemeRawAd rawAd, long j, Boolean bool, InterfaceC1565800qjv callback) {
        Intrinsics.checkNotNullParameter(rawAd, "rawAd");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJIILJJIL(rawAd, j, bool, callback);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILL(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJIILL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIILLIIL(Aweme aweme) {
        this.LIZ.LJIILLIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIIZILJ(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJIIZILJ(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final void LJIJ(Context context, Aweme aweme, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.LJIJ(context, aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final RecyclerView.Adapter LJIJI(Activity activity, List list, Function1 logShow, Function1 logClick) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(logShow, "logShow");
        Intrinsics.checkNotNullParameter(logClick, "logClick");
        return this.LIZ.LJIJI(activity, list, logShow, logClick);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean dismissAnchorLightWebPage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.dismissAnchorLightWebPage(activity);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.depend.ICommercialFlowFeedDepend
    public final boolean isAnchorLightWebPageShowing(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.isAnchorLightWebPageShowing(activity);
    }
}
