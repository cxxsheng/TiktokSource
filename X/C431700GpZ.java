package X;

import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431700GpZ implements InterfaceC431740Gpd {
    public final C0GDR LIZ;

    @Override // X.InterfaceC431740Gpd
    public final void LIZLLL(Effect effect) {
        this.LIZ.LIZLLL(effect);
    }

    public C431700GpZ(C0GDR effectPlatform) {
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        this.LIZ = effectPlatform;
    }

    @Override // X.InterfaceC431740Gpd
    public final void fetchEffect(Effect effect, final IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.LIZ.LJIJJ(effect)) {
            if (iFetchEffectListener instanceof InterfaceC431730Gpc) {
                ((InterfaceC431730Gpc) iFetchEffectListener).LJIIIZ(effect);
                return;
            } else {
                if (iFetchEffectListener != null) {
                    iFetchEffectListener.onSuccess(effect);
                    return;
                }
                return;
            }
        }
        this.LIZ.LJJJLZIJ(effect, new IEffectDownloadProgressListener() { // from class: X.0G3F
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onStart(effect2);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onSuccess(effect2);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if (iFetchEffectListener2 != null) {
                    iFetchEffectListener2.onFail(effect2, e);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
            public final void onProgress(Effect effect2, int i, long j) {
                IEffectDownloadProgressListener iEffectDownloadProgressListener;
                IFetchEffectListener iFetchEffectListener2 = iFetchEffectListener;
                if ((iFetchEffectListener2 instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener = (IEffectDownloadProgressListener) iFetchEffectListener2) != null) {
                    iEffectDownloadProgressListener.onProgress(effect2, i, j);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC431740Gpd
    public final void LJFF(C431710Gpa effectModel, final C707150Rhm c707150Rhm) {
        Intrinsics.checkNotNullParameter(effectModel, "effectModel");
        Effect effect = effectModel.LIZ;
        if (effectModel.LIZIZ < 0) {
            fetchEffect(effect, c707150Rhm);
            return;
        }
        if (this.LIZ.LJIJJ(effect)) {
            if (c707150Rhm instanceof InterfaceC431730Gpc) {
                ((InterfaceC431730Gpc) c707150Rhm).LJIIIZ(effect);
                return;
            } else {
                if (c707150Rhm != 0) {
                    c707150Rhm.onSuccess(effect);
                    return;
                }
                return;
            }
        }
        EffectManager effectManager = this.LIZ.getEffectManager();
        if (effectManager != null) {
            C2316831Ffi c2316831Ffi = new C2316831Ffi();
            c2316831Ffi.LJFF = true;
            c2316831Ffi.LIZ.put("effect_index", Integer.valueOf(effectModel.LIZIZ));
            c2316831Ffi.LIZIZ = effectModel.LIZJ;
            effectManager.preloadEffect(effect, c2316831Ffi, new IEffectDownloadProgressListener() { // from class: X.0Gpb
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    IFetchEffectListener iFetchEffectListener = c707150Rhm;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onStart(effect2);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    IFetchEffectListener iFetchEffectListener = c707150Rhm;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onSuccess(effect2);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    IFetchEffectListener iFetchEffectListener = c707150Rhm;
                    if (iFetchEffectListener != null) {
                        iFetchEffectListener.onFail(effect2, e);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                public final void onProgress(Effect effect2, int i, long j) {
                    IEffectDownloadProgressListener iEffectDownloadProgressListener;
                    IFetchEffectListener iFetchEffectListener = c707150Rhm;
                    if ((iFetchEffectListener instanceof IEffectDownloadProgressListener) && (iEffectDownloadProgressListener = (IEffectDownloadProgressListener) iFetchEffectListener) != null) {
                        iEffectDownloadProgressListener.onProgress(effect2, i, j);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC431740Gpd
    public final void LIZ(List<String> effectIds, Map<String, String> map, IFetchEffectListByIdsListener iFetchEffectListByIdsListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        this.LIZ.LIZ(effectIds, map, iFetchEffectListByIdsListener);
    }

    @Override // X.InterfaceC431740Gpd
    public final void LIZIZ(List<String> effectIds, boolean z, Map<String, String> map, final IFetchEffectListListener iFetchEffectListListener) {
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        this.LIZ.LIZJ(effectIds, z, map, new IFetchEffectListListener() { // from class: X.0G3Q
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                IFetchEffectListListener iFetchEffectListListener2 = iFetchEffectListListener;
                if (iFetchEffectListListener2 != null) {
                    iFetchEffectListListener2.onFail(exceptionResult);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                IFetchEffectListListener iFetchEffectListListener2 = iFetchEffectListListener;
                if (iFetchEffectListListener2 != null) {
                    iFetchEffectListListener2.onSuccess(list);
                }
            }
        });
    }
}
