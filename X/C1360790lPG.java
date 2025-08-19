package X;

import Y.AFunctionS462S0100000_29;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1360790lPG extends AbstractCukaieIterator<InfoStickerEffect, C1360800lPH, CategoryEffectModel> {
    public final Function0<C0GDR> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;

    @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
    public final Observable requestActual(Object obj) {
        Single singleCreate;
        Pair req = (Pair) obj;
        Intrinsics.checkNotNullParameter(req, "req");
        final int iIntValue = ((Number) req.getFirst()).intValue();
        final C1360800lPH c1360800lPH = (C1360800lPH) req.getSecond();
        if (c1360800lPH.LJ.length() == 0 && c1360800lPH.LIZ == 0) {
            singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0lPJ
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<C0D8K<CategoryEffectModel>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    this.getClass();
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C0GDR c0gdrInvoke = this.LIZJ.invoke();
                    final C1360790lPG c1360790lPG = this;
                    String str = c1360790lPG.LIZLLL;
                    final int i = iIntValue;
                    final C1360800lPH c1360800lPH2 = c1360800lPH;
                    C413780G4f.LJI(c0gdrInvoke, str, true, "", i, 0, 0, "0", false, false, false, new IFetchPanelInfoListener(emitter, c1360790lPG, i, jCurrentTimeMillis, c1360800lPH2) { // from class: X.0lPK
                        public final /* synthetic */ SingleEmitter<C0D8K<CategoryEffectModel>> LIZ;
                        public final /* synthetic */ C1360790lPG LIZIZ;

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            this.LIZ.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
                            this.LIZIZ.getClass();
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(PanelInfoModel panelInfoModel) {
                            CategoryEffectModel categoryEffectModel;
                            PanelInfoModel panelInfoModel2 = panelInfoModel;
                            SingleEmitter<C0D8K<CategoryEffectModel>> singleEmitter = this.LIZ;
                            if (panelInfoModel2 != null) {
                                categoryEffectModel = panelInfoModel2.getCategoryEffectModel();
                            } else {
                                categoryEffectModel = null;
                            }
                            singleEmitter.onSuccess(C0D8L.LIZ(categoryEffectModel));
                            this.LIZIZ.getClass();
                        }
                    });
                }
            });
            Intrinsics.checkNotNull(singleCreate);
        } else {
            singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0lPI
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(final SingleEmitter<C0D8K<CategoryEffectModel>> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    if (this.LJ) {
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        C0GDR c0gdrInvoke = this.LIZJ.invoke();
                        final C1360790lPG c1360790lPG = this;
                        String str = c1360790lPG.LIZLLL;
                        final C1360800lPH c1360800lPH2 = c1360800lPH;
                        String str2 = c1360800lPH2.LJ;
                        final int i = iIntValue;
                        C413780G4f.LIZ(i, c1360800lPH2.LIZ, c1360800lPH2.LIZIZ, new IFetchCategoryEffectListener(emitter, c1360790lPG, i, jCurrentTimeMillis, c1360800lPH2) { // from class: X.0lPL
                            public final /* synthetic */ SingleEmitter<C0D8K<CategoryEffectModel>> LIZ;
                            public final /* synthetic */ C1360790lPG LIZIZ;

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                            public final void onFail(ExceptionResult exceptionResult) {
                                this.LIZ.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
                                this.LIZIZ.getClass();
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(CategoryPageModel categoryPageModel) {
                                CategoryEffectModel categoryEffects;
                                CategoryPageModel categoryPageModel2 = categoryPageModel;
                                SingleEmitter<C0D8K<CategoryEffectModel>> singleEmitter = this.LIZ;
                                if (categoryPageModel2 != null) {
                                    categoryEffects = categoryPageModel2.getCategoryEffects();
                                } else {
                                    categoryEffects = null;
                                }
                                singleEmitter.onSuccess(C0D8L.LIZ(categoryEffects));
                                this.LIZIZ.getClass();
                            }
                        }, c0gdrInvoke, str, str2, c1360800lPH2.LIZJ, null, true);
                        return;
                    }
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C0GDR c0gdrInvoke2 = this.LIZJ.invoke();
                    final C1360790lPG c1360790lPG2 = this;
                    String str3 = c1360790lPG2.LIZLLL;
                    final C1360800lPH c1360800lPH3 = c1360800lPH;
                    String str4 = c1360800lPH3.LJ;
                    final int i2 = iIntValue;
                    C413780G4f.LIZIZ(c0gdrInvoke2, str3, str4, i2, c1360800lPH3.LIZ, c1360800lPH3.LIZIZ, c1360800lPH3.LIZJ, new IFetchCategoryEffectListener(emitter, c1360790lPG2, i2, jCurrentTimeMillis2, c1360800lPH3) { // from class: X.0lPM
                        public final /* synthetic */ SingleEmitter<C0D8K<CategoryEffectModel>> LIZ;
                        public final /* synthetic */ C1360790lPG LIZIZ;

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            this.LIZ.tryOnError(C413780G4f.LJIIIIZZ(exceptionResult));
                            this.LIZIZ.getClass();
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(CategoryPageModel categoryPageModel) {
                            CategoryEffectModel categoryEffects;
                            CategoryPageModel categoryPageModel2 = categoryPageModel;
                            SingleEmitter<C0D8K<CategoryEffectModel>> singleEmitter = this.LIZ;
                            if (categoryPageModel2 != null) {
                                categoryEffects = categoryPageModel2.getCategoryEffects();
                            } else {
                                categoryEffects = null;
                            }
                            singleEmitter.onSuccess(C0D8L.LIZ(categoryEffects));
                            this.LIZIZ.getClass();
                        }
                    });
                }
            });
            Intrinsics.checkNotNull(singleCreate);
        }
        Observable observable = singleCreate.map(new AFunctionS462S0100000_29((Function1) new ALambdaS502S0200000_29(c1360800lPH, this, 187), 36)).toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        return observable;
    }

    @Override // com.ss.android.ugc.tools.repository.internal.fetcher.AbstractCukaieIterator
    public final boolean LJFF(C1360800lPH c1360800lPH, C1360800lPH c1360800lPH2) {
        C1360800lPH a = c1360800lPH;
        C1360800lPH b = c1360800lPH2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        if (a.LIZ == b.LIZ) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1360790lPG(Function0<? extends C0GDR> effectPlatform, String panel, C1360800lPH startCursor, boolean z) {
        super(startCursor);
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(startCursor, "startCursor");
        this.LIZJ = effectPlatform;
        this.LIZLLL = panel;
        this.LJ = z;
    }
}
