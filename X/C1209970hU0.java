package X;

import X.C1209970hU0;
import X.C1210000hU3;
import X.C1210010hU4;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.SearchAiEntityViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityDataHandlerModule;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelperKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.function.Predicate;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS104S0400000_26;
import kotlin.jvm.internal.ALambdaS76S0201000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0hU0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209970hU0 implements InterfaceC1184650gpA {
    public final C0ZHL LIZ;
    public final /* synthetic */ SearchAiEntityDataHandlerModule LIZIZ;

    @Override // X.InterfaceC1184650gpA
    public final Executor LIZ() {
        Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
        Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
        return UI_THREAD_EXECUTOR;
    }

    public C1209970hU0(SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule, C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.LIZIZ = searchAiEntityDataHandlerModule;
        this.LIZ = moduleContext;
    }

    public final void LIZJ(C898510Z6o c898510Z6o, SearchAiEntityViewModel searchAiEntityViewModel) {
        int i;
        int i2;
        Object obj;
        Object next;
        int i3 = C1210000hU3.LIZIZ[searchAiEntityViewModel.e.getValue().ordinal()];
        int i4 = 1;
        if (i3 != 1) {
            if (i3 == 2) {
                SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule = this.LIZIZ;
                i = searchAiEntityDataHandlerModule.i;
                i2 = searchAiEntityDataHandlerModule.g;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule2 = this.LIZIZ;
            i = searchAiEntityDataHandlerModule2.h;
            i2 = searchAiEntityDataHandlerModule2.f;
        }
        int i5 = i - i2;
        JsonObject businessConfigJson = c898510Z6o.getBusinessConfigJson();
        if (businessConfigJson != null) {
            if (i5 > 0) {
                Iterator<T> it = this.LIZ.LIZLLL.LIZIZ().iterator();
                while (true) {
                    obj = null;
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof CachalotFeedViewModule) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (next instanceof CachalotFeedViewModule) {
                    obj = next;
                }
                CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) obj;
                if (cachalotFeedViewModule != null) {
                    cachalotFeedViewModule.LJJIL();
                } else {
                    C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "updateHasMore, feedViewModule get null!");
                }
            } else {
                i4 = 0;
            }
            businessConfigJson.add("has_more", new JsonPrimitive((Number) Integer.valueOf(i4)));
            return;
        }
        C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "updateHasMore, businessConfigJson is null!");
    }

    @Override // X.InterfaceC1184650gpA
    public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
        int size;
        int size2;
        CopyOnWriteArrayList<FeedStructModel> children;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RespHandler.onRefresh, req type: ");
        sb.append(requestType);
        sb.append(", resp type: ");
        sb.append(responseType);
        sb.append(", result: ");
        sb.append(result);
        C1200500hEj.LIZIZ("SearchAiEntityDataHM", StringBuilderCache.release(sb));
        if (!(result instanceof C898510Z6o)) {
            return;
        }
        FlatFeedModelToListHelperKt.LJIIIIZZ((FeedModel) result).LJI();
        int i = C1210000hU3.LIZ[requestType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            C0ZHL c0zhl = this.LIZ;
            final C898510Z6o c898510Z6o = (C898510Z6o) result;
            FeedStructModel struct = c898510Z6o.getStruct();
            CopyOnWriteArrayList<FeedStructModel> children2 = null;
            if (struct != null) {
                children = struct.getChildren();
            } else {
                children = null;
            }
            C0KG3 c0kg3 = SearchAiEntityViewModel.f;
            FragmentActivity fragmentActivity = c0zhl.LIZJ;
            c0kg3.getClass();
            SearchAiEntityViewModel searchAiEntityViewModelLIZ = C0KG3.LIZ(fragmentActivity);
            final SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule = this.LIZIZ;
            Function2<CopyOnWriteArrayList<FeedStructModel>, SearchAiEntityViewModel, Unit> function2 = new Function2<CopyOnWriteArrayList<FeedStructModel>, SearchAiEntityViewModel, Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.entity.module.SearchAiEntityDataHandlerModule$RespHandler$onLoadMore$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList, SearchAiEntityViewModel searchAiEntityViewModel) {
                    Pair pair;
                    int size3;
                    int i2;
                    CopyOnWriteArrayList<FeedStructModel> tabGroupList = copyOnWriteArrayList;
                    SearchAiEntityViewModel viewModel = searchAiEntityViewModel;
                    Intrinsics.checkNotNullParameter(tabGroupList, "tabGroupList");
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    if (Intrinsics.areEqual(searchAiEntityDataHandlerModule.j, Boolean.TRUE)) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tabGroupList, 10));
                        Iterator<FeedStructModel> it = tabGroupList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(it.next().getId());
                        }
                        int i3 = C1210010hU4.LIZ[viewModel.e.getValue().ordinal()];
                        if (i3 != 1) {
                            if (i3 == 2) {
                                pair = new Pair(2, searchAiEntityDataHandlerModule.J0());
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            pair = new Pair(1, searchAiEntityDataHandlerModule.K0());
                        }
                        int iIntValue = ((Number) pair.getFirst()).intValue();
                        List list = (List) pair.getSecond();
                        Ref.IntRef intRef = new Ref.IntRef();
                        SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule2 = searchAiEntityDataHandlerModule;
                        if (Build.VERSION.SDK_INT >= 24) {
                            tabGroupList.removeIf(new Predicate(new ALambdaS76S0201000_26(searchAiEntityDataHandlerModule2, iIntValue, intRef, 3)) { // from class: X.0hU9
                                public final /* synthetic */ Function1 LIZ;

                                {
                                    Intrinsics.checkNotNullParameter(function, "function");
                                    this.LIZ = function;
                                }

                                @Override // java.util.function.Predicate
                                public final /* synthetic */ boolean test(Object obj) {
                                    return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
                                }
                            });
                        } else {
                            Iterator<FeedStructModel> it2 = tabGroupList.iterator();
                            while (it2.hasNext()) {
                                FeedStructModel next = it2.next();
                                Intrinsics.checkNotNull(next);
                                int iL0 = SearchAiEntityDataHandlerModule.L0(searchAiEntityDataHandlerModule2, next);
                                if (iL0 == iIntValue) {
                                    int i4 = intRef.element;
                                    CopyOnWriteArrayList<FeedStructModel> children3 = next.getChildren();
                                    if (children3 != null) {
                                        size3 = children3.size();
                                    } else {
                                        size3 = 0;
                                    }
                                    intRef.element = i4 + size3;
                                }
                                if (iL0 != iIntValue) {
                                    it2.remove();
                                }
                            }
                        }
                        list.addAll(tabGroupList);
                        this.LIZJ(c898510Z6o, viewModel);
                        C1209970hU0 c1209970hU0 = this;
                        if (c898510Z6o.hasMore()) {
                            i2 = 20;
                        } else {
                            i2 = intRef.element;
                        }
                        c1209970hU0.getClass();
                        int i5 = C1210000hU3.LIZIZ[viewModel.e.getValue().ordinal()];
                        if (i5 != 1) {
                            if (i5 == 2) {
                                c1209970hU0.LIZIZ.g += i2;
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            c1209970hU0.LIZIZ.f += i2;
                        }
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(tabGroupList, 10));
                        Iterator<FeedStructModel> it3 = tabGroupList.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(it3.next().getId());
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            if (children == null || searchAiEntityViewModelLIZ == null || function2.invoke(children, searchAiEntityViewModelLIZ) == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("RespHandler.onLoadMore, illegal null!, children: ");
                FeedStructModel struct2 = c898510Z6o.getStruct();
                if (struct2 != null) {
                    children2 = struct2.getChildren();
                }
                sb2.append(children2);
                C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        C0ZHL c0zhl2 = this.LIZ;
        C898510Z6o c898510Z6o2 = (C898510Z6o) result;
        C0KG3 c0kg32 = SearchAiEntityViewModel.f;
        FragmentActivity fragmentActivity2 = c0zhl2.LIZJ;
        c0kg32.getClass();
        SearchAiEntityViewModel searchAiEntityViewModelLIZ2 = C0KG3.LIZ(fragmentActivity2);
        if (searchAiEntityViewModelLIZ2 != null) {
            searchAiEntityViewModelLIZ2.Yk1(new ALambdaS104S0400000_26(this.LIZIZ, this, c898510Z6o2, searchAiEntityViewModelLIZ2, 3));
            FeedStructModel struct3 = c898510Z6o2.getStruct();
            if (struct3 == null) {
                C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "RespHandler.onRefresh, structModel get null!");
                return;
            }
            this.LIZIZ.K0().clear();
            this.LIZIZ.J0().clear();
            this.LIZIZ.j = Boolean.FALSE;
            CopyOnWriteArrayList<FeedStructModel> children3 = struct3.getChildren();
            if (children3 != null) {
                SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule2 = this.LIZIZ;
                Iterator<FeedStructModel> it = children3.iterator();
                while (it.hasNext()) {
                    FeedStructModel next = it.next();
                    Intrinsics.checkNotNull(next);
                    int iL0 = SearchAiEntityDataHandlerModule.L0(searchAiEntityDataHandlerModule2, next);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("RespHandler.onRefresh, evaluationListStruct: ");
                    sb3.append(next);
                    sb3.append(", selectTab: ");
                    sb3.append(iL0);
                    C1200500hEj.LIZIZ("SearchAiEntityDataHM", StringBuilderCache.release(sb3));
                    if (iL0 != 1) {
                        if (iL0 == 2) {
                            searchAiEntityDataHandlerModule2.J0().add(next);
                        }
                    } else {
                        searchAiEntityDataHandlerModule2.K0().add(next);
                    }
                    BusinessDataItem businessDataItem = next.getBusinessDataItem();
                    if (businessDataItem != null) {
                        Object data = businessDataItem.getData();
                        Integer type = businessDataItem.getType();
                        if (type != null && type.intValue() == 6665539 && (data instanceof C1209980hU1)) {
                            List<C1210030hU6> listLIZIZ = ((C1209980hU1) data).LIZIZ();
                            if (listLIZIZ != null && listLIZIZ.size() >= 2) {
                                searchAiEntityDataHandlerModule2.h = listLIZIZ.get(0).LIZIZ();
                                searchAiEntityDataHandlerModule2.i = listLIZIZ.get(1).LIZIZ();
                                searchAiEntityDataHandlerModule2.j = Boolean.TRUE;
                            } else {
                                C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "RespHandler.onRefresh, businessData.tabs get null!");
                            }
                        }
                    }
                }
                children3.removeAll(CollectionsKt___CollectionsKt.toSet(searchAiEntityDataHandlerModule2.J0()));
            }
            if (Intrinsics.areEqual(this.LIZIZ.j, Boolean.TRUE)) {
                LIZJ(c898510Z6o2, searchAiEntityViewModelLIZ2);
                if (c898510Z6o2.hasMore()) {
                    SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule3 = this.LIZIZ;
                    searchAiEntityDataHandlerModule3.f = 20;
                    searchAiEntityDataHandlerModule3.g = 20;
                    return;
                }
                SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule4 = this.LIZIZ;
                searchAiEntityDataHandlerModule4.f = 0;
                searchAiEntityDataHandlerModule4.g = 0;
                List<FeedStructModel> listJ0 = searchAiEntityDataHandlerModule4.J0();
                SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule5 = this.LIZIZ;
                for (FeedStructModel feedStructModel : listJ0) {
                    int i2 = searchAiEntityDataHandlerModule5.g;
                    CopyOnWriteArrayList<FeedStructModel> children4 = feedStructModel.getChildren();
                    if (children4 != null) {
                        size2 = children4.size();
                    } else {
                        size2 = 0;
                    }
                    searchAiEntityDataHandlerModule5.g = i2 + size2;
                }
                List<FeedStructModel> listK0 = this.LIZIZ.K0();
                SearchAiEntityDataHandlerModule searchAiEntityDataHandlerModule6 = this.LIZIZ;
                for (FeedStructModel feedStructModel2 : listK0) {
                    int i3 = searchAiEntityDataHandlerModule6.f;
                    CopyOnWriteArrayList<FeedStructModel> children5 = feedStructModel2.getChildren();
                    if (children5 != null) {
                        size = children5.size();
                    } else {
                        size = 0;
                    }
                    searchAiEntityDataHandlerModule6.f = i3 + size;
                }
                return;
            }
            return;
        }
        C1200500hEj.LJIIIIZZ("SearchAiEntityDataHM", "RespHandler.onRefresh, viewModel get null!");
    }
}
