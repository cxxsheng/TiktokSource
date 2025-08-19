package Y;

import X.C0G4Z;
import X.C0G50;
import X.C0GDR;
import X.C0GU1;
import X.C413290G2i;
import X.C413300G2j;
import X.C413310G2k;
import X.C413450G2y;
import X.C413780G4f;
import X.C413860G4n;
import X.C413870G4o;
import X.C413880G4p;
import X.C413980G4z;
import com.bytedance.android.live.effect.sticker.LiveStickerDownloadHelper;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.internals.categorical.DefaultPanelInfoFetcher;
import com.ss.android.ugc.aweme.sticker.repository.params.StickerPanelInfoFetcherRequest;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.effectmanager.effect.model.net.FetchFavoriteListResponse;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AOSubscribeS361S0200000_9 implements ObservableOnSubscribe {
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
        }
    }

    public static final void subscribe$3(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C413980G4z c413980G4z = (C413980G4z) aOSubscribeS361S0200000_9.l0;
        c413980G4z.LIZIZ.LJII(c413980G4z.LIZ, ((C0G50) aOSubscribeS361S0200000_9.l1).LIZ, new IFetchFavoriteList() { // from class: X.0G4T
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchFavoriteList
            public final void onFailed(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(e.getException());
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(FetchFavoriteListResponse fetchFavoriteListResponse) {
                if (!emitter.isDisposed()) {
                    if (fetchFavoriteListResponse != null) {
                        ObservableEmitter<FetchFavoriteListResponse> observableEmitter = emitter;
                        observableEmitter.onNext(fetchFavoriteListResponse);
                        observableEmitter.onComplete();
                        return;
                    }
                    emitter.onError(new IllegalArgumentException("favorite list fetching failed"));
                }
            }
        });
    }

    public static final void subscribe$4(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final C413310G2k c413310G2k = (C413310G2k) aOSubscribeS361S0200000_9.l0;
        c413310G2k.LIZ.LIZ((List) aOSubscribeS361S0200000_9.l1, null, new IFetchEffectListByIdsListener() { // from class: X.0G2b
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                Exception exception;
                if (!emitter.isDisposed() && exceptionResult != null && (exception = exceptionResult.getException()) != null) {
                    emitter.onError(exception);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) {
                EffectListResponse effectListResponse2 = effectListResponse;
                if (!emitter.isDisposed()) {
                    if (effectListResponse2 != null) {
                        C413310G2k c413310G2k2 = c413310G2k;
                        ObservableEmitter<EffectListResponse> observableEmitter = emitter;
                        List<Effect> data = effectListResponse2.getData();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : data) {
                            if (!((Boolean) c413310G2k2.LIZIZ.LIZJ.invoke(obj)).booleanValue()) {
                                arrayList.add(obj);
                            }
                        }
                        if (c413310G2k2.LIZIZ.LIZ > 0) {
                            int size = arrayList.size();
                            int size2 = c413310G2k2.LIZIZ.LIZ;
                            if (size <= size2) {
                                size2 = arrayList.size();
                            }
                            effectListResponse2.setData(arrayList.subList(0, size2));
                        } else {
                            int size3 = arrayList.size();
                            C408280Fst c408280Fst = c413310G2k2.LIZIZ;
                            int i = c408280Fst.LIZIZ;
                            int i2 = size3 - i;
                            if (c408280Fst.LIZLLL) {
                                if (i2 >= 0) {
                                    effectListResponse2.setData(arrayList.subList(0, i));
                                } else {
                                    effectListResponse2.setData(CollectionsKt__CollectionsKt.emptyList());
                                }
                            }
                        }
                        observableEmitter.onNext(effectListResponse2);
                        observableEmitter.onComplete();
                        return;
                    }
                    emitter.onError(new IllegalStateException("queryUserSticker failed"));
                }
            }
        });
    }

    public static final void subscribe$6(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C413450G2y c413450G2y = (C413450G2y) aOSubscribeS361S0200000_9.l0;
        c413450G2y.LIZIZ.LJIIZILJ(c413450G2y.LIZ, ((C413880G4p) aOSubscribeS361S0200000_9.l1).LIZ, new C413290G2i(emitter));
    }

    public static final void subscribe$0(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        emitter.onNext(Boolean.valueOf(((EffectManager) ((LiveStickerDownloadHelper) aOSubscribeS361S0200000_9.l0).LIZIZ.getValue()).isEffectDownloaded((Effect) aOSubscribeS361S0200000_9.l1)));
    }

    public static final void subscribe$1(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C413860G4n c413860G4n = (C413860G4n) aOSubscribeS361S0200000_9.l0;
        C0GDR c0gdr = c413860G4n.LIZIZ;
        String str = c413860G4n.LIZ;
        C413880G4p c413880G4p = (C413880G4p) aOSubscribeS361S0200000_9.l1;
        String str2 = c413880G4p.LIZ;
        C413780G4f.LIZLLL(c413880G4p.LIZIZ, c413880G4p.LIZJ, c413880G4p.LIZLLL, new IFetchCategoryEffectListener() { // from class: X.0G2g
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(e.getException());
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                CategoryEffectModel categoryEffects;
                CategoryPageModel response = categoryPageModel;
                Intrinsics.checkNotNullParameter(response, "response");
                if (!emitter.isDisposed() && (categoryEffects = response.getCategoryEffects()) != null) {
                    ObservableEmitter<CategoryPageModel> observableEmitter = emitter;
                    List<Effect> effects = categoryEffects.getEffects();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : effects) {
                        if (((Effect) obj).is_collected()) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((Effect) it.next()).getName());
                    }
                    observableEmitter.onNext(response);
                    observableEmitter.onComplete();
                }
            }
        }, c0gdr, str, str2, c413880G4p.LJ, c413880G4p.LJIIIIZZ, c413880G4p.LJII);
    }

    public static final void subscribe$5(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        C413870G4o c413870G4o = (C413870G4o) aOSubscribeS361S0200000_9.l0;
        C0GU1 c0gu1 = c413870G4o.LIZIZ;
        String str = c413870G4o.LIZ;
        C413880G4p c413880G4p = (C413880G4p) aOSubscribeS361S0200000_9.l1;
        String str2 = c413880G4p.LIZ;
        int i = c413880G4p.LIZIZ;
        int i2 = c413880G4p.LIZJ;
        int i3 = c413880G4p.LIZLLL;
        String str3 = c413880G4p.LJ;
        boolean z = c413880G4p.LJII;
        c0gu1.LJJIIZ(i, i2, i3, new C413300G2j(emitter), str, str2, str3, c413880G4p.LJIIIIZZ, z);
    }

    public static final void subscribe$7(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final C0G4Z c0g4z = (C0G4Z) aOSubscribeS361S0200000_9.l0;
        C0GDR c0gdr = c0g4z.LIZIZ;
        String str = c0g4z.LIZ;
        StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest = (StickerPanelInfoFetcherRequest) aOSubscribeS361S0200000_9.l1;
        C413780G4f.LJI(c0gdr, str, stickerPanelInfoFetcherRequest.LJFF, stickerPanelInfoFetcherRequest.LIZ, stickerPanelInfoFetcherRequest.LIZIZ, stickerPanelInfoFetcherRequest.LIZJ, stickerPanelInfoFetcherRequest.LIZLLL, stickerPanelInfoFetcherRequest.LJ, false, false, false, new IFetchPanelInfoListener() { // from class: X.0G4U
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (!emitter.isDisposed()) {
                    List<EffectCategoryModel> listInvoke = c0g4z.LIZJ.invoke();
                    if (listInvoke == null || listInvoke.isEmpty()) {
                        emitter.onError(e.getException());
                    }
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                if (!emitter.isDisposed()) {
                    List<EffectCategoryModel> listInvoke = c0g4z.LIZJ.invoke();
                    if (listInvoke == null || listInvoke.isEmpty()) {
                        if (panelInfoModel != null) {
                            ObservableEmitter<PanelInfoModel> observableEmitter = emitter;
                            observableEmitter.onNext(panelInfoModel);
                            observableEmitter.onComplete();
                            return;
                        }
                        emitter.onError(new IllegalArgumentException("sticker panel fetching failed"));
                    }
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0G4V, com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener] */
    public static final void subscribe$2(AOSubscribeS361S0200000_9 aOSubscribeS361S0200000_9, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        final DefaultPanelInfoFetcher defaultPanelInfoFetcher = (DefaultPanelInfoFetcher) aOSubscribeS361S0200000_9.l0;
        final C0GDR c0gdr = defaultPanelInfoFetcher.LIZIZ;
        final String panel = defaultPanelInfoFetcher.LIZ;
        StickerPanelInfoFetcherRequest stickerPanelInfoFetcherRequest = (StickerPanelInfoFetcherRequest) aOSubscribeS361S0200000_9.l1;
        final boolean z = stickerPanelInfoFetcherRequest.LJFF;
        final String str = stickerPanelInfoFetcherRequest.LIZ;
        final int i = stickerPanelInfoFetcherRequest.LIZIZ;
        final int i2 = stickerPanelInfoFetcherRequest.LIZJ;
        final int i3 = stickerPanelInfoFetcherRequest.LIZLLL;
        final String str2 = stickerPanelInfoFetcherRequest.LJ;
        boolean z2 = stickerPanelInfoFetcherRequest.LJI;
        boolean z3 = stickerPanelInfoFetcherRequest.LJII;
        boolean z4 = stickerPanelInfoFetcherRequest.LJIIIIZZ;
        boolean z5 = stickerPanelInfoFetcherRequest.LJIIJJI;
        final boolean z6 = stickerPanelInfoFetcherRequest.LJIIL;
        final boolean z7 = stickerPanelInfoFetcherRequest.LJIILIIL;
        boolean z8 = stickerPanelInfoFetcherRequest.LJIILJJIL;
        final boolean z9 = stickerPanelInfoFetcherRequest.LJIILLIIL;
        final boolean z10 = stickerPanelInfoFetcherRequest.LJIILL;
        final ?? r0 = new IFetchPanelInfoListener() { // from class: X.0G4V
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
            public final void onFail(ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onError(e.getException());
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(PanelInfoModel panelInfoModel) {
                if (!emitter.isDisposed()) {
                    PropInfoData propInfoData = defaultPanelInfoFetcher.LIZJ;
                    if (propInfoData != null) {
                        propInfoData.setReceivePanelInfoTime3(Long.valueOf(System.currentTimeMillis()));
                    }
                    if (panelInfoModel != null) {
                        ObservableEmitter<PanelInfoModel> observableEmitter = emitter;
                        observableEmitter.onNext(panelInfoModel);
                        observableEmitter.onComplete();
                        return;
                    }
                    emitter.onError(new IllegalArgumentException("sticker panel fetching failed"));
                }
            }
        };
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        Intrinsics.checkNotNullParameter(panel, "panel");
        if (z8) {
            if (z5) {
                c0gdr.LJIILIIL(panel, z, str, i, i2, i3, str2, true, z4, new IFetchPanelInfoListener() { // from class: X.0G4b
                    public final /* synthetic */ boolean LIZ = true;

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        r0.onFail(exceptionResult);
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel panelInfoModel) {
                        PanelInfoModel response = panelInfoModel;
                        Intrinsics.checkNotNullParameter(response, "response");
                        C0GCR.LIZIZ(response, this.LIZ, r0, z6, z7, z9, z10);
                    }
                });
                return;
            } else {
                c0gdr.LJIILIIL(panel, z, str, i, i2, i3, str2, false, z4, new IFetchPanelInfoListener() { // from class: X.0G4a
                    public final /* synthetic */ boolean LJIIIZ = true;

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(PanelInfoModel response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        r0.onSuccess(response);
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        final boolean z11 = this.LJIIIZ;
                        final IFetchPanelInfoListener iFetchPanelInfoListener = r0;
                        final boolean z12 = z6;
                        final boolean z13 = z7;
                        final boolean z14 = z9;
                        final boolean z15 = z10;
                        c0gdr.LJIILIIL(panel, z, str, i, i2, i3, str2, true, false, new IFetchPanelInfoListener() { // from class: X.0G4c
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchPanelInfoListener
                            public final void onFail(ExceptionResult exceptionResult2) {
                                iFetchPanelInfoListener.onFail(exceptionResult2);
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(PanelInfoModel panelInfoModel) {
                                PanelInfoModel response = panelInfoModel;
                                Intrinsics.checkNotNullParameter(response, "response");
                                C0GCR.LIZIZ(response, z11, iFetchPanelInfoListener, z12, z13, z14, z15);
                            }
                        });
                    }
                });
                return;
            }
        }
        C413780G4f.LJI(c0gdr, panel, z, str, i, i2, i3, str2, z2, z3, z4, r0);
    }

    public AOSubscribeS361S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
