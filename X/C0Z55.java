package X;

import X.AbstractC897210Z1o;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsV2;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchApiResult;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.SearchPreventSuicide;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.WaterfallSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.card.GuideSearchData;
import com.ss.android.ugc.aweme.search.feed.SearchBackToFeedManager;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z55, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z55<T extends AbstractC897210Z1o> extends BaseListPresenter<T> {
    public C0Z56 a;
    public C0Z53 b;

    public void LJJLI(ISearchBusinessModel iSearchBusinessModel, C0Z53 c0z53) {
        throw null;
    }

    public boolean LJJLIIIJLJLI() {
        throw null;
    }

    public final void LJJJLZIJ() {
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
    public final void unBindModel() {
        AbstractC897210Z1o abstractC897210Z1o;
        InterfaceC897260Z1t interfaceC897260Z1t;
        T t2 = this.mModel;
        if (t2 != 0 && (t2 instanceof AbstractC897210Z1o) && (interfaceC897260Z1t = (abstractC897210Z1o = (AbstractC897210Z1o) t2).c) != null) {
            Intrinsics.checkNotNull(interfaceC897260Z1t);
            interfaceC897260Z1t.cancel();
            if (abstractC897210Z1o.isLoading()) {
                abstractC897210Z1o.mIsLoading = false;
            }
        }
        super.unBindModel();
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        ISearchBusinessModel iSearchBusinessModel;
        C0Z56 c0z56;
        GlobalDoodleConfig globalDoodleConfig;
        WaterfallSearchBackgroundConfig waterfallSearchBackgroundConfigLJIL;
        QueryCorrectInfo queryCorrectInfo;
        SearchNilInfo searchNilInfo;
        SearchPreventSuicide searchPreventSuicideLJIIJJI;
        QueryCorrectInfo queryCorrectInfo2;
        SearchPreventSuicide searchPreventSuicideLJIIJJI2;
        FragmentActivity activity;
        Object obj;
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        T t2 = this.mModel;
        if (t2 != 0) {
            if (((AbstractC1023460cdB) t2).getListQueryType() == 1 && (this.mView instanceof C0Z56)) {
                if (this.mModel.getData() instanceof ISearchBusinessModel) {
                    ((C0Z56) this.mView).El((ISearchBusinessModel) this.mModel.getData());
                }
                C0Z5B c0z5bLIZ = C0Z5C.LIZ();
                if (c0z5bLIZ != null && (obj = this.a) != null && (obj instanceof Fragment)) {
                    if (((Fragment) obj).isAdded()) {
                        i = 0;
                    } else {
                        i = 2;
                    }
                    c0z5bLIZ.LIZLLL = i;
                    c0z5bLIZ.LJ = ((AbstractC897210Z1o) this.mModel).LJJI();
                }
            }
            this.mModel.getClass();
            String strLJJI = ((AbstractC897210Z1o) this.mModel).LJJI();
            Intrinsics.checkNotNullParameter(strLJJI, "<set-?>");
            C1176270gbe.LJIILL = strLJJI;
            if (C893630Yus.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("request onSuccess searchId = ");
                sb.append(((AbstractC897210Z1o) this.mModel).LJJI());
                C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb));
            }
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
                ((AbstractC897210Z1o) t4).a.getClass();
                c0z56.xF();
            }
        }
        if (iSearchBusinessModel != null) {
            SearchBackgroundConfig searchBackgroundConfig = iSearchBusinessModel.getSearchBackgroundConfig();
            if (c0z56 != null && searchBackgroundConfig != null) {
                c0z56.Nc();
            }
        }
        super.onSuccess();
        T t5 = this.mModel;
        if (t5 instanceof C0LMX) {
            ((C0LMX) t5).getAwemeList();
        }
        T t6 = this.mModel;
        if (t6 == 0) {
            LJJJLZIJ();
            return;
        }
        if (((AbstractC1023460cdB) t6).getListQueryType() != 1) {
            LJJJLZIJ();
            return;
        }
        Object obj2 = this.a;
        if (obj2 != null && (obj2 instanceof Fragment) && (activity = ((Fragment) obj2).getActivity()) != null) {
            C888640Ymp.LIZ(activity).c = ((AbstractC897210Z1o) this.mModel).LJJI();
            SearchBackToFeedManager.LIZ(((AbstractC897210Z1o) this.mModel).LJJI());
        }
        C0Z56 c0z562 = this.a;
        if (c0z562 != null) {
            LJJLIIIIJ(c0z562);
            C0Z56 c0z563 = this.a;
            T t7 = this.mModel.mData;
            if (t7 == 0) {
                queryCorrectInfo2 = null;
            } else {
                queryCorrectInfo2 = ((ISearchBusinessModel) t7).getQueryCorrectInfo();
            }
            c0z563.E(queryCorrectInfo2);
            this.a.u(LJJJLL(globalDoodleConfig));
            this.a.x();
            C0Z56 c0z564 = this.a;
            T t8 = this.mModel.mData;
            if (t8 == 0) {
                searchPreventSuicideLJIIJJI2 = null;
            } else {
                searchPreventSuicideLJIIJJI2 = ((ISearchBusinessModel) t8).LJIIJJI();
            }
            c0z564.Mi(searchPreventSuicideLJIIJJI2);
            C0Z56 c0z565 = this.a;
            T t9 = this.mModel.mData;
            if (t9 != 0) {
                searchAdInfoLJIJJ = ((ISearchBusinessModel) t9).LJIJJ();
            }
            c0z565.LLJJJIL(searchAdInfoLJIJJ);
            if (this.mModel.getData() instanceof SearchApiResult) {
                C0Z56 c0z566 = this.a;
                this.mModel.getData();
                c0z566.c9();
            }
            LJJJLZIJ();
        } else {
            K k2 = this.mView;
            if (k2 instanceof C0Z56) {
                LJJLIIIIJ((C0Z56) k2);
                C0Z56 c0z567 = (C0Z56) this.mView;
                T t10 = this.mModel.mData;
                if (t10 == 0) {
                    queryCorrectInfo = null;
                } else {
                    queryCorrectInfo = ((ISearchBusinessModel) t10).getQueryCorrectInfo();
                }
                c0z567.E(queryCorrectInfo);
                C0Z56 c0z568 = (C0Z56) this.mView;
                T t11 = this.mModel.mData;
                if (t11 == 0) {
                    searchNilInfo = null;
                } else {
                    searchNilInfo = ((ISearchBusinessModel) t11).getSearchNilInfo();
                }
                c0z568.E0(searchNilInfo);
                ((C0Z56) this.mView).u(LJJJLL(globalDoodleConfig));
                this.a.x();
                C0Z56 c0z569 = (C0Z56) this.mView;
                T t12 = this.mModel.mData;
                if (t12 == 0) {
                    searchPreventSuicideLJIIJJI = null;
                } else {
                    searchPreventSuicideLJIIJJI = ((ISearchBusinessModel) t12).LJIIJJI();
                }
                c0z569.Mi(searchPreventSuicideLJIIJJI);
                C0Z56 c0z5610 = (C0Z56) this.mView;
                T t13 = this.mModel.mData;
                if (t13 != 0) {
                    searchAdInfoLJIJJ = ((ISearchBusinessModel) t13).LJIJJ();
                }
                c0z5610.LLJJJIL(searchAdInfoLJIJJ);
                if (this.mModel.getData() instanceof SearchApiResult) {
                    C0Z56 c0z5611 = (C0Z56) this.mView;
                    this.mModel.getData();
                    c0z5611.c9();
                }
                LJJJLZIJ();
            }
        }
        T t14 = this.mModel;
        if (t14 != 0 && !((AbstractC1023460cdB) t14).isDataEmpty()) {
            LJJLI(iSearchBusinessModel, this.b);
        }
        C0Z56 c0z5612 = this.a;
        if (c0z5612 == null) {
            K k3 = this.mView;
            if (!(k3 instanceof C0Z56) || (c0z5612 = (C0Z56) k3) == null) {
                return;
            }
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        C1182980gmT.LJIIIIZZ(c0z5612.LJJ()).LJJI(Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "presenter_on_success");
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJLIIL, reason: merged with bridge method [inline-methods] */
    public final void LJJ(C0XH9 c0xh9) {
        super.LJJ(c0xh9);
        if (c0xh9 instanceof C0Z56) {
            LJJLIIIJILLIZJL((C0Z56) c0xh9);
        }
    }

    public final void LJJLIIIJ(int i) {
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        t2.getClass();
    }

    @Override // X.C2244551CmQ
    /* renamed from: LJJJJZI, reason: merged with bridge method [inline-methods] */
    public final void bindModel(T t2) {
        C0Z56 c0z56;
        super.bindModel(t2);
        T t3 = this.mModel;
        if (t3 != 0 && (c0z56 = this.a) != null) {
            ((AbstractC897210Z1o) t3).d = c0z56.p();
        }
    }

    public final void LJJLIIIJILLIZJL(C0Z56 c0z56) {
        this.a = c0z56;
        T t2 = this.mModel;
        if (t2 != 0 && c0z56 != null) {
            ((AbstractC897210Z1o) t2).d = c0z56.p();
        }
    }

    public final void LJJLIIIJJI(String str) {
        T t2 = this.mModel;
        if (t2 == 0) {
            return;
        }
        AbstractC897210Z1o abstractC897210Z1o = (AbstractC897210Z1o) t2;
        abstractC897210Z1o.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        abstractC897210Z1o.i = str;
    }

    public final GuideSearchData LJJJLL(GlobalDoodleConfig globalDoodleConfig) {
        GuideSearchWordsV2 guideSearchWordsV2;
        GuideSearchData guideSearchData = new GuideSearchData();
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

    public final void LJJLIIIIJ(C0Z56 c0z56) {
        T t2 = this.mModel;
        if (t2 != 0 && ((AbstractC1023460cdB) t2).getItems() != null) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(c0z56.LJJ());
            searchResultShowEventLJIIIIZZ.LIZLLL(((AbstractC1023460cdB) this.mModel).getItems().size());
            searchResultShowEventLJIIIIZZ.LJIIJJI(((AbstractC897210Z1o) this.mModel).h);
            searchResultShowEventLJIIIIZZ.LJJIJIL((InterfaceC1167540gNZ) this.mModel.getData());
            searchResultShowEventLJIIIIZZ.LJJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        String strO2;
        Object obj;
        int i;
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
        C0Z5B c0z5bLIZ = C0Z5C.LIZ();
        if (c0z5bLIZ != null && (obj = this.a) != null && (obj instanceof Fragment)) {
            if (((Fragment) obj).isAdded()) {
                i = 1;
            } else {
                i = 2;
            }
            c0z5bLIZ.LIZLLL = i;
        }
        if (exc instanceof CancellationException) {
            LJJJLZIJ();
            return;
        }
        T t2 = this.mModel;
        if (t2 == 0) {
            LJJJLZIJ();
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
        LJJJLZIJ();
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        T t2 = this.mModel;
        if (t2 != 0) {
            C0Z56 c0z56 = this.a;
            if (c0z56 != null) {
                ((AbstractC897210Z1o) t2).b = c0z56.LJJ();
            }
            AbstractC897210Z1o abstractC897210Z1o = (AbstractC897210Z1o) this.mModel;
            InterfaceC897260Z1t interfaceC897260Z1t = abstractC897210Z1o.c;
            if (interfaceC897260Z1t != null) {
                Intrinsics.checkNotNull(interfaceC897260Z1t);
                interfaceC897260Z1t.cancel();
                if (abstractC897210Z1o.isLoading()) {
                    abstractC897210Z1o.mIsLoading = false;
                }
            }
        }
        if (!super.sendRequest(objArr)) {
            return false;
        }
        if (this.a != null) {
            if (((AbstractC1023460cdB) this.mModel).getListQueryType() == 1) {
                if (LJJLIIIJLJLI()) {
                    C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                    C1182980gmT.LJIIIIZZ(this.a.LJJ()).LJIJJ();
                }
                C0Z56 c0z562 = this.a;
                if (c0z562 instanceof C0Z53) {
                    ((C0Z53) c0z562).lt();
                }
                LinkedList<C0Z5B> linkedList = C0Z5C.LIZ;
                if (!linkedList.isEmpty()) {
                    C0Z5C.LIZIZ(true);
                }
                C0Z5B c0z5b = new C0Z5B();
                c0z5b.LIZ = System.currentTimeMillis();
                AbstractC897210Z1o abstractC897210Z1o2 = (AbstractC897210Z1o) this.mModel;
                c0z5b.LIZIZ = abstractC897210Z1o2.i;
                c0z5b.LIZJ = abstractC897210Z1o2.LJJ();
                c0z5b.LJFF = ((AbstractC897210Z1o) this.mModel).LJIL();
                c0z5b.LJI = false;
                linkedList.addLast(c0z5b);
            }
            C1170960gT5.LJ(((Integer) objArr[0]).intValue(), "result");
        }
        return true;
    }
}
