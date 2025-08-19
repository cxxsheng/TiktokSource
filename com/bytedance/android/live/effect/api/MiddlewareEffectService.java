package com.bytedance.android.live.effect.api;

import X.C0ZZ6;
import X.C1436490nNM;
import X.C1436570nNU;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager;
import com.bytedance.android.live.effect.api.IMiddlewareLiveEffectService;
import com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class MiddlewareEffectService implements IMiddlewareEffectService {
    public final Lazy vrEffectService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(273));

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectService
    public C0ZZ6 vrEffectService() {
        return getVrEffectService();
    }

    public final C1436490nNM getVrEffectService() {
        return (C1436490nNM) this.vrEffectService$delegate.getValue();
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectService
    public ILiveEffectContextService effectContext(ILiveEffectContextFactoryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        final LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = (LiveEffectContextFactoryDelegate$Type) type;
        return new ILiveEffectContextService(liveEffectContextFactoryDelegate$Type) { // from class: X.0nNK
            public final LiveEffectContextFactoryDelegate$Type LIZ;

            @Override // com.bytedance.android.live.effect.api.ILiveEffectContextService
            public final IMiddlewareLiveEffectService getEffectService() {
                return new IMiddlewareLiveEffectService(this.LIZ) { // from class: X.0nNJ
                    public final LiveEffectContextFactoryDelegate$Type LIZ;

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveEffectService
                    public final IMiddlewareLiveStickerPresenter getLiveComposerPresenter() {
                        final C1435480nLj c1435480nLjLIZIZ = C1435430nLe.LIZIZ(this.LIZ).LIZIZ();
                        return new IMiddlewareLiveStickerPresenter(c1435480nLjLIZIZ) { // from class: X.0nNN
                            public final InterfaceC1432340nGf LIZ;

                            {
                                Intrinsics.checkNotNullParameter(c1435480nLjLIZIZ, "effectService");
                                this.LIZ = c1435480nLjLIZIZ;
                            }

                            @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveStickerPresenter
                            public final void syncLiveStickers(String str, final IMiddlewareLiveStickerPresenter.SyncStickerListener callback) {
                                Intrinsics.checkNotNullParameter(callback, "callback");
                                this.LIZ.F4(str, new InterfaceC1436400nND() { // from class: X.0nNQ
                                    @Override // X.InterfaceC1436400nND
                                    public final void onSyncStickersFailed() {
                                        callback.onSyncStickersFailed();
                                    }

                                    @Override // X.InterfaceC1436400nND
                                    public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
                                        callback.onSyncStickersSuccess(effectChannelResponse);
                                    }
                                });
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(type, "type");
                        this.LIZ = type;
                    }
                };
            }

            @Override // com.bytedance.android.live.effect.api.ILiveEffectContextService
            public final String LIZ() {
                return C1435430nLe.LIZ(this.LIZ).LIZ();
            }

            @Override // com.bytedance.android.live.effect.api.ILiveEffectContextService
            public final IMiddlewareLiveComposerManager getComposerManager() {
                final ILiveEffectComposerManager iLiveEffectComposerManagerLIZJ = C1435430nLe.LIZJ(this.LIZ);
                return new IMiddlewareLiveComposerManager(iLiveEffectComposerManagerLIZJ) { // from class: X.0nNL
                    public final ILiveEffectComposerManager LIZ;

                    {
                        Intrinsics.checkNotNullParameter(iLiveEffectComposerManagerLIZJ, "manager");
                        this.LIZ = iLiveEffectComposerManagerLIZJ;
                    }

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager
                    public final void addCurrentStickerChangeListener(final IMiddlewareLiveComposerManager.CurrentStickerChangeListener listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        this.LIZ.LLZLI(new InterfaceC1435890nMO() { // from class: X.0nNO
                            @Override // X.InterfaceC1435890nMO
                            public final void beforeAdd(String str, Sticker sticker) {
                                listener.beforeAdd(str, sticker);
                            }

                            @Override // X.InterfaceC1435890nMO
                            public final void onChange(boolean z, String str, Sticker sticker) {
                                listener.onChange(z, str, sticker);
                            }
                        });
                    }

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager
                    public final List<Sticker> getCurrentSticker(String panel) {
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        return this.LIZ.getCurrentSticker(panel);
                    }

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager
                    public final void removeCurrentStickerChangeListener(final IMiddlewareLiveComposerManager.CurrentStickerChangeListener listener) {
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        this.LIZ.LLLLZLL(new InterfaceC1435890nMO() { // from class: X.0nNP
                            @Override // X.InterfaceC1435890nMO
                            public final void beforeAdd(String str, Sticker sticker) {
                                listener.beforeAdd(str, sticker);
                            }

                            @Override // X.InterfaceC1435890nMO
                            public final void onChange(boolean z, String str, Sticker sticker) {
                                listener.onChange(z, str, sticker);
                            }
                        });
                    }

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager
                    public final void removeCurrentPanelSticker(String panel, String trace) {
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(trace, "trace");
                        this.LIZ.removeCurrentPanelSticker(panel, trace);
                    }

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager
                    public final void addCurrentSticker(String panel, Sticker sticker, String trace) {
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(sticker, "sticker");
                        Intrinsics.checkNotNullParameter(trace, "trace");
                        this.LIZ.addCurrentSticker(panel, sticker, trace);
                    }

                    @Override // com.bytedance.android.live.effect.api.IMiddlewareLiveComposerManager
                    public final void removeCurrentSticker(String panel, Sticker sticker, String trace) {
                        Intrinsics.checkNotNullParameter(panel, "panel");
                        Intrinsics.checkNotNullParameter(sticker, "sticker");
                        Intrinsics.checkNotNullParameter(trace, "trace");
                        this.LIZ.removeCurrentSticker(panel, sticker, trace);
                    }
                };
            }

            @Override // com.bytedance.android.live.effect.api.ILiveEffectContextService
            public final EffectManager getEffectManager() {
                return C1435430nLe.LIZ(this.LIZ).getEffectManager();
            }

            {
                Intrinsics.checkNotNullParameter(liveEffectContextFactoryDelegate$Type, "type");
                this.LIZ = liveEffectContextFactoryDelegate$Type;
            }
        };
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectService
    public ILiveEffectContextService effectContext(LiveEffectContextFactoryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return effectContext(convertLiveEffectContextFactoryType(type));
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectService
    public IMiddlewareLiveEffectService effectService(LiveEffectContextFactoryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return effectContext(convertLiveEffectContextFactoryType(type)).getEffectService();
    }

    @Override // com.bytedance.android.live.effect.api.IMiddlewareEffectService
    public ILiveEffectContextFactoryType convertLiveEffectContextFactoryType(LiveEffectContextFactoryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i = C1436570nNU.LIZ[type.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return LiveEffectContextFactoryDelegate$Type.DEFAULT;
                    }
                    return LiveEffectContextFactoryDelegate$Type.DIGIT_AVATAR;
                }
                return LiveEffectContextFactoryDelegate$Type.GIFT;
            }
            return LiveEffectContextFactoryDelegate$Type.LINK;
        }
        return LiveEffectContextFactoryDelegate$Type.DEFAULT;
    }
}
