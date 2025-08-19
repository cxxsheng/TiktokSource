package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700060RRh {
    public static final Effect LIZLLL(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        return iStickerModule.B().getCurrentEffect();
    }

    public static final void LIZ(InterfaceC697230RGk interfaceC697230RGk) {
        Intrinsics.checkNotNullParameter(interfaceC697230RGk, "<this>");
        interfaceC697230RGk.z().LJFF(C708970Rki.LIZ(null, null, null, 7));
    }

    public static final boolean LJ(IStickerModule iStickerModule) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        C0ROC c0rocA = iStickerModule.A();
        if (c0rocA == null || !c0rocA.isShowing()) {
            return false;
        }
        return true;
    }

    public static final void LJIIIIZZ(final IStickerModule iStickerModule, final Effect effect) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        iStickerModule.C().post(new Runnable() { // from class: X.0RAw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Effect effect2 = effect;
                if (effect2 == null) {
                    C700060RRh.LJIIIZ(iStickerModule, C708970Rki.LIZ(null, null, null, 7));
                } else {
                    C700060RRh.LJIIIZ(iStickerModule, C708970Rki.LIZIZ(effect2, -1, RequestSource.MANUAL_SET, null, null, null, null, 0, null, false, false, false, null, 4092));
                }
            }
        });
    }

    public static final void LJIIIZ(IStickerModule iStickerModule, C0RVK<?> request) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        Intrinsics.checkNotNullParameter(request, "request");
        iStickerModule.z().LJFF(request);
    }

    public static final void LIZJ(IStickerModule iStickerModule, List<String> effectIds, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        iStickerModule.B().LIZ(effectIds, map, iFetchEffectListByIdsListener);
    }

    public static final void LIZIZ(IStickerModule iStickerModule, String effectId, Map<String, String> map, boolean z, IFetchEffectListListener iFetchEffectListListener) {
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        iStickerModule.B().LIZJ(CollectionsKt__CollectionsJVMKt.listOf(effectId), z, map, iFetchEffectListListener);
    }

    public static final void LJII(InterfaceC700100RRl interfaceC700100RRl, IStickerModule iStickerModule, List<? extends Effect> list, boolean z, Bundle bundle, C0RVP c0rvp, EffectListResponse effectListResponse) {
        int i;
        Effect effect = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) effectListResponse.getData());
        if (effect != null) {
            if (C410370FwG.LIZ(effect.getChildren())) {
                if (interfaceC700100RRl != null) {
                    interfaceC700100RRl.LIZ();
                    return;
                }
                return;
            }
            if (!C410370FwG.LIZ(effectListResponse.getCollection())) {
                iStickerModule.B().LJJIJIIJIL().LJIIIZ().LJIIIIZZ(effectListResponse.getCollection());
            }
            if (!C410370FwG.LIZ(effectListResponse.getBindEffects())) {
                iStickerModule.B().LJJIJIIJIL().LJIIIZ().LJIIZILJ(effectListResponse.getBindEffects());
            }
            if (interfaceC700100RRl != null) {
                interfaceC700100RRl.LIZIZ();
            }
            InterfaceC691960QyN interfaceC691960QyNZ = iStickerModule.z();
            if (z) {
                i = 1;
            } else {
                i = -1;
            }
            interfaceC691960QyNZ.LJFF(C708970Rki.LIZIZ(effect, i, RequestSource.MANUAL_SET, null, bundle, c0rvp, null, 0, null, false, false, false, null, 4068));
        }
    }

    public static final void LJI(InterfaceC700100RRl interfaceC700100RRl, List<? extends Effect> list, Effect effect, IStickerModule iStickerModule, boolean z, Bundle bundle, C0RVP c0rvp, EffectListResponse effectListResponse) {
        List<Effect> collection = effectListResponse.getCollection();
        int i = 1;
        if (collection != null && !collection.isEmpty()) {
            Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
            iStickerModule.B().LJJIJIIJIL().LJIIIZ().LJIIIIZZ(collection);
            iStickerModule.B().LJIIJJI((Effect) CollectionsKt___CollectionsKt.first((List) collection));
        }
        if (interfaceC700100RRl != null) {
            interfaceC700100RRl.LIZIZ();
        }
        InterfaceC691960QyN interfaceC691960QyNZ = iStickerModule.z();
        Intrinsics.checkNotNull(effect);
        if (!z) {
            i = -1;
        }
        interfaceC691960QyNZ.LJFF(C708970Rki.LIZIZ(effect, i, RequestSource.MANUAL_SET, null, bundle, c0rvp, null, 0, null, false, false, false, null, 4068));
    }

    public static void LJFF(final IStickerModule iStickerModule, final List effects, final boolean z, boolean z2, C0RVP c0rvp, int i, InterfaceC700100RRl interfaceC700100RRl, Effect effect, boolean z3, Bundle bundle, EffectListResponse effectListResponse, int i2) {
        boolean z4;
        int i3;
        int i4;
        int i5;
        InterfaceC700110RRm interfaceC700110RRmVO;
        EffectListResponse effectListResponse2 = effectListResponse;
        final Effect effect2 = effect;
        InterfaceC700100RRl interfaceC700100RRl2 = interfaceC700100RRl;
        Bundle bundle2 = bundle;
        final int iLIZJ = i;
        C0RVP c0rvp2 = c0rvp;
        if ((i2 & 16) != 0) {
            c0rvp2 = null;
        }
        if ((i2 & 32) != 0) {
            InterfaceC700130RRo interfaceC700130RRoB = iStickerModule.B();
            Intrinsics.checkNotNullParameter(interfaceC700130RRoB, "<this>");
            iLIZJ = C701110RVi.LIZJ(interfaceC700130RRoB);
        }
        if ((i2 & 64) != 0) {
            interfaceC700100RRl2 = null;
        }
        if ((i2 & 128) != 0) {
            effect2 = (Effect) CollectionsKt___CollectionsKt.firstOrNull(effects);
        }
        if ((i2 & 256) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((i2 & 512) != 0) {
            z3 = false;
        }
        if ((i2 & 4096) != 0) {
            bundle2 = null;
        }
        if ((i2 & 8192) != 0) {
            effectListResponse2 = null;
        }
        Intrinsics.checkNotNullParameter(iStickerModule, "<this>");
        Intrinsics.checkNotNullParameter(effects, "effects");
        if (!effects.isEmpty()) {
            if (z) {
                iStickerModule.B().LJIJJLI(new C0G7Y(effects, iLIZJ, 0, 24));
            }
            if (!z2) {
                if (interfaceC700100RRl2 != null) {
                    interfaceC700100RRl2.LIZIZ();
                    return;
                }
                return;
            }
            if (effect2 == null) {
                return;
            }
            C0ROC c0rocA = iStickerModule.A();
            if (c0rocA != null && (interfaceC700110RRmVO = c0rocA.VO()) != null) {
                interfaceC700110RRmVO.LLJ(new InterfaceC696770REq(iLIZJ, effect2) { // from class: X.0RRk
                    public final int a;
                    public final Effect b;

                    {
                        Intrinsics.checkNotNullParameter(effect2, "autoUseEffect");
                        this.a = iLIZJ;
                        this.b = effect2;
                    }

                    @Override // X.InterfaceC696770REq
                    public final boolean LLJLIL(int i6, int i7, Effect effect3) {
                        Intrinsics.checkNotNullParameter(effect3, "effect");
                        if (i6 == this.a) {
                            if (!Intrinsics.areEqual(effect3.getEffectId(), this.b.getParentId())) {
                                if (C0RQX.LJJIIJZLJL(effect3) && Intrinsics.areEqual(effect3.getEffectId(), this.b.getEffectId())) {
                                    return true;
                                }
                                return false;
                            }
                            return true;
                        }
                        return false;
                    }
                });
            }
            C0ROC c0rocA2 = iStickerModule.A();
            if (c0rocA2 != null) {
                c0rocA2.prepare();
            }
            iStickerModule.B().LJJJJI(iLIZJ);
            if (C0RQX.LJJIIJZLJL(effect2)) {
                if (z3) {
                    if (effectListResponse2 != null) {
                        LJI(interfaceC700100RRl2, effects, effect2, iStickerModule, z, bundle2, c0rvp2, effectListResponse2);
                        return;
                    }
                    final Effect effect3 = effect2;
                    final Bundle bundle3 = bundle2;
                    final C0RVP c0rvp3 = c0rvp2;
                    final InterfaceC700100RRl interfaceC700100RRl3 = interfaceC700100RRl2;
                    LIZJ(iStickerModule, CollectionsKt__CollectionsJVMKt.listOf(effect2.getEffectId()), null, new IFetchEffectListByIdsListener() { // from class: X.0RRi
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            InterfaceC700100RRl interfaceC700100RRl4 = interfaceC700100RRl3;
                            if (interfaceC700100RRl4 != null) {
                                interfaceC700100RRl4.LIZ();
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse3) {
                            EffectListResponse effectListResponse4 = effectListResponse3;
                            if (effectListResponse4 != null) {
                                C700060RRh.LJI(interfaceC700100RRl3, effects, effect3, iStickerModule, z, bundle3, c0rvp3, effectListResponse4);
                            }
                        }
                    });
                    return;
                }
                InterfaceC691960QyN interfaceC691960QyNZ = iStickerModule.z();
                if (z) {
                    i5 = 1;
                } else {
                    i5 = -1;
                }
                interfaceC691960QyNZ.LJFF(C708970Rki.LIZIZ(effect2, i5, RequestSource.MANUAL_SET, null, bundle2, c0rvp2, null, 0, null, false, false, false, null, 4068));
                return;
            }
            String parentId = effect2.getParentId();
            if (parentId != null && parentId.length() != 0) {
                C0ROC c0rocA3 = iStickerModule.A();
                if (c0rocA3 != null) {
                    c0rocA3.prepare();
                }
                iStickerModule.B().LJIIJJI(effect2);
            }
            if (effectListResponse2 != null) {
                LJII(interfaceC700100RRl2, iStickerModule, effects, z, bundle2, c0rvp2, effectListResponse2);
                return;
            }
            if (!C699860RQn.LJIIJJI(effect2)) {
                String parentId2 = effect2.getParentId();
                if (parentId2 != null && parentId2.length() != 0) {
                    String parentId3 = effect2.getParentId();
                    Intrinsics.checkNotNull(parentId3);
                    final InterfaceC700100RRl interfaceC700100RRl4 = interfaceC700100RRl2;
                    final Bundle bundle4 = bundle2;
                    final C0RVP c0rvp4 = c0rvp2;
                    LIZJ(iStickerModule, CollectionsKt__CollectionsJVMKt.listOf(parentId3), null, new IFetchEffectListByIdsListener() { // from class: X.0RRj
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            InterfaceC700100RRl interfaceC700100RRl5 = interfaceC700100RRl4;
                            if (interfaceC700100RRl5 != null) {
                                interfaceC700100RRl5.LIZ();
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectListResponse effectListResponse3) {
                            EffectListResponse effectListResponse4 = effectListResponse3;
                            if (effectListResponse4 != null) {
                                C700060RRh.LJII(interfaceC700100RRl4, iStickerModule, effects, z, bundle4, c0rvp4, effectListResponse4);
                            }
                        }
                    });
                    return;
                }
                if (interfaceC700100RRl2 != null) {
                    interfaceC700100RRl2.LIZIZ();
                }
                InterfaceC691960QyN interfaceC691960QyNZ2 = iStickerModule.z();
                if (z) {
                    i4 = 1;
                } else {
                    i4 = -1;
                }
                interfaceC691960QyNZ2.LJFF(C708970Rki.LIZIZ(effect2, i4, RequestSource.MANUAL_SET, null, bundle2, c0rvp2, null, 0, null, false, false, false, null, 4068));
                return;
            }
            if (C699860RQn.LJIIJJI(effect2) && interfaceC700100RRl2 != null) {
                interfaceC700100RRl2.LIZIZ();
            }
            Bundle bundle5 = new Bundle();
            if (bundle2 != null) {
                bundle5.putAll(bundle2);
            }
            InterfaceC691960QyN interfaceC691960QyNZ3 = iStickerModule.z();
            if (z) {
                i3 = 1;
            } else {
                i3 = -1;
            }
            interfaceC691960QyNZ3.LJFF(C708970Rki.LIZIZ(effect2, i3, RequestSource.MANUAL_SET, null, bundle5, c0rvp2, null, 0, null, false, false, z4, null, 3044));
        }
    }
}
