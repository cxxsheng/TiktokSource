package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.FetchGenericTemplateScene;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.fetcher.SlideFetchScene;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UAG, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UAG implements C0UAL {
    public final LifecycleOwner LIZ;
    public final CreationData LIZIZ;
    public final InterfaceC700130RRo LIZJ;
    public final Function0<MaterialFeatureSource> LIZLLL;
    public final Function1<FetchGenericTemplateScene, Boolean> LJ;
    public final Function3<String, Boolean, Boolean, Unit> LJFF;
    public final Function2<String, Boolean, Unit> LJI;
    public final Function1<C771540U8f, Observer<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>>> LJII;
    public final Function0<Observer<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>>> LJIIIIZZ;
    public boolean LJIIIZ;
    public final SlideFetchScene LJIIJ;

    @Override // X.C0UAL
    public final SlideFetchScene getScene() {
        return this.LJIIJ;
    }

    @Override // X.C0UAL
    public final void LIZ() {
        if (C0UB7.LIZIZ(this.LIZIZ)) {
            ToolsLogUtil.i(C1098190eZi.LIZIZ, "edit slide slip fetch default effect list ");
            try {
                LIZJ(this, false, false, 7);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.sli9.re.fet.GenericTemplateSlideFetcher", "fetchDataList", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (this.LJ.invoke(FetchGenericTemplateScene.Default).booleanValue()) {
            ToolsLogUtil.i(C1098190eZi.LIZIZ, "disable waiting recommendFrame, fetch mix-sort without image url ");
            LJ(System.currentTimeMillis(), MaterialFeatureSource.Preset, null);
        }
    }

    @Override // X.C0UAL
    public final void LIZIZ(EditInsertPropConfig insertConfig) {
        Intrinsics.checkNotNullParameter(insertConfig, "insertConfig");
    }

    public final void LIZLLL(C771540U8f c771540U8f) {
        boolean z;
        boolean z2;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LJIIIZ || !C0UB7.LIZJ(this.LIZIZ) || (c771540U8f != null && !c771540U8f.LIZIZ)) {
            z = true;
        } else {
            z = false;
        }
        if (C761430Tn8.LIZJ(this.LIZIZ) || (c771540U8f != null && !c771540U8f.LJ)) {
            z2 = true;
        } else {
            z2 = false;
        }
        MaterialFeatureSource materialFeatureSourceInvoke = this.LIZLLL.invoke();
        if (c771540U8f != null) {
            str = c771540U8f.LIZJ;
        } else {
            str = null;
        }
        LJFF(new GenericTemplateFetcherRequest(z, null, z2, jCurrentTimeMillis, 0L, materialFeatureSourceInvoke, str, 453), c771540U8f);
    }

    public final LiveData<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>> LJFF(GenericTemplateFetcherRequest request, C771540U8f c771540U8f) {
        MutableLiveData mutableLiveDataLJIIL;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        request.LJIIIIZZ = this.LJIIIZ;
        C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate, genericTemplateMixSortFetchSticker: request = ");
        sb.append(request);
        ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
        InterfaceC700130RRo interfaceC700130RRo = this.LIZJ;
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null) {
            mutableLiveDataLJIIL = c0g6eLJIIIZ.LJIIL(request);
        } else {
            mutableLiveDataLJIIL = null;
        }
        Observer<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>> observerInvoke = this.LJII.invoke(c771540U8f);
        if (observerInvoke != null && mutableLiveDataLJIIL != null) {
            mutableLiveDataLJIIL.removeObserver(observerInvoke);
            mutableLiveDataLJIIL.observe(this.LIZ, observerInvoke);
        }
        if (this.LJIIIZ) {
            this.LJIIIZ = false;
        }
        return mutableLiveDataLJIIL;
    }

    public final void LJ(long j, MaterialFeatureSource featureSource, C771540U8f c771540U8f) {
        String str;
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        if (c771540U8f != null) {
            str = c771540U8f.LIZJ;
        } else {
            str = null;
        }
        LiveData<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>> liveDataLJFF = LJFF(new GenericTemplateFetcherRequest(false, null, false, j, 0L, featureSource, str, 479), c771540U8f);
        Observer<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>> observerInvoke = this.LJIIIIZZ.invoke();
        if (observerInvoke != null && liveDataLJFF != null) {
            liveDataLJFF.removeObserver(observerInvoke);
            liveDataLJFF.observe(this.LIZ, observerInvoke);
        }
    }

    public static void LIZJ(C0UAG c0uag, boolean z, boolean z2, int i) {
        String enterMethod;
        if ((i & 1) != 0) {
            enterMethod = "";
        } else {
            enterMethod = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        c0uag.getClass();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        c0uag.LJFF.invoke(enterMethod, Boolean.valueOf(z), Boolean.valueOf(z2));
        c0uag.LIZLLL(null);
        c0uag.LJI.invoke(enterMethod, Boolean.valueOf(z2));
    }

    public C0UAG(InfiniSlideGenericTemplateComponent lifecycleOwner, CreationData creationData, InterfaceC700130RRo stickerDataManager, Function0 featureSource, Function1 shouldFetchGenericTemplateList, Function3 changeStateView, Function2 changeSlideData, Function1 genericTemplateGenObserver, Function0 genericTemplateRequestPerfMobGenObserver) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(shouldFetchGenericTemplateList, "shouldFetchGenericTemplateList");
        Intrinsics.checkNotNullParameter(changeStateView, "changeStateView");
        Intrinsics.checkNotNullParameter(changeSlideData, "changeSlideData");
        Intrinsics.checkNotNullParameter(genericTemplateGenObserver, "genericTemplateGenObserver");
        Intrinsics.checkNotNullParameter(genericTemplateRequestPerfMobGenObserver, "genericTemplateRequestPerfMobGenObserver");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = creationData;
        this.LIZJ = stickerDataManager;
        this.LIZLLL = featureSource;
        this.LJ = shouldFetchGenericTemplateList;
        this.LJFF = changeStateView;
        this.LJI = changeSlideData;
        this.LJII = genericTemplateGenObserver;
        this.LJIIIIZZ = genericTemplateRequestPerfMobGenObserver;
        this.LJIIIZ = true;
        this.LJIIJ = SlideFetchScene.FETCH_DATA_LIST;
    }
}
