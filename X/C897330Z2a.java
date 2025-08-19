package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDislikeInnerEmptyExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897330Z2a extends C0Z3R<AbstractC1023460cdB<?, ?>, BaseListPresenter<AbstractC1023460cdB<?, ?>>> implements InterfaceC1351280l9v {
    public final C897380Z2f a;

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean cannotLoadLatest() {
        return true;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final int getPageType(int i) {
        return 9;
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final boolean isLoadMoreWhileDelete() {
        return true;
    }

    @Override // X.InterfaceC1351280l9v
    public final void bindPreLoadView(C0Z31 c0z31) {
        LJJJJZI(c0z31);
    }

    @Override // X.InterfaceC1351280l9v
    public final void setPreLoad(boolean z) {
        LJJLIIIJILLIZJL(true);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [PRESENTER extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<MODEL>, X.0Z2f, java.lang.Object] */
    public C897330Z2a(AbstractC1023460cdB<?, ?> abstractC1023460cdB) {
        this.mModel = abstractC1023460cdB;
        ?? r1 = new C0Z3F<C0YOB, SearchMixFeed>() { // from class: X.0Z2f
            public final Set<SearchMixFeed> a = new LinkedHashSet();

            @Override // X.C0Z3F
            public final void back() {
                if (SearchDislikeInnerEmptyExp.INSTANCE.get()) {
                    ActivityStack.getTopActivity().finish();
                }
            }

            @Override // X.C0Z3F
            public final List<Aweme> getAwemeList() {
                List items;
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 != null) {
                    items = abstractC1023460cdB2.getItems();
                    if (items != null) {
                        items.removeAll(this.a);
                    }
                } else {
                    items = null;
                }
                List<Aweme> listLJJZZI = C0YOB.LJJZZI(items);
                Intrinsics.checkNotNullExpressionValue(listLJJZZI, "getAwemes(...)");
                return listLJJZZI;
            }

            @Override // X.C0Z3F
            public final List<SearchMixFeed> getItems() {
                AbstractC1023460cdB abstractC1023460cdB2 = (AbstractC1023460cdB) this.mModel;
                if (abstractC1023460cdB2 != null) {
                    List<SearchMixFeed> items = abstractC1023460cdB2.getItems();
                    if (items != null) {
                        items.removeAll(this.a);
                    }
                    return items;
                }
                return null;
            }

            @Override // X.C0Z3F
            public final String LJJJLZIJ(SearchMixFeed searchMixFeed) {
                Aweme aweme;
                SearchMixFeed searchMixFeed2 = searchMixFeed;
                if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn()) {
                    Aweme awemeLJJZ = C0YOB.LJJZ(searchMixFeed2);
                    if (awemeLJJZ == null) {
                        return "";
                    }
                    String strLIZIZ = C16EO.LIZIZ(awemeLJJZ);
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
                    return strLIZIZ;
                }
                if (searchMixFeed2 == null || (aweme = searchMixFeed2.getAweme()) == null) {
                    return "";
                }
                String strLIZIZ2 = C16EO.LIZIZ(aweme);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getAid(...)");
                return strLIZIZ2;
            }

            @Override // X.C0Z3F
            public final void LJJLIIIJ(Boolean bool, Object obj) {
                boolean zBooleanValue = bool.booleanValue();
                if (obj != null && !zBooleanValue) {
                    this.a.add(obj);
                }
            }
        };
        this.a = r1;
        Intrinsics.checkNotNull(r1, "null cannot be cast to non-null type com.ss.android.ugc.aweme.common.presenter.BaseListPresenter<com.ss.android.ugc.aweme.common.presenter.BaseListModel<*, *>>");
        this.mPresenter = r1;
    }

    public final void LIZIZ(Aweme aweme) {
        String str;
        Object next;
        List items = this.mModel.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            if (obj instanceof SearchMixFeed) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                SearchMixFeed searchMixFeed = (SearchMixFeed) next;
                if (searchMixFeed.isAweme() && Intrinsics.areEqual(searchMixFeed.getAweme(), aweme) && !searchMixFeed.isLynx()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SearchMixFeed searchMixFeed2 = (SearchMixFeed) next;
        if (searchMixFeed2 == null) {
            if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn()) {
                C897380Z2f c897380Z2f = this.a;
                C0XH9 c0xh9 = (C0XH9) c897380Z2f.mView;
                if (c0xh9 instanceof IDetailPageOperatorViewHolder) {
                    Intrinsics.checkNotNull(c0xh9, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder");
                    ((IDetailPageOperatorViewHolder) c0xh9).getView().deleteItem(aweme);
                    return;
                } else {
                    c897380Z2f.LJJJJLL(aweme);
                    return;
                }
            }
            return;
        }
        if (SearchFeedbackDislikeV2.INSTANCE.get().isSceneTriggerIn()) {
            C897380Z2f c897380Z2f2 = this.a;
            C0XH9 c0xh92 = (C0XH9) c897380Z2f2.mView;
            if (c0xh92 instanceof IDetailPageOperatorViewHolder) {
                Intrinsics.checkNotNull(c0xh92, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.operators.IDetailPageOperatorViewHolder");
                ((IDetailPageOperatorViewHolder) c0xh92).getView().deleteItemWithSearchPosition(aweme);
            } else {
                c897380Z2f2.LJJJLIIL(aweme);
            }
        }
        int i = C0YQR.LIZ;
        Map<String, String> serverLogData = searchMixFeed2.getServerLogData();
        if (serverLogData != null) {
            str = serverLogData.get("search_result_id");
        }
        EventBusWrapper.post(new C887990Ylm(i, str, null, true, aweme, null, null, 96));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean deleteItem(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "aid"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0Z2f r0 = r5.a
            java.util.List r0 = r0.getAwemeList()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L11:
            boolean r0 = r1.hasNext()
            r2 = 0
            if (r0 == 0) goto L29
            java.lang.Object r2 = r1.next()
            r0 = r2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L11
        L29:
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = (com.ss.android.ugc.aweme.feed.model.Aweme) r2
            r4 = 0
            r3 = 1
            if (r2 == 0) goto L47
            boolean r0 = r2.isAd()
            if (r0 != r3) goto L48
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r2)
            if (r0 == 0) goto L45
            boolean r0 = r0.isNewDislikeInteractiveMode()
            if (r0 != r3) goto L45
            r5.LIZIZ(r2)
            return r3
        L45:
            if (r2 != 0) goto L48
        L47:
            return r4
        L48:
            boolean r0 = r2.isHotSearchAweme()
            if (r0 != 0) goto L47
            java.lang.String r0 = r2.getHotSpot()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 != 0) goto L47
            com.ss.android.ugc.aweme.profile.model.HotListStruct r0 = r2.getHotListStruct()
            if (r0 == 0) goto L69
            boolean r0 = r0.isLocalHot()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            if (r0 == 0) goto L69
            return r4
        L69:
            boolean r0 = r2.isAd()
            if (r0 == r3) goto L47
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2 r1 = com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeV2.INSTANCE
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeData r0 = r1.get()
            boolean r0 = r0.isSceneTriggerIn()
            if (r0 == 0) goto L47
            if (r2 == 0) goto L47
            boolean r0 = r2.isNormalVideo()
            if (r0 == r3) goto L9b
            boolean r0 = X.C21629519e6.LJJJJI(r2)
            if (r0 != 0) goto L9b
            boolean r0 = X.C21629519e6.LJJJIL(r2)
            if (r0 != 0) goto L9b
            boolean r0 = r2.isAwemeFromXiGua()
            if (r0 == r3) goto L9b
            boolean r0 = r2.isAwemeFromDongCheDi()
            if (r0 != r3) goto L47
        L9b:
            com.ss.android.ugc.aweme.search.abtest.experiment.SearchFeedbackDislikeData r0 = r1.get()
            boolean r0 = r0.canDeleteInCurrentAty()
            if (r0 == 0) goto L47
            r5.LIZIZ(r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C897330Z2a.deleteItem(java.lang.String):boolean");
    }

    @Override // X.C0Z3R, X.InterfaceC1351250l9s
    public final void request(int i, FeedParam feedParam, int i2, boolean z) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (i == 1) {
            this.mPresenter.sendRequest(Integer.valueOf(i), feedParam.getSearchKeyword());
        } else {
            this.mPresenter.sendRequest(Integer.valueOf(i));
        }
    }
}
