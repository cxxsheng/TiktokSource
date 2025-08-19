package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectState;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RV5, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RV5 implements InterfaceC691960QyN {
    public final IGenericEffectDataManager LIZ;
    public final C0RVJ LIZIZ;
    public final InterfaceC431810Gpk LIZJ;
    public final PropInfoData LIZLLL;
    public final Function2<Effect, String, Unit> LJ;
    public final Function0<Unit> LJFF;
    public final C0RVM LJI;
    public final List<C0RSA> LJII;
    public final List<InterfaceC692370Qz2> LJIIIIZZ;

    @Override // X.InterfaceC691960QyN
    public final void LIZIZ(AbstractC692340Qyz interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.LJIIIIZZ).remove(interceptor);
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZJ(C691840QyB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJII).remove(listener);
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZLLL(Effect effect) {
        this.LIZ.stickerChanges().LJIIIIZZ(new C0G8Q(effect));
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZ(InterfaceC692370Qz2 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!((ArrayList) this.LJIIIIZZ).contains(interceptor)) {
            ((ArrayList) this.LJIIIIZZ).add(interceptor);
        }
    }

    @Override // X.InterfaceC691960QyN
    public final void LJ(C0RSA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LJII).contains(listener)) {
            ((ArrayList) this.LJII).add(listener);
        }
    }

    public final void LJII(final C700680RTr c700680RTr) {
        if (!c700680RTr.LJIIJJI) {
            return;
        }
        InterfaceC700690RTs interfaceC700690RTs = new InterfaceC700690RTs() { // from class: X.0RV7
            @Override // X.InterfaceC700690RTs
            public final void LJJJZ() {
                InterfaceC700690RTs interfaceC700690RTs2 = c700680RTr.LJI;
                if (interfaceC700690RTs2 != null) {
                    interfaceC700690RTs2.LJJJZ();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC700690RTs
            public final void LLLLL() {
                int i;
                InterfaceC700690RTs interfaceC700690RTs2 = c700680RTr.LJI;
                if (interfaceC700690RTs2 != null) {
                    interfaceC700690RTs2.LLLLL();
                }
                ValidateResult validateResultLIZ = this.LJI.LIZ(new C0G8Q(c700680RTr.LIZ), this.LIZ);
                if (!validateResultLIZ.LIZ) {
                    Function2<Effect, String, Unit> function2 = this.LJ;
                    if (function2 != null) {
                        function2.invoke(c700680RTr.LIZ, validateResultLIZ.getReason());
                        return;
                    }
                    return;
                }
                C0RV5 c0rv5 = this;
                List<InterfaceC692370Qz2> list = c0rv5.LJIIIIZZ;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof AbstractC692340Qyz) {
                        arrayList.add(next);
                    }
                }
                InterceptResult interceptResultLJI = c0rv5.LJI(arrayList, c700680RTr);
                if (interceptResultLJI.getIntercept()) {
                    Function2<Effect, String, Unit> function22 = this.LJ;
                    if (function22 != null) {
                        function22.invoke(c700680RTr.LIZ, interceptResultLJI.getReason());
                        return;
                    }
                    return;
                }
                C0RV5 c0rv52 = this;
                C700680RTr c700680RTr2 = c700680RTr;
                c0rv52.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DefaultStickerSelectedController#useEffect:effectId:");
                sb.append(c700680RTr2.LIZ.getEffectId());
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                PropInfoData propInfoData = c0rv52.LIZLLL;
                if (propInfoData != null) {
                    propInfoData.setUseEffectStartTime(System.currentTimeMillis());
                }
                PropInfoData propInfoData2 = c0rv52.LIZLLL;
                if (propInfoData2 != null) {
                    C700330RSi c700330RSi = (C700330RSi) c0rv52.LIZ.stickerChanges().LIZLLL().getValue();
                    if (c700330RSi != null) {
                        i = c700330RSi.LIZIZ;
                    } else {
                        i = -1;
                    }
                    propInfoData2.setPrePosition(i);
                }
                PropInfoData propInfoData3 = c0rv52.LIZLLL;
                if (propInfoData3 != null) {
                    propInfoData3.setCurPosition(c700680RTr2.LIZIZ);
                }
                Effect effect = c700680RTr2.LIZ;
                int i2 = c700680RTr2.LIZIZ;
                C0RS1.LIZ(effect);
                c0rv52.LIZ.stickerChanges().useStickerInternal(new C0G8Q(effect));
                C700330RSi c700330RSi2 = new C700330RSi(effect, i2, c700680RTr2.LIZJ, c700680RTr2.LJ);
                c0rv52.LIZ.stickerChanges().LJI(c700330RSi2);
                Iterator it2 = ((ArrayList) c0rv52.LJII).iterator();
                while (it2.hasNext()) {
                    C0RSA c0rsa = (C0RSA) it2.next();
                    InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DefaultStickerSelectedController#useEffect:listener:");
                    sb2.append(c0rsa);
                    interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                    c0rsa.LIZIZ(c700330RSi2);
                }
                List<Effect> list2 = c700680RTr2.LIZLLL;
                if (list2 != null) {
                    for (Effect effect2 : list2) {
                        if (effect2 != null) {
                            if (GenericTemplateExtKt.isGenericTemplate(effect2)) {
                                c0rv52.LIZIZ.LJJI(new C701120RVj(effect2, true, null, 4), null);
                            } else {
                                c0rv52.LIZIZ.LJIL(new C701120RVj(effect2, true, null, 4), null);
                            }
                        }
                    }
                }
            }
        };
        Effect effect = c700680RTr.LIZ;
        if (effect.getEffectType() != 1 && effect.getEffectType() != 2 && effect.getEffectType() != -1 && this.LIZJ.LJJIZ(c700680RTr.LIZ)) {
            this.LIZJ.LJIJ(c700680RTr.LIZ, interfaceC700690RTs);
        } else {
            interfaceC700690RTs.LLLLL();
        }
    }

    @Override // X.InterfaceC691960QyN
    public final <T> void LJFF(C0RVK<T> request) {
        Function2<Effect, String, Unit> function2;
        Long lValueOf;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(request, "request");
        InterceptResult interceptResultLJI = LJI(this.LJIIIIZZ, request);
        PropInfoData propInfoData = this.LIZLLL;
        if (propInfoData != null) {
            propInfoData.setInterceptorEndTime(System.currentTimeMillis());
        }
        Integer numValueOf = null;
        if (!interceptResultLJI.getIntercept()) {
            if (request instanceof C700310RSg) {
                this.LIZ.stickerChanges().LJIIIIZZ(null);
                C700310RSg c700310RSg = (C700310RSg) request;
                Effect effect = c700310RSg.LIZ;
                this.LIZ.stickerChanges().useStickerInternal(null);
                Iterator it = ((ArrayList) this.LJII).iterator();
                while (it.hasNext()) {
                    ((C0RSA) it.next()).LIZ(new C700320RSh(effect, c700310RSg.LIZIZ, c700310RSg.LIZJ, c700310RSg.LIZLLL, c700310RSg.LJ, 8));
                }
                return;
            }
            if (request instanceof C700680RTr) {
                final C700680RTr c700680RTr = (C700680RTr) request;
                this.LIZ.stickerChanges().LJIIIIZZ(new C0G8Q(c700680RTr.LIZ));
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DefaultStickerSelectedController#downloadSticker:effectId:");
                sb.append(c700680RTr.LIZ.getEffectId());
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                Function0<Unit> function0 = this.LJFF;
                if (function0 != null) {
                    function0.invoke();
                }
                PropInfoData propInfoData2 = this.LIZLLL;
                if (propInfoData2 != null) {
                    propInfoData2.setDownloadStartTime(System.currentTimeMillis());
                }
                PropInfoData propInfoData3 = this.LIZLLL;
                if (propInfoData3 != null) {
                    Bundle bundle = c700680RTr.LJ;
                    if (bundle != null) {
                        string2 = bundle.getString("click_method");
                    } else {
                        string2 = null;
                    }
                    propInfoData3.setClickMethod(string2);
                }
                PropInfoData propInfoData4 = this.LIZLLL;
                if (propInfoData4 != null) {
                    Bundle bundle2 = c700680RTr.LJ;
                    if (bundle2 != null) {
                        string = bundle2.getString("apply_while_sliding");
                    } else {
                        string = null;
                    }
                    propInfoData4.setApplyWhileSliding(string);
                }
                PropInfoData propInfoData5 = this.LIZLLL;
                if (propInfoData5 != null) {
                    Bundle bundle3 = c700680RTr.LJ;
                    if (bundle3 != null) {
                        lValueOf = Long.valueOf(bundle3.getLong("first_scroll_duration"));
                    } else {
                        lValueOf = null;
                    }
                    propInfoData5.setFirstScrollDuration(lValueOf);
                }
                PropInfoData propInfoData6 = this.LIZLLL;
                if (propInfoData6 != null) {
                    Bundle bundle4 = c700680RTr.LJ;
                    if (bundle4 != null) {
                        numValueOf = Integer.valueOf(bundle4.getInt("continuous_apply_count_while_scroll"));
                    }
                    propInfoData6.setContinuousApplyCount(numValueOf);
                }
                InterfaceC431510GpG interfaceC431510GpG = new InterfaceC431510GpG() { // from class: X.0RV9
                    @Override // X.InterfaceC431510GpG
                    public final void LJIIIZ(Effect effect2) {
                        String effectId;
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DefaultStickerSelectedController#downloadSticker:onHitCache:effectId:");
                        if (effect2 != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb2.append(effectId);
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                        PropInfoData propInfoData7 = this.LIZLLL;
                        if (propInfoData7 != null) {
                            propInfoData7.setDownloadHitCacheEndTime(System.currentTimeMillis());
                        }
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp instanceof InterfaceC431510GpG) {
                            Intrinsics.checkNotNull(c0rvp, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.fetcher.OnStickerDownloadListenerWithCache");
                            ((InterfaceC431510GpG) c0rvp).LJIIIZ(effect2);
                        } else if (c0rvp != null) {
                            c0rvp.onSuccess(effect2, c700680RTr2.LJ);
                        }
                        this.LJII(c700680RTr);
                    }

                    @Override // X.C0RVP
                    public final void onDownloading(Effect effect2, Bundle bundle5) {
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onDownloading(effect2, c700680RTr2.LJ);
                        }
                    }

                    @Override // X.C0RVP
                    public final void onSuccess(Effect effect2, Bundle bundle5) {
                        String effectId;
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DefaultStickerSelectedController#downloadSticker:onSuccess:effectId:");
                        if (effect2 != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb2.append(effectId);
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                        PropInfoData propInfoData7 = this.LIZLLL;
                        if (propInfoData7 != null) {
                            propInfoData7.setDownloadSuccessEndTime(System.currentTimeMillis());
                        }
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onSuccess(effect2, c700680RTr2.LJ);
                        }
                        this.LJII(c700680RTr);
                    }

                    @Override // X.C0RVP
                    public final void onProgress(Effect effect2, int i, Bundle bundle5) {
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onProgress(effect2, i, c700680RTr2.LJ);
                        }
                    }

                    @Override // X.C0RVP
                    public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle5) {
                        String effectId;
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("DefaultStickerSelectedController#downloadSticker:onFailed:effectId:");
                        Exception exception = null;
                        if (effect2 != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb2.append(effectId);
                        sb2.append(":exception:");
                        if (exceptionResult != null) {
                            exception = exceptionResult.getException();
                        }
                        sb2.append(exception);
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                        PropInfoData propInfoData7 = this.LIZLLL;
                        if (propInfoData7 != null) {
                            propInfoData7.setDownloadFailedEndTime(System.currentTimeMillis());
                        }
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onFailed(effect2, exceptionResult, c700680RTr2.LJ);
                        }
                    }
                };
                Effect effect2 = c700680RTr.LIZ;
                if (effect2.getEffectType() != 1 && effect2.getEffectType() != 2 && effect2.getEffectType() != -1) {
                    if (GenericTemplateExtKt.isGenericTemplate(c700680RTr.LIZ)) {
                        this.LIZIZ.LJJI(new C701120RVj(c700680RTr.LIZ, false, c700680RTr, 2), interfaceC431510GpG);
                        return;
                    }
                    Effect effect3 = c700680RTr.LIZ;
                    if (effect3 instanceof ImageEffect) {
                        this.LIZIZ.LJIILIIL(new C701120RVj(effect3, false, c700680RTr, 2), interfaceC431510GpG);
                        return;
                    } else {
                        this.LIZIZ.LJIL(new C701120RVj(effect3, false, c700680RTr, 2), interfaceC431510GpG);
                        return;
                    }
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DefaultStickerSelectedController#downloadSticker:shouldNotDownloadEffect:effectId:");
                sb2.append(c700680RTr.LIZ.getEffectId());
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb2));
                interfaceC431510GpG.onSuccess(c700680RTr.LIZ, null);
                return;
            }
            return;
        }
        Effect sticker = request.getSticker();
        if ((sticker instanceof Effect) && sticker != null && (function2 = this.LJ) != null) {
            function2.invoke(sticker, interceptResultLJI.getReason());
        }
    }

    public C0RV5(IGenericEffectDataManager stickerDataManager, C431750Gpe stickerDownloaderFacade) {
        C431820Gpl stickerUpdater = new InterfaceC431810Gpk() { // from class: X.0Gpl
            @Override // X.InterfaceC431810Gpk
            public final boolean LJJIZ(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                return false;
            }

            @Override // X.InterfaceC431810Gpk
            public final void LJIJ(Effect effect, InterfaceC700690RTs onUpdate) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
                onUpdate.LLLLL();
            }
        };
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(stickerDownloaderFacade, "stickerDownloaderFacade");
        Intrinsics.checkNotNullParameter(stickerUpdater, "stickerUpdater");
        this.LIZ = stickerDataManager;
        this.LIZIZ = stickerDownloaderFacade;
        this.LIZJ = stickerUpdater;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = new C0RVM() { // from class: X.0RVD
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0RVM
            public final ValidateResult LIZ(C0G8Q c0g8q, IGenericEffectDataManager stickerDataManager2) {
                String effectId;
                Intrinsics.checkNotNullParameter(stickerDataManager2, "stickerDataManager");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("effect:");
                sb.append(c0g8q.getName());
                StringBuilderCache.release(sb);
                if (c0g8q.getEffectId() == null) {
                    return new ValidateResult(true, null);
                }
                IGenericEffectState iGenericEffectStateStickerChanges = stickerDataManager2.stickerChanges();
                String effectId2 = c0g8q.getEffectId();
                GenericEffectPanelModel genericEffectPanelModel = (GenericEffectPanelModel) iGenericEffectStateStickerChanges.LIZIZ().getValue();
                if (genericEffectPanelModel != null) {
                    effectId = genericEffectPanelModel.getEffectId();
                } else {
                    effectId = null;
                }
                if (Intrinsics.areEqual(effectId2, effectId)) {
                    return new ValidateResult(true, null);
                }
                return new ValidateResult(false, "not_latest_want_to_use_sticker");
            }
        };
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
    }

    public final <T> InterceptResult LJI(List<? extends InterfaceC692370Qz2> list, C0RVK<T> c0rvk) {
        Iterator<? extends InterfaceC692370Qz2> it = list.iterator();
        String strRelease = "";
        boolean z = false;
        while (it.hasNext()) {
            InterceptResult interceptResultLIZ = it.next().LIZ(c0rvk);
            if (!z && !interceptResultLIZ.getIntercept()) {
                z = false;
            } else {
                z = true;
            }
            String reason = interceptResultLIZ.getReason();
            if (reason != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(reason);
                sb.append('|');
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return new InterceptResult(z, strRelease);
    }
}
