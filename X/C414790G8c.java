package X;

import Y.ACallableS107S0200000_9;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKCategoryData;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateIdRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateList;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKSearchData;
import com.bytedance.ies.ckresource_combined_impl.model.CKSearchTipsData;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateCategoryRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchTipsRequest;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchTipsResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteData;
import com.bytedance.ies.ckresource_combined_impl.model.CategoryInfo;
import com.bytedance.ies.ckresource_combined_impl.model.SearchItem;
import com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.property.ToolSingleCreationFixAnr;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.repository.api.Error;
import com.ss.android.ugc.aweme.sticker.repository.api.Success;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.CategoryInfoType;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.GenericEffectRepository$fetchFavoriteEffect$1;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import com.ss.ugc.android.davinciresource.jni.CKHttpRequest;
import com.ss.ugc.android.davinciresource.jni.HttpMethod;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0G8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414790G8c implements IGenericEffectRepository {
    public final String LIZ;
    public final Function2<Integer, Long, Pair<CKTemplateCategoryRequest, HashMap<String, Object>>> LIZIZ;
    public final Function1<String, Pair<CKTemplateSearchRequest, HashMap<String, Object>>> LIZJ;
    public final Function0<Pair<CKTemplateSearchTipsRequest, HashMap<String, Object>>> LIZLLL;
    public final Function0<String> LJ;
    public final Function2<String, Integer, Pair<C422980GbV, HashMap<String, Object>>> LJFF;
    public final Function1<String, Pair<CKGenericTemplateIdRequest, HashMap<String, Object>>> LJI;
    public final Function3<Boolean, Integer, String, Unit> LJII;
    public final Function4<Boolean, String, Integer, String, Unit> LJIIIIZZ;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIIIZ;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIIJ;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIIJJI;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIIL;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIILIIL;
    public final BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> LJIILJJIL;
    public final CoroutineScope LJIILL;
    public final CompositeDisposable LJIILLIIL;

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJ() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJI() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIIJJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJIIJJI() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIILIIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<Pair<String, AbstractC413940G4v<?>>> LJIIL() {
        Observable<Pair<String, AbstractC413940G4v<?>>> observableHide = this.LJIILJJIL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJIILL() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIIIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJIILLIIL() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void dispose() {
        CoroutineScopeKt.cancel$default(this.LJIILL, null, 1, null);
        this.LJIILLIIL.dispose();
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIILIIL() {
        IEffectPlatformBaseListener<CKCategoryData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKCategoryData>() { // from class: X.0G17
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKCategoryData cKCategoryData) {
                ArrayList arrayList;
                CKCategoryData response = cKCategoryData;
                Intrinsics.checkNotNullParameter(response, "response");
                ToolsLogUtil.i(C1DWT.LIZIZ, "<xmq-opt123> fetch category info success");
                List<CategoryInfo> children_categories = response.getChildren_categories();
                if (children_categories != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(children_categories, 10));
                    Iterator<T> it = children_categories.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C400660Fgb((CategoryInfo) it.next()));
                    }
                } else {
                    arrayList = null;
                }
                this.LIZ.LJIILIIL.onNext(new Success(0, 0, arrayList, null));
                Function3<Boolean, Integer, String, Unit> function3 = this.LIZ.LJII;
                if (function3 != null) {
                    function3.invoke(Boolean.TRUE, null, null);
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKCategoryData cKCategoryData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIILIIL;
                Exception exc = exception.LIZLLL;
                if (exc == null) {
                    exc = new Exception("fetch category info error");
                }
                behaviorSubject.onNext(new Error(0, null, exc));
                Function3<Boolean, Integer, String, Unit> function3 = this.LIZ.LJII;
                if (function3 != null) {
                    function3.invoke(Boolean.FALSE, Integer.valueOf(exception.LIZ), exception.LIZIZ);
                }
            }
        };
        this.LJIILIIL.onNext(new C413930G4u());
        if (((ToolSingleCreationFixAnr.Config) ToolSingleCreationFixAnr.LIZIZ.getValue()).getFixTemplateFetchCategoryAnr()) {
            Single.fromCallable(new ACallableS107S0200000_9(this, iEffectPlatformBaseListener, 5)).subscribeOn(Schedulers.io()).subscribe();
            return;
        }
        Pair<CKTemplateCategoryRequest, HashMap<String, Object>> pairInvoke = this.LIZIZ.invoke(Integer.valueOf(CategoryInfoType.ChildrenCategories.getValue()), -1L);
        CKResource cKResource = CKResource.LJIIIIZZ;
        CKTemplateCategoryRequest first = pairInvoke.getFirst();
        HashMap<String, Object> second = pairInvoke.getSecond();
        cKResource.getClass();
        CKResource.LIZ(first, second, iEffectPlatformBaseListener);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIIZ() {
        this.LJIIL.onNext(new C413930G4u());
        Pair<CKTemplateSearchTipsRequest, HashMap<String, Object>> pairInvoke = this.LIZLLL.invoke();
        IEffectPlatformBaseListener<CKSearchTipsData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKSearchTipsData>() { // from class: X.0G11
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKSearchTipsData cKSearchTipsData) {
                ArrayList arrayList;
                CKSearchTipsData response = cKSearchTipsData;
                Intrinsics.checkNotNullParameter(response, "response");
                List<SearchItem> words = response.getWords();
                if (words != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(words, 10));
                    for (SearchItem searchItem : words) {
                        Intrinsics.checkNotNullParameter(searchItem, "<this>");
                        arrayList.add(new C0G12(searchItem.getName(), searchItem.getGroup_id()));
                    }
                } else {
                    arrayList = null;
                }
                this.LIZ.LJIIL.onNext(new Success(0, 0, new C0G13(arrayList, response.getSearch_tips(), response.getImpr_id()), null));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKSearchTipsData cKSearchTipsData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIIL;
                String str = exception.LIZIZ;
                if (str == null) {
                    str = "fetch recommend words error";
                }
                behaviorSubject.onNext(new Error(0, null, new Exception(str)));
            }
        };
        CKResource cKResource = CKResource.LJIIIIZZ;
        CKTemplateSearchTipsRequest first = pairInvoke.getFirst();
        HashMap<String, Object> second = pairInvoke.getSecond();
        cKResource.getClass();
        CKConfig cKConfig = CKResource.LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kPost);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = CKResource.LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/search/tips", first));
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        CKConfig cKConfig3 = CKResource.LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        cKHttpRequest.setBody(GsonProtectorUtils.toJson(instance, BaseRequestModel.toParamsMap$default(first, cKConfig3, second, false, 4, null)));
        cKHttpRequest.setQueries(new MapStringString());
        final C2317751FhC c2317751FhC = new C2317751FhC();
        CallbackManager callbackManagerLIZIZ = CKResource.LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener);
        final CallbackManager callbackManagerLIZIZ2 = CKResource.LIZIZ();
        CKResource.LIZJ().LIZ(new CKNetworkTask<CKSearchTipsData, CKTemplateSearchTipsResponse>(c2317751FhC, cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC) { // from class: X.0G8e
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchTipsResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKTemplateSearchTipsResponse LJIILIIL(String str) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str, CKTemplateSearchTipsResponse.class);
            }

            {
                super(cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC);
                this.LIZJ = "fetchSearchTips";
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIJ(String templateIds) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
        Pair<CKGenericTemplateIdRequest, HashMap<String, Object>> pairInvoke = this.LJI.invoke(templateIds);
        CKResource.LJIIIIZZ.fetchGenericTemplateByIds(pairInvoke.getFirst(), pairInvoke.getSecond(), new IEffectPlatformBaseListener<CKGenericTemplateList>() { // from class: X.0G15
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKGenericTemplateList cKGenericTemplateList) {
                Object obj;
                CKGenericTemplateList response = cKGenericTemplateList;
                Intrinsics.checkNotNullParameter(response, "response");
                ArrayList arrayList = null;
                try {
                    List<CKGenericTemplateModel> template_list = response.getTemplate_list();
                    if (template_list != null) {
                        arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(template_list, 10));
                        Iterator<T> it = template_list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C1826830xWw(new GenericTemplate((CKGenericTemplateModel) it.next())));
                        }
                    }
                    Result.m1866constructorimpl(arrayList);
                    obj = arrayList;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.pa.GenericEffectRepository$fetchRecentUsedEffect$listener$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                if (!Result.m1872isFailureimpl(obj) && obj != null) {
                    this.LIZ.LJIIJ.onNext(new Success(0, 0, obj, null));
                } else {
                    this.LIZ.LJIIJ.onNext(new Error(0, null, new Exception("recent used response error")));
                }
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKGenericTemplateList cKGenericTemplateList, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                this.LIZ.LJIIJ.onNext(new Error(0, null, new Exception(exception.LIZIZ)));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void setSearchResultList(GenericEffectSearchModel genericEffectSearchModel) {
        AbstractC413940G4v<?> error;
        String str;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LJIIJJI;
        if (genericEffectSearchModel != null && (str = genericEffectSearchModel.LIZIZ) != null && str.length() != 0) {
            error = new Success<>(0, 0, genericEffectSearchModel, null);
        } else {
            error = new Error(0, null, new Exception("search result update error"));
        }
        behaviorSubject.onNext(error);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIZILJ(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LJIILJJIL.onNext(TuplesKt.to(key, new C413930G4u()));
        if (TextUtils.equals(key, this.LIZ)) {
            return;
        }
        Pair<CKTemplateCategoryRequest, HashMap<String, Object>> pairInvoke = this.LIZIZ.invoke(Integer.valueOf(CategoryInfoType.TemplateList.getValue()), Long.valueOf(Long.parseLong(key)));
        IEffectPlatformBaseListener<CKCategoryData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKCategoryData>() { // from class: X.0G16
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKCategoryData cKCategoryData) {
                ArrayList arrayList;
                Integer numValueOf;
                CKCategoryData response = cKCategoryData;
                Intrinsics.checkNotNullParameter(response, "response");
                List<CKGenericTemplateModel> templates = response.getTemplates();
                if (templates != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templates, 10));
                    for (CKGenericTemplateModel cKGenericTemplateModel : templates) {
                        C1826830xWw c1826830xWw = new C1826830xWw(new GenericTemplate(cKGenericTemplateModel));
                        cKGenericTemplateModel.getRegion_key();
                        cKGenericTemplateModel.getMedia_id();
                        arrayList.add(c1826830xWw);
                    }
                } else {
                    arrayList = null;
                }
                Function4<Boolean, String, Integer, String, Unit> function4 = this.LIZ.LJIIIIZZ;
                if (function4 != null) {
                    Boolean bool = Boolean.TRUE;
                    String str = key;
                    if (arrayList != null) {
                        numValueOf = Integer.valueOf(arrayList.size());
                    } else {
                        numValueOf = null;
                    }
                    function4.invoke(bool, str, numValueOf, null);
                }
                this.LIZ.LJIILJJIL.onNext(TuplesKt.to(key, new Success(0, 0, arrayList, null)));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKCategoryData cKCategoryData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubject = this.LIZ.LJIILJJIL;
                String str = key;
                Exception exc = exception.LIZLLL;
                if (exc == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch panel list error, key:");
                    sb.append(key);
                    exc = new Exception(StringBuilderCache.release(sb));
                }
                behaviorSubject.onNext(TuplesKt.to(str, new Error(0, null, exc)));
                Function4<Boolean, String, Integer, String, Unit> function4 = this.LIZ.LJIIIIZZ;
                if (function4 != null) {
                    function4.invoke(Boolean.FALSE, key, 0, exception.LIZIZ);
                }
            }
        };
        CKResource cKResource = CKResource.LJIIIIZZ;
        CKTemplateCategoryRequest first = pairInvoke.getFirst();
        HashMap<String, Object> second = pairInvoke.getSecond();
        cKResource.getClass();
        CKResource.LIZ(first, second, iEffectPlatformBaseListener);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJII(C0G6P request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LJIIJJI.onNext(new C413930G4u());
        Pair<CKTemplateSearchRequest, HashMap<String, Object>> pairInvoke = this.LIZJ.invoke(request.LIZJ);
        IEffectPlatformBaseListener<CKSearchData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKSearchData>() { // from class: X.0G14
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKSearchData cKSearchData) {
                ArrayList arrayList;
                boolean zBooleanValue;
                CKSearchData response = cKSearchData;
                Intrinsics.checkNotNullParameter(response, "response");
                List<CKGenericTemplateModel> templates = response.getTemplates();
                if (templates != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templates, 10));
                    for (CKGenericTemplateModel cKGenericTemplateModel : templates) {
                        C1826830xWw c1826830xWw = new C1826830xWw(new GenericTemplate(cKGenericTemplateModel));
                        cKGenericTemplateModel.getRegion_key();
                        cKGenericTemplateModel.getMedia_id();
                        arrayList.add(c1826830xWw);
                    }
                } else {
                    arrayList = null;
                }
                String search_id = response.getSearch_id();
                String search_tips = response.getSearch_tips();
                Boolean fallback = response.getFallback();
                if (fallback != null) {
                    zBooleanValue = fallback.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                this.LIZ.LJIIJJI.onNext(new Success(0, 0, new GenericEffectSearchModel(arrayList, search_id, search_tips, zBooleanValue), null));
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKSearchData cKSearchData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIIJJI;
                String str = exception.LIZIZ;
                if (str == null) {
                    str = "fetch panel list error";
                }
                behaviorSubject.onNext(new Error(0, null, new Exception(str)));
            }
        };
        CKResource cKResource = CKResource.LJIIIIZZ;
        CKTemplateSearchRequest first = pairInvoke.getFirst();
        HashMap<String, Object> second = pairInvoke.getSecond();
        cKResource.getClass();
        CKConfig cKConfig = CKResource.LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kPost);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = CKResource.LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/search/v2", first));
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        CKConfig cKConfig3 = CKResource.LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        cKHttpRequest.setBody(GsonProtectorUtils.toJson(instance, BaseRequestModel.toParamsMap$default(first, cKConfig3, second, false, 4, null)));
        cKHttpRequest.setQueries(new MapStringString());
        final C2317751FhC c2317751FhC = new C2317751FhC();
        CallbackManager callbackManagerLIZIZ = CKResource.LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener);
        final CallbackManager callbackManagerLIZIZ2 = CKResource.LIZIZ();
        CKResource.LIZJ().LIZ(new CKNetworkTask<CKSearchData, CKTemplateSearchResponse>(c2317751FhC, cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC) { // from class: X.0G8d
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKTemplateSearchResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKTemplateSearchResponse LJIILIIL(String str) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str, CKTemplateSearchResponse.class);
            }

            {
                super(cKHttpRequest, callbackManagerLIZIZ2, c2317751FhC);
                this.LIZJ = "fetchSearch";
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void setHotGategoryList(boolean z, List<? extends GenericEffectPanelModel> list) {
        Object error;
        BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubject = this.LJIILJJIL;
        String str = this.LIZ;
        if (z) {
            error = new Success(0, 0, list, null);
        } else {
            error = new Error(0, null, new Exception("hot data error"));
        }
        behaviorSubject.onNext(TuplesKt.to(str, error));
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void setPanelInfoList(String key, List<? extends GenericEffectPanelModel> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (list != null && !list.isEmpty() && key.length() > 0) {
            this.LJIILJJIL.onNext(TuplesKt.to(key, new Success(0, 0, list, null)));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIIIZZ(int i, long j, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LJIIIZ.onNext(new C413930G4u());
        BuildersKt__Builders_commonKt.launch$default(this.LJIILL, null, null, new GenericEffectRepository$fetchFavoriteEffect$1(j, i, creationId, this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIILJJIL(GenericEffectPanelModel effect, boolean z, final Function1<? super CKTemplateUpdateFavoriteData, Unit> onSuccess, final Function1<? super ExceptionResult, Unit> onFail) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        PixelPlasticRequestId pixelPlasticRequestIdLIZ = C414870G8k.LIZ(effect);
        if (pixelPlasticRequestIdLIZ == null) {
            return;
        }
        Function2<String, Integer, Pair<C422980GbV, HashMap<String, Object>>> function2 = this.LJFF;
        String json = GsonUtil.toJson(CollectionsKt__CollectionsJVMKt.listOf(pixelPlasticRequestIdLIZ));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        Pair<C422980GbV, HashMap<String, Object>> pairInvoke = function2.invoke(json, Integer.valueOf(z ? 1 : 0));
        IEffectPlatformBaseListener<CKTemplateUpdateFavoriteData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CKTemplateUpdateFavoriteData>() { // from class: X.0G1C
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CKTemplateUpdateFavoriteData response) {
                Intrinsics.checkNotNullParameter(response, "response");
                onSuccess.invoke(response);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CKTemplateUpdateFavoriteData cKTemplateUpdateFavoriteData, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                onFail.invoke(exception);
            }
        };
        CKResource cKResource = CKResource.LJIIIIZZ;
        C422980GbV first = pairInvoke.getFirst();
        HashMap<String, Object> second = pairInvoke.getSecond();
        cKResource.getClass();
        CKResource.LIZLLL(first, second, iEffectPlatformBaseListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C414790G8c(String hotCategoryId, Function2<? super Integer, ? super Long, ? extends Pair<CKTemplateCategoryRequest, ? extends HashMap<String, Object>>> buildCategoryRequest, Function1<? super String, ? extends Pair<CKTemplateSearchRequest, ? extends HashMap<String, Object>>> buildSearchRequest, Function0<? extends Pair<CKTemplateSearchTipsRequest, ? extends HashMap<String, Object>>> buildSearchTipsRequest, Function0<String> buildFavoriteFetchRequest, Function2<? super String, ? super Integer, ? extends Pair<C422980GbV, ? extends HashMap<String, Object>>> buildFavoriteUpdateRequest, Function1<? super String, ? extends Pair<CKGenericTemplateIdRequest, ? extends HashMap<String, Object>>> buildRecentUsedRequest, Function3<? super Boolean, ? super Integer, ? super String, Unit> function3, Function4<? super Boolean, ? super String, ? super Integer, ? super String, Unit> function4) {
        Intrinsics.checkNotNullParameter(hotCategoryId, "hotCategoryId");
        Intrinsics.checkNotNullParameter(buildCategoryRequest, "buildCategoryRequest");
        Intrinsics.checkNotNullParameter(buildSearchRequest, "buildSearchRequest");
        Intrinsics.checkNotNullParameter(buildSearchTipsRequest, "buildSearchTipsRequest");
        Intrinsics.checkNotNullParameter(buildFavoriteFetchRequest, "buildFavoriteFetchRequest");
        Intrinsics.checkNotNullParameter(buildFavoriteUpdateRequest, "buildFavoriteUpdateRequest");
        Intrinsics.checkNotNullParameter(buildRecentUsedRequest, "buildRecentUsedRequest");
        this.LIZ = hotCategoryId;
        this.LIZIZ = buildCategoryRequest;
        this.LIZJ = buildSearchRequest;
        this.LIZLLL = buildSearchTipsRequest;
        this.LJ = buildFavoriteFetchRequest;
        this.LJFF = buildFavoriteUpdateRequest;
        this.LJI = buildRecentUsedRequest;
        this.LJII = function3;
        this.LJIIIIZZ = function4;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJIIIZ = behaviorSubjectCreate;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LJIIJ = behaviorSubjectCreate2;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.LJIIJJI = behaviorSubjectCreate3;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.LJIIL = behaviorSubjectCreate4;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.LJIILIIL = behaviorSubjectCreate5;
        BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubjectCreate6 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate6, "create(...)");
        this.LJIILJJIL = behaviorSubjectCreate6;
        this.LJIILL = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.LJIILLIIL = new CompositeDisposable();
    }
}
