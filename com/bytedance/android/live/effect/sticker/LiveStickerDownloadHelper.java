package com.bytedance.android.live.effect.sticker;

import X.C1433110nHu;
import X.C303110Bne;
import X.InterfaceC1433100nHt;
import X.InterfaceC1434060nJR;
import X.InterfaceC1436370nNA;
import Y.AOSubscribeS361S0200000_9;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.sticker.LiveStickerDownloadHelper;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveStickerDownloadHelper implements InterfaceC1433100nHt {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final Lazy LIZIZ;
    public final List<InterfaceC1436370nNA> LIZJ;
    public final List<String> LIZLLL;

    @Override // X.InterfaceC1433100nHt
    public final void release() {
        ((ArrayList) this.LIZJ).clear();
        ((ArrayList) this.LIZLLL).clear();
    }

    @Override // X.InterfaceC1433100nHt
    public final boolean LIZ(Effect effect) {
        if (effect == null) {
            return true;
        }
        return ((EffectManager) this.LIZIZ.getValue()).isEffectDownloaded(effect);
    }

    public LiveStickerDownloadHelper(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
    }

    @Override // X.InterfaceC1433100nHt
    public final void LIZJ(final String panel, final Sticker sticker, final C1433110nHu c1433110nHu) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        LIZIZ(sticker.getEffect(), false, new InterfaceC1434060nJR() { // from class: X.0nMz
            @Override // X.InterfaceC1434060nJR
            public final void LIZ(boolean z) {
                if (z) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final InterfaceC1436370nNA interfaceC1436370nNA = c1433110nHu;
                    final Sticker sticker2 = sticker;
                    final LiveStickerDownloadHelper liveStickerDownloadHelper = this.LIZ;
                    Intrinsics.checkNotNull(schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0nN3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1436370nNA interfaceC1436370nNA2 = interfaceC1436370nNA;
                            if (interfaceC1436370nNA2 != null) {
                                interfaceC1436370nNA2.LIZLLL(sticker2);
                            }
                            Iterator it = ((ArrayList) liveStickerDownloadHelper.LIZJ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1436370nNA) it.next()).LIZLLL(sticker2);
                            }
                        }
                    }));
                    return;
                }
                final LiveStickerDownloadHelper liveStickerDownloadHelper2 = this.LIZ;
                final String str = panel;
                final Sticker sticker3 = sticker;
                final InterfaceC1436370nNA interfaceC1436370nNA2 = c1433110nHu;
                liveStickerDownloadHelper2.getClass();
                if (sticker3.getEffect() == null) {
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable(sticker3, liveStickerDownloadHelper2) { // from class: X.0nN4
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ LiveStickerDownloadHelper b;

                        {
                            this.b = liveStickerDownloadHelper2;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1436370nNA interfaceC1436370nNA3 = this.a;
                            if (interfaceC1436370nNA3 != null) {
                                interfaceC1436370nNA3.LIZJ();
                            }
                            Iterator it = ((ArrayList) this.b.LIZJ).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1436370nNA) it.next()).LIZJ();
                            }
                        }
                    });
                    return;
                }
                final Effect effect = sticker3.getEffect();
                if (effect == null) {
                    return;
                }
                ((ArrayList) liveStickerDownloadHelper2.LIZLLL).add(effect.getEffectId());
                ((EffectManager) liveStickerDownloadHelper2.LIZIZ.getValue()).fetchEffect(effect, new IEffectDownloadProgressListener() { // from class: X.0nN1
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
                    public final void onProgress(Effect effect2, int i, long j) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect2) {
                        Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                        final InterfaceC1436370nNA interfaceC1436370nNA3 = interfaceC1436370nNA2;
                        final Sticker sticker4 = sticker3;
                        schedulerMainThread2.scheduleDirect(new Runnable(sticker4) { // from class: X.0nN9
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1436370nNA interfaceC1436370nNA4 = this.a;
                                if (interfaceC1436370nNA4 != null) {
                                    interfaceC1436370nNA4.onDownloadStart();
                                }
                            }
                        });
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect2) {
                        final Effect response = effect2;
                        Intrinsics.checkNotNullParameter(response, "response");
                        Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                        final String str2 = str;
                        final InterfaceC1436370nNA interfaceC1436370nNA3 = interfaceC1436370nNA2;
                        final LiveStickerDownloadHelper liveStickerDownloadHelper3 = liveStickerDownloadHelper2;
                        final Effect effect3 = effect;
                        schedulerMainThread2.scheduleDirect(new Runnable() { // from class: X.0nN0
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Sticker stickerLIZLLL = C1434660nKP.LIZLLL(response, str2);
                                InterfaceC1436370nNA interfaceC1436370nNA4 = interfaceC1436370nNA3;
                                if (interfaceC1436370nNA4 != null) {
                                    Intrinsics.checkNotNull(stickerLIZLLL);
                                    interfaceC1436370nNA4.LIZLLL(stickerLIZLLL);
                                }
                                Iterator it = ((ArrayList) liveStickerDownloadHelper3.LIZJ).iterator();
                                while (it.hasNext()) {
                                    InterfaceC1436370nNA interfaceC1436370nNA5 = (InterfaceC1436370nNA) it.next();
                                    Intrinsics.checkNotNull(stickerLIZLLL);
                                    interfaceC1436370nNA5.LIZLLL(stickerLIZLLL);
                                }
                                ((ArrayList) liveStickerDownloadHelper3.LIZLLL).remove(effect3.getEffectId());
                            }
                        });
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect2, final ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Scheduler schedulerMainThread2 = AndroidSchedulers.mainThread();
                        final InterfaceC1436370nNA interfaceC1436370nNA3 = interfaceC1436370nNA2;
                        final Sticker sticker4 = sticker3;
                        final LiveStickerDownloadHelper liveStickerDownloadHelper3 = liveStickerDownloadHelper2;
                        final Effect effect3 = effect;
                        schedulerMainThread2.scheduleDirect(new Runnable(sticker4, e, liveStickerDownloadHelper3, effect3) { // from class: X.0nN2
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ ExceptionResult b;
                            public final /* synthetic */ LiveStickerDownloadHelper c;
                            public final /* synthetic */ Effect d;

                            {
                                this.b = e;
                                this.c = liveStickerDownloadHelper3;
                                this.d = effect3;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1436370nNA interfaceC1436370nNA4 = this.a;
                                if (interfaceC1436370nNA4 != null) {
                                    this.b.getErrorCode();
                                    interfaceC1436370nNA4.LIZJ();
                                }
                                Iterator it = ((ArrayList) this.c.LIZJ).iterator();
                                while (it.hasNext()) {
                                    InterfaceC1436370nNA interfaceC1436370nNA5 = (InterfaceC1436370nNA) it.next();
                                    this.b.getErrorCode();
                                    interfaceC1436370nNA5.LIZJ();
                                }
                                ((ArrayList) this.c.LIZLLL).remove(this.d.getEffectId());
                            }
                        });
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC1433100nHt
    public final void LIZIZ(Effect effect, boolean z, final InterfaceC1434060nJR listener) {
        Scheduler schedulerIo;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (effect == null) {
            listener.LIZ(false);
            return;
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS361S0200000_9(this, effect, 0)).subscribeOn(Schedulers.io());
        if (z) {
            schedulerIo = AndroidSchedulers.mainThread();
        } else {
            schedulerIo = Schedulers.io();
        }
        observableSubscribeOn.observeOn(schedulerIo).subscribe(new C303110Bne<Boolean>() { // from class: X.0nMy
            @Override // X.C303110Bne, io.reactivex.Observer
            public final void onError(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                listener.LIZ(false);
            }

            @Override // X.C303110Bne, io.reactivex.Observer
            public final void onNext(Object obj) {
                listener.LIZ(((Boolean) obj).booleanValue());
            }
        });
    }
}
