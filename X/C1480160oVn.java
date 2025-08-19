package X;

import Y.AFunctionS463S0100000_30;
import com.bef.effectsdk.ResourceFinder;
import com.bytedance.android.live.core.resources.AssetsModel;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gift.GiftEffectResourceServiceHolder;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PreDownloadService$preDownloadFloatAsset$1$1;
import com.bytedance.android.livesdk.revenue.service.effect.RevStickerPanel;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oVn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480160oVn implements C07VH, InterfaceC1480300oW1 {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ZcH] */
    @Override // X.InterfaceC1480300oW1
    public final C907580ZcH Sl() {
        final C1765670vwI c1765670vwI = new C1765670vwI();
        return new InterfaceC906460ZaT(c1765670vwI) { // from class: X.0ZcH
            public final ResourceFinder LIZ;

            @Override // X.InterfaceC906460ZaT
            public final long createNativeResourceFinder(long j) {
                return this.LIZ.createNativeResourceFinder(j);
            }

            @Override // X.InterfaceC906460ZaT
            public final void release(long j) {
                this.LIZ.release(j);
            }

            {
                Intrinsics.checkNotNullParameter(c1765670vwI, "finder");
                this.LIZ = c1765670vwI;
            }
        };
    }

    @Override // X.InterfaceC1480300oW1
    public final boolean Yn() {
        Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
        if (C1455320nrj.LIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1480300oW1
    public final void initDownloadableModelSupport() {
        Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
        InterfaceC1480150oVm interfaceC1480150oVmLIZ = C1455320nrj.LIZ();
        if (interfaceC1480150oVmLIZ != null) {
            interfaceC1480150oVmLIZ.initDownloadableModelSupport();
        }
    }

    @Override // X.InterfaceC1480300oW1
    public final void YC() {
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().removeCurrentPanelSticker("effect_gift", "_Interact_preview");
    }

    @Override // X.InterfaceC1480300oW1
    public final String getEffectSDKVersion() {
        String effectSDKVersion;
        Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
        InterfaceC1480150oVm interfaceC1480150oVmLIZ = C1455320nrj.LIZ();
        if (interfaceC1480150oVmLIZ == null || (effectSDKVersion = interfaceC1480150oVmLIZ.getEffectSDKVersion()) == null) {
            return "";
        }
        return effectSDKVersion;
    }

    @Override // X.InterfaceC1480300oW1
    public final List<InterfaceC1480270oVy> e80(List<? extends InterfaceC1480280oVz> effectList) {
        Effect effect;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        ArrayList arrayList = new ArrayList();
        Iterator<? extends InterfaceC1480280oVz> it = effectList.iterator();
        while (it.hasNext()) {
            Object objLIZ = it.next().LIZ();
            if ((objLIZ instanceof Effect) && (effect = (Effect) objLIZ) != null) {
                Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
                Intrinsics.checkNotNull(stickerLIZIZ);
                arrayList.add(new C1480220oVt(stickerLIZIZ));
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1480300oW1
    public final List<InterfaceC1480270oVy> fs0(RevStickerPanel panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        String strLIZ = C1480200oVr.LIZ(panel);
        if (strLIZ == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        List<String> list = LiveEffectContext.LJII;
        Iterator<Sticker> it = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().getCurrentSticker(strLIZ).iterator();
        while (it.hasNext()) {
            arrayList.add(new C1480220oVt(it.next()));
        }
        return arrayList;
    }

    @Override // X.InterfaceC1480300oW1
    public final Single q90(C1480260oVx effect) {
        Effect effect2;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Object obj = effect.LIZ;
        if (!(obj instanceof Effect) || (effect2 = (Effect) obj) == null) {
            return null;
        }
        return C1434660nKP.LIZJ(effect2).map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(322), 50));
    }

    @Override // X.InterfaceC1480300oW1
    public final C1480220oVt u90(C1480370oW8 sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Sticker sticker2 = new Sticker();
        sticker2.setId(sticker.LIZ);
        sticker2.setUnzipPath(sticker.LIZIZ());
        sticker2.setStickerPanel("effect_gift");
        sticker2.setHighCost(sticker.LIZJ());
        return new C1480220oVt(sticker2);
    }

    @Override // X.InterfaceC1480300oW1
    public final boolean AS(IAssetsModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!(model instanceof AssetsModel)) {
            AssetsModel assetsModel = new AssetsModel();
            assetsModel.id = model.getId();
            assetsModel.resourceType = model.getResourceType();
            assetsModel.resourceType = model.getResourceType();
            assetsModel.resourceModel = model.getResourceModel();
            assetsModel.lokiExtra = model.getLokiExtra();
            assetsModel.setMD5(model.getMD5());
            Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
            InterfaceC1480150oVm interfaceC1480150oVmLIZ = C1455320nrj.LIZ();
            if (interfaceC1480150oVmLIZ == null) {
                return false;
            }
            return interfaceC1480150oVmLIZ.LIZJ(assetsModel);
        }
        Lazy<InterfaceC1480150oVm> lazy2 = GiftEffectResourceServiceHolder.LIZ;
        InterfaceC1480150oVm interfaceC1480150oVmLIZ2 = C1455320nrj.LIZ();
        if (interfaceC1480150oVmLIZ2 == null) {
            return false;
        }
        return interfaceC1480150oVmLIZ2.LIZJ((AssetsModel) model);
    }

    @Override // X.InterfaceC1480300oW1
    public final void Ub0(InterfaceC1480270oVy sticker, RevStickerPanel revStickerPanel) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (revStickerPanel != null && C1480200oVr.LIZ(revStickerPanel) != null) {
            strLIZ = C1480200oVr.LIZ(revStickerPanel);
        } else if (sticker.LIZ() != null) {
            strLIZ = sticker.LIZ();
        } else {
            strLIZ = C1431860nFt.LIZJ;
        }
        if (strLIZ != null) {
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
            Intrinsics.checkNotNull(sticker, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.effect.RevStickerImpl");
            iLiveEffectComposerManagerLIZ.removeCurrentSticker(strLIZ, ((C1480220oVt) sticker).LIZ, "_astmosphere_effect");
        }
    }

    @Override // X.InterfaceC1480300oW1
    public final void bK(List effectIds, final PreDownloadService$preDownloadFloatAsset$1$1 callback) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!effectIds.isEmpty()) {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().D4(effectIds, new IFetchEffectListListener() { // from class: X.0oVo
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    InterfaceC1480230oVu interfaceC1480230oVu = callback;
                    if (exceptionResult != null) {
                        exceptionResult.getMsg();
                    }
                    interfaceC1480230oVu.onFail();
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list2) {
                    List<Effect> list3 = list2;
                    ArrayList arrayList = new ArrayList();
                    if (list3 != null) {
                        Iterator<Effect> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C1480260oVx(it.next()));
                        }
                    }
                    callback.onSuccess(arrayList);
                }
            });
        }
    }

    @Override // X.InterfaceC1480300oW1
    public final void wl(String effectId, final C1480310oW2 callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter().B4(effectId, new IFetchEffectListener() { // from class: X.0oVp
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                callback.onStart();
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect response) {
                Intrinsics.checkNotNullParameter(response, "response");
                callback.LIZ(new C1480260oVx(response));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC1480240oVv interfaceC1480240oVv = callback;
                e.getMsg();
                interfaceC1480240oVv.onFail();
            }
        });
    }

    @Override // X.InterfaceC1480300oW1
    public final void EL0(List<String> list, Map<String, ? extends List<String>> map, InterfaceC1455380nrp interfaceC1455380nrp) {
        Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
        InterfaceC1480150oVm interfaceC1480150oVmLIZ = C1455320nrj.LIZ();
        if (interfaceC1480150oVmLIZ != null) {
            interfaceC1480150oVmLIZ.LIZ(list, map, new C1455370nro(interfaceC1455380nrp));
        }
    }

    @Override // X.InterfaceC1480300oW1
    public final void uv(InterfaceC1480270oVy sticker, String trace, RevStickerPanel revStickerPanel) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(trace, "trace");
        if (revStickerPanel != null && C1480200oVr.LIZ(revStickerPanel) != null) {
            strLIZ = C1480200oVr.LIZ(revStickerPanel);
        } else if (sticker.LIZ() != null) {
            strLIZ = sticker.LIZ();
        } else {
            strLIZ = C1431860nFt.LIZJ;
        }
        if (strLIZ != null) {
            List<String> list = LiveEffectContext.LJII;
            ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ();
            Intrinsics.checkNotNull(sticker, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.effect.RevStickerImpl");
            iLiveEffectComposerManagerLIZ.addCurrentSticker(strLIZ, ((C1480220oVt) sticker).LIZ, trace);
        }
    }

    @Override // X.InterfaceC1480300oW1
    public final void v30(RevStickerPanel panel, InterfaceC1480270oVy sticker, final InterfaceC1480250oVw interfaceC1480250oVw, Function1<? super Integer, Unit> processAction) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(processAction, "processAction");
        String strLIZ = C1480200oVr.LIZ(panel);
        if (strLIZ == null) {
            return;
        }
        Intrinsics.checkNotNull(sticker, "null cannot be cast to non-null type com.bytedance.android.livesdk.revenue.effect.RevStickerImpl");
        C1423820n2v.LIZ(strLIZ, ((C1480220oVt) sticker).LIZ, new InterfaceC1423830n2w() { // from class: X.0oVq
            @Override // X.InterfaceC1423830n2w
            public final void LIZ(ExceptionResult exceptionResult) {
                InterfaceC1480250oVw interfaceC1480250oVw2 = interfaceC1480250oVw;
                if (interfaceC1480250oVw2 != null) {
                    if (exceptionResult != null) {
                        exceptionResult.getMsg();
                    }
                    interfaceC1480250oVw2.onError();
                }
            }

            @Override // X.InterfaceC1423830n2w
            public final void LIZIZ(Sticker sticker2) {
                Intrinsics.checkNotNullParameter(sticker2, "sticker");
                InterfaceC1480250oVw interfaceC1480250oVw2 = interfaceC1480250oVw;
                if (interfaceC1480250oVw2 != null) {
                    interfaceC1480250oVw2.LIZ(new C1480220oVt(sticker2));
                }
            }
        });
    }
}
