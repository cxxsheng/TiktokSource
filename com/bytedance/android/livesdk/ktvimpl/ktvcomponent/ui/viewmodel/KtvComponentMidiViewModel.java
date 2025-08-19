package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650230PVq;
import X.AbstractC650250PVs;
import X.C0AEK;
import X.C0PPY;
import X.C0PRG;
import X.C0PSP;
import X.C0PSQ;
import X.C0PT5;
import X.C0PT8;
import X.C0PV8;
import X.C0PVV;
import X.C0PVZ;
import X.C0PWA;
import X.C0PWP;
import X.C0PWW;
import X.C0PXP;
import X.C0PYK;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C268680AYd;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C309360Bxj;
import X.C648510PPa;
import X.C648520PPb;
import X.C648540PPd;
import X.C649550PTa;
import X.C649560PTb;
import X.C649630PTi;
import X.C649690PTo;
import X.C649780PTx;
import X.C650040PUx;
import X.C650240PVr;
import X.C650330PWa;
import X.C652880PcR;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C661500PqL;
import X.C668970Q5s;
import X.C909610ZfY;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702306eo;
import X.InterfaceC648530PPc;
import X.InterfaceC649360PSh;
import X.InterfaceC656350Pi2;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.GetMidiConfigResponse;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.model.api.RateRange;
import com.bytedance.android.live.ktv.common.model.api.ReportMidiScoreResponse;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.MultiSceneInnerDrawPreloadConfig;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.viewmodel.KtvComponentMidiViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS6S0200001_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KtvComponentMidiViewModel extends ViewModel implements InterfaceC656350Pi2, C0PXP {
    public final int A;
    public final C0PT5 B;
    public final C649550PTa C;
    public final NextLiveData<Long> a = new NextLiveData<>();
    public final NextLiveData<Pair<C0PVZ, C0PVV>> b = new NextLiveData<>();
    public final NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> c = new NextLiveData<>();
    public final CompositeDisposable d;
    public Disposable e;
    public Disposable f;
    public Disposable g;
    public boolean h;
    public final double[] i;
    public float j;
    public long k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f6727m;
    public int n;
    public boolean o;
    public boolean p;
    public final C649630PTi q;
    public BaseCoreViewModel r;
    public final MutableLiveData<List<C653970PeC>> s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<MidiConfig> f6728t;
    public final MutableLiveData<Boolean> u;
    public final MutableLiveData<Pair<Long, C656340Pi1>> v;
    public final MutableLiveData<Boolean> w;
    public final Set<Integer> x;
    public final float y;
    public final long z;

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [X.0PT5] */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0PTa] */
    public KtvComponentMidiViewModel() {
        long roomId;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        this.i = new double[13];
        this.n = -1;
        this.q = new C649630PTi();
        this.s = new MutableLiveData<>();
        this.f6728t = new MutableLiveData<>();
        this.u = new MutableLiveData<>();
        this.v = new MutableLiveData<>();
        this.w = new MutableLiveData<>();
        this.x = new LinkedHashSet();
        this.y = C668970Q5s.LJJIII();
        this.z = C668970Q5s.LJJIIJ();
        this.A = C668970Q5s.LJJIJIIJI();
        C0PT8.LIZ(null);
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        Observable<C941030aUE<GetMidiConfigResponse>> midiConfig = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getMidiConfig(roomId);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = midiConfig.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 568), 252), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(213), 252));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        this.B = new InterfaceC648530PPc() { // from class: X.0PT5
            @Override // X.InterfaceC648530PPc
            public final void onFailed(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (i != -1) {
                    this.LIZ.x.remove(Integer.valueOf(i));
                }
                C661500PqL.LIZIZ("KtvComponentMidiViewModel", "midiDownloadCallback onFailed");
            }

            @Override // X.InterfaceC648530PPc
            public final void LIZ(int i, long j, String midiSavePath) {
                Intrinsics.checkNotNullParameter(midiSavePath, "midiSavePath");
                if (i != -1) {
                    this.LIZ.x.remove(Integer.valueOf(i));
                }
                C661500PqL.LIZIZ("KtvComponentMidiViewModel", "midiDownloadCallback onSuccess");
                KtvComponentMidiViewModel ktvComponentMidiViewModel = this.LIZ;
                if (ktvComponentMidiViewModel.k == j) {
                    ktvComponentMidiViewModel.bl1(j, midiSavePath, null, false, false);
                }
            }
        };
        this.C = new C649690PTo() { // from class: X.0PTa
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LJ(long j) {
                BaseCoreViewModel baseCoreViewModel = this.LIZ.r;
                if (baseCoreViewModel == null || baseCoreViewModel.Yk1() == null) {
                    KtvContext.L1.getClass();
                    if (C0PWP.LJI().ql1().getValue().LIZIZ() == null) {
                        return;
                    }
                }
                KtvComponentMidiViewModel ktvComponentMidiViewModel = this.LIZ;
                Long lValueOf = Long.valueOf(j);
                ktvComponentMidiViewModel.getClass();
                KtvContext.L1.getClass();
                if (C0PWP.LIZLLL()) {
                    ktvComponentMidiViewModel.a.setValue(lValueOf);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZ(C909610ZfY<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs> valid) throws JSONException {
                String idString;
                InteractiveSongUserInfo interactiveSongUserInfo;
                InteractiveSongUserInfo interactiveSongUserInfo2;
                String idString2;
                String strLJJII;
                InteractiveSongUserInfo interactiveSongUserInfo3;
                OrderInfo orderInfo;
                InteractiveSongUserInfo interactiveSongUserInfo4;
                MusicPanel musicPanelLIZIZ;
                String idString3;
                String strLJJII2;
                InteractiveSongUserInfo interactiveSongUserInfo5;
                OrderInfo orderInfo2;
                InteractiveSongUserInfo interactiveSongUserInfo6;
                MusicPanel musicPanelLIZIZ2;
                Intrinsics.checkNotNullParameter(valid, "valid");
                KtvComponentMidiViewModel ktvComponentMidiViewModel = this.LIZ;
                ktvComponentMidiViewModel.getClass();
                C0PVZ c0pvz = (C0PVZ) valid.LIZJ;
                String idString4 = null;
                if (c0pvz instanceof C650160PVj) {
                    ktvComponentMidiViewModel.c.setValue(valid);
                    C0PVZ c0pvz2 = (C0PVZ) valid.LIZ;
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg = C0PRG.LIZIZ;
                        if (c0pvz2 != null) {
                            musicPanelLIZIZ2 = c0pvz2.LIZIZ();
                        } else {
                            musicPanelLIZIZ2 = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("KSong onIdle: from is singing? : ");
                        sb.append(c0pvz2 instanceof C0PWA);
                        String strRelease = StringBuilderCache.release(sb);
                        c0prg.getClass();
                        C0PRG.LJJJIL(musicPanelLIZIZ2, strRelease);
                    }
                    if (c0pvz2 instanceof C0PWA) {
                        C0PWA c0pwa = (C0PWA) c0pvz2;
                        MusicPanel musicPanelLIZJ = C269900AbB.LIZJ(c0pwa);
                        if (C270760AcZ.LJIIIIZZ()) {
                            C0PRG c0prg2 = C0PRG.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("KSong onIdle: cur musicPanel singerId: ");
                            MusicPanel musicPanelLIZIZ3 = c0pwa.LIZIZ();
                            if (musicPanelLIZIZ3 != null && (orderInfo2 = musicPanelLIZIZ3.getOrderInfo()) != null && (interactiveSongUserInfo6 = orderInfo2.topUser) != null) {
                                idString3 = interactiveSongUserInfo6.getIdString();
                            } else {
                                idString3 = null;
                            }
                            sb2.append(idString3);
                            sb2.append("   sei senderId: ");
                            C0PV8 c0pv8 = c0pwa.LIZJ;
                            if (c0pv8 != null) {
                                strLJJII2 = c0pv8.LJJII();
                            } else {
                                strLJJII2 = null;
                            }
                            sb2.append(strLJJII2);
                            sb2.append("    getMidiScoreSeiRealMusicPanel musicSingerId: ");
                            OrderInfo orderInfo3 = musicPanelLIZJ.getOrderInfo();
                            if (orderInfo3 != null && (interactiveSongUserInfo5 = orderInfo3.topUser) != null) {
                                idString4 = interactiveSongUserInfo5.getIdString();
                            }
                            sb2.append(idString4);
                            String strRelease2 = StringBuilderCache.release(sb2);
                            c0prg2.getClass();
                            C0PRG.LJJJIL(musicPanelLIZJ, strRelease2);
                        }
                        ktvComponentMidiViewModel.cl1(musicPanelLIZJ, KtvUtilsKt.LJJI(musicPanelLIZJ.getMusic()));
                    }
                    ktvComponentMidiViewModel.gl1(false);
                    return;
                }
                if (c0pvz instanceof C0PWE) {
                    ktvComponentMidiViewModel.c.setValue(valid);
                    C0PVZ c0pvz3 = (C0PVZ) valid.LIZ;
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg3 = C0PRG.LIZIZ;
                        if (c0pvz3 != null) {
                            musicPanelLIZIZ = c0pvz3.LIZIZ();
                        } else {
                            musicPanelLIZIZ = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("KSong onPreparing: from is singing? : ");
                        sb3.append(c0pvz3 instanceof C0PWA);
                        String strRelease3 = StringBuilderCache.release(sb3);
                        c0prg3.getClass();
                        C0PRG.LJJJIL(musicPanelLIZIZ, strRelease3);
                    }
                    if (!(c0pvz3 instanceof C0PWA)) {
                        return;
                    }
                    C0PWA c0pwa2 = (C0PWA) c0pvz3;
                    MusicPanel musicPanelLIZJ2 = C269900AbB.LIZJ(c0pwa2);
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg4 = C0PRG.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("KSong onPreparing: cur musicPancel singerId: ");
                        MusicPanel musicPanelLIZIZ4 = c0pwa2.LIZIZ();
                        if (musicPanelLIZIZ4 != null && (orderInfo = musicPanelLIZIZ4.getOrderInfo()) != null && (interactiveSongUserInfo4 = orderInfo.topUser) != null) {
                            idString2 = interactiveSongUserInfo4.getIdString();
                        } else {
                            idString2 = null;
                        }
                        sb4.append(idString2);
                        sb4.append("   sei senderId: ");
                        C0PV8 c0pv82 = c0pwa2.LIZJ;
                        if (c0pv82 != null) {
                            strLJJII = c0pv82.LJJII();
                        } else {
                            strLJJII = null;
                        }
                        sb4.append(strLJJII);
                        sb4.append("   getMidiScoreSeiRealMusicPanel musicSingerId: ");
                        OrderInfo orderInfo4 = musicPanelLIZJ2.getOrderInfo();
                        if (orderInfo4 != null && (interactiveSongUserInfo3 = orderInfo4.topUser) != null) {
                            idString4 = interactiveSongUserInfo3.getIdString();
                        }
                        sb4.append(idString4);
                        String strRelease4 = StringBuilderCache.release(sb4);
                        c0prg4.getClass();
                        C0PRG.LJJJIL(musicPanelLIZJ2, strRelease4);
                    }
                    ktvComponentMidiViewModel.cl1(musicPanelLIZJ2, KtvUtilsKt.LJJI(musicPanelLIZJ2.getMusic()));
                    ktvComponentMidiViewModel.gl1(true);
                    return;
                }
                if (c0pvz instanceof C0PWB) {
                    ktvComponentMidiViewModel.c.setValue(valid);
                    Disposable disposable = ktvComponentMidiViewModel.f;
                    if (disposable == null) {
                        return;
                    }
                    disposable.dispose();
                    return;
                }
                if (c0pvz instanceof C0PWA) {
                    STATE state = valid.LIZ;
                    if (state instanceof C0PWA) {
                        Intrinsics.checkNotNull(state, "null cannot be cast to non-null type com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomLyricsStateMachineConfig.State.Singing");
                        OrderInfo orderInfoLJJ = ((C0PW9) state).LIZIZ.getMusic().LJJ();
                        if (orderInfoLJJ != null && (interactiveSongUserInfo2 = orderInfoLJJ.topUser) != null) {
                            idString = interactiveSongUserInfo2.getIdString();
                        } else {
                            idString = null;
                        }
                        OrderInfo orderInfoLJJ2 = ((C0PW9) c0pvz).LIZIZ.getMusic().LJJ();
                        if (orderInfoLJJ2 != null && (interactiveSongUserInfo = orderInfoLJJ2.topUser) != null) {
                            idString4 = interactiveSongUserInfo.getIdString();
                        }
                        if (Intrinsics.areEqual(idString, idString4)) {
                            return;
                        }
                    }
                    ktvComponentMidiViewModel.c.setValue(valid);
                    return;
                }
                if (!(c0pvz instanceof C0PWC)) {
                    return;
                }
                ktvComponentMidiViewModel.c.setValue(valid);
            }

            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZLLL(C0PVZ curstate, C0PVV ktvCoreDataModel) {
                MusicPanel musicPanel;
                boolean z;
                Intrinsics.checkNotNullParameter(curstate, "curstate");
                Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
                KtvComponentMidiViewModel ktvComponentMidiViewModel = this.LIZ;
                ktvComponentMidiViewModel.getClass();
                boolean z2 = true;
                if (curstate instanceof C0PWE) {
                    MusicPanel musicPanel2 = ktvCoreDataModel.LIZ;
                    if (musicPanel2 != null) {
                        Disposable disposable = ktvComponentMidiViewModel.e;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        ktvComponentMidiViewModel.s.setValue(null);
                        ktvComponentMidiViewModel.k = 0L;
                        if (KtvUtilsKt.LJJI(musicPanel2.getMusic())) {
                            long jLJIILIIL = musicPanel2.getMusic().LJIILIIL();
                            String midiLocalPath = musicPanel2.getMidiLocalPath();
                            String lrcLocalPath = musicPanel2.getLrcLocalPath();
                            if (musicPanel2.getMusic().LJIILL() == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ktvComponentMidiViewModel.bl1(jLJIILIIL, midiLocalPath, lrcLocalPath, true, z);
                        } else {
                            C0PV8 c0pv8 = ktvCoreDataModel.LIZIZ;
                            if (c0pv8 != null) {
                                ktvComponentMidiViewModel.al1(c0pv8);
                            }
                            Disposable disposable2 = ktvComponentMidiViewModel.f;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                        }
                        ktvComponentMidiViewModel.gl1(true);
                    }
                } else if ((curstate instanceof C0PWA) && (musicPanel = ktvCoreDataModel.LIZ) != null) {
                    KtvContext.L1.getClass();
                    boolean zFl1 = C0PWP.LJI().Fl1();
                    if (ktvComponentMidiViewModel.s.getValue() == null) {
                        if (KtvUtilsKt.LJJI(musicPanel.getMusic()) && zFl1) {
                            long jLJIILIIL2 = musicPanel.getMusic().LJIILIIL();
                            String midiLocalPath2 = musicPanel.getMidiLocalPath();
                            String lrcLocalPath2 = musicPanel.getLrcLocalPath();
                            if (musicPanel.getMusic().LJIILL() != 2) {
                                z2 = false;
                            }
                            ktvComponentMidiViewModel.bl1(jLJIILIIL2, midiLocalPath2, lrcLocalPath2, true, z2);
                        } else {
                            C0PV8 c0pv82 = ktvCoreDataModel.LIZIZ;
                            if (c0pv82 != null) {
                                ktvComponentMidiViewModel.al1(c0pv82);
                            }
                        }
                    }
                }
                ktvComponentMidiViewModel.b.setValue(new Pair<>(curstate, ktvCoreDataModel));
            }
        };
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() throws JSONException {
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1;
        KtvSeiProcessor value;
        super.onCleared();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        Disposable disposable3 = this.e;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        this.k = 0L;
        this.f6727m = 0L;
        this.n = -1;
        this.q.LIZ();
        this.o = false;
        this.p = false;
        this.s.setValue(null);
        el1("onDetach");
        Zk1("onDetach");
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1702306eoCl1 = ktvContextLJI.Cl1()) != null && (value = interfaceC1702306eoCl1.getValue()) != null) {
            value.LJI(this);
        }
        if (MultiSceneInnerDrawPreloadConfig.INSTANCE.fixMemoryLeak()) {
            Iterator<Integer> it = this.x.iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                C648520PPb.LIZ.getClass();
                Downloader.getInstance(C1621630sBy.LJI()).cancel(iIntValue);
            }
            this.x.clear();
        }
        this.d.dispose();
        BaseCoreViewModel baseCoreViewModel = this.r;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.M61(this.C);
        }
    }

    public final void el1(String from) throws JSONException {
        Intrinsics.checkNotNullParameter(from, "from");
        if (C270760AcZ.LJIIIIZZ() && !this.l) {
            C0PRG c0prg = C0PRG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KSong resetMidiRecord, is from: ");
            sb.append(from);
            String strRelease = StringBuilderCache.release(sb);
            c0prg.getClass();
            C0PRG.LJJJIL(null, strRelease);
        }
        this.l = false;
    }

    public final void fl1(Long l) {
        Disposable disposable = this.g;
        if (disposable == null || disposable.isDisposed()) {
            C661500PqL.LIZIZ("KtvComponentMidiViewModel", "startFeedBackShowTimer");
            this.h = true;
            this.g = Observable.timer(C0Q6W.LJJL(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, l, 104), 252));
        }
    }

    public final void gl1(boolean z) {
        if (this.p || (z && this.h)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryHideFeedback needHideFeedback :");
            sb.append(this.p);
            sb.append(" inNextSong: ");
            sb.append(z);
            C661500PqL.LIZIZ("KtvComponentMidiViewModel", StringBuilderCache.release(sb));
            this.w.setValue(Boolean.TRUE);
            this.p = false;
            Disposable disposable = this.g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.h = false;
        }
    }

    public final void Yk1(LifecycleOwner lifecycleOwner) {
        InterfaceC649360PSh value;
        InterfaceC1702306eo<KtvSeiProcessor> interfaceC1702306eoCl1;
        KtvSeiProcessor value2;
        InterfaceC1162704Zy<InterfaceC649360PSh> interfaceC1162704ZyOl1;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        KtvContext.L1.getClass();
        KtvContext ktvContextLJI = C0PWP.LJI();
        if (ktvContextLJI != null && (interfaceC1162704ZyOl1 = ktvContextLJI.ol1()) != null) {
            value = interfaceC1162704ZyOl1.getValue();
        } else {
            value = null;
        }
        this.r = (BaseCoreViewModel) value;
        ((InterfaceC918970Zue) C0PWP.LJI().ol1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 567), 252));
        BaseCoreViewModel baseCoreViewModel = this.r;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "core_data_model", "sing_progress"), this.C, false);
        }
        KtvContext ktvContextLJI2 = C0PWP.LJI();
        if (ktvContextLJI2 != null && (interfaceC1702306eoCl1 = ktvContextLJI2.Cl1()) != null && (value2 = interfaceC1702306eoCl1.getValue()) != null) {
            value2.LIZJ(this, 5.0f);
        }
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> value = this.s.getValue();
        if (value != null && !value.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.s.getValue()).filter(new C649560PTb(AFLambdaS365S0000000_12.get$arr$(52))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(53), 11)).filter(new C649560PTb(new ALambdaS20S0000100_15(j, 8)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        C661500PqL.LIZIZ("KtvComponentMidiViewModel", "findMidiSegment midiData is null");
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // X.C0PXP
    public final boolean je1(C650240PVr result) {
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        if (abstractC650230PVq instanceof C649780PTx) {
            String strLIZ = abstractC650230PVq.LIZ();
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr.toString();
            currentUserIdStr.toString();
            if (!Intrinsics.areEqual(strLIZ, currentUserIdStr)) {
                return true;
            }
        }
        AbstractC650230PVq abstractC650230PVq2 = result.LIZIZ;
        if (abstractC650230PVq2 instanceof C0PV8) {
            String strLIZ2 = abstractC650230PVq2.LIZ();
            String currentUserIdStr2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            currentUserIdStr2.toString();
            currentUserIdStr2.toString();
            if (!Intrinsics.areEqual(strLIZ2, currentUserIdStr2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void Zk1(String str) throws JSONException {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl13;
        Integer value2 = null;
        if (C270760AcZ.LJIIIIZZ() && !this.l) {
            C0PRG c0prg = C0PRG.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KSong clearScore, is from: ");
            sb.append(str);
            sb.append("; curScore: ");
            sb.append(this.j);
            sb.append(", real lyric count: ");
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162204ZtAl13 = c650040PUxLIZ.al1()) != null) {
                value = interfaceC1162204ZtAl13.getValue();
            } else {
                value = null;
            }
            sb.append(value);
            String strRelease = StringBuilderCache.release(sb);
            c0prg.getClass();
            C0PRG.LJJJIL(null, strRelease);
        }
        this.j = 0.0f;
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
        if (c650040PUxLIZ2 != null && (interfaceC1162204ZtAl12 = c650040PUxLIZ2.al1()) != null) {
            interfaceC1162204ZtAl12.setValue(0);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("KSong clearScore, real lyric count: ");
        C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
        if (c650040PUxLIZ3 != null && (interfaceC1162204ZtAl1 = c650040PUxLIZ3.al1()) != null) {
            value2 = interfaceC1162204ZtAl1.getValue();
        }
        sb2.append(value2);
        sb2.append(' ');
        String strRelease2 = StringBuilderCache.release(sb2);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append(", invoke class :");
        sb3.append(KtvComponentMidiViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
    }

    public final void al1(C0PV8 sei) {
        Intrinsics.checkNotNullParameter(sei, "sei");
        if (KtvSettingHelper.LJ()) {
            hl1(sei);
            return;
        }
        if (sei.LJIIIZ() <= 0) {
            return;
        }
        KtvContext.L1.getClass();
        if (C0PWP.LJI().Fl1() || sei.LJIIIZ() == this.k || sei.LJIILIIL() == 2) {
            return;
        }
        String strLJIJI = sei.LJIJI();
        if (strLJIJI != null && strLJIJI.length() != 0) {
            C661500PqL.LIZIZ("KtvComponentMidiViewModel", "onKtvSeiModelCompat sei.midiUrl is not null");
            this.k = sei.LJIIIZ();
            String strLJI = C648540PPd.LJI(this.k, sei.LJIJI());
            if (new File(strLJI).exists()) {
                bl1(this.k, strLJI, null, false, false);
                return;
            }
            C0PPY c0ppy = C648520PPb.LIZ;
            long j = this.k;
            String strLJIJI2 = sei.LJIJI();
            Intrinsics.checkNotNull(strLJIJI2);
            C648510PPa c648510PPa = new C648510PPa(j, strLJIJI2, strLJI);
            WeakReference weakReference = new WeakReference(this.B);
            c0ppy.getClass();
            C0PPY.LIZ(c648510PPa, weakReference);
            return;
        }
        this.u.setValue(Boolean.TRUE);
    }

    public final void hl1(C0PV8 c0pv8) {
        boolean z;
        List<C653970PeC> value;
        String strLJIJI;
        if (!KtvSettingHelper.LJ()) {
            return;
        }
        if (c0pv8.LJIIIZ() > 0 && c0pv8.LJIILIIL() != 2 && (strLJIJI = c0pv8.LJIJI()) != null && strLJIJI.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        KtvContext.L1.getClass();
        boolean zFl1 = C0PWP.LJI().Fl1();
        if (z && !zFl1) {
            if (c0pv8.LJIIIZ() != this.k || (value = this.s.getValue()) == null || value.isEmpty()) {
                this.k = c0pv8.LJIIIZ();
                String strLJI = C648540PPd.LJI(this.k, c0pv8.LJIJI());
                if (new File(strLJI).exists()) {
                    bl1(this.k, strLJI, null, false, false);
                    return;
                }
                C0PPY c0ppy = C648520PPb.LIZ;
                long j = this.k;
                String strLJIJI2 = c0pv8.LJIJI();
                if (strLJIJI2 == null) {
                    strLJIJI2 = "";
                }
                C648510PPa c648510PPa = new C648510PPa(j, strLJIJI2, strLJI);
                WeakReference weakReference = new WeakReference(this.B);
                c0ppy.getClass();
                C0PPY.LIZ(c648510PPa, weakReference);
            }
        }
    }

    @Override // X.C0PXP
    public final void ad(C650240PVr result) throws JSONException {
        Map<String, RateRange> range;
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl12;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl13;
        Intrinsics.checkNotNullParameter(result, "result");
        AbstractC650230PVq abstractC650230PVq = result.LIZIZ;
        int iIntValue = 0;
        if (abstractC650230PVq instanceof C0PV8) {
            C0PV8 c0pv8 = (C0PV8) abstractC650230PVq;
            int iLIZLLL = c0pv8.LIZLLL();
            if (iLIZLLL != 0) {
                if (iLIZLLL != 3) {
                    if (iLIZLLL != 4 && iLIZLLL != 5) {
                        return;
                    }
                    hl1(c0pv8);
                    return;
                }
                if (c0pv8.LJIIIZ() <= 0) {
                    return;
                }
                List<C0AEK> listLJIIJJI = c0pv8.LJIIJJI();
                if (listLJIIJJI != null && !listLJIIJJI.isEmpty()) {
                    return;
                }
                String strLJIJI = c0pv8.LJIJI();
                if (strLJIJI != null && strLJIJI.length() != 0) {
                    return;
                }
                this.u.setValue(Boolean.TRUE);
                return;
            }
            al1(c0pv8);
            return;
        }
        if (!(abstractC650230PVq instanceof C649780PTx)) {
            return;
        }
        C649780PTx c649780PTx = (C649780PTx) abstractC650230PVq;
        List<C653970PeC> value2 = this.s.getValue();
        if (value2 == null || value2.isEmpty()) {
            return;
        }
        KtvContext.L1.getClass();
        boolean zFl1 = C0PWP.LJI().Fl1();
        boolean zIsAudienceLinkEngineOn = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isAudienceLinkEngineOn();
        if (zFl1) {
            return;
        }
        if (!C270760AcZ.LJIIIIZZ() && c649780PTx.LIZLLL() != 0 && zIsAudienceLinkEngineOn) {
            return;
        }
        if (this.n == -1 && c649780PTx.LJFF() == -1 && c649780PTx.LJII() != 0.0f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMidiSeiModel sei.index: ");
            sb.append(c649780PTx.LJFF());
            Zk1(StringBuilderCache.release(sb));
        }
        this.j = c649780PTx.LJII();
        if (this.n < c649780PTx.LJFF()) {
            C650040PUx.o.getClass();
            C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
            if (c650040PUxLIZ != null && (interfaceC1162204ZtAl13 = c650040PUxLIZ.al1()) != null) {
                iIntValue = interfaceC1162204ZtAl13.getValue().intValue();
            }
            C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
            if (c650040PUxLIZ2 != null && (interfaceC1162204ZtAl12 = c650040PUxLIZ2.al1()) != null) {
                interfaceC1162204ZtAl12.setValue(Integer.valueOf(iIntValue + 1));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KSong onMidiSeiModel, real lyric count: ");
            C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
            if (c650040PUxLIZ3 != null && (interfaceC1162204ZtAl1 = c650040PUxLIZ3.al1()) != null) {
                value = interfaceC1162204ZtAl1.getValue();
            } else {
                value = null;
            }
            sb2.append(value);
            sb2.append(' ');
            String strRelease = StringBuilderCache.release(sb2);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(", invoke class :");
            sb3.append(KtvComponentMidiViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb3));
            this.n = c649780PTx.LJFF();
        }
        int iLIZJ = c649780PTx.LIZJ();
        if (c649780PTx.LIZJ() == -1 && C270760AcZ.LJIIIIZZ()) {
            C0PSP.e.getClass();
            if (C0PSQ.LJFF(null)) {
                C649630PTi c649630PTi = this.q;
                float fLJII = c649780PTx.LJII();
                int iLJFF = c649780PTx.LJFF();
                MidiConfig value3 = this.f6728t.getValue();
                if (value3 != null) {
                    range = value3.getRange();
                } else {
                    range = null;
                }
                iLIZJ = c649630PTi.LIZIZ(fLJII, iLJFF, range);
            }
        }
        this.v.setValue(new Pair<>(null, new C656340Pi1(c649780PTx.LJIIJ(), c649780PTx.LJIIIZ(), 0.0f, c649780PTx.LJII(), c649780PTx.LJFF(), Integer.valueOf(c649780PTx.LJ()), iLIZJ, false, 128)));
    }

    public final void il1(Long l) {
        boolean z;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value2;
        boolean z2;
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (l != null && Math.abs(this.f6727m - l.longValue()) > 1000) {
                this.f6727m = l.longValue();
                long jLongValue = l.longValue();
                KtvContext.L1.getClass();
                KtvCoreController value3 = C0PWP.LJI().nl1().getValue();
                if (value3 != null) {
                    value3.LJIILJJIL(jLongValue);
                    return;
                }
                return;
            }
            return;
        }
        if (KtvSettingHelper.LJFF().getKtvScoreEnabled() != 1) {
            return;
        }
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        C0PVZ curState = null;
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.n) != null && (value2 = mutableLiveData.getValue()) != null && value2.booleanValue()) {
            List<C653970PeC> value4 = this.s.getValue();
            if (value4 != null && !value4.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                C661500PqL.LIZIZ("KtvComponentMidiViewModel", "tryStartGetScoreInfoTimer midiData is null");
                return;
            }
            Disposable disposable2 = this.f;
            if ((disposable2 == null || disposable2.isDisposed()) && l != null) {
                BaseCoreViewModel baseCoreViewModel = this.r;
                if (baseCoreViewModel != null) {
                    curState = baseCoreViewModel.getCurState();
                }
                if (curState instanceof C0PWA) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryStartGetScoreInfoTimer, progress = ");
                    sb.append(l);
                    C661500PqL.LIZIZ("KtvComponentMidiViewModel", StringBuilderCache.release(sb));
                    this.f6727m = l.longValue();
                    if (l.longValue() > 1000) {
                        long jLongValue2 = l.longValue();
                        KtvContext.L1.getClass();
                        KtvCoreController value5 = C0PWP.LJI().nl1().getValue();
                        if (value5 != null) {
                            value5.LJIILJJIL(jLongValue2);
                        }
                    }
                    this.f = C1631590sS2.LIZLLL(this.z, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 570), 252));
                }
            }
        }
    }

    public final void cl1(MusicPanel musicPanel, boolean z) {
        if (musicPanel != null) {
            if (z) {
                Disposable disposable = this.f;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposable2 = this.e;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.f6727m = 0L;
            }
            if (C270760AcZ.LJIIIIZZ()) {
                if (!this.l) {
                    dl1(musicPanel, "onSingFinish");
                }
                el1("onSingFinish");
            }
            Zk1("onSingFinish");
        }
        this.s.setValue(null);
        this.o = false;
        this.n = -1;
        this.q.LIZ();
        this.k = 0L;
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> value = this.s.getValue();
        if (value != null && !value.isEmpty()) {
            return Observable.just(this.s.getValue()).filter(new C649560PTb(AFLambdaS365S0000000_12.get$arr$(54))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(55), 11)).filter(new C649560PTb(new ALambdaS1S0000200_15(j2, j, 5))).toList();
        }
        C661500PqL.LIZIZ("KtvComponentMidiViewModel", "findMidiSegments midiData is null");
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> value = this.s.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = null;
        if (z) {
            C661500PqL.LIZIZ("KtvComponentMidiViewModel", "findMidiSegmentsNew midiData is null");
            return null;
        }
        List<C653970PeC> value2 = this.s.getValue();
        if (value2 != null) {
            arrayList = new ArrayList();
            for (Object obj : value2) {
                C653980PeD c653980PeD = ((C653970PeC) obj).LIZ;
                if (c653980PeD.LIZ < j2 && c653980PeD.LIZIZ > j) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final void dl1(MusicPanel musicPanel, String isFrom) {
        String idString;
        int size;
        List<C652880PcR> listLIZ;
        long roomId;
        String idString2;
        Integer numValueOf;
        Integer value;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl1;
        List<C652880PcR> listLIZ2;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBl12;
        Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
        Intrinsics.checkNotNullParameter(isFrom, "isFrom");
        if (!this.l) {
            InteractiveSongUserInfo topUser = musicPanel.getTopUser();
            String idString3 = null;
            if (topUser != null) {
                idString = topUser.getIdString();
            } else {
                idString = null;
            }
            if (!TextUtils.isEmpty(idString)) {
                C661500PqL.LIZIZ("KtvComponentMidiViewModel", "reportScore");
                float f = this.j;
                C650040PUx.o.getClass();
                C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
                int iIntValue = 0;
                if (c650040PUxLIZ != null && (interfaceC1162204ZtBl12 = c650040PUxLIZ.bl1()) != null) {
                    size = interfaceC1162204ZtBl12.getValue().intValue();
                } else {
                    KtvContext.L1.getClass();
                    C0PYK value3 = C0PWP.LJI().R.getValue();
                    if (value3 != null && (listLIZ = value3.LIZ()) != null) {
                        size = listLIZ.size();
                    } else {
                        size = 0;
                    }
                }
                C650040PUx c650040PUxLIZ2 = C269190Aa2.LIZ();
                if (c650040PUxLIZ2 != null && (interfaceC1162204ZtAl1 = c650040PUxLIZ2.al1()) != null) {
                    iIntValue = interfaceC1162204ZtAl1.getValue().intValue();
                }
                InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value2 = room.getValue()) != null) {
                    roomId = value2.getRoomId();
                } else {
                    roomId = 0;
                }
                if (!this.l) {
                    C0PRG c0prg = C0PRG.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KSong reportScore api start. isFrom: ");
                    sb.append(isFrom);
                    sb.append(", score: ");
                    sb.append(f);
                    sb.append("  realLyricsCount: ");
                    sb.append(iIntValue);
                    sb.append("  totalLyricCount: ");
                    sb.append(size);
                    sb.append(" (lyricsChangeLiveData#LyricsSize: ");
                    KtvContext.L1.getClass();
                    C0PYK value4 = C0PWP.LJI().R.getValue();
                    if (value4 != null && (listLIZ2 = value4.LIZ()) != null) {
                        numValueOf = Integer.valueOf(listLIZ2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append("  midiTotalLyricsSize: ");
                    C650040PUx c650040PUxLIZ3 = C269190Aa2.LIZ();
                    if (c650040PUxLIZ3 != null && (interfaceC1162204ZtBl1 = c650040PUxLIZ3.bl1()) != null) {
                        value = interfaceC1162204ZtBl1.getValue();
                    } else {
                        value = null;
                    }
                    sb.append(value);
                    sb.append("  ");
                    String strRelease = StringBuilderCache.release(sb);
                    c0prg.getClass();
                    C0PRG.LJJJIL(musicPanel, strRelease);
                }
                this.l = true;
                KtvRoomApi ktvRoomApi = (KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class);
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                double d = f;
                InteractiveSongUserInfo topUser2 = musicPanel.getTopUser();
                if (topUser2 != null) {
                    idString2 = topUser2.getIdString();
                } else {
                    idString2 = null;
                }
                long j = KtExtFunsKt.parseLong(idString2);
                InteractiveSongUserInfo topUser3 = musicPanel.getTopUser();
                if (topUser3 != null) {
                    idString3 = topUser3.getIdString();
                }
                Observable<C12M5<ReportMidiScoreResponse>> observableReportMidiScore = ktvRoomApi.reportMidiScore(jLJIILIIL, roomId, d, j, idString3, size, iIntValue);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableReportMidiScore.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS6S0200001_15(musicPanel, f, this, 0), 252), new AConsumerS102S0100000_15((Function1) new ALambdaS6S0200001_15(musicPanel, f, this, 1), 252));
                if (disposableSubscribe != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.d);
                }
                Zk1("reportScore");
            }
        }
    }

    public final void bl1(long j, final String str, final String str2, final boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initMidiRes isSinger :");
        sb.append(z);
        C661500PqL.LIZIZ("KtvComponentMidiViewModel", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str) && !z2) {
            Disposable disposable = this.e;
            if ((disposable == null || disposable.isDisposed()) && this.s.getValue() == null) {
                Single map = Single.create(new SingleOnSubscribe() { // from class: X.0PQ4
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(SingleEmitter<Integer> it) {
                        Integer numLJIJI;
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (z && str2 != null) {
                            KtvContext.L1.getClass();
                            KtvCoreController value = C0PWP.LJI().nl1().getValue();
                            if (value != null) {
                                String str3 = str;
                                String str4 = str2;
                                Intrinsics.checkNotNull(str4);
                                numLJIJI = value.LJIJI(str3, str4);
                            } else {
                                numLJIJI = null;
                            }
                        } else {
                            numLJIJI = 0;
                        }
                        if (it.isDisposed()) {
                            return;
                        }
                        if (numLJIJI != null && numLJIJI.intValue() == 0) {
                            it.onSuccess(numLJIJI);
                        } else {
                            it.onError(new Exception("init midi error"));
                        }
                    }
                }).map(new AFunctionS448S0100000_15(new ALambdaS66S1000000_15(str, 7), 11));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.e = map.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 569), 252), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(j, this, 17), 252));
                return;
            }
            return;
        }
        C661500PqL.LIZIZ("KtvComponentMidiViewModel", "initMidiRes fail, midiPath == null || isLrcLyric");
        this.u.setValue(Boolean.TRUE);
    }
}
