package X;

import X.AbstractC897200Z1n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPreventSuicide;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.WaterfallSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.search.feed.SearchBackToFeedManager;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z54, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z54<T extends AbstractC897200Z1n> extends BaseListPresenter<T> {
    public C0Z56 a;
    public C0Z53 b;

    public boolean LJJJLZIJ() {
        return false;
    }

    private void LJJLI() {
        K k = this.mView;
        if (k instanceof C0Z56) {
            ((C0Z56) k).RD();
            return;
        }
        C0Z56 c0z56 = this.a;
        if (c0z56 == null) {
            return;
        }
        c0z56.RD();
    }

    @Override // X.C2244551CmQ
    public void unBindModel() {
        T t2 = this.mModel;
        if (t2 != 0 && (t2 instanceof AbstractC897200Z1n)) {
            ((AbstractC897200Z1n) t2).LJIJJ();
        }
        super.unBindModel();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        ISearchBusinessModel iSearchBusinessModel;
        C0Z56 c0z56;
        GlobalDoodleConfig globalDoodleConfig;
        WaterfallSearchBackgroundConfig waterfallSearchBackgroundConfigLJIL;
        SearchNilInfo searchNilInfo;
        SearchPreventSuicide searchPreventSuicideLJIIJJI;
        final C0Z53 c0z53;
        final GlobalDoodleConfig globalDoodleConfig2;
        SearchPreventSuicide searchPreventSuicideLJIIJJI2;
        FragmentActivity activity;
        long jCurrentTimeMillis = System.currentTimeMillis();
        T t2 = this.mModel;
        if (t2 != 0) {
            if (((AbstractC1023460cdB) t2).getListQueryType() == 1 && (this.mView instanceof C0Z56)) {
                if (this.mModel.getData() instanceof SearchApiResult) {
                    ((C0Z56) this.mView).El((SearchApiResult) this.mModel.getData());
                } else if (this.mModel.getData() instanceof ISearchBusinessModel) {
                    ((C0Z56) this.mView).El((ISearchBusinessModel) this.mModel.getData());
                }
            }
            FilterOption filterOption = ((AbstractC897200Z1n) this.mModel).option;
            if (filterOption != null && C0Z5D.LIZ(filterOption) && !C2397761Imx.LIZIZ.hasViewHistoryPermission()) {
                ((AbstractC1023460cdB) this.mModel).getItems().clear();
            }
            String strLJJJJ = ((AbstractC897200Z1n) this.mModel).LJJJJ();
            Intrinsics.checkNotNullParameter(strLJJJJ, "<set-?>");
            C1176270gbe.LJIILL = strLJJJJ;
        }
        T t3 = this.mModel;
        SearchAdInfo searchAdInfoLJIJJ = null;
        if (t3 != 0 && (t3.getData() instanceof ISearchBusinessModel)) {
            iSearchBusinessModel = (ISearchBusinessModel) this.mModel.getData();
        } else {
            iSearchBusinessModel = null;
        }
        K k = this.mView;
        if (k instanceof C0Z56) {
            c0z56 = (C0Z56) k;
        } else {
            c0z56 = null;
        }
        if (iSearchBusinessModel != null) {
            globalDoodleConfig = iSearchBusinessModel.getGlobalDoodleConfig();
            waterfallSearchBackgroundConfigLJIL = iSearchBusinessModel.LJIL();
        } else {
            globalDoodleConfig = null;
            waterfallSearchBackgroundConfigLJIL = null;
        }
        if (c0z56 != null) {
            if (globalDoodleConfig != null) {
                c0z56.Zj(globalDoodleConfig);
            } else if (waterfallSearchBackgroundConfigLJIL != null) {
                c0z56.cA();
            }
            T t4 = this.mModel;
            if (t4 != 0) {
                ((AbstractC897200Z1n) t4).LJJIJIIJIL().el1();
                c0z56.xF();
            }
        }
        if (iSearchBusinessModel != null) {
            SearchBackgroundConfig searchBackgroundConfig = iSearchBusinessModel.getSearchBackgroundConfig();
            if (c0z56 != null && searchBackgroundConfig != null) {
                c0z56.Nc();
            }
        }
        if (!LJJJLZIJ()) {
            super.onSuccess();
        }
        T t5 = this.mModel;
        if (t5 instanceof C0LMX) {
            ((C0LMX) t5).getAwemeList();
        }
        T t6 = this.mModel;
        if (t6 == 0) {
            LJJLI();
            return;
        }
        if (((AbstractC1023460cdB) t6).getListQueryType() != 1) {
            LJJLI();
            return;
        }
        Object obj = this.a;
        if (obj != null && (obj instanceof Fragment) && (activity = ((Fragment) obj).getActivity()) != null) {
            C888640Ymp.LIZ(activity).c = ((AbstractC897200Z1n) this.mModel).LJJJJ();
            SearchBackToFeedManager.LIZ(((AbstractC897200Z1n) this.mModel).LJJJJ());
        }
        C0Z56 c0z562 = this.a;
        if (c0z562 != null) {
            LJJLIIIIJ(c0z562);
            this.a.E(((AbstractC897200Z1n) this.mModel).LJJIZ());
            this.a.u(LJJJLL(globalDoodleConfig));
            this.a.x();
            C0Z56 c0z563 = this.a;
            T t7 = this.mModel.mData;
            if (t7 == 0) {
                searchPreventSuicideLJIIJJI2 = null;
            } else {
                searchPreventSuicideLJIIJJI2 = ((ISearchBusinessModel) t7).LJIIJJI();
            }
            c0z563.Mi(searchPreventSuicideLJIIJJI2);
            C0Z56 c0z564 = this.a;
            T t8 = this.mModel.mData;
            if (t8 != 0) {
                searchAdInfoLJIJJ = ((ISearchBusinessModel) t8).LJIJJ();
            }
            c0z564.LLJJJIL(searchAdInfoLJIJJ);
            if (this.mModel.getData() instanceof SearchApiResult) {
                C0Z56 c0z565 = this.a;
                this.mModel.getData();
                c0z565.c9();
            }
            LJJLI();
        } else {
            K k2 = this.mView;
            if (k2 instanceof C0Z56) {
                LJJLIIIIJ((C0Z56) k2);
                ((C0Z56) this.mView).E(((AbstractC897200Z1n) this.mModel).LJJIZ());
                C0Z56 c0z566 = (C0Z56) this.mView;
                T t9 = this.mModel.mData;
                if (t9 == 0) {
                    searchNilInfo = null;
                } else {
                    searchNilInfo = ((ISearchBusinessModel) t9).getSearchNilInfo();
                }
                c0z566.E0(searchNilInfo);
                ((C0Z56) this.mView).u(LJJJLL(globalDoodleConfig));
                this.a.x();
                C0Z56 c0z567 = (C0Z56) this.mView;
                T t10 = this.mModel.mData;
                if (t10 == 0) {
                    searchPreventSuicideLJIIJJI = null;
                } else {
                    searchPreventSuicideLJIIJJI = ((ISearchBusinessModel) t10).LJIIJJI();
                }
                c0z567.Mi(searchPreventSuicideLJIIJJI);
                C0Z56 c0z568 = (C0Z56) this.mView;
                T t11 = this.mModel.mData;
                if (t11 != 0) {
                    searchAdInfoLJIJJ = ((ISearchBusinessModel) t11).LJIJJ();
                }
                c0z568.LLJJJIL(searchAdInfoLJIJJ);
                if (this.mModel.getData() instanceof SearchApiResult) {
                    C0Z56 c0z569 = (C0Z56) this.mView;
                    this.mModel.getData();
                    c0z569.c9();
                }
                LJJLI();
            }
        }
        T t12 = this.mModel;
        if (t12 != 0 && !((AbstractC1023460cdB) t12).isDataEmpty() && (c0z53 = this.b) != null && iSearchBusinessModel != null && (globalDoodleConfig2 = iSearchBusinessModel.getGlobalDoodleConfig()) != null && globalDoodleConfig2.getShowFeedbackEntrance()) {
            final int i = globalDoodleConfig2.showFeedBackEntranceType;
            C1196550h8M.a.LJIJJLI(i, c0z53.getLifecycleOwner(), c0z53.cx(), new InterfaceC970420bFd() { // from class: X.0Z6v
                @Override // X.InterfaceC970420bFd
                public final void LIZ(boolean z, String str, int i2, C970430bFe c970430bFe) {
                    if (z && str != null) {
                        C0Z53 c0z532 = c0z53;
                        int i3 = i;
                        String strCx = c0z532.cx();
                        String feedbackEntranceTitle = globalDoodleConfig2.getFeedbackEntranceTitle();
                        String feedbackEntranceSubtitle = globalDoodleConfig2.getFeedbackEntranceSubtitle();
                        GlobalDoodleConfig globalDoodleConfig3 = globalDoodleConfig2;
                        c0z532.K5(new FeelGoodEntranceParams(i3, str, strCx, i2, feedbackEntranceTitle, feedbackEntranceSubtitle, globalDoodleConfig3.feedbackParams, globalDoodleConfig3.feedbackEntranceShowTipsType, globalDoodleConfig3.feedbackEntranceShowTipsStartDelay, globalDoodleConfig3.feedbackEntranceShowTipsDuration, globalDoodleConfig3.feedbackEntranceIcon));
                    }
                }
            });
        }
        C0Z56 c0z5610 = this.a;
        if (c0z5610 == null) {
            K k3 = this.mView;
            if (!(k3 instanceof C0Z56) || (c0z5610 = (C0Z56) k3) == null) {
                return;
            }
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIIZZ(c0z5610.LJJ()).LJJI(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "presenter_on_success");
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJLIIL, reason: merged with bridge method [inline-methods] */
    public final void LJJ(C0XH9 c0xh9) {
        super.LJJ(c0xh9);
        if (c0xh9 instanceof C0Z56) {
            LJJLIIIJ((C0Z56) c0xh9);
        }
    }

    public void LJJLIIIJILLIZJL(String str) {
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        ((AbstractC897200Z1n) t2).LJJLIIJ(str);
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJZI, reason: merged with bridge method [inline-methods] */
    public void bindModel(T t2) {
        C0Z56 c0z56;
        super.bindModel(t2);
        T t3 = this.mModel;
        if (t3 != 0 && (c0z56 = this.a) != null) {
            ((AbstractC897200Z1n) t3).LJJLI(c0z56.p());
        }
    }

    public final void LJJLIIIJ(C0Z56 c0z56) {
        this.a = c0z56;
        T t2 = this.mModel;
        if (t2 != 0 && c0z56 != null) {
            ((AbstractC897200Z1n) t2).LJJLI(c0z56.p());
        }
    }

    private GuideSearchData LJJJLL(GlobalDoodleConfig globalDoodleConfig) {
        GuideSearchWordsV2 guideSearchWordsV2;
        GuideSearchData guideSearchData = new GuideSearchData();
        guideSearchData.LJII(((AbstractC897200Z1n) this.mModel).LJJIIZ());
        T t2 = this.mModel.mData;
        String strLJJLIIIJ = null;
        if (t2 == 0) {
            guideSearchWordsV2 = null;
        } else {
            guideSearchWordsV2 = ((ISearchBusinessModel) t2).getGuideSearchWordsV2();
        }
        guideSearchData.LJFF(guideSearchWordsV2);
        T t3 = this.mModel.mData;
        if (t3 != 0) {
            strLJJLIIIJ = ((ISearchBusinessModel) t3).LJJLIIIJ();
        }
        guideSearchData.LJIIIIZZ(strLJJLIIIJ);
        if (globalDoodleConfig != null) {
            guideSearchData.LJI(globalDoodleConfig.guildSearchConfig);
        }
        return guideSearchData;
    }

    private void LJJLIIIIJ(C0Z56 c0z56) {
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).getItems() != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(c0z56.LJJ());
            searchResultShowEventLJIIIIZZ.LIZLLL(((AbstractC1023460cdB) this.mModel).getItems().size());
            searchResultShowEventLJIIIIZZ.LJIIJJI(((AbstractC897200Z1n) this.mModel).LJJJ());
            searchResultShowEventLJIIIIZZ.LJJIJIL((InterfaceC1167540gNZ) this.mModel.getData());
            searchResultShowEventLJIIIIZZ.LJJJ();
        }
    }

    @Override // X.C2244551CmQ
    public boolean sendRequest(Object... objArr) {
        T t2 = this.mModel;
        if (t2 != 0) {
            C0Z56 c0z56 = this.a;
            if (c0z56 != null) {
                ((AbstractC897200Z1n) t2).LJJLIIIJLLLLLLLZ(c0z56.LJJ());
            }
            ((AbstractC897200Z1n) this.mModel).LJIJJ();
        }
        if (!super.sendRequest(objArr)) {
            return false;
        }
        if (this.a != null) {
            if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                C1182980gmT.LJIIIIZZ(this.a.LJJ()).LJIJJ();
                C0Z56 c0z562 = this.a;
                if (c0z562 instanceof C0Z53) {
                    ((C0Z53) c0z562).lt();
                }
            }
            C1170960gT5.LJ(((Integer) objArr[0]).intValue(), "result");
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        String strO2;
        C0Z56 c0z56 = this.a;
        if (c0z56 == null || !(c0z56 instanceof InterfaceC1176160gbT)) {
            strO2 = "";
        } else {
            strO2 = ((InterfaceC1176160gbT) c0z56).o2();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strO2);
        sb.append(" loadData: onFailed");
        C1181120gjT.LIZJ("SearchLog", StringBuilderCache.release(sb), exc);
        if (exc instanceof CancellationException) {
            LJJLI();
            return;
        }
        T t2 = this.mModel;
        if (t2 == 0) {
            LJJLI();
            return;
        }
        if (((AbstractC1023460cdB) t2).getListQueryType() == 1) {
            C1176270gbe.LJIILL = "";
        }
        C0Z56 c0z562 = this.a;
        if (c0z562 == null) {
            K k = this.mView;
            if (k instanceof C0Z56) {
                c0z562 = (C0Z56) k;
            }
        }
        if (c0z562 != null && ((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
            c0z562.El(null);
        }
        super.onFailed(exc);
        Map<String, Object> map = C442830HHy.LIZ;
        if (c0z562 != null) {
            c0z562.Zj(null);
            c0z562.xF();
            c0z562.Nc();
            c0z562.cA();
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(c0z562.LJJ());
            searchResultShowEventLJIIIIZZ.LJIJ();
            searchResultShowEventLJIIIIZZ.LJIILLIIL(exc);
            searchResultShowEventLJIIIIZZ.LJI();
            C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(c0z562.LJJ());
            c1184960gpfLIZIZ.LIZLLL();
            c1184960gpfLIZIZ.LIZ();
            C1170960gT5.LIZIZ("result", c0z562.LJJ().getSearchFrom(), exc);
        }
        LJJLI();
    }
}
