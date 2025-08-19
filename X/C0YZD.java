package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import org.json.JSONObject;

/* renamed from: X.0YZD, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YZD extends C0YEH {
    public final Lazy LJ;
    public final C0YZC LJFF;
    public int LJI;
    public final BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> LJII;
    public final int LJIIIIZZ;

    public final AbstractC1023460cdB<Aweme, FeedItemList> LIZJ() {
        return (AbstractC1023460cdB) this.LJ.getValue();
    }

    @Override // X.C0YEH
    public final void LIZ() {
        AbstractC1023460cdB<Aweme, FeedItemList> abstractC1023460cdBLIZJ = LIZJ();
        if (abstractC1023460cdBLIZJ != null) {
            abstractC1023460cdBLIZJ.addNotifyListener(this.LJFF);
        }
        this.LJII.sendRequest(4);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0YZC] */
    public C0YZD(List list, JSONObject jSONObject) {
        boolean z;
        List<Aweme> items;
        AbstractC1023460cdB<Aweme, FeedItemList> abstractC1023460cdBLIZJ;
        List<Aweme> items2;
        Aweme aweme;
        super(jSONObject);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(list, (List<? extends Aweme>) jSONObject, (JSONObject) 50));
        this.LJFF = new InterfaceC410620Fwf() { // from class: X.0YZC
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                LIZ();
            }

            public final void LIZ() {
                boolean zIsHasMore;
                List<Aweme> listEmptyList;
                AbstractC1023460cdB<Aweme, FeedItemList> abstractC1023460cdBLIZJ2 = this.a.LIZJ();
                if (abstractC1023460cdBLIZJ2 != null) {
                    abstractC1023460cdBLIZJ2.clearNotifyListener(this.a.LJFF);
                }
                C0YZD c0yzd = this.a;
                AbstractC1023460cdB<Aweme, FeedItemList> abstractC1023460cdBLIZJ3 = c0yzd.LIZJ();
                if (abstractC1023460cdBLIZJ3 != null) {
                    zIsHasMore = abstractC1023460cdBLIZJ3.isHasMore();
                } else {
                    zIsHasMore = false;
                }
                c0yzd.LIZJ = zIsHasMore;
                C0YZD c0yzd2 = this.a;
                AbstractC1023460cdB<Aweme, FeedItemList> abstractC1023460cdBLIZJ4 = c0yzd2.LIZJ();
                if (abstractC1023460cdBLIZJ4 != null && (listEmptyList = abstractC1023460cdBLIZJ4.getItems()) != null && c0yzd2.LJI < listEmptyList.size()) {
                    ArrayList arrayList = new ArrayList();
                    int size = listEmptyList.size();
                    for (int i = c0yzd2.LJI; i < size; i++) {
                        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listEmptyList, i);
                        if (aweme2 != null) {
                            int i2 = c0yzd2.LJIIIIZZ;
                            if (i2 >= 0) {
                                aweme2.setSearchPosition(i2);
                            }
                            arrayList.add(aweme2);
                        }
                    }
                    c0yzd2.LJI = listEmptyList.size();
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                c0yzd2.LIZIZ(listEmptyList);
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                LIZ();
            }
        };
        BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> baseListPresenter = new BaseListPresenter<>();
        this.LJII = baseListPresenter;
        int searchPosition = -1;
        this.LJIIIIZZ = -1;
        if (LIZJ() != null) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        baseListPresenter.bindModel(LIZJ());
        AbstractC1023460cdB<Aweme, FeedItemList> abstractC1023460cdBLIZJ2 = LIZJ();
        if (abstractC1023460cdBLIZJ2 != null && (items = abstractC1023460cdBLIZJ2.getItems()) != null && !items.isEmpty() && (abstractC1023460cdBLIZJ = LIZJ()) != null && (items2 = abstractC1023460cdBLIZJ.getItems()) != null && (aweme = items2.get(0)) != null) {
            searchPosition = aweme.getSearchPosition();
        }
        this.LJIIIIZZ = searchPosition;
    }
}
