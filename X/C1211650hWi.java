package X;

import Y.ACallableS392S0100000_4;
import android.app.Activity;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.absettings.FoldFEBugFix;
import com.ss.android.ugc.aweme.discover.absettings.FoldP0BugFixAB;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchBaseAwemeList;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalLoadMoreResult;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalLoadMoreResultV2;
import com.ss.android.ugc.aweme.discover.model.SearchHorizontalV2RemainingData;
import com.ss.android.ugc.aweme.discover.model.SearchLoadMoreRemainingData;
import com.ss.android.ugc.aweme.discover.model.SearchLoadMoreRemainingDynamicPatch;
import com.ss.android.ugc.aweme.discover.model.SearchLoadMoreRemainingResult;
import com.ss.android.ugc.aweme.discover.model.SearchLoadMoreV2DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.mix.api.MixDetailApi;
import com.ss.android.ugc.aweme.mix.model.MixList;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDynamicMapOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchJsbJsonOpt;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0hWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211650hWi extends AbstractC1211710hWo implements StatefulMethod, ByteXGenericLifecycleObserver {
    public Disposable d;
    public Disposable e;
    public DynamicPatch f;
    public int g;
    public boolean h;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.h = false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            disposableObservable();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void disposableObservable() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = true;
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
        super.release();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJI(String str, String str2) {
        List<Aweme> listEmptyList;
        Activity activityLIZJ = AhaUtil.Companion.activity().LIZJ();
        if (activityLIZJ != null && (activityLIZJ instanceof SearchResultActivity)) {
            C0YDS c0ydsLIZ = C0YDH.LIZ(activityLIZJ);
            DynamicPatch dynamicPatch = this.f;
            if (dynamicPatch == null || (listEmptyList = dynamicPatch.getAwemeList()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (c0ydsLIZ != null) {
                c0ydsLIZ.Yk1(str2).setData(str, listEmptyList);
            }
        }
    }

    public final void LJFF(final Map<String, ? extends Object> map, final CompletionBlock<InterfaceC1211770hWu> completionBlock) throws Throwable {
        try {
            String scene = String.valueOf(C600602Ft.LIZ(map, "page_load_more_scene"));
            String uuid = String.valueOf(C600602Ft.LIZ(map, "page_load_more_uuid"));
            String str = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Single.fromObservable(SearchApi.LIZ().getLoadMoreRemainingList(scene, uuid)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<SearchLoadMoreRemainingResult>() { // from class: X.0hWk
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.a.d = d;
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, message, null, 4, null);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(SearchLoadMoreRemainingResult searchLoadMoreRemainingResult) {
                    int iIntValue;
                    List<SearchLoadMoreRemainingDynamicPatch> listLIZ;
                    List<Aweme> awemeList;
                    String string;
                    String string2;
                    SearchLoadMoreRemainingResult t2 = searchLoadMoreRemainingResult;
                    String str2 = "";
                    Intrinsics.checkNotNullParameter(t2, "t");
                    try {
                        Integer numLIZIZ = t2.LIZIZ();
                        if (numLIZIZ != null) {
                            iIntValue = numLIZIZ.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        SearchLoadMoreRemainingData searchLoadMoreRemainingDataLIZ = t2.LIZ();
                        if (searchLoadMoreRemainingDataLIZ != null && (listLIZ = searchLoadMoreRemainingDataLIZ.LIZ()) != null) {
                            C1211650hWi c1211650hWi = this.a;
                            Map<String, Object> map2 = map;
                            Iterator<T> it = listLIZ.iterator();
                            while (it.hasNext()) {
                                SearchBaseAwemeList searchBaseAwemeListLIZ = ((SearchLoadMoreRemainingDynamicPatch) it.next()).LIZ();
                                if (searchBaseAwemeListLIZ != null && (awemeList = searchBaseAwemeListLIZ.getAwemeList()) != null) {
                                    C1211650hWi.LIZJ(c1211650hWi, awemeList, false, 0, 4);
                                    Object obj = map2.get("hot_search_card_key");
                                    if (obj != null && (string = obj.toString()) != null && string.length() > 0) {
                                        Object obj2 = map2.get("hotspot_word");
                                        if (obj2 == null || (string2 = obj2.toString()) == null) {
                                            string2 = "";
                                        }
                                        c1211650hWi.LJI(string, string2);
                                    }
                                }
                            }
                        }
                        DynamicPatch dynamicPatch = this.a.f;
                        if (dynamicPatch != null) {
                            dynamicPatch.setStatusCode(iIntValue);
                        }
                        String json = new Gson().toJson(t2);
                        CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
                        ((InterfaceC1211770hWu) xBaseModelCreateXModel).setDetail(json);
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.XLoadMoreSearchVideoListMethod$loadMoreRemainingList$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        C1166420gLl.LIZ(e, "LoadMoreRemainingList");
                        CompletionBlock<InterfaceC1211770hWu> completionBlock3 = completionBlock;
                        String message = e.getMessage();
                        if (message != null) {
                            str2 = message;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, str2, null, 4, null);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xl", "lomorrem5li", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "LoadMoreRemainingList");
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
        }
    }

    public final boolean LIZLLL(CompletionBlock completionBlock, String str, String str2) {
        List<?> awemeListRaw;
        List<Aweme> listTransformAweme;
        Object next;
        int i = this.g;
        HashMap<Integer, C1185220gq5> map = C893230YuE.LIZ;
        C1185220gq5 c1185220gq5 = map.get(Integer.valueOf(i));
        if (c1185220gq5 == null) {
            if (FoldFEBugFix.LIZ()) {
                Collection<C1185220gq5> collectionValues = map.values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                Iterator<T> it = collectionValues.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1185220gq5 c1185220gq52 = (C1185220gq5) next;
                        if (Intrinsics.areEqual(c1185220gq52.LIZ, str) && Intrinsics.areEqual(c1185220gq52.LIZIZ, str2)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c1185220gq5 = (C1185220gq5) next;
            } else {
                c1185220gq5 = null;
            }
        }
        if (!C1211300hW9.LIZIZ() || !FoldP0BugFixAB.LIZ() || c1185220gq5 == null || !Intrinsics.areEqual(c1185220gq5.LIZ, str) || !Intrinsics.areEqual(c1185220gq5.LIZIZ, str2) || !c1185220gq5.LIZJ) {
            return false;
        }
        SearchHorizontalLoadMoreResultV2 searchHorizontalLoadMoreResultV2 = new SearchHorizontalLoadMoreResultV2();
        searchHorizontalLoadMoreResultV2.LJ(0);
        SearchHorizontalV2RemainingData searchHorizontalV2RemainingData = new SearchHorizontalV2RemainingData();
        SearchLoadMoreV2DynamicPatch searchLoadMoreV2DynamicPatch = new SearchLoadMoreV2DynamicPatch();
        DynamicPatch dynamicPatch = this.f;
        if (dynamicPatch != null && (awemeListRaw = dynamicPatch.getAwemeListRaw()) != null) {
            DynamicPatch dynamicPatch2 = this.f;
            if (dynamicPatch2 != null) {
                listTransformAweme = dynamicPatch2.transformAweme(awemeListRaw);
            } else {
                listTransformAweme = null;
            }
            searchLoadMoreV2DynamicPatch.LIZIZ(listTransformAweme);
        }
        searchHorizontalV2RemainingData.LIZIZ(searchLoadMoreV2DynamicPatch);
        searchHorizontalLoadMoreResultV2.LIZJ(searchHorizontalV2RemainingData);
        searchHorizontalLoadMoreResultV2.LIZLLL(str);
        String json = GsonProtectorUtils.toJson(new Gson(), searchHorizontalLoadMoreResultV2);
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
        ((InterfaceC1211770hWu) xBaseModelCreateXModel).setDetail(json);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        int i2 = this.g;
        HashMap<Integer, C1185220gq5> map2 = C893230YuE.LIZ;
        C1185220gq5 c1185220gq53 = map2.get(Integer.valueOf(i2));
        if (c1185220gq53 != null) {
            c1185220gq53.LIZJ = false;
            map2.put(Integer.valueOf(i2), c1185220gq53);
        }
        return true;
    }

    public final void LJ(final Map<String, ? extends Object> map, final CompletionBlock<InterfaceC1211770hWu> completionBlock, final boolean z) throws Throwable {
        int i;
        final boolean zBooleanValue;
        Scheduler schedulerMainThread;
        Boolean bool;
        try {
            final String scene = String.valueOf(C600602Ft.LIZ(map, "page_load_more_scene"));
            final String uuid = String.valueOf(C600602Ft.LIZ(map, "page_load_more_uuid"));
            Object objLIZ = C600602Ft.LIZ(map, "need_deduplicate");
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadMoreHorizontalVideoListV2: ");
            sb.append(uuid);
            C1181120gjT.LIZLLL("loadMoreSearchVideoList", StringBuilderCache.release(sb));
            if (LIZLLL(completionBlock, scene, uuid)) {
                return;
            }
            String str = SearchApi.LIZ;
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            Single singleSubscribeOn = Single.fromObservable(SearchApi.LIZ().searchHorizontalListV2(scene, uuid)).subscribeOn(Schedulers.io());
            if (SearchDynamicMapOpt.LIZ()) {
                schedulerMainThread = Schedulers.io();
            } else {
                schedulerMainThread = AndroidSchedulers.mainThread();
            }
            singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new SingleObserver<SearchHorizontalLoadMoreResultV2>() { // from class: X.0hWj
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                    this.d = d;
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    int i2;
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (z) {
                        i2 = -1001;
                    } else {
                        i2 = 0;
                    }
                    CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, i2, message, null, 4, null);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(SearchHorizontalLoadMoreResultV2 searchHorizontalLoadMoreResultV2) throws Throwable {
                    Integer numLIZIZ;
                    SearchLoadMoreV2DynamicPatch searchLoadMoreV2DynamicPatchLIZ;
                    List<Aweme> listLIZ;
                    Integer numValueOf;
                    Integer numValueOf2;
                    String string;
                    String string2;
                    List<Aweme> awemeList;
                    List<Aweme> awemeList2;
                    SearchHorizontalLoadMoreResultV2 t2 = searchHorizontalLoadMoreResultV2;
                    String str2 = "";
                    Intrinsics.checkNotNullParameter(t2, "t");
                    int i2 = 0;
                    try {
                        SearchHorizontalV2RemainingData searchHorizontalV2RemainingDataLIZ = t2.LIZ();
                        if (searchHorizontalV2RemainingDataLIZ != null && (searchLoadMoreV2DynamicPatchLIZ = searchHorizontalV2RemainingDataLIZ.LIZ()) != null && (listLIZ = searchLoadMoreV2DynamicPatchLIZ.LIZ()) != null) {
                            String str3 = uuid;
                            C1211650hWi c1211650hWi = this;
                            boolean z2 = zBooleanValue;
                            Map<String, Object> map2 = map;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("loadMoreHorizontalVideoListV2: ");
                            sb2.append(str3);
                            sb2.append(", dynamicPatch.awemeList: ");
                            DynamicPatch dynamicPatch = c1211650hWi.f;
                            if (dynamicPatch != null && (awemeList2 = dynamicPatch.getAwemeList()) != null) {
                                numValueOf = Integer.valueOf(awemeList2.size());
                            } else {
                                numValueOf = null;
                            }
                            sb2.append(numValueOf);
                            sb2.append(", awemeList: ");
                            sb2.append(listLIZ.size());
                            C1181120gjT.LIZLLL("loadMoreSearchVideoList", StringBuilderCache.release(sb2));
                            C1211650hWi.LIZJ(c1211650hWi, listLIZ, z2, 0, 4);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("loadMoreHorizontalVideoListV2: ");
                            sb3.append(str3);
                            sb3.append(", dynamicPatch.awemeList: ");
                            DynamicPatch dynamicPatch2 = c1211650hWi.f;
                            if (dynamicPatch2 != null && (awemeList = dynamicPatch2.getAwemeList()) != null) {
                                numValueOf2 = Integer.valueOf(awemeList.size());
                            } else {
                                numValueOf2 = null;
                            }
                            sb3.append(numValueOf2);
                            C1181120gjT.LIZLLL("loadMoreSearchVideoList", StringBuilderCache.release(sb3));
                            Object obj = map2.get("hot_search_card_key");
                            if (obj != null && (string = obj.toString()) != null && string.length() > 0) {
                                Object obj2 = map2.get("hotspot_word");
                                if (obj2 == null || (string2 = obj2.toString()) == null) {
                                    string2 = "";
                                }
                                c1211650hWi.LJI(string, string2);
                            }
                        }
                        if ((((Number) SearchJsbJsonOpt.LIZ.getValue()).intValue() & 1) == 1) {
                            Single singleObserveOn = Single.fromCallable(new ACallableS392S0100000_4(t2, 11)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
                            final C1211650hWi c1211650hWi2 = this;
                            final boolean z3 = z;
                            final CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                            singleObserveOn.subscribe(new SingleObserver<String>() { // from class: X.0hWn
                                @Override // io.reactivex.SingleObserver
                                public final void onSubscribe(Disposable d) {
                                    Intrinsics.checkNotNullParameter(d, "d");
                                    c1211650hWi2.e = d;
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onError(Throwable e) {
                                    int i3;
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    if (z3) {
                                        i3 = 10003;
                                    } else {
                                        i3 = 0;
                                    }
                                    CompletionBlock<InterfaceC1211770hWu> completionBlock3 = completionBlock2;
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "";
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, i3, message, null, 4, null);
                                }

                                @Override // io.reactivex.SingleObserver
                                public final void onSuccess(String str4) {
                                    String t3 = str4;
                                    Intrinsics.checkNotNullParameter(t3, "t");
                                    CompletionBlock<InterfaceC1211770hWu> completionBlock3 = completionBlock2;
                                    XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
                                    ((InterfaceC1211770hWu) xBaseModelCreateXModel).setDetail(t3);
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                }
                            });
                        } else {
                            String json = new Gson().toJson(t2);
                            CompletionBlock<InterfaceC1211770hWu> completionBlock3 = completionBlock;
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
                            ((InterfaceC1211770hWu) xBaseModelCreateXModel).setDetail(json);
                            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock3, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        }
                        if (C1211300hW9.LIZIZ() && FoldP0BugFixAB.LIZ() && (numLIZIZ = t2.LIZIZ()) != null && numLIZIZ.intValue() == 0) {
                            C893230YuE.LIZ.put(Integer.valueOf(this.g), new C1185220gq5(scene, uuid));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.XLoadMoreSearchVideoListMethod$loadMoreHorizontalVideoListV2$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        C1166420gLl.LIZ(e, "LoadMoreSearchVideoListV2");
                        if (z) {
                            i2 = 10003;
                        }
                        CompletionBlock<InterfaceC1211770hWu> completionBlock4 = completionBlock;
                        String message = e.getMessage();
                        if (message != null) {
                            str2 = message;
                        }
                        CompletionBlock.DefaultImpls.onFailure$default(completionBlock4, i2, str2, null, 4, null);
                    }
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xl", "lomorhor1viliv2", "java/lang/Exception", ProfileManager.VERSION);
            C1166420gLl.LIZ(e, "LoadMoreSearchVideoListV2");
            if (z) {
                i = BuildConfig.VERSION_CODE;
            } else {
                i = 0;
            }
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, message, null, 4, null);
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, final CompletionBlock callback, XBridgePlatformType type) throws Throwable {
        final CompletionBlock completionBlock;
        final boolean zBooleanValue;
        DynamicPatch dynamicPatch;
        String str;
        int iIntValue;
        Scheduler schedulerMainThread;
        Integer num;
        Integer num2;
        Integer num3;
        int i;
        Scheduler schedulerMainThread2;
        String rawDataDiff;
        Integer numValueOf;
        String rawDataDiff2;
        InterfaceC1211720hWp params = (InterfaceC1211720hWp) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (SearchDynamicMapOpt.LIZ()) {
            completionBlock = new CompletionBlock<InterfaceC1211770hWu>() { // from class: X.0hWq
                @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                public final void onRawSuccess(XBaseResultModel xBaseResultModel) {
                    final InterfaceC1211770hWu interfaceC1211770hWu = (InterfaceC1211770hWu) xBaseResultModel;
                    Lazy lazy = SearchTools.LIZ;
                    Handler handlerLJIIJJI = SearchTools.LJIIJJI();
                    final C1211650hWi c1211650hWi = this.LIZ;
                    final CompletionBlock<InterfaceC1211770hWu> completionBlock2 = callback;
                    handlerLJIIJJI.post(new Runnable() { // from class: X.0hWs
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1211650hWi.h) {
                                return;
                            }
                            completionBlock2.onRawSuccess(interfaceC1211770hWu);
                        }
                    });
                }

                @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                public final void onSuccess(XBaseResultModel xBaseResultModel, final String msg) {
                    final InterfaceC1211770hWu result = (InterfaceC1211770hWu) xBaseResultModel;
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Lazy lazy = SearchTools.LIZ;
                    Handler handlerLJIIJJI = SearchTools.LJIIJJI();
                    final C1211650hWi c1211650hWi = this.LIZ;
                    final CompletionBlock<InterfaceC1211770hWu> completionBlock2 = callback;
                    handlerLJIIJJI.post(new Runnable() { // from class: X.0hWt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1211650hWi.h) {
                                return;
                            }
                            completionBlock2.onSuccess(result, msg);
                        }
                    });
                }

                @Override // com.bytedance.ies.xbridge.model.idl.CompletionBlock
                public final void onFailure(final int i2, final String msg, XBaseResultModel xBaseResultModel) {
                    final InterfaceC1211770hWu interfaceC1211770hWu = (InterfaceC1211770hWu) xBaseResultModel;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Lazy lazy = SearchTools.LIZ;
                    Handler handlerLJIIJJI = SearchTools.LJIIJJI();
                    final C1211650hWi c1211650hWi = this.LIZ;
                    final CompletionBlock<InterfaceC1211770hWu> completionBlock2 = callback;
                    handlerLJIIJJI.post(new Runnable() { // from class: X.0hWr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (c1211650hWi.h) {
                                return;
                            }
                            completionBlock2.onFailure(i2, msg, interfaceC1211770hWu);
                        }
                    });
                }
            };
        } else {
            completionBlock = callback;
        }
        String type2 = params.getType();
        String str2 = "";
        if (type2 == null) {
            type2 = "";
        }
        String sessionid = params.getSessionid();
        if (sessionid == null) {
            sessionid = "";
        }
        this.g = Integer.parseInt(sessionid);
        Boolean enableNewErrorCode = params.getEnableNewErrorCode();
        int iIntValue2 = 0;
        if (enableNewErrorCode != null) {
            zBooleanValue = enableNewErrorCode.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Map<String, Object> params2 = params.getParams();
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.g);
        if (c0yd0LIZIZ != null) {
            dynamicPatch = c0yd0LIZIZ.LIZ;
        } else {
            dynamicPatch = null;
        }
        this.f = dynamicPatch;
        final int iIntValue3 = 2;
        switch (type2.hashCode()) {
            case -186596233:
                if (!type2.equals("horizontal_v2")) {
                    return;
                }
                break;
            case 108124:
                if (!type2.equals("mix")) {
                    return;
                }
                if (params2 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "params为空", null, 4, null);
                    return;
                }
                try {
                    MixDetailApi.LIZ.getClass();
                    MixDetailApi mixDetailApiLIZ = MixDetailApi.Companion.LIZ();
                    Object objLIZ = C600602Ft.LIZ(params2, "mix_id");
                    if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
                        str = "";
                    }
                    Object objLIZ2 = C600602Ft.LIZ(params2, "cursor");
                    if ((objLIZ2 instanceof Integer) && (num3 = (Integer) objLIZ2) != null) {
                        iIntValue2 = num3.intValue();
                    }
                    long j = iIntValue2;
                    Object objLIZ3 = C600602Ft.LIZ(params2, "count");
                    if ((objLIZ3 instanceof Integer) && (num2 = (Integer) objLIZ3) != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 3;
                    }
                    Object objLIZ4 = C600602Ft.LIZ(params2, "pull_type");
                    if ((objLIZ4 instanceof Integer) && (num = (Integer) objLIZ4) != null) {
                        iIntValue3 = num.intValue();
                    }
                    Single singleSubscribeOn = Single.fromObservable(mixDetailApiLIZ.getMixListAweme(str, j, iIntValue, iIntValue3, false, "app")).subscribeOn(Schedulers.io());
                    if (SearchDynamicMapOpt.LIZ()) {
                        schedulerMainThread = Schedulers.io();
                    } else {
                        schedulerMainThread = AndroidSchedulers.mainThread();
                    }
                    singleSubscribeOn.observeOn(schedulerMainThread).subscribe(new SingleObserver<MixList>() { // from class: X.0hWm
                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            this.a.d = d;
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, message, null, 4, null);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(MixList mixList) {
                            MixList t2 = mixList;
                            Intrinsics.checkNotNullParameter(t2, "t");
                            try {
                                String json = new Gson().toJson(t2);
                                C1211650hWi c1211650hWi = this.a;
                                List arrayList = t2.awemeList;
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                C1211650hWi.LIZJ(c1211650hWi, arrayList, false, iIntValue3, 2);
                                CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                                XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
                                ((InterfaceC1211770hWu) xBaseModelCreateXModel).setDetail(json);
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.XLoadMoreSearchVideoListMethod$loadMoreMixVideoList$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                C1166420gLl.LIZ(e, "LoadMoreSearchVideoList");
                                CompletionBlock<InterfaceC1211770hWu> completionBlock3 = completionBlock;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, 0, message, null, 4, null);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    });
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.xb.id.xl", "lomormixvili", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e, "LoadMoreSearchVideoList");
                    String message = e.getMessage();
                    if (message != null) {
                        str2 = message;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str2, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            case 869838326:
                if (!type2.equals("remaining")) {
                    return;
                }
                break;
            case 1387629604:
                if (!type2.equals("horizontal")) {
                    return;
                }
                if (params2 == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "params为空", null, 4, null);
                    return;
                }
                try {
                    String logid = String.valueOf(C600602Ft.LIZ(params2, "logid"));
                    String cardTypeName = String.valueOf(C600602Ft.LIZ(params2, "card_type_name"));
                    DynamicPatch dynamicPatch2 = this.f;
                    if (dynamicPatch2 != null && (rawDataDiff = dynamicPatch2.getRawDataDiff()) != null && rawDataDiff.length() != 0) {
                        JsonObject jsonObject = new JsonObject();
                        DynamicPatch dynamicPatch3 = this.f;
                        if (dynamicPatch3 != null) {
                            numValueOf = Integer.valueOf(dynamicPatch3.getStatusCode());
                        } else {
                            numValueOf = null;
                        }
                        jsonObject.addProperty("status_code", numValueOf);
                        DynamicPatch dynamicPatch4 = this.f;
                        if (dynamicPatch4 != null) {
                            rawDataDiff2 = dynamicPatch4.getRawDataDiff();
                        } else {
                            rawDataDiff2 = null;
                        }
                        jsonObject.addProperty("raw_data_diff", rawDataDiff2);
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
                        ((InterfaceC1211770hWu) xBaseModelCreateXModel).setDetail(new Gson().toJson((JsonElement) jsonObject));
                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                        return;
                    }
                    String str3 = SearchApi.LIZ;
                    Intrinsics.checkNotNullParameter(logid, "logid");
                    Intrinsics.checkNotNullParameter(cardTypeName, "cardTypeName");
                    Single singleSubscribeOn2 = Single.fromObservable(SearchApi.LIZIZ().getHorizontalList(logid, cardTypeName)).subscribeOn(Schedulers.io());
                    if (SearchDynamicMapOpt.LIZ()) {
                        schedulerMainThread2 = Schedulers.io();
                    } else {
                        schedulerMainThread2 = AndroidSchedulers.mainThread();
                    }
                    singleSubscribeOn2.observeOn(schedulerMainThread2).subscribe(new SingleObserver<SearchHorizontalLoadMoreResult>() { // from class: X.0hWl
                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                            this.d = d;
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e2) {
                            int i2;
                            Intrinsics.checkNotNullParameter(e2, "e");
                            if (zBooleanValue) {
                                i2 = -1001;
                            } else {
                                i2 = 0;
                            }
                            CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                            String message2 = e2.getMessage();
                            if (message2 == null) {
                                message2 = "";
                            }
                            CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, i2, message2, null, 4, null);
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(SearchHorizontalLoadMoreResult searchHorizontalLoadMoreResult) {
                            int iIntValue4;
                            SearchHorizontalLoadMoreResult t2 = searchHorizontalLoadMoreResult;
                            String str4 = "";
                            Intrinsics.checkNotNullParameter(t2, "t");
                            int i2 = 0;
                            try {
                                String strLIZIZ = t2.LIZIZ();
                                if (strLIZIZ == null) {
                                    strLIZIZ = "";
                                }
                                Integer numLIZJ = t2.LIZJ();
                                if (numLIZJ != null) {
                                    iIntValue4 = numLIZJ.intValue();
                                } else {
                                    iIntValue4 = -1;
                                }
                                C1211650hWi c1211650hWi = this;
                                List<Aweme> listLIZ = t2.LIZ();
                                if (listLIZ == null) {
                                    listLIZ = new ArrayList<>();
                                }
                                C1211650hWi.LIZJ(c1211650hWi, listLIZ, false, 0, 6);
                                DynamicPatch dynamicPatch5 = this.f;
                                if (dynamicPatch5 != null) {
                                    dynamicPatch5.setRawDataDiff(strLIZIZ);
                                }
                                DynamicPatch dynamicPatch6 = this.f;
                                if (dynamicPatch6 != null) {
                                    dynamicPatch6.setStatusCode(iIntValue4);
                                }
                                JsonObject jsonObject2 = new JsonObject();
                                jsonObject2.addProperty("status_code", Integer.valueOf(iIntValue4));
                                jsonObject2.addProperty("raw_data_diff", strLIZIZ);
                                CompletionBlock<InterfaceC1211770hWu> completionBlock2 = completionBlock;
                                XBaseModel xBaseModelCreateXModel2 = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC1211770hWu.class));
                                ((InterfaceC1211770hWu) xBaseModelCreateXModel2).setDetail(new Gson().toJson((JsonElement) jsonObject2));
                                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock2, (XBaseResultModel) xBaseModelCreateXModel2, null, 2, null);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.sea.j.xb.id.XLoadMoreSearchVideoListMethod$loadMoreHorizontalVideoList$2", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                C1166420gLl.LIZ(e2, "LoadMoreSearchVideoList");
                                if (zBooleanValue) {
                                    i2 = 10003;
                                }
                                CompletionBlock<InterfaceC1211770hWu> completionBlock3 = completionBlock;
                                String message2 = e2.getMessage();
                                if (message2 != null) {
                                    str4 = message2;
                                }
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock3, i2, str4, null, 4, null);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                        }
                    });
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.sea.j.xb.id.xl", "lomorhor1vili", "java/lang/Exception", ProfileManager.VERSION);
                    C1166420gLl.LIZ(e2, "LoadMoreSearchVideoList");
                    if (zBooleanValue) {
                        i = BuildConfig.VERSION_CODE;
                    } else {
                        i = 0;
                    }
                    String message2 = e2.getMessage();
                    if (message2 != null) {
                        str2 = message2;
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i, str2, null, 4, null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    return;
                }
            default:
                return;
        }
        if (params2 == null) {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "params为空", null, 4, null);
            return;
        }
        try {
            if (Intrinsics.areEqual(String.valueOf(C600602Ft.LIZ(params2, "page_load_more_scene")), "horizontal_3")) {
                LJ(params2, completionBlock, zBooleanValue);
            } else {
                LJFF(params2, completionBlock);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.sea.j.xb.id.xl", "hpaglomor", "java/lang/Exception", ProfileManager.VERSION);
            String message3 = e3.getMessage();
            if (message3 != null) {
                str2 = message3;
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, str2, null, 4, null);
        }
    }

    public static void LIZJ(C1211650hWi c1211650hWi, List list, boolean z, int i, int i2) {
        List<Aweme> awemeList;
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            i = 2;
        }
        DynamicPatch dynamicPatch = c1211650hWi.f;
        if (dynamicPatch != null) {
            awemeList = dynamicPatch.getAwemeList();
        } else {
            awemeList = null;
        }
        if (awemeList != null && z) {
            HashSet hashSet = new HashSet();
            Iterator<T> it = awemeList.iterator();
            while (it.hasNext()) {
                String aid = ((Aweme) it.next()).getAid();
                if (aid == null) {
                    aid = "";
                }
                hashSet.add(aid);
            }
            int i3 = 0;
            while (i3 < list.size()) {
                if (CollectionsKt___CollectionsKt.contains(hashSet, ((Aweme) list.get(i3)).getAid())) {
                    list.remove(i3);
                } else {
                    i3++;
                }
            }
        }
        if (i == 1) {
            if (awemeList != null) {
                awemeList.addAll(0, list);
            }
        } else if (awemeList != null) {
            awemeList.addAll(list);
        }
        List<?> listLIZ = C404380Fmb.LIZ(awemeList);
        DynamicPatch dynamicPatch2 = c1211650hWi.f;
        if (dynamicPatch2 != null) {
            dynamicPatch2.setAwemeListRaw(listLIZ);
        }
    }
}
