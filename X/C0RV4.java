package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.ValidateResult;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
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

/* renamed from: X.0RV4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RV4 implements InterfaceC691960QyN {
    public final InterfaceC700130RRo LIZ;
    public final PropInfoData LIZIZ;
    public final Function2<Effect, String, Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final C0RVL LJ;
    public final List<C0RSA> LJFF;
    public final List<InterfaceC692370Qz2> LJI;

    public final C0RVB LJI() {
        return this.LIZ.stickerChanges();
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZIZ(AbstractC692340Qyz interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.LJI).remove(interceptor);
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZJ(C691840QyB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LJFF).remove(listener);
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZLLL(Effect effect) {
        this.LIZ.stickerChanges().LJIIL(effect);
    }

    @Override // X.InterfaceC691960QyN
    public final void LIZ(InterfaceC692370Qz2 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!((ArrayList) this.LJI).contains(interceptor)) {
            ((ArrayList) this.LJI).add(interceptor);
        }
    }

    @Override // X.InterfaceC691960QyN
    public final void LJ(C0RSA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LJFF).contains(listener)) {
            ((ArrayList) this.LJFF).add(listener);
        }
    }

    public final void LJIIIIZZ(final C700680RTr c700680RTr) {
        if (!c700680RTr.LJIIJJI) {
            return;
        }
        InterfaceC700690RTs interfaceC700690RTs = new InterfaceC700690RTs(this) { // from class: X.0RV6
            public final /* synthetic */ C0RV4 b;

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
                Effect effectLJJJJIZL;
                int i2;
                InterfaceC700690RTs interfaceC700690RTs2 = c700680RTr.LJI;
                if (interfaceC700690RTs2 != null) {
                    interfaceC700690RTs2.LLLLL();
                }
                C0RV4 c0rv4 = this.b;
                ValidateResult validateResultLIZ = c0rv4.LJ.LIZ(c0rv4.LIZ, c700680RTr.LIZ);
                if (!validateResultLIZ.LIZ) {
                    Function2<Effect, String, Unit> function2 = this.b.LIZJ;
                    if (function2 != null) {
                        function2.invoke(c700680RTr.LIZ, validateResultLIZ.getReason());
                        return;
                    }
                    return;
                }
                C0RV4 c0rv42 = this.b;
                List<InterfaceC692370Qz2> list = c0rv42.LJI;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof AbstractC692340Qyz) {
                        arrayList.add(next);
                    }
                }
                InterceptResult interceptResultLJII = c0rv42.LJII(arrayList, c700680RTr);
                if (interceptResultLJII.getIntercept()) {
                    Function2<Effect, String, Unit> function22 = this.b.LIZJ;
                    if (function22 != null) {
                        function22.invoke(c700680RTr.LIZ, interceptResultLJII.getReason());
                        return;
                    }
                    return;
                }
                C0RV4 c0rv43 = this.b;
                C700680RTr c700680RTr2 = c700680RTr;
                c0rv43.getClass();
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DefaultStickerSelectedController#useEffect:effectId:");
                sb.append(c700680RTr2.LIZ.getEffectId());
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
                PropInfoData propInfoData = c0rv43.LIZIZ;
                if (propInfoData != null) {
                    propInfoData.setUseEffectStartTime(System.currentTimeMillis());
                }
                PropInfoData propInfoData2 = c0rv43.LIZIZ;
                if (propInfoData2 != null) {
                    C700330RSi c700330RSi = (C700330RSi) c0rv43.LJI().LIZLLL().getValue();
                    if (c700330RSi != null) {
                        i2 = c700330RSi.LIZIZ;
                    } else {
                        i2 = -1;
                    }
                    propInfoData2.setPrePosition(i2);
                }
                PropInfoData propInfoData3 = c0rv43.LIZIZ;
                if (propInfoData3 != null) {
                    propInfoData3.setCurPosition(c700680RTr2.LIZIZ);
                }
                Effect effect = c700680RTr2.LIZ;
                int i3 = c700680RTr2.LIZIZ;
                if (C0RS1.LIZ(effect) && (effectLJJJJIZL = c0rv43.LIZ.LJJJJIZL()) != null && !C0RQX.LJJIIJZLJL(effectLJJJJIZL) && (TextUtils.isEmpty(effectLJJJJIZL.getParentId()) || !Intrinsics.areEqual(effectLJJJJIZL.getParentId(), effect.getParentId()))) {
                    c0rv43.LJFF(C708970Rki.LIZ(null, null, null, 7));
                    c0rv43.LIZ.stickerChanges().LJIIL(effect);
                }
                if (c0rv43.LJI().LJIILLIIL(effect)) {
                    Bundle bundle = c700680RTr2.LJ;
                    if (bundle != null) {
                        i = bundle.getInt("order", 1);
                    } else {
                        i = 1;
                    }
                    c0rv43.LJI().LJIL(i - 1, effect);
                } else {
                    c0rv43.LJI().LJIJI(effect);
                }
                C700330RSi c700330RSi2 = new C700330RSi(effect, i3, c700680RTr2.LIZJ, c700680RTr2.LJ);
                c0rv43.LIZ.stickerChanges().LJI(c700330RSi2);
                Iterator it2 = ((ArrayList) c0rv43.LJFF).iterator();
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
                                c0rv43.LIZ.LJJI(new C701120RVj(effect2, true, null, 4), null);
                            } else {
                                c0rv43.LIZ.LJIL(new C701120RVj(effect2, true, null, 4), null);
                            }
                        }
                    }
                }
            }

            {
                this.b = this;
            }
        };
        Effect effect = c700680RTr.LIZ;
        if (effect.getEffectType() != 1 && effect.getEffectType() != 2 && effect.getEffectType() != -1 && this.LIZ.LJJIZ(c700680RTr.LIZ)) {
            this.LIZ.LJIJ(c700680RTr.LIZ, interfaceC700690RTs);
        } else {
            interfaceC700690RTs.LLLLL();
        }
    }

    @Override // X.InterfaceC691960QyN
    public final <T> void LJFF(C0RVK<T> request) {
        String name;
        Function2<Effect, String, Unit> function2;
        Integer numValueOf;
        Long lValueOf;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectDownloadTrace submitRequest effect:");
        Effect sticker = request.getSticker();
        if ((sticker instanceof Effect) && sticker != null) {
            name = sticker.getName();
        } else {
            name = null;
        }
        sb.append(name);
        StringBuilderCache.release(sb);
        InterceptResult interceptResultLJII = LJII(this.LJI, request);
        PropInfoData propInfoData = this.LIZIZ;
        if (propInfoData != null) {
            propInfoData.setInterceptorEndTime(System.currentTimeMillis());
        }
        if (!interceptResultLJII.getIntercept()) {
            if (request instanceof C700310RSg) {
                this.LIZ.stickerChanges().LJIIL(null);
                C700310RSg c700310RSg = (C700310RSg) request;
                Effect effect = c700310RSg.LIZ;
                LJI().LJIJI(null);
                if (!LJI().LJIILLIIL(effect)) {
                    Iterator it = ((ArrayList) this.LJFF).iterator();
                    while (it.hasNext()) {
                        ((C0RSA) it.next()).LIZ(new C700320RSh(effect, c700310RSg.LIZIZ, c700310RSg.LIZJ, c700310RSg.LIZLLL, c700310RSg.LJ, 8));
                    }
                    return;
                }
                return;
            }
            if (request instanceof C700680RTr) {
                final C700680RTr c700680RTr = (C700680RTr) request;
                this.LIZ.stickerChanges().LJIIL(c700680RTr.LIZ);
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DefaultStickerSelectedController#downloadSticker:effectId:");
                sb2.append(c700680RTr.LIZ.getEffectId());
                interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb2));
                Function0<Unit> function0 = this.LIZLLL;
                if (function0 != null) {
                    function0.invoke();
                }
                PropInfoData propInfoData2 = this.LIZIZ;
                if (propInfoData2 != null) {
                    propInfoData2.setDownloadStartTime(System.currentTimeMillis());
                }
                PropInfoData propInfoData3 = this.LIZIZ;
                if (propInfoData3 != null) {
                    Bundle bundle = c700680RTr.LJ;
                    if (bundle != null) {
                        string2 = bundle.getString("click_method");
                    } else {
                        string2 = null;
                    }
                    propInfoData3.setClickMethod(string2);
                }
                PropInfoData propInfoData4 = this.LIZIZ;
                if (propInfoData4 != null) {
                    Bundle bundle2 = c700680RTr.LJ;
                    if (bundle2 != null) {
                        string = bundle2.getString("apply_while_sliding");
                    } else {
                        string = null;
                    }
                    propInfoData4.setApplyWhileSliding(string);
                }
                PropInfoData propInfoData5 = this.LIZIZ;
                if (propInfoData5 != null) {
                    Bundle bundle3 = c700680RTr.LJ;
                    if (bundle3 != null) {
                        lValueOf = Long.valueOf(bundle3.getLong("first_scroll_duration"));
                    } else {
                        lValueOf = null;
                    }
                    propInfoData5.setFirstScrollDuration(lValueOf);
                }
                PropInfoData propInfoData6 = this.LIZIZ;
                if (propInfoData6 != null) {
                    Bundle bundle4 = c700680RTr.LJ;
                    if (bundle4 != null) {
                        numValueOf = Integer.valueOf(bundle4.getInt("continuous_apply_count_while_scroll"));
                    } else {
                        numValueOf = null;
                    }
                    propInfoData6.setContinuousApplyCount(numValueOf);
                }
                InterfaceC431510GpG interfaceC431510GpG = new InterfaceC431510GpG() { // from class: X.0RV8
                    @Override // X.InterfaceC431510GpG
                    public final void LJIIIZ(Effect effect2) {
                        String effectId;
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DefaultStickerSelectedController#downloadSticker:onHitCache:effectId:");
                        if (effect2 != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb3.append(effectId);
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb3));
                        PropInfoData propInfoData7 = this.a.LIZIZ;
                        if (propInfoData7 != null) {
                            propInfoData7.setDownloadHitCacheEndTime(System.currentTimeMillis());
                        }
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp instanceof InterfaceC431510GpG) {
                            ((InterfaceC431510GpG) c0rvp).LJIIIZ(effect2);
                        } else if (c0rvp != null) {
                            c0rvp.onSuccess(effect2, c700680RTr2.LJ);
                        }
                        this.a.LJIIIIZZ(c700680RTr);
                        this.a.LIZ.LJJII();
                    }

                    @Override // X.C0RVP
                    public final void onDownloading(Effect effect2, Bundle bundle5) {
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onDownloading(effect2, c700680RTr2.LJ);
                        }
                        this.a.LIZ.LJJII();
                    }

                    @Override // X.C0RVP
                    public final void onSuccess(Effect effect2, Bundle bundle5) {
                        String effectId;
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DefaultStickerSelectedController#downloadSticker:onSuccess:effectId:");
                        if (effect2 != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb3.append(effectId);
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb3));
                        PropInfoData propInfoData7 = this.a.LIZIZ;
                        if (propInfoData7 != null) {
                            propInfoData7.setDownloadSuccessEndTime(System.currentTimeMillis());
                        }
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onSuccess(effect2, c700680RTr2.LJ);
                        }
                        this.a.LJIIIIZZ(c700680RTr);
                        this.a.LIZ.LJJII();
                    }

                    @Override // X.C0RVP
                    public final void onProgress(Effect effect2, int i, Bundle bundle5) {
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onProgress(effect2, i, c700680RTr2.LJ);
                        }
                        this.a.LIZ.LJJII();
                    }

                    @Override // X.C0RVP
                    public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle5) {
                        String effectId;
                        Exception exception;
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("DefaultStickerSelectedController#downloadSticker:onFailed:effectId:");
                        Exception exception2 = null;
                        if (effect2 != null) {
                            effectId = effect2.getEffectId();
                        } else {
                            effectId = null;
                        }
                        sb3.append(effectId);
                        sb3.append(":exception:");
                        if (exceptionResult != null) {
                            exception = exceptionResult.getException();
                        } else {
                            exception = null;
                        }
                        sb3.append(exception);
                        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onFailed:");
                        if (exceptionResult != null) {
                            exception2 = exceptionResult.getException();
                        }
                        sb4.append(Log.getStackTraceString(exception2));
                        sb4.append(' ');
                        StringBuilderCache.release(sb4);
                        PropInfoData propInfoData7 = this.a.LIZIZ;
                        if (propInfoData7 != null) {
                            propInfoData7.setDownloadFailedEndTime(System.currentTimeMillis());
                        }
                        C700680RTr c700680RTr2 = c700680RTr;
                        C0RVP c0rvp = c700680RTr2.LJFF;
                        if (c0rvp != null) {
                            c0rvp.onFailed(effect2, exceptionResult, c700680RTr2.LJ);
                        }
                        this.a.LIZ.LJJII();
                    }
                };
                Effect effect2 = c700680RTr.LIZ;
                boolean z = false;
                int i = 2;
                if (effect2.getEffectType() != 1 && effect2.getEffectType() != 2 && effect2.getEffectType() != -1) {
                    if (GenericTemplateExtKt.isGenericTemplate(c700680RTr.LIZ)) {
                        this.LIZ.LJJI(new C701120RVj(c700680RTr.LIZ, z, c700680RTr, i), interfaceC431510GpG);
                        return;
                    }
                    Effect effect3 = c700680RTr.LIZ;
                    if (effect3 instanceof ImageEffect) {
                        this.LIZ.LJIILIIL(new C701120RVj(effect3, z, c700680RTr, i), interfaceC431510GpG);
                        return;
                    } else {
                        this.LIZ.LJIL(new C701120RVj(effect3, z, c700680RTr, i), interfaceC431510GpG);
                        return;
                    }
                }
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("DefaultStickerSelectedController#downloadSticker:shouldNotDownloadEffect:effectId:");
                sb3.append(c700680RTr.LIZ.getEffectId());
                interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb3));
                interfaceC431510GpG.onSuccess(c700680RTr.LIZ, null);
                return;
            }
            return;
        }
        Effect sticker2 = request.getSticker();
        if ((sticker2 instanceof Effect) && sticker2 != null && (function2 = this.LIZJ) != null) {
            function2.invoke(sticker2, interceptResultLJII.getReason());
        }
    }

    public final <T> InterceptResult LJII(List<? extends InterfaceC692370Qz2> list, C0RVK<T> c0rvk) {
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

    public /* synthetic */ C0RV4(InterfaceC700130RRo interfaceC700130RRo, PropInfoData propInfoData, int i) {
        this(interfaceC700130RRo, (i & 2) != 0 ? null : propInfoData, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0RV4(InterfaceC700130RRo stickerDataManager, PropInfoData propInfoData, C0RVL c0rvl, Function2<? super Effect, ? super String, Unit> function2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        this.LIZ = stickerDataManager;
        this.LIZIZ = propInfoData;
        this.LIZJ = function2;
        this.LIZLLL = function0;
        this.LJ = c0rvl == null ? C0RVC.LIZ : c0rvl;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
    }
}
