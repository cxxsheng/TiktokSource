package Y;

import X.C1354610lFI;
import X.C1354620lFJ;
import X.C1354630lFK;
import X.C1354640lFL;
import X.C1355590lGs;
import X.C1355600lGt;
import X.C1355610lGu;
import X.C1355620lGv;
import X.C1357210lJU;
import X.C1357260lJZ;
import X.C1357270lJa;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1432030nGA;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.social.camera.record.SlideFilterGuideScene;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideEffectGuideView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.gamora.editor.effectsticker.guide.SlideEffectGuideScene;
import com.ss.android.ugc.gamora.editor.effectsticker.ui.AutoPlayLottieView;
import com.ss.android.ugc.tools.infosticker.repository.api.InfoStickerState;
import com.ss.android.ugc.tools.infosticker.repository.api.ProviderStickerState;
import com.ss.android.ugc.tools.infosticker.repository.api.SearchStickerState;
import com.ss.android.ugc.tools.infosticker.repository.internal.main1.DefaultInfoStickerNewRepository;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public class AOSubscribeS370S0200000_29 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Boolean> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
            case 7:
                subscribe$7(this, observableEmitter);
                break;
            case 8:
                subscribe$8(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Boolean.valueOf(((C1432030nGA) aOSubscribeS370S0200000_29.l0).b.H4((Sticker) aOSubscribeS370S0200000_29.l1)));
    }

    public static final void subscribe$1(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C1371380lgL c1371380lgLLJIIIIZZ = C1371370lgK.LJIIIIZZ((Effect) aOSubscribeS370S0200000_29.l0);
        Pair pairLJI = C1371370lgK.LJI(c1371380lgLLJIIIIZZ);
        emitter.onNext(new Triple(c1371380lgLLJIIIIZZ, pairLJI.getFirst(), pairLJI.getSecond()));
        emitter.onComplete();
    }

    public static final void subscribe$2(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, final ObservableEmitter emmiter) {
        Intrinsics.checkNotNullParameter(emmiter, "emmiter");
        LottieComposition lottieComposition = ((SlideFilterGuideScene) aOSubscribeS370S0200000_29.l0).f;
        if (lottieComposition != null) {
            Intrinsics.checkNotNull(lottieComposition);
            emmiter.onNext(lottieComposition);
            emmiter.onComplete();
        } else {
            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(((AutoPlayLottieView) aOSubscribeS370S0200000_29.l1).getContext(), ((SlideFilterGuideScene) aOSubscribeS370S0200000_29.l0).a.LIZLLL);
            final SlideFilterGuideScene slideFilterGuideScene = (SlideFilterGuideScene) aOSubscribeS370S0200000_29.l0;
            lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.0lmU
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition2 = (LottieComposition) obj;
                    slideFilterGuideScene.f = lottieComposition2;
                    emmiter.onNext(lottieComposition2);
                    emmiter.onComplete();
                }
            });
            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.0lmV
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    Throwable th = (Throwable) obj;
                    ToolsLogUtil.d(C1098190eZi.LIZIZ, th.getMessage());
                    if (!emmiter.isDisposed()) {
                        emmiter.onError(th);
                    }
                }
            });
        }
    }

    public static final void subscribe$3(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, final ObservableEmitter emmiter) {
        Intrinsics.checkNotNullParameter(emmiter, "emmiter");
        LottieComposition lottieComposition = ((InfiniSlideEffectGuideView) aOSubscribeS370S0200000_29.l0).LJI;
        if (lottieComposition != null) {
            Intrinsics.checkNotNull(lottieComposition);
            emmiter.onNext(lottieComposition);
            emmiter.onComplete();
        } else {
            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(((AutoPlayLottieView) aOSubscribeS370S0200000_29.l1).getContext(), ((InfiniSlideEffectGuideView) aOSubscribeS370S0200000_29.l0).LIZ.LIZLLL);
            final InfiniSlideEffectGuideView infiniSlideEffectGuideView = (InfiniSlideEffectGuideView) aOSubscribeS370S0200000_29.l0;
            lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.0lmf
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition2 = (LottieComposition) obj;
                    infiniSlideEffectGuideView.LJI = lottieComposition2;
                    emmiter.onNext(lottieComposition2);
                    emmiter.onComplete();
                }
            });
            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.0lmX
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    Throwable th = (Throwable) obj;
                    ToolsLogUtil.d(C1098190eZi.LIZIZ, th.getMessage());
                    if (!emmiter.isDisposed()) {
                        emmiter.onError(th);
                    }
                }
            });
        }
    }

    public static final void subscribe$4(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, final ObservableEmitter emmiter) {
        Intrinsics.checkNotNullParameter(emmiter, "emmiter");
        LottieComposition lottieComposition = ((SlideEffectGuideScene) aOSubscribeS370S0200000_29.l0).f;
        if (lottieComposition != null) {
            Intrinsics.checkNotNull(lottieComposition);
            emmiter.onNext(lottieComposition);
            emmiter.onComplete();
        } else {
            LottieTask<LottieComposition> lottieTaskFromUrl = LottieCompositionFactory.fromUrl(((AutoPlayLottieView) aOSubscribeS370S0200000_29.l1).getContext(), ((SlideEffectGuideScene) aOSubscribeS370S0200000_29.l0).a.LIZLLL);
            final SlideEffectGuideScene slideEffectGuideScene = (SlideEffectGuideScene) aOSubscribeS370S0200000_29.l0;
            lottieTaskFromUrl.addListener(new LottieListener() { // from class: X.0lme
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    LottieComposition lottieComposition2 = (LottieComposition) obj;
                    slideEffectGuideScene.f = lottieComposition2;
                    emmiter.onNext(lottieComposition2);
                    emmiter.onComplete();
                }
            });
            lottieTaskFromUrl.addFailureListener(new LottieListener() { // from class: X.0lmW
                @Override // com.airbnb.lottie.LottieListener
                public final void onResult(Object obj) {
                    Throwable th = (Throwable) obj;
                    ToolsLogUtil.d(C1098190eZi.LIZIZ, th.getMessage());
                    if (!emmiter.isDisposed()) {
                        emmiter.onError(th);
                    }
                }
            });
        }
    }

    public static final void subscribe$5(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C1357210lJU) aOSubscribeS370S0200000_29.l0).LJ.LIZ((Effect) aOSubscribeS370S0200000_29.l1)) {
            emitter.onNext(new C1354640lFL((Effect) aOSubscribeS370S0200000_29.l1, new C1355620lGv(InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_SUCCESS), null, null));
        }
        emitter.onComplete();
    }

    public static final void subscribe$6(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((DefaultInfoStickerNewRepository) aOSubscribeS370S0200000_29.l0).LJ.LIZIZ((InfoStickerEffect) aOSubscribeS370S0200000_29.l1)) {
            InfoStickerEffect infoStickerEffect = (InfoStickerEffect) aOSubscribeS370S0200000_29.l1;
            emitter.onNext(new C1354630lFK(infoStickerEffect, new C1355610lGu(InfoStickerState.INFO_STICKER_STATE_DOWNLOAD_SUCCESS, ((DefaultInfoStickerNewRepository) aOSubscribeS370S0200000_29.l0).LJ.LIZ(infoStickerEffect)), null, null));
        }
        emitter.onComplete();
    }

    public static final void subscribe$7(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C1357260lJZ) aOSubscribeS370S0200000_29.l0).LIZJ.LIZIZ((ProviderEffect) aOSubscribeS370S0200000_29.l1)) {
            ProviderEffect providerEffect = (ProviderEffect) aOSubscribeS370S0200000_29.l1;
            emitter.onNext(new C1354620lFJ(providerEffect, new C1355590lGs(ProviderStickerState.PROVIDER_STICKER_STATE_DOWNLOAD_SUCCESS, ((C1357260lJZ) aOSubscribeS370S0200000_29.l0).LIZJ.LIZ(providerEffect)), null, null));
        }
        emitter.onComplete();
    }

    public static final void subscribe$8(AOSubscribeS370S0200000_29 aOSubscribeS370S0200000_29, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (((C1357270lJa) aOSubscribeS370S0200000_29.l0).LIZJ.LIZIZ((InfoStickerEffect) aOSubscribeS370S0200000_29.l1)) {
            InfoStickerEffect infoStickerEffect = (InfoStickerEffect) aOSubscribeS370S0200000_29.l1;
            emitter.onNext(new C1354610lFI(infoStickerEffect, new C1355600lGt(SearchStickerState.SEARCH_STICKER_STICKER_DOWNLOAD_SUCCESS, ((C1357270lJa) aOSubscribeS370S0200000_29.l0).LIZJ.LIZ(infoStickerEffect)), null, null));
        }
        emitter.onComplete();
    }

    public AOSubscribeS370S0200000_29(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
