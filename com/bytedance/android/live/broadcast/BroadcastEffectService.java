package com.bytedance.android.live.broadcast;

import X.C0QCN;
import X.C1435400nLb;
import X.C1455320nrj;
import X.C638390OuA;
import X.C638410OuC;
import X.C645200PCh;
import X.C672820QKn;
import X.InterfaceC1435770nMC;
import X.InterfaceC1439660nST;
import X.InterfaceC1480150oVm;
import X.InterfaceC15845062e;
import X.InterfaceC638660Oub;
import X.InterfaceC672830QKo;
import android.content.Context;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.effect.EffectHostLiveService;
import com.bytedance.android.live.broadcast.stream.capture.effect.StickerEffectHandler;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2;
import com.bytedance.android.live.effect.gift.GiftEffectResourceServiceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastEffectService implements C0QCN {
    public EffectHostLiveService a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(19));

    @Override // X.C0QCN
    public final C645200PCh getLiveEffectAbHelper() {
        return C645200PCh.LIZ;
    }

    @Override // X.C0QCN
    public final StickerEffectHandler LLIIZ() {
        return new StickerEffectHandler();
    }

    @Override // X.C0QCN
    public final void LLIILII() {
        InterfaceC638660Oub interfaceC638660Oub = (InterfaceC638660Oub) this.b.getValue();
        if (interfaceC638660Oub != null) {
            interfaceC638660Oub.release();
        }
    }

    @Override // X.C0QCN
    public final EffectHostLiveService LLILLL() {
        if (this.a == null) {
            this.a = new EffectHostLiveService();
        }
        EffectHostLiveService effectHostLiveService = this.a;
        Intrinsics.checkNotNull(effectHostLiveService);
        return effectHostLiveService;
    }

    @Override // X.C0QCN
    public final void LLIILZL(long j) {
        EffectHostLiveService effectHostLiveService = this.a;
        if (effectHostLiveService != null) {
            effectHostLiveService.LJFF = j;
        }
    }

    @Override // X.C0QCN
    public final InterfaceC15845062e LLILL(Context context) {
        return new EffectGestureDetectorV2(context, LiveEffectContextFactoryDelegate$Type.DEFAULT);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0QKn] */
    @Override // X.C0QCN
    public final C672820QKn LLIL(final InterfaceC672830QKo stickerEffect) {
        Intrinsics.checkNotNullParameter(stickerEffect, "stickerEffect");
        return new InterfaceC1435770nMC(stickerEffect) { // from class: X.0QKn
            public final InterfaceC672830QKo LIZ;

            @Override // X.InterfaceC1435770nMC
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1435770nMC
            public final void LIZIZ(C638600OuV c638600OuV, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
            }

            @Override // X.InterfaceC1435770nMC
            public final void LJJJZ() {
            }

            @Override // X.InterfaceC1435770nMC
            public final void LJJL() {
            }

            @Override // X.InterfaceC1435770nMC
            public final void LJJLI(SurfaceView surfaceView) {
            }

            @Override // X.InterfaceC1435770nMC
            public final void LJJLIIIIJ() {
            }

            @Override // X.InterfaceC1435770nMC
            public final void LJJLIIIJ() {
            }

            @Override // X.InterfaceC1435770nMC
            public final int setStickerPaths(String[] strArr, int[] iArr, String str) {
                return 0;
            }

            @Override // X.InterfaceC1435770nMC
            public final boolean isInit() {
                if (this.LIZ != null) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1435770nMC
            public final int LIZJ() {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                return interfaceC672830QKo.LIZJ();
            }

            @Override // X.InterfaceC1435770nMC
            public final int hide() {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                interfaceC672830QKo.hide();
                return 0;
            }

            @Override // X.InterfaceC1435770nMC
            public final int resetFrameCostStatistics() {
                if (!this.LIZ.isInit()) {
                    return -1000;
                }
                return this.LIZ.resetFrameCostStatistics();
            }

            {
                this.LIZ = stickerEffect;
            }

            @Override // X.InterfaceC1435770nMC
            public final int LIZLLL(String[] strArr) {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                return interfaceC672830QKo.LIZLLL(strArr);
            }

            @Override // X.InterfaceC1435770nMC
            public final int LJFF(boolean z, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                interfaceC672830QKo.LJFF(z, effectInstanceType);
                return 0;
            }

            @Override // X.InterfaceC1435770nMC
            public final int LJ(String[] strArr, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                if (strArr.length == 0) {
                    return 0;
                }
                return interfaceC672830QKo.LJ(strArr, effectInstanceType);
            }

            @Override // X.InterfaceC1435770nMC
            public final int LJIIIZ(Boolean bool, String str, String str2) {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                interfaceC672830QKo.LJII(str, str2, bool.booleanValue());
                return 0;
            }

            @Override // X.InterfaceC1435770nMC
            public final int LJI(String[] strArr, String[] strArr2, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
                InterfaceC672830QKo interfaceC672830QKo = this.LIZ;
                if (interfaceC672830QKo == null) {
                    return -1000;
                }
                if (strArr.length == 0) {
                    return 0;
                }
                return interfaceC672830QKo.LJIIIIZZ(strArr, strArr2, effectInstanceType);
            }
        };
    }

    @Override // X.C0QCN
    public final void LLILLJJLI(String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        EffectHostLiveService effectHostLiveService = this.a;
        if (effectHostLiveService != null) {
            effectHostLiveService.LJI = eventPage;
        }
    }

    @Override // X.C0QCN
    public final void LLILII(InterfaceC1439660nST capture) {
        Intrinsics.checkNotNullParameter(capture, "capture");
        EffectHostLiveService effectHostLiveService = this.a;
        if (effectHostLiveService != null) {
            C638410OuC c638410OuC = (C638410OuC) effectHostLiveService.LIZ.getValue();
            c638410OuC.getClass();
            c638410OuC.LIZIZ = true;
            capture.LIZLLL(c638410OuC.LIZ);
            C638390OuA c638390OuA = (C638390OuA) effectHostLiveService.LIZIZ.getValue();
            c638390OuA.getClass();
            capture.LIZLLL(c638390OuA.LIZ);
        }
    }

    @Override // X.C0QCN
    public final boolean isRequirementsDownloaded(List<String> list) {
        DownloadableModelSupport downloadableModelSupportLIZIZ;
        List<String> arrayList = list;
        if (!DownloadableModelSupport.isInitialized()) {
            return false;
        }
        try {
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            effect.setRequirements(arrayList);
            Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
            InterfaceC1480150oVm interfaceC1480150oVmLIZ = C1455320nrj.LIZ();
            if (interfaceC1480150oVmLIZ == null || (downloadableModelSupportLIZIZ = interfaceC1480150oVmLIZ.LIZIZ()) == null) {
                return false;
            }
            List<String> list2 = LiveEffectContext.LJII;
            EffectManager effectManagerLIZLLL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL();
            effectManagerLIZLLL.markEffectUsed(effect);
            return downloadableModelSupportLIZIZ.areRequirementsReady(effectManagerLIZLLL, effect);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bro19", "isreq5dow3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
