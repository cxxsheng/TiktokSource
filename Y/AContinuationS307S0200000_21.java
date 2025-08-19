package Y;

import X.C0Z49;
import X.C0Z4A;
import X.C0Z9Y;
import X.C412101cC;
import X.C886180Yir;
import X.C886190Yis;
import X.C886470YjK;
import X.C897990Z4o;
import X.C901840ZJj;
import X.InterfaceC886480YjL;
import android.view.View;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.discuss.module.AbstractCommentBottomBarModule;
import com.ss.android.ugc.aweme.discover.discuss.module.DiscussDynamicInsertModule;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.pushtimecard.PushTimeLynxFeedOutData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendRequestData;
import com.ss.android.ugc.aweme.discover.model.suggest.PopularRecommendResponseData;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWords;
import com.ss.android.ugc.aweme.discover.model.suggest.TypeWordsParams;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.discover.model.suggest.WordsExtraInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.repo.ECSearchRequestParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public class AContinuationS307S0200000_21 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            default:
                return null;
        }
    }

    public static final Object then$7(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        return ((C897990Z4o) aContinuationS307S0200000_21.l0).g.remove((C412101cC) aContinuationS307S0200000_21.l1);
    }

    public static final Object then$6(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        if (((C897990Z4o) aContinuationS307S0200000_21.l0).g.containsKey((C412101cC) aContinuationS307S0200000_21.l1)) {
            if (((ArrayList) ((C897990Z4o) aContinuationS307S0200000_21.l0).e).contains((C412101cC) aContinuationS307S0200000_21.l1)) {
                ((C897990Z4o) aContinuationS307S0200000_21.l0).f.put((C412101cC) aContinuationS307S0200000_21.l1, task.getResult());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.util.List] */
    public static final Object then$2(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        Function1 function1;
        List<TypeWords> listLIZ;
        TypeWords typeWords;
        ?? LIZLLL;
        ArrayList arrayList = new ArrayList();
        if (task.isCompleted() && !task.isFaulted() && !task.isCancelled()) {
            SuggestWordResponse suggestWordResponse = (SuggestWordResponse) task.getResult();
            if (suggestWordResponse != null && (listLIZ = suggestWordResponse.LIZ()) != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (LIZLLL = typeWords.LIZLLL()) != 0) {
                arrayList = LIZLLL;
            }
        } else if (task.isFaulted() && (function1 = (Function1) aContinuationS307S0200000_21.l0) != null) {
            Exception error = task.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            function1.invoke(error);
        }
        ((Function2) aContinuationS307S0200000_21.l1).invoke(arrayList, task.getResult());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.util.List] */
    public static final Object then$3(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        SuggestWordResponse suggestWordResponse;
        List<TypeWords> listLIZ;
        TypeWords typeWords;
        ?? LIZLLL;
        if (task.isCompleted() && !task.isFaulted() && !task.isCancelled() && (suggestWordResponse = (SuggestWordResponse) task.getResult()) != null && (listLIZ = suggestWordResponse.LIZ()) != null && (typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null && (LIZLLL = typeWords.LIZLLL()) != 0) {
            ((Ref.ObjectRef) aContinuationS307S0200000_21.l1).element = LIZLLL;
        }
        ((Function2) aContinuationS307S0200000_21.l0).invoke(((Ref.ObjectRef) aContinuationS307S0200000_21.l1).element, task.getResult());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$4(Y.AContinuationS307S0200000_21 r6, bolts.Task r7) {
        /*
            java.lang.Object r0 = r6.l0
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            boolean r0 = r0.element
            if (r0 != 0) goto L4f
            boolean r0 = r7.isCompleted()
            r5 = 1
            if (r0 == 0) goto L52
            boolean r0 = r7.isFaulted()
            if (r0 != 0) goto L52
            boolean r0 = r7.isCancelled()
            if (r0 != 0) goto L52
            java.lang.Object r0 = r7.getResult()
            com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse r0 = (com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse) r0
            if (r0 == 0) goto L52
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L52
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.discover.model.suggest.TypeWords r0 = (com.ss.android.ugc.aweme.discover.model.suggest.TypeWords) r0
            if (r0 == 0) goto L52
            java.util.List r4 = r0.LIZLLL()
            if (r4 == 0) goto L52
            java.lang.Object r3 = r6.l0
            kotlin.jvm.internal.Ref$BooleanRef r3 = (kotlin.jvm.internal.Ref.BooleanRef) r3
            java.lang.Object r2 = r6.l1
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            int r1 = r4.size()
            r0 = 3
            if (r1 < r0) goto L52
            r3.element = r5
            java.lang.Object r0 = r7.getResult()
            r2.invoke(r4, r0)
        L4f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L52:
            java.util.List r2 = X.C1121150fAk.LIZ()
            java.lang.Object r0 = r6.l0
            kotlin.jvm.internal.Ref$BooleanRef r0 = (kotlin.jvm.internal.Ref.BooleanRef) r0
            r0.element = r5
            java.lang.Object r1 = r6.l1
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            r0 = 0
            r1.invoke(r2, r0)
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS307S0200000_21.then$4(Y.AContinuationS307S0200000_21, bolts.Task):java.lang.Object");
    }

    public static final Object then$0(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        Integer numLIZIZ;
        String strLIZJ;
        Integer numLIZIZ2;
        String strLIZJ2;
        Integer numLIZIZ3;
        if (!task.isCancelled() && !task.isFaulted()) {
            final C0Z4A c0z4a = (C0Z4A) task.getResult();
            if (c0z4a != null && (numLIZIZ3 = c0z4a.LIZIZ()) != null && numLIZIZ3.intValue() == 0) {
                if (c0z4a.LIZ() == null) {
                    SearchTool.LJIILL("动态前插失败: data is null");
                } else {
                    CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) ((DiscussDynamicInsertModule) aContinuationS307S0200000_21.l0).e.getValue();
                    if (cachalotFeedViewModule != null) {
                        View feedView = cachalotFeedViewModule.getFeedView();
                        final DiscussDynamicInsertModule discussDynamicInsertModule = (DiscussDynamicInsertModule) aContinuationS307S0200000_21.l0;
                        final C0Z49 c0z49 = (C0Z49) aContinuationS307S0200000_21.l1;
                        return Boolean.valueOf(TimonTransmit.android_view_View_postDelayed(feedView, new Runnable() { // from class: X.0Z48
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractCommentBottomBarModule abstractCommentBottomBarModule;
                                C898510Z6o c898510Z6oH;
                                FeedStructModel struct;
                                C0Z65 c0z65;
                                final RecyclerView recyclerView;
                                DiscussDynamicInsertModule discussDynamicInsertModule2 = discussDynamicInsertModule;
                                C0Z49 c0z492 = c0z49;
                                C0Z4B c0z4bLIZ = c0z4a.LIZ();
                                if (discussDynamicInsertModule2.I0(c0z492) && (abstractCommentBottomBarModule = (AbstractCommentBottomBarModule) discussDynamicInsertModule2.f.getValue()) != null) {
                                    int iL0 = abstractCommentBottomBarModule.L0((InterfaceC887610YlA) discussDynamicInsertModule2.h.getValue());
                                    InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) discussDynamicInsertModule2.i.getValue();
                                    if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (struct = c898510Z6oH.getStruct()) != null) {
                                        String string = UUID.randomUUID().toString();
                                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                        FeedStructModel feedStructModel = new FeedStructModel();
                                        feedStructModel.setId(string);
                                        feedStructModel.setLayoutType(struct.getLayoutType());
                                        BusinessDataItem businessDataItemLIZ = c0z4bLIZ.LIZ();
                                        RenderInfoItem renderInfoItem = null;
                                        if (businessDataItemLIZ != null) {
                                            businessDataItemLIZ.setDataId(string);
                                            businessDataItemLIZ.setModel(c898510Z6oH);
                                        } else {
                                            businessDataItemLIZ = null;
                                        }
                                        feedStructModel.setBusinessDataItem(businessDataItemLIZ);
                                        RenderInfoItem renderInfoItemLIZIZ = c0z4bLIZ.LIZIZ();
                                        if (renderInfoItemLIZIZ != null) {
                                            renderInfoItemLIZIZ.LJFF(string);
                                            renderInfoItem = renderInfoItemLIZIZ;
                                        }
                                        feedStructModel.setRenderInfoItem(renderInfoItem);
                                        feedStructModel.setDataId(string);
                                        feedStructModel.setRenderId(string);
                                        feedStructModel.setParent(struct);
                                        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = FlatFeedModelToListHelperKt.LJIIIIZZ(c898510Z6oH).LIZ(struct);
                                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LJFF(feedStructModel, iL0 + 1);
                                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.commit();
                                        CachalotFeedViewModule cachalotFeedViewModule2 = (CachalotFeedViewModule) discussDynamicInsertModule2.e.getValue();
                                        if (cachalotFeedViewModule2 != null && (c0z65 = cachalotFeedViewModule2.f) != null && (recyclerView = c0z65.getRecyclerView()) != null) {
                                            final RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                                            recyclerView.setItemAnimator(new DefaultItemAnimator() { // from class: X.0lRg
                                                @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
                                                public final void runPendingAnimations() {
                                                    super.runPendingAnimations();
                                                    final RecyclerView recyclerView2 = recyclerView;
                                                    final RecyclerView.ItemAnimator itemAnimator2 = itemAnimator;
                                                    isRunning(new InterfaceC1362310lRi() { // from class: X.0lRh
                                                        @Override // X.InterfaceC1362310lRi
                                                        public final void LIZ() {
                                                            recyclerView2.setItemAnimator(itemAnimator2);
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                        String str = c0z492.LIZ;
                                        if (str != null) {
                                            DiscussDynamicInsertModule.l.add(str);
                                        }
                                    }
                                }
                            }
                        }, 500L));
                    }
                }
                return null;
            }
            Lazy lazy = SearchTool.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("动态前插失败: ");
            if (c0z4a != null) {
                numLIZIZ = c0z4a.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            sb.append(numLIZIZ);
            sb.append(' ');
            if (c0z4a != null) {
                strLIZJ = c0z4a.LIZJ();
            } else {
                strLIZJ = null;
            }
            sb.append(strLIZJ);
            SearchTool.LJIILL(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("skip insert: ");
            if (c0z4a != null) {
                numLIZIZ2 = c0z4a.LIZIZ();
            } else {
                numLIZIZ2 = null;
            }
            sb2.append(numLIZIZ2);
            sb2.append(' ');
            if (c0z4a != null) {
                strLIZJ2 = c0z4a.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            sb2.append(strLIZJ2);
            StringBuilderCache.release(sb2);
            return null;
        }
        Lazy lazy2 = SearchTool.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("动态前插失败: ");
        sb3.append(task.getError());
        SearchTool.LJIILL(StringBuilderCache.release(sb3));
        return null;
    }

    public static final Object then$5(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        C901840ZJj c901840ZJj;
        List<PushTimeLynxFeedOutData> pushTimeLynxFeedOutData;
        List<Object> realTimePushOnCardItems;
        C901840ZJj c901840ZJj2;
        String tabType;
        C901840ZJj c901840ZJj3;
        if (task != null && !task.isCancelled() && !task.isFaulted()) {
            if (task.isCompleted()) {
                List<SearchAggregateCommodity> items = ((SearchCommodityAggregateResponse) task.getResult()).getItems();
                if ((items == null || items.isEmpty()) && (((pushTimeLynxFeedOutData = ((SearchCommodityAggregateResponse) task.getResult()).getPushTimeLynxFeedOutData()) == null || pushTimeLynxFeedOutData.isEmpty()) && ((realTimePushOnCardItems = ((SearchCommodityAggregateResponse) task.getResult()).getRealTimePushOnCardItems()) == null || realTimePushOnCardItems.isEmpty()))) {
                    ECSearchResultFragment eCSearchResultFragment = (ECSearchResultFragment) aContinuationS307S0200000_21.l0;
                    if (eCSearchResultFragment != null && (c901840ZJj2 = eCSearchResultFragment.B) != null) {
                        c901840ZJj2.x = Boolean.FALSE;
                    }
                } else {
                    ECSearchResultFragment eCSearchResultFragment2 = (ECSearchResultFragment) aContinuationS307S0200000_21.l0;
                    if (eCSearchResultFragment2 != null && (c901840ZJj3 = eCSearchResultFragment2.B) != null) {
                        c901840ZJj3.x = Boolean.TRUE;
                    }
                    ECSearchRequestParam eCSearchRequestParam = (ECSearchRequestParam) aContinuationS307S0200000_21.l1;
                    if (eCSearchResultFragment2 != null) {
                        tabType = eCSearchResultFragment2.getTabType();
                    } else {
                        tabType = null;
                    }
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    C0Z9Y.LIZ(eCSearchRequestParam, tabType, (SearchCommodityAggregateResponse) result, (ECSearchResultFragment) aContinuationS307S0200000_21.l0);
                    ECSearchResultFragment eCSearchResultFragment3 = (ECSearchResultFragment) aContinuationS307S0200000_21.l0;
                    if (eCSearchResultFragment3 != null) {
                        eCSearchResultFragment3.PV(((SearchCommodityAggregateResponse) task.getResult()).getItems(), ((SearchCommodityAggregateResponse) task.getResult()).getPushTimeLynxFeedOutData(), ((SearchCommodityAggregateResponse) task.getResult()).getRealTimePushOnCardItems());
                    }
                }
            }
        } else {
            ECSearchResultFragment eCSearchResultFragment4 = (ECSearchResultFragment) aContinuationS307S0200000_21.l0;
            if (eCSearchResultFragment4 != null && (c901840ZJj = eCSearchResultFragment4.B) != null) {
                c901840ZJj.x = Boolean.FALSE;
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS307S0200000_21 aContinuationS307S0200000_21, Task task) {
        PopularRecommendResponseData popularRecommendResponseData;
        List<Word> listLIZLLL;
        TypeWords typeWords;
        String emptyReason;
        TypeWords typeWords2;
        TypeWordsParams typeWordsParamsLIZ;
        WordsExtraInfo wordsExtraInfo;
        String message;
        C886470YjK c886470YjK = (C886470YjK) aContinuationS307S0200000_21.l0;
        Intrinsics.checkNotNull(task);
        PopularRecommendRequestData popularRecommendRequestData = (PopularRecommendRequestData) aContinuationS307S0200000_21.l1;
        c886470YjK.getClass();
        String str = "a1128.b9768.c308479.d0";
        if (task.isFaulted()) {
            Exception error = task.getError();
            if (error != null) {
                message = error.getMessage();
            } else {
                message = null;
            }
            c886470YjK.LIZ.LJJLIIIJJI().setValue(new C886180Yir(LoadState.ERROR, null));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("api_response_error, ");
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            String strLJ = popularRecommendRequestData.LJ();
            String strLJI = popularRecommendRequestData.LJI();
            String strValueOf = String.valueOf(popularRecommendRequestData.LJII());
            String strLJIIIIZZ = popularRecommendRequestData.LJIIIIZZ();
            String strLJIIL = popularRecommendRequestData.LJIIL();
            String strLJIILIIL = popularRecommendRequestData.LJIILIIL();
            String strLJIILL = popularRecommendRequestData.LJIILL();
            if (!Intrinsics.areEqual(popularRecommendRequestData.LJI(), "dual")) {
                str = "a1128.b9768.c743664.d0";
            }
            C886190Yis.LIZ(strLJ, strLJI, strValueOf, strLJIIIIZZ, strLJIIL, strLJIILIIL, null, "4", strLJIILL, strRelease, null, null, null, str);
            InterfaceC886480YjL interfaceC886480YjLLJJJLZIJ = c886470YjK.LIZ.LJJJLZIJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch data fail due to ");
            sb2.append(message);
            interfaceC886480YjLLJJJLZIJ.e(StringBuilderCache.release(sb2));
        } else if (task.isCancelled()) {
            c886470YjK.LIZ.LJJLIIIJJI().setValue(new C886180Yir(LoadState.CANCEL, null));
            String strLJ2 = popularRecommendRequestData.LJ();
            String strLJI2 = popularRecommendRequestData.LJI();
            String strValueOf2 = String.valueOf(popularRecommendRequestData.LJII());
            String strLJIIIIZZ2 = popularRecommendRequestData.LJIIIIZZ();
            String strLJIIL2 = popularRecommendRequestData.LJIIL();
            String strLJIILIIL2 = popularRecommendRequestData.LJIILIIL();
            String strLJIILL2 = popularRecommendRequestData.LJIILL();
            if (!Intrinsics.areEqual(popularRecommendRequestData.LJI(), "dual")) {
                str = "a1128.b9768.c743664.d0";
            }
            C886190Yis.LIZ(strLJ2, strLJI2, strValueOf2, strLJIIIIZZ2, strLJIIL2, strLJIILIIL2, null, "4", strLJIILL2, "api_response_cancel", null, null, null, str);
            c886470YjK.LIZ.LJJJLZIJ().e("fetch data fail due to been cancelled");
        } else if (task.isCompleted()) {
            SuggestWordResponse suggestWordResponse = (SuggestWordResponse) task.getResult();
            if (suggestWordResponse != null) {
                List<TypeWords> listLIZ = suggestWordResponse.LIZ();
                if (listLIZ != null) {
                    typeWords = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ);
                } else {
                    typeWords = null;
                }
                String strLIZLLL = suggestWordResponse.LIZLLL();
                List<TypeWords> listLIZ2 = suggestWordResponse.LIZ();
                if (listLIZ2 != null && (typeWords2 = (TypeWords) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null && (typeWordsParamsLIZ = typeWords2.LIZ()) != null && (wordsExtraInfo = typeWordsParamsLIZ.getWordsExtraInfo()) != null) {
                    emptyReason = wordsExtraInfo.getEmptyReason();
                } else {
                    emptyReason = null;
                }
                popularRecommendResponseData = new PopularRecommendResponseData(typeWords, strLIZLLL, emptyReason);
            } else {
                popularRecommendResponseData = new PopularRecommendResponseData(null, null, null);
            }
            TypeWords typeWordsLIZJ = popularRecommendResponseData.LIZJ();
            if (typeWordsLIZJ != null && (listLIZLLL = typeWordsLIZJ.LIZLLL()) != null && !listLIZLLL.isEmpty()) {
                c886470YjK.LIZ.LJJJLZIJ().i("fetch data success");
                c886470YjK.LIZ.LJJJJJL().LJIIJJI(new PopularRecommendData(popularRecommendRequestData, popularRecommendResponseData));
            } else {
                c886470YjK.LIZ.LJJLIIIJJI().setValue(new C886180Yir(LoadState.ERROR, null));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recom_words_array_is_empty, empty reason is ");
                sb3.append(popularRecommendResponseData.LIZ());
                String strRelease2 = StringBuilderCache.release(sb3);
                String strLJ3 = popularRecommendRequestData.LJ();
                String strLJI3 = popularRecommendRequestData.LJI();
                String strValueOf3 = String.valueOf(popularRecommendRequestData.LJII());
                String strLJIIIIZZ3 = popularRecommendRequestData.LJIIIIZZ();
                String strLJIIL3 = popularRecommendRequestData.LJIIL();
                String strLJIILIIL3 = popularRecommendRequestData.LJIILIIL();
                String strLJIILL3 = popularRecommendRequestData.LJIILL();
                String strLIZ = popularRecommendResponseData.LIZ();
                if (!Intrinsics.areEqual(popularRecommendRequestData.LJI(), "dual")) {
                    str = "a1128.b9768.c743664.d0";
                }
                C886190Yis.LIZ(strLJ3, strLJI3, strValueOf3, strLJIIIIZZ3, strLJIIL3, strLJIILIIL3, null, "3", strLJIILL3, strRelease2, null, "0", strLIZ, str);
                c886470YjK.LIZ.LJJJLZIJ().e("fetch data fail dut to empty data");
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS307S0200000_21(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
