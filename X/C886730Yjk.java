package X;

import Y.AObserverS251S0100000_21;
import android.view.View;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendResponseData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendShowStatus;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.holder.RecommendDoubleCardEventHelper;
import com.ss.android.ugc.aweme.search.model.card.ISearchData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yjk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886730Yjk implements InterfaceC886860Yjx {
    public final InterfaceC886530YjQ LIZ;
    public View LIZIZ;
    public PopularRecommendData LIZJ;
    public String LIZLLL;
    public final RecommendDoubleCardEventHelper LJ;
    public final C886770Yjo LJFF;
    public final C886830Yju LJI;
    public final AObserverS251S0100000_21 LJII;
    public final C886780Yjp LJIIIIZZ;

    @Override // X.InterfaceC886860Yjx
    public final boolean LIZ() {
        return LJII().LIZJ();
    }

    @Override // X.InterfaceC886860Yjx
    public final void hide() {
        View view = this.LIZIZ;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC886860Yjx
    public final boolean isShowing() {
        return LJII().LIZ();
    }

    @Override // X.InterfaceC886930Yk4
    public final void onDetach() {
        this.LIZ.LJJLIIIJJI().removeObserver(this.LJII);
    }

    @Override // X.InterfaceC886860Yjx
    public final View LJI() {
        View view = new View(this.LIZ.getContext());
        view.setVisibility(8);
        this.LIZIZ = view;
        return view;
    }

    @Override // X.InterfaceC886930Yk4
    public final void onAttach() {
        this.LIZ.LJJLIIIJJI().observe(this.LIZ.getFragment(), this.LJII);
    }

    public final PopularRecommendShowStatus LJII() {
        PopularRecommendShowStatus popularRecommendShowStatus;
        ISearchData iSearchDataLIZJ = C0YY4.LIZJ(this.LIZ.LJJJJI());
        if (iSearchDataLIZJ == null || (popularRecommendShowStatus = iSearchDataLIZJ.getPopularRecommendShowStatus()) == null) {
            popularRecommendShowStatus = new PopularRecommendShowStatus(false, false);
            ISearchData iSearchDataLIZJ2 = C0YY4.LIZJ(this.LIZ.LJJJJI());
            if (iSearchDataLIZJ2 != null) {
                iSearchDataLIZJ2.setPopularRecommendShowStatus(popularRecommendShowStatus);
            }
        }
        return popularRecommendShowStatus;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Yjp] */
    public C886730Yjk(C886710Yji cardContext) {
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        this.LIZ = cardContext;
        this.LJ = new RecommendDoubleCardEventHelper(cardContext.getContext(), cardContext.LIZIZ());
        this.LJFF = new C886770Yjo();
        this.LJI = new C886830Yju(cardContext);
        this.LJII = new AObserverS251S0100000_21(this, 20);
        this.LJIIIIZZ = new InterfaceC886810Yjs() { // from class: X.0Yjp
            @Override // X.InterfaceC886810Yjs
            public final List<Word> LIZ() {
                return this.LIZ.LJFF.LIZLLL;
            }

            @Override // X.InterfaceC886810Yjs
            public final RecomWordData LIZIZ() {
                return this.LIZ.LJFF.LIZIZ;
            }

            @Override // X.InterfaceC886810Yjs
            public final List<Word> LIZJ() {
                return this.LIZ.LJFF.LJ;
            }

            @Override // X.InterfaceC886810Yjs
            public final boolean LIZLLL() {
                return this.LIZ.LJFF.LIZJ;
            }

            @Override // X.InterfaceC886810Yjs
            public final PopularRecommendData getPopularRecommendData() {
                return this.LIZ.LIZJ;
            }
        };
    }

    public final void LJIIIIZZ(PopularRecommendData popularRecommendData, String str) {
        List<Word> listLIZLLL;
        Integer numValueOf;
        TypeWords typeWordsLIZJ;
        List<Word> listLIZLLL2;
        TypeWords typeWordsLIZJ2;
        PopularRecommendRequestData popularRecommendRequestDataLIZ = popularRecommendData.LIZ();
        PopularRecommendResponseData popularRecommendResponseDataLIZIZ = popularRecommendData.LIZIZ();
        String strLIZIZ = null;
        if (popularRecommendResponseDataLIZIZ != null && (typeWordsLIZJ2 = popularRecommendResponseDataLIZIZ.LIZJ()) != null) {
            listLIZLLL = typeWordsLIZJ2.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        String strLIZJ = C886190Yis.LIZJ(listLIZLLL);
        PopularRecommendResponseData popularRecommendResponseDataLIZIZ2 = popularRecommendData.LIZIZ();
        if (popularRecommendResponseDataLIZIZ2 != null && (typeWordsLIZJ = popularRecommendResponseDataLIZIZ2.LIZJ()) != null && (listLIZLLL2 = typeWordsLIZJ.LIZLLL()) != null) {
            numValueOf = Integer.valueOf(listLIZLLL2.size());
        } else {
            numValueOf = null;
        }
        String strValueOf = String.valueOf(numValueOf);
        PopularRecommendResponseData popularRecommendResponseDataLIZIZ3 = popularRecommendData.LIZIZ();
        if (popularRecommendResponseDataLIZIZ3 != null) {
            strLIZIZ = popularRecommendResponseDataLIZIZ3.LIZIZ();
        }
        InterfaceC886490YjM interfaceC886490YjMLJJJJL = this.LIZ.LJJJJL();
        Intrinsics.checkNotNull(interfaceC886490YjMLJJJJL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.stagger.module.DoublePopularRecommendInterceptor");
        ((C886560YjT) interfaceC886490YjMLJJJJL).LJIIIZ(popularRecommendRequestDataLIZ, str, strLIZJ, strValueOf, strLIZIZ);
    }
}
