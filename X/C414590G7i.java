package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ckresource_combined_impl.model.CKTemplateUpdateFavoriteData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectSearchModel;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.repository.api.Error;
import com.ss.android.ugc.aweme.sticker.repository.api.Success;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0G7i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414590G7i implements IGenericEffectRepository {
    public final Function0<String> LIZ;
    public final Function0<C0GU1> LIZIZ;
    public final Function0<String> LIZJ;
    public final C0G1J LIZLLL;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJ;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJFF;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJI;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJII;
    public final BehaviorSubject<AbstractC413940G4v<?>> LJIIIIZZ;
    public final BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> LJIIIZ;
    public final CoroutineScope LJIIJ;

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIIIZZ(int i, long j, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIIZ() {
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIJ(String templateIds) {
        Intrinsics.checkNotNullParameter(templateIds, "templateIds");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIILJJIL(GenericEffectPanelModel effect, boolean z, Function1<? super CKTemplateUpdateFavoriteData, Unit> onSuccess, Function1<? super ExceptionResult, Unit> onFail) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void dispose() {
        CoroutineScopeKt.cancel$default(this.LJIIJ, null, 1, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJ() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJII.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJI() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJIIJJI() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJIIIIZZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<Pair<String, AbstractC413940G4v<?>>> LJIIL() {
        Observable<Pair<String, AbstractC413940G4v<?>>> observableHide = this.LJIIIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJIILL() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final Observable<AbstractC413940G4v<?>> LJIILLIIL() {
        Observable<AbstractC413940G4v<?>> observableHide = this.LJFF.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIILIIL() {
        this.LJIIIIZZ.onNext(new C413930G4u());
        this.LIZIZ.invoke().LJIJ(this.LIZ.invoke(), true, new IFetchPanelInfoListener() { // from class: X.0G1I
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                Exception exc;
                String msg;
                Integer numValueOf;
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIIIIZZ;
                if (exceptionResult == null || (exc = exceptionResult.getException()) == null) {
                    exc = new Exception("fetch category info error");
                }
                Integer numValueOf2 = null;
                String msg2 = null;
                behaviorSubject.onNext(new Error(0, null, exc));
                C0G1J c0g1j = this.LIZ.LIZLLL;
                Exception exception = null;
                if (exceptionResult != null) {
                    numValueOf2 = Integer.valueOf(exceptionResult.getErrorCode());
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                c0g1j.LIZIZ(numValueOf2, msg, false);
                C718060RzN c718060RzN = C718060RzN.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[fetchCategoryInfo] fail! panel:");
                sb.append(this.LIZ.LIZ.invoke());
                sb.append(" errorCode:");
                if (exceptionResult != null) {
                    numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" errorMsg:");
                if (exceptionResult != null) {
                    msg2 = exceptionResult.getMsg();
                }
                sb.append(msg2);
                sb.append('}');
                C1G59.LJII(c718060RzN, "effect", StringBuilderCache.release(sb));
                if (exceptionResult != null) {
                    exception = exceptionResult.getException();
                }
                C1G59.LJIIIIZZ(c718060RzN, "effect", exception);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                PanelInfoModel response = panelInfoModel;
                Intrinsics.checkNotNullParameter(response, "response");
                BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LIZ.LJIIIIZZ;
                List<EffectCategoryModel> categoryList = response.getCategoryList();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(categoryList, 10));
                Iterator<T> it = categoryList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new GenericEffectCategoryModel.ADVGenericEffectCategoryModel((EffectCategoryModel) it.next()));
                }
                behaviorSubject.onNext(new Success(0, 0, arrayList, null));
                this.LIZ.LIZLLL.LIZIZ(null, null, true);
                C718060RzN c718060RzN = C718060RzN.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[fetchCategoryInfo] success. panel:");
                sb.append(this.LIZ.LIZ.invoke());
                sb.append(" categories:");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(response.getCategoryList(), null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(471), 31, null));
                C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJII(C0G6P request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LJI.onNext(new C413930G4u());
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void LJIIZILJ(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            return;
        }
        this.LJIIIZ.onNext(TuplesKt.to(key, new C413930G4u()));
        this.LIZIZ.invoke().LJIILJJIL(this.LIZ.invoke(), key, 0, 0, "", new IFetchCategoryEffectListener() { // from class: X.0G1K
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(com.ss.android.ugc.effectmanager.common.task.ExceptionResult exceptionResult) {
                Exception exc;
                Integer numValueOf;
                BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubject = this.LIZ.LJIIIZ;
                String str = key;
                if (exceptionResult == null || (exc = exceptionResult.getException()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetch panel panel list error, key:");
                    sb.append(key);
                    exc = new Exception(StringBuilderCache.release(sb));
                }
                String msg = null;
                String msg2 = null;
                behaviorSubject.onNext(TuplesKt.to(str, new Error(0, null, exc)));
                C0G1J c0g1j = this.LIZ.LIZLLL;
                String str2 = key;
                Exception exception = null;
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                }
                c0g1j.LIZ(str2, 0, msg, false);
                C718060RzN c718060RzN = C718060RzN.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[fetchPanelListInfo] fail! panel:");
                sb2.append(this.LIZ.LIZ.invoke());
                sb2.append(" category:");
                sb2.append(key);
                sb2.append(" errorCode:");
                if (exceptionResult != null) {
                    numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                sb2.append(" errorMsg:");
                if (exceptionResult != null) {
                    msg2 = exceptionResult.getMsg();
                }
                sb2.append(msg2);
                sb2.append('}');
                C1G59.LJII(c718060RzN, "effect", StringBuilderCache.release(sb2));
                if (exceptionResult != null) {
                    exception = exceptionResult.getException();
                }
                C1G59.LJIIIIZZ(c718060RzN, "effect", exception);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v0, types: [java.util.List] */
            /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
            /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                ?? EmptyList;
                List<Effect> effects;
                CategoryPageModel response = categoryPageModel;
                Intrinsics.checkNotNullParameter(response, "response");
                CategoryEffectModel categoryEffects = response.getCategoryEffects();
                if (categoryEffects != null && (effects = categoryEffects.getEffects()) != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effects, 10));
                    Iterator it = effects.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(new C0G8Q((Effect) it.next()));
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                this.LIZ.LIZLLL.LIZ(key, Integer.valueOf(EmptyList.size()), null, true);
                this.LIZ.LJIIIZ.onNext(TuplesKt.to(key, new Success(0, 0, EmptyList, null)));
                C718060RzN c718060RzN = C718060RzN.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[fetchPanelListInfo] success. panel:");
                sb.append(this.LIZ.LIZ.invoke());
                sb.append(" category:");
                sb.append(key);
                sb.append(" size:");
                sb.append(EmptyList.size());
                C1G59.LJIILJJIL(c718060RzN, "effect", StringBuilderCache.release(sb));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void setSearchResultList(GenericEffectSearchModel genericEffectSearchModel) {
        AbstractC413940G4v<?> error;
        String str;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubject = this.LJI;
        if (genericEffectSearchModel != null && (str = genericEffectSearchModel.LIZIZ) != null && str.length() != 0) {
            error = new Success<>(0, 0, genericEffectSearchModel, null);
        } else {
            error = new Error(0, null, new Exception("search result update error"));
        }
        behaviorSubject.onNext(error);
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void setHotGategoryList(boolean z, List<? extends GenericEffectPanelModel> list) {
        Object error;
        BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubject = this.LJIIIZ;
        String strInvoke = this.LIZJ.invoke();
        if (z) {
            error = new Success(0, 0, list, null);
        } else {
            error = new Error(0, null, new Exception("hot data error"));
        }
        behaviorSubject.onNext(TuplesKt.to(strInvoke, error));
    }

    @Override // com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository
    public final void setPanelInfoList(String key, List<? extends GenericEffectPanelModel> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (list != null && !list.isEmpty() && key.length() > 0) {
            this.LJIIIZ.onNext(TuplesKt.to(key, new Success(0, 0, list, null)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C414590G7i(Function0<String> panelProvider, Function0<? extends C0GU1> effectPlatform, Function0<String> hotCategoryId, C0G1J monitor) {
        Intrinsics.checkNotNullParameter(panelProvider, "panelProvider");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(hotCategoryId, "hotCategoryId");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        this.LIZ = panelProvider;
        this.LIZIZ = effectPlatform;
        this.LIZJ = hotCategoryId;
        this.LIZLLL = monitor;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJ = behaviorSubjectCreate;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LJFF = behaviorSubjectCreate2;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate3 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate3, "create(...)");
        this.LJI = behaviorSubjectCreate3;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate4 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate4, "create(...)");
        this.LJII = behaviorSubjectCreate4;
        BehaviorSubject<AbstractC413940G4v<?>> behaviorSubjectCreate5 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate5, "create(...)");
        this.LJIIIIZZ = behaviorSubjectCreate5;
        BehaviorSubject<Pair<String, AbstractC413940G4v<?>>> behaviorSubjectCreate6 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate6, "create(...)");
        this.LJIIIZ = behaviorSubjectCreate6;
        this.LJIIJ = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    }
}
