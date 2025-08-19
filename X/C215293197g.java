package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.197g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215293197g implements ICommercializeFeedService {
    public static final C215293197g LIZIZ = new C215293197g();
    public final /* synthetic */ ICommercializeFeedService LIZ = CommercializeFeedServiceImpl.LJJJJZI();

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LIZ(C1663620tHh groupPresenter, C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(groupPresenter, "groupPresenter");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.LIZ.LIZ(groupPresenter, vhContext);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LIZIZ(boolean z) {
        this.LIZ.LIZIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC19913312oy LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293380jeX LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJ(AwemeRawAd awemeRawAd) {
        this.LIZ.LJ(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJFF(Context context, FeedItemList feedItemList) {
        this.LIZ.LJFF(context, feedItemList);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC951870ali LJI(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJI(viewStub, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJII(Context context) {
        this.LIZ.LJII(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C09AI LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20013713Ci LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C0LN9 LJIIJ(Fragment fragment, FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return this.LIZ.LJIIJ(fragment, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJIIJJI(Context context, Aweme aweme, int i, C195J c195j) {
        this.LIZ.LJIIJJI(context, aweme, i, c195j);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJIIL(Aweme aweme) {
        return this.LIZ.LJIIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC215167192k LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C193T LJIILJJIL(Context context, LinearLayout introContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(introContainer, "introContainer");
        return this.LIZ.LJIILJJIL(context, introContainer);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1570150qqw LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C197U LJIILLIIL() {
        return this.LIZ.LJIILLIIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1572460quf LJIIZILJ() {
        return this.LIZ.LJIIZILJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC951840alf LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC930380aD3 LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC951890alk LJIJJ(ViewStub viewStub, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIJJ(viewStub, context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C09DQ LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1271790j5i LJIL() {
        return this.LIZ.LJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final AwemeAdStatus LJJ(int i, int i2, String str) {
        return this.LIZ.LJJ(i, i2, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC2205381BCz LJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJJI(context);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C13E0 LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final IMannorDownloadHandler LJJII(IJsAppDownloadManager jsDownloadManager) {
        Intrinsics.checkNotNullParameter(jsDownloadManager, "jsDownloadManager");
        return this.LIZ.LJJII(jsDownloadManager);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC2205301BCr LJJIII() {
        return this.LIZ.LJJIII();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293300jeP LJJIIJ() {
        return this.LIZ.LJJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJIIJZLJL(AwemeRawAd awemeRawAd) {
        return this.LIZ.LJJIIJZLJL(awemeRawAd);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1561150qcQ LJJIIZ(C1561420qcr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return this.LIZ.LJJIIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJIIZI(Context context, Aweme aweme) {
        this.LIZ.LJJIIZI(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJIJ(C21417318ky c21417318ky) {
        return this.LIZ.LJJIJ(c21417318ky);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20021313Fg<Aweme> LJJIJIIJI() {
        return this.LIZ.LJJIJIIJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20022313Fq LJJIJIIJIL() {
        return this.LIZ.LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final JSONObject LJJIJIL(Aweme aweme) {
        return this.LIZ.LJJIJIL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJIJL(Context context, Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJJIJL(context, aweme, i);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1183840gnr LJJIJLIJ() {
        return this.LIZ.LJJIJLIJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1232480i4J LJJIL() {
        return this.LIZ.LJJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293360jeV LJJIZ() {
        return this.LIZ.LJJIZ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final C13HQ LJJJ() {
        return this.LIZ.LJJJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1293500jej LJJJI() {
        return this.LIZ.LJJJI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC976940bQ9 LJJJIL() {
        return this.LIZ.LJJJIL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJJJ(AwemeRawAd awemeRawAd, ViewGroup viewGroup, Context context, AnonymousClass1930 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJJJJ(awemeRawAd, viewGroup, context, callback);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJJJI(boolean z) {
        this.LIZ.LJJJJI(z);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1072330du0 LJJJJIZL() {
        return this.LIZ.LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final void LJJJJJ(Aweme aweme, ViewGroup viewGroup, Context context, String str) {
        this.LIZ.LJJJJJ(aweme, viewGroup, context, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1259470ilq LJJJJJL() {
        return this.LIZ.LJJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC20022213Fp LJJJJL() {
        return this.LIZ.LJJJJL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJJJLI() {
        return this.LIZ.LJJJJLI();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final boolean LJJJJLL(Aweme aweme, String str) {
        return this.LIZ.LJJJJLL(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService
    public final InterfaceC1259800imN LJJJJZ() {
        return this.LIZ.LJJJJZ();
    }
}
