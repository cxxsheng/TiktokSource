package X;

import Y.AFunctionS443S0100000_9;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GDD, reason: invalid class name */
/* loaded from: classes2.dex */
public class C0GDD extends AbstractCukaieIterator<Effect, C0GDE, CategoryEffectModel> {
    public final Function0<C0GDR> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        Single singleCreate;
        Pair req = (Pair) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        final int iIntValue = ((Number) req.getFirst()).intValue();
        final C0GDE c0gde = (C0GDE) req.getSecond();
        if (c0gde.LJ.length() == 0 && c0gde.LIZ == 0) {
            singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0GD9
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<C0D8K<CategoryEffectModel>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    C413780G4f.LJI(this.LIZ.LIZJ.invoke(), this.LIZ.LIZLLL, true, "", iIntValue, 0, 0, "0", false, false, false, new IFetchPanelInfoListener() { // from class: X.0GD8
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            emitter.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(PanelInfoModel panelInfoModel) {
                            CategoryEffectModel categoryEffectModel;
                            PanelInfoModel panelInfoModel2 = panelInfoModel;
                            SingleEmitter<C0D8K<CategoryEffectModel>> singleEmitter = emitter;
                            if (panelInfoModel2 != null) {
                                categoryEffectModel = panelInfoModel2.getCategoryEffectModel();
                            } else {
                                categoryEffectModel = null;
                            }
                            singleEmitter.onSuccess(C0D8L.LIZ(categoryEffectModel));
                        }
                    });
                }
            });
            Intrinsics.checkNotNull(singleCreate);
        } else {
            singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0GDC
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<C0D8K<CategoryEffectModel>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    C0GDD c0gdd = this.LIZ;
                    if (c0gdd.LJ) {
                        C0GDR c0gdrInvoke = c0gdd.LIZJ.invoke();
                        String str = this.LIZ.LIZLLL;
                        C0GDE c0gde2 = c0gde;
                        String str2 = c0gde2.LJ;
                        C413780G4f.LIZ(iIntValue, c0gde2.LIZ, c0gde2.LIZIZ, new IFetchCategoryEffectListener() { // from class: X.0GDA
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                            public final void onFail(ExceptionResult exceptionResult) {
                                emitter.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(CategoryPageModel categoryPageModel) {
                                CategoryEffectModel categoryEffects;
                                CategoryPageModel categoryPageModel2 = categoryPageModel;
                                SingleEmitter<C0D8K<CategoryEffectModel>> singleEmitter = emitter;
                                if (categoryPageModel2 != null) {
                                    categoryEffects = categoryPageModel2.getCategoryEffects();
                                } else {
                                    categoryEffects = null;
                                }
                                singleEmitter.onSuccess(C0D8L.LIZ(categoryEffects));
                            }
                        }, c0gdrInvoke, str, str2, c0gde2.LIZJ, null, true);
                        return;
                    }
                    C0GDR c0gdrInvoke2 = c0gdd.LIZJ.invoke();
                    String str3 = this.LIZ.LIZLLL;
                    C0GDE c0gde3 = c0gde;
                    C413780G4f.LIZIZ(c0gdrInvoke2, str3, c0gde3.LJ, iIntValue, c0gde3.LIZ, c0gde3.LIZIZ, c0gde3.LIZJ, new IFetchCategoryEffectListener() { // from class: X.0GDB
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            emitter.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(CategoryPageModel categoryPageModel) {
                            CategoryEffectModel categoryEffects;
                            CategoryPageModel categoryPageModel2 = categoryPageModel;
                            SingleEmitter<C0D8K<CategoryEffectModel>> singleEmitter = emitter;
                            if (categoryPageModel2 != null) {
                                categoryEffects = categoryPageModel2.getCategoryEffects();
                            } else {
                                categoryEffects = null;
                            }
                            singleEmitter.onSuccess(C0D8L.LIZ(categoryEffects));
                        }
                    });
                }
            });
            Intrinsics.checkNotNull(singleCreate);
        }
        Observable observable = singleCreate.map(new AFunctionS443S0100000_9(new ALambdaS893S0100000_9(c0gde, 1178), 26)).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator
    public final boolean LJFF(C0GDE c0gde, C0GDE c0gde2) {
        C0GDE a = c0gde;
        C0GDE b = c0gde2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0GDD(Function0<? extends C0GDR> effectPlatform, String panel, C0GDE startCursor, boolean z) {
        super(startCursor);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LIZJ = effectPlatform;
        this.LIZLLL = panel;
        this.LJ = z;
    }
}
