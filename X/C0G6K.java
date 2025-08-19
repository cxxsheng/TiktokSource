package X;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.fetcher.IFetcher;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.api.IGenericTemplateResourceDownloader;
import com.ss.android.ugc.aweme.sticker.repository.internals.categorical.DefaultPanelInfoFetcher;
import com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.template.IGenericTemplateRepository;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultGenericTemplateResourceDownloader;
import com.ss.android.ugc.gamora.editor.effectsticker.fetcher.DefaultImageTemplateResourceDownloader;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0G6K, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G6K implements C0G6J {
    public final C0G77 LIZ;
    public final C0GDR LIZIZ;
    public final InterfaceC1357870lKY LIZJ;
    public final List<EffectCategoryModel> LIZLLL;
    public boolean LJ;
    public C0RRS LJFF;
    public Function0<? extends InterfaceC413960G4x> LJI;
    public Function0<? extends InterfaceC414560G7f> LJII;
    public Function0<? extends IFetcher<Unit, PanelInfoModel, StickerPanelInfoFetcherRequest, PanelInfoModel>> LJIIIIZZ;
    public Function2<? super Lazy<? extends InterfaceC414560G7f>, ? super Lazy<? extends InterfaceC413960G4x>, ? extends IFetcher<Unit, CategoryPageModel, C413880G4p, CategoryPageModel>> LJIIIZ;
    public Function4<? super Lazy<? extends C0G6O>, ? super Lazy<? extends C0G6C>, ? super Lazy<? extends InterfaceC414560G7f>, ? super Lazy<? extends InterfaceC413960G4x>, ? extends C0G6E> LJIIJ;
    public C0G6M LJIIJJI;
    public IGenericTemplateRepository LJIIL;
    public IGenericTemplateResourceDownloader LJIILIIL;

    @Override // X.C0G6J
    public final DefaultStickerRepository create() {
        IFetcher<Unit, PanelInfoModel, StickerPanelInfoFetcherRequest, PanelInfoModel> defaultPanelInfoFetcher;
        IFetcher<Unit, CategoryPageModel, C413880G4p, CategoryPageModel> c413860G4n;
        C0G6E defaultStickerSource;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 258));
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 257));
        Lazy categoryPostProcessor = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 253));
        Lazy categoryPreProcessor = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 254));
        Lazy filter = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(categoryPostProcessor, (Lazy<? extends JSONObject>) 259));
        Lazy pin = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(614));
        C0GDR effectPlatform = this.LIZIZ;
        C0G77 configure = this.LIZ;
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(configure, "configure");
        C0G75 c0g75 = new C0G75(new ALambdaS840S0100000_9(effectPlatform, 260), configure);
        Lazy lazy3 = LazyKt__LazyJVMKt.lazy(new ALambdaS534S0200000_9((Function0) new ALambdaS534S0200000_9(this, c0g75, 36), (Function0<? extends InterfaceC1357800lKR>) this, (C0G6K) 35));
        Function0<? extends IFetcher<Unit, PanelInfoModel, StickerPanelInfoFetcherRequest, PanelInfoModel>> function0 = this.LJIIIIZZ;
        if (function0 == null || (defaultPanelInfoFetcher = function0.invoke()) == null) {
            String panel = this.LIZ.LIZ;
            C0GDR effectPlatform2 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(panel, "panel");
            Intrinsics.checkNotNullParameter(effectPlatform2, "effectPlatform");
            defaultPanelInfoFetcher = new DefaultPanelInfoFetcher(panel, effectPlatform2, this.LIZ.LJIIIIZZ);
        }
        Function2<? super Lazy<? extends InterfaceC414560G7f>, ? super Lazy<? extends InterfaceC413960G4x>, ? extends IFetcher<Unit, CategoryPageModel, C413880G4p, CategoryPageModel>> function2 = this.LJIIIZ;
        if (function2 == null || (c413860G4n = function2.invoke(categoryPreProcessor, categoryPostProcessor)) == null) {
            String panel2 = this.LIZ.LIZ;
            C0GDR effectPlatform3 = this.LIZIZ;
            Intrinsics.checkNotNullParameter(panel2, "panel");
            Intrinsics.checkNotNullParameter(effectPlatform3, "effectPlatform");
            Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
            Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
            c413860G4n = new C413860G4n(this.LIZ.LIZ, effectPlatform3, categoryPreProcessor, categoryPostProcessor);
        }
        Function4<? super Lazy<? extends C0G6O>, ? super Lazy<? extends C0G6C>, ? super Lazy<? extends InterfaceC414560G7f>, ? super Lazy<? extends InterfaceC413960G4x>, ? extends C0G6E> function4 = this.LJIIJ;
        if (function4 == null || (defaultStickerSource = function4.invoke(filter, pin, categoryPreProcessor, categoryPostProcessor)) == null) {
            C0G77 c0g77 = this.LIZ;
            PropInfoData propInfoData = c0g77.LJIIIIZZ;
            List<EffectCategoryModel> defaultCategories = this.LIZLLL;
            String str = c0g77.LJFF;
            boolean z = c0g77.LJIJ;
            Intrinsics.checkNotNullParameter(filter, "filter");
            Intrinsics.checkNotNullParameter(pin, "pin");
            Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
            Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
            Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
            defaultStickerSource = new DefaultStickerSource(propInfoData, str, defaultCategories, filter, pin, categoryPreProcessor, categoryPostProcessor, z);
        }
        final C0G6M c0g6m = this.LJIIJJI;
        AbstractFetcher<Unit, C2306281F9b, C8164030t, C2306281F9b> abstractFetcher = new AbstractFetcher<Unit, C2306281F9b, C8164030t, C2306281F9b>(c0g6m) { // from class: X.0G6L
            public final C0G6M LIZ;

            {
                this.LIZ = c0g6m;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return Unit.INSTANCE;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<C2306281F9b> requestActual(C8164030t req) {
                Observable<C2306281F9b> observableLIZIZ;
                Intrinsics.checkNotNullParameter(req, "req");
                C0G6M c0g6m2 = this.LIZ;
                if (c0g6m2 == null || (observableLIZIZ = c0g6m2.LIZIZ()) == null) {
                    Observable<C2306281F9b> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.024q
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<C2306281F9b> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            emitter.onError(new Exception("image sticker is null"));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    return observableCreate;
                }
                return observableLIZIZ;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
        final IGenericTemplateRepository iGenericTemplateRepository = this.LJIIL;
        AbstractFetcher<Unit, CKGenericTemplateRecommendData, GenericTemplateFetcherRequest, CKGenericTemplateRecommendData> abstractFetcher2 = new AbstractFetcher<Unit, CKGenericTemplateRecommendData, GenericTemplateFetcherRequest, CKGenericTemplateRecommendData>(iGenericTemplateRepository) { // from class: X.0G6B
            public final IGenericTemplateRepository LIZ;

            {
                this.LIZ = iGenericTemplateRepository;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return Unit.INSTANCE;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<CKGenericTemplateRecommendData> requestActual(GenericTemplateFetcherRequest genericTemplateFetcherRequest) {
                Observable<CKGenericTemplateRecommendData> observableLIZ;
                Observable<CKGenericTemplateRecommendData> observableLJFF;
                Observable<CKGenericTemplateRecommendData> observableLIZJ;
                GenericTemplateFetcherRequest req = genericTemplateFetcherRequest;
                Intrinsics.checkNotNullParameter(req, "req");
                if (!req.getFetchDefaultEffect() && !req.LJ) {
                    if (req.LJIIIZ == MaterialFeatureSource.Tarot) {
                        IGenericTemplateRepository iGenericTemplateRepository2 = this.LIZ;
                        if (iGenericTemplateRepository2 == null || (observableLIZJ = iGenericTemplateRepository2.LIZJ(req)) == null) {
                            Observable<CKGenericTemplateRecommendData> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0G2q
                                @Override // io.reactivex.ObservableOnSubscribe
                                public final void subscribe(ObservableEmitter<CKGenericTemplateRecommendData> emitter) {
                                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                                    emitter.onError(new Exception("generic template is null"));
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                            return observableCreate;
                        }
                        return observableLIZJ;
                    }
                    IGenericTemplateRepository iGenericTemplateRepository3 = this.LIZ;
                    if (iGenericTemplateRepository3 != null && (observableLJFF = iGenericTemplateRepository3.LJFF(req)) != null) {
                        return observableLJFF;
                    }
                    Observable<CKGenericTemplateRecommendData> observableCreate2 = Observable.create(new ObservableOnSubscribe() { // from class: X.0G2r
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<CKGenericTemplateRecommendData> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            emitter.onError(new Exception("generic template is null"));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate2, "create(...)");
                    return observableCreate2;
                }
                IGenericTemplateRepository iGenericTemplateRepository4 = this.LIZ;
                if (iGenericTemplateRepository4 != null && (observableLIZ = iGenericTemplateRepository4.LIZ(req)) != null) {
                    return observableLIZ;
                }
                Observable<CKGenericTemplateRecommendData> observableCreate3 = Observable.create(new ObservableOnSubscribe() { // from class: X.0G2p
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<CKGenericTemplateRecommendData> emitter) {
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        emitter.onError(new Exception("generic template is null"));
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableCreate3, "create(...)");
                return observableCreate3;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
        final IGenericTemplateRepository iGenericTemplateRepository2 = this.LJIIL;
        AbstractFetcher<Unit, GenericTemplatePanelData, TemplateRequestModel, GenericTemplatePanelData> abstractFetcher3 = new AbstractFetcher<Unit, GenericTemplatePanelData, TemplateRequestModel, GenericTemplatePanelData>(iGenericTemplateRepository2) { // from class: X.0G6A
            public final IGenericTemplateRepository LIZ;

            {
                this.LIZ = iGenericTemplateRepository2;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertKeyActual(Object req) {
                Intrinsics.checkNotNullParameter(req, "req");
                return Unit.INSTANCE;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
            public final Observable<GenericTemplatePanelData> requestActual(TemplateRequestModel templateRequestModel) {
                Observable<GenericTemplatePanelData> observableLIZLLL;
                TemplateRequestModel req = templateRequestModel;
                Intrinsics.checkNotNullParameter(req, "req");
                IGenericTemplateRepository iGenericTemplateRepository3 = this.LIZ;
                if (iGenericTemplateRepository3 == null || (observableLIZLLL = iGenericTemplateRepository3.LIZLLL(req)) == null) {
                    Observable<GenericTemplatePanelData> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0G2s
                        @Override // io.reactivex.ObservableOnSubscribe
                        public final void subscribe(ObservableEmitter<GenericTemplatePanelData> emitter) {
                            Intrinsics.checkNotNullParameter(emitter, "emitter");
                            emitter.onError(new Exception("generic template is null"));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                    return observableCreate;
                }
                return observableLIZLLL;
            }

            @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
            public final Object convertValActual(Object req, Object resp) {
                Intrinsics.checkNotNullParameter(req, "req");
                Intrinsics.checkNotNullParameter(resp, "resp");
                return resp;
            }
        };
        C0G77 c0g772 = this.LIZ;
        IFetcher<Unit, CategoryPageModel, C413880G4p, CategoryPageModel> iFetcher = c413860G4n;
        DefaultStickerRepository defaultStickerRepository = new DefaultStickerRepository(c0g772.LIZ, this.LIZIZ, iFetcher, defaultPanelInfoFetcher, defaultStickerSource, lazy2, lazy, lazy3, c0g75, filter, pin, categoryPostProcessor, c0g772.LJIIZILJ, c0g772.LJJII, c0g772.LJJIIJZLJL);
        defaultStickerRepository.LJJII = abstractFetcher;
        defaultStickerRepository.LJJIIJ = abstractFetcher2;
        defaultStickerRepository.LJJIIZ = abstractFetcher3;
        C0G6M c0g6m2 = this.LJIIJJI;
        if (c0g6m2 != null) {
            DefaultImageTemplateResourceDownloader imageTemplateResourceDownloader = c0g6m2.LIZ();
            Intrinsics.checkNotNullParameter(imageTemplateResourceDownloader, "imageTemplateResourceDownloader");
            defaultStickerRepository.LJJIII = imageTemplateResourceDownloader;
        }
        IGenericTemplateRepository iGenericTemplateRepository3 = this.LJIIL;
        if (iGenericTemplateRepository3 != null) {
            DefaultGenericTemplateResourceDownloader genericTemplateDownloader = iGenericTemplateRepository3.LIZIZ();
            Intrinsics.checkNotNullParameter(genericTemplateDownloader, "genericTemplateDownloader");
            defaultStickerRepository.LJJIIJZLJL = genericTemplateDownloader;
        } else {
            IGenericTemplateResourceDownloader iGenericTemplateResourceDownloader = this.LJIILIIL;
            if (iGenericTemplateResourceDownloader != null) {
                defaultStickerRepository.LJJIIJZLJL = iGenericTemplateResourceDownloader;
                return defaultStickerRepository;
            }
        }
        return defaultStickerRepository;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0G6K(C0G77 configure, C0GDR effectPlatform, InterfaceC1357870lKY musicFetcher, List<? extends EffectCategoryModel> defaultCategories) {
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        this.LIZ = configure;
        this.LIZIZ = effectPlatform;
        this.LIZJ = musicFetcher;
        this.LIZLLL = defaultCategories;
    }
}
