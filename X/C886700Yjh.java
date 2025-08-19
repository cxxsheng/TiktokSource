package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Yjh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886700Yjh extends AbstractC886750Yjm {
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;

    @Override // X.InterfaceC887440Ykt
    public final String getViewTag() {
        return "card_popular_recommend_words";
    }

    @Override // X.AbstractC886750Yjm
    public final void LJIILIIL() {
        LJIIJ().hide();
    }

    @Override // X.AbstractC886750Yjm
    public final void LJIILLIIL() {
        LJIIJ().hide();
    }

    @Override // X.InterfaceC871420Y0j
    public final void hide() {
        LJIIJ().hide();
    }

    @Override // X.AbstractC886750Yjm
    public final InterfaceC886910Yk2 LJ() {
        return (InterfaceC886910Yk2) this.LJIIIZ.getValue();
    }

    @Override // X.AbstractC886750Yjm
    public final InterfaceC886490YjM LJFF() {
        return (InterfaceC886490YjM) this.LJIIJ.getValue();
    }

    @Override // X.AbstractC886750Yjm
    public final InterfaceC886480YjL LJI() {
        return (InterfaceC886480YjL) this.LJIIJJI.getValue();
    }

    @Override // X.AbstractC886750Yjm
    public final InterfaceC886880Yjz LJIIIZ() {
        return (InterfaceC886880Yjz) this.LJIIIIZZ.getValue();
    }

    @Override // X.AbstractC886750Yjm
    public final InterfaceC886860Yjx LJIIJ() {
        return (InterfaceC886860Yjx) this.LJII.getValue();
    }

    @Override // X.AbstractC886750Yjm
    public final View LJIILJJIL() {
        return LJIIJ().LJI();
    }

    @Override // X.InterfaceC871420Y0j
    public final boolean isShowing() {
        return LJIIJ().isShowing();
    }

    @Override // X.AbstractC886750Yjm
    public final void LJIIL() {
        LJIIJ().onAttach();
        LJIIIZ().onAttach();
        LJ().onAttach();
        LJFF().onAttach();
        ((InterfaceC886930Yk4) this.LJIIL.getValue()).onAttach();
    }

    @Override // X.AbstractC886750Yjm
    public final void LJIILL() {
        LJIIJ().onDetach();
        LJIIIZ().onDetach();
        LJ().onDetach();
        LJFF().onDetach();
        ((InterfaceC886930Yk4) this.LJIIL.getValue()).onDetach();
    }

    @Override // X.AbstractC886750Yjm
    public final void LIZJ(PopularRecommendData popularRecommendData) {
        Intrinsics.checkNotNullParameter(popularRecommendData, "popularRecommendData");
        if (SearchTool.LJIIJ()) {
            this.LJI.LIZ.LJ.setValue(new C886180Yir(LoadState.SUCCESS, popularRecommendData));
        } else {
            this.LJI.LIZ.LJ.postValue(new C886180Yir(LoadState.SUCCESS, popularRecommendData));
        }
    }

    public final FeedStructModel LJIJ(String str) {
        boolean z;
        List<FeedStructModel> listLJJLIIIIJ;
        int iIndexOf;
        BusinessDataItem businessDataItem;
        Object data;
        Data dataLIZIZ;
        PopularRecommendConfig popularRecommendConfig;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        C886710Yji c886710Yji = this.LJI;
        FeedStructModel feedStructModel = c886710Yji.LIZ.LIZLLL;
        if (feedStructModel == null || (listLJJLIIIIJ = c886710Yji.LJJLIIIIJ()) == null || (iIndexOf = listLJJLIIIIJ.indexOf(feedStructModel)) < 0) {
            return null;
        }
        int size = listLJJLIIIIJ.size();
        for (iIndexOf = listLJJLIIIIJ.indexOf(feedStructModel); iIndexOf < size; iIndexOf++) {
            FeedStructModel feedStructModel2 = (FeedStructModel) CollectionsKt___CollectionsKt.getOrNull(listLJJLIIIIJ, iIndexOf);
            if (feedStructModel2 == null || (businessDataItem = feedStructModel2.getBusinessDataItem()) == null || (data = businessDataItem.getData()) == null || (dataLIZIZ = C0YY4.LIZIZ(data)) == null || (popularRecommendConfig = dataLIZIZ.getPopularRecommendConfig()) == null || !Intrinsics.areEqual(popularRecommendConfig.getFusionCardId(), str)) {
                return null;
            }
            if (popularRecommendConfig.isLastFusionCard()) {
                return feedStructModel2;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007d, code lost:
    
        r1 = r1.getTag(com.ss.android.ugc.aweme.R.id.xgr);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0086, code lost:
    
        if ((r1 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0088, code lost:
    
        r1 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        if (r1 == null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008c, code lost:
    
        r1 = r1.LJJZ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0092, code lost:
    
        if ((r1 instanceof X.C886700Yjh) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0094, code lost:
    
        r1 = (X.AbstractC886750Yjm) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0096, code lost:
    
        if (r1 == null) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4, r1.LJI.LIZ.LIZLLL) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a4, code lost:
    
        r0 = r1.LJI;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a6, code lost:
    
        if (r0 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ac, code lost:
    
        if (r0.isAttached() != true) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ae, code lost:
    
        r1.LIZJ(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        return;
     */
    @Override // X.AbstractC886750Yjm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData r9) {
        /*
            r8 = this;
            java.lang.String r0 = "popularRecommendData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData r1 = r9.LIZ()
            boolean r0 = r1.LJIJ()
            if (r0 == 0) goto Lbf
            java.lang.String r1 = r1.LJIIIZ()
            X.0Yji r0 = r8.LJI
            java.lang.String r0 = r0.LJJLIIIJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L31
            X.0Yji r0 = r8.LJI
            com.ss.android.ugc.aweme.discover.model.PopularRecommendConfig r0 = r0.getConfig()
            if (r0 == 0) goto L31
            boolean r0 = r0.isLastFusionCard()
            if (r0 == 0) goto L31
            r8.LIZJ(r9)
        L30:
            return
        L31:
            com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData r0 = r9.LIZ()
            java.lang.String r0 = r0.LJIIIZ()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r4 = r8.LJIJ(r0)
            if (r4 == 0) goto L30
            X.0Yji r0 = r8.LJI
            X.0Ykm r0 = r0.getParentView()
            android.view.ViewParent r6 = r0.getParent()
            boolean r0 = r6 instanceof android.view.ViewGroup
            if (r0 == 0) goto Lb5
            android.view.ViewGroup r6 = (android.view.ViewGroup) r6
            r3 = 1
            if (r6 == 0) goto Lb5
            int r5 = r6.getChildCount()
            r2 = 0
        L57:
            if (r2 >= r5) goto Lb5
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(r6, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r7 = 0
        L66:
            boolean r0 = r1 instanceof X.C887370Ykm
            if (r0 != 0) goto L7d
            android.view.ViewParent r1 = r1.getParent()
            int r7 = r7 + 1
            if (r1 == 0) goto Lb5
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto Lb5
            r0 = 100
            if (r7 > r0) goto Lb5
            android.view.View r1 = (android.view.View) r1
            goto L66
        L7d:
            r0 = 2131401086(0x7f0a997e, float:1.8423044E38)
            java.lang.Object r1 = r1.getTag(r0)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
            if (r0 == 0) goto Lb5
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard r1 = (com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard) r1
            if (r1 == 0) goto Lb5
            X.0Y0j r1 = r1.LJJZ()
            boolean r0 = r1 instanceof X.C886700Yjh
            if (r0 == 0) goto Lb5
            X.0Yjm r1 = (X.AbstractC886750Yjm) r1
            if (r1 == 0) goto Lb5
            X.0Yji r0 = r1.LJI
            X.0Yjm r0 = r0.LIZ
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lb2
            X.0Yji r0 = r1.LJI
            if (r0 == 0) goto Lb5
            boolean r0 = r0.isAttached()
            if (r0 != r3) goto Lb5
            r1.LIZJ(r9)
            return
        Lb2:
            int r2 = r2 + 1
            goto L57
        Lb5:
            com.ss.android.ugc.aweme.search.model.card.ISearchData r0 = X.C0YY4.LIZJ(r4)
            if (r0 == 0) goto L30
            r0.setPopularRecommendData(r9)
            return
        Lbf:
            r8.LIZJ(r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C886700Yjh.LJIIJJI(com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData):void");
    }

    @Override // X.AbstractC886750Yjm, X.InterfaceC871420Y0j
    public void onEvent(PopularRecommendEvent event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIIIZ().onEvent(event, jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C886700Yjh(C0ZHL moduleContext, SearchCommonCard mixBaseCardAbility) {
        super(moduleContext, mixBaseCardAbility);
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        Intrinsics.checkNotNullParameter(mixBaseCardAbility, "mixBaseCardAbility");
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS546S0200000_21(this, mixBaseCardAbility, 57));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 604));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 601));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 602));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 603));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 600));
    }

    @Override // X.InterfaceC887440Ykt
    public final boolean LJII(Object data, int i, FeedStructModel feedStructModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(feedStructModel, "feedStructModel");
        LJFF().LIZLLL();
        return true;
    }
}
