package com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.C0AZG;
import X.C0CC3;
import X.C0CF1;
import X.C0PSV;
import X.C0PTR;
import X.C0PTS;
import X.C0PV5;
import X.C0PVZ;
import X.C1637570sbg;
import X.C269190Aa2;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C649630PTi;
import X.C649690PTo;
import X.C650040PUx;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C661500PqL;
import X.C909610ZfY;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC271070Ad4;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.config.KtvMidiCalFactorConfig;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.BaseCoreViewModel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel;
import com.bytedance.android.livesdk.message.model.InteractiveSongUserInfo;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class RealTimeChorusMidiViewModel extends ViewModel implements InterfaceC656350Pi2 {
    public final KtvContext a;
    public final C0PV5 b;
    public int c;
    public final CompositeDisposable d;
    public Disposable e;
    public Disposable f;
    public final double[] g;
    public float h;
    public long i;
    public int j;
    public final C649630PTi k;
    public final MutableLiveData<List<C653970PeC>> l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<MidiConfig> f6802m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<Pair<Long, C656340Pi1>> o;
    public final Map<Integer, Float> p;
    public final C0PSV q;
    public final float r;
    public final long s;

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Long> f6803t;
    public final NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> u;
    public BaseCoreViewModel v;
    public final C0PTS w;

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    public final void Zk1() {
        C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs> c909610ZfYZk1;
        BaseCoreViewModel baseCoreViewModel = this.v;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.oZ0(CollectionsKt__CollectionsKt.arrayListOf("state", "core_data_model", "sing_progress"), this.w, false);
        }
        if (KtvSettingHelper.LJIJ()) {
            NextLiveData<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> nextLiveData = this.u;
            BaseCoreViewModel baseCoreViewModel2 = this.v;
            if (baseCoreViewModel2 != null) {
                c909610ZfYZk1 = baseCoreViewModel2.Zk1();
            } else {
                c909610ZfYZk1 = null;
            }
            nextLiveData.setValue(c909610ZfYZk1);
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        C661500PqL.LIZIZ("RealTimeChorusMidiViewModel", "reportScore: onCleared, compositeDispose.dispose()");
        this.d.dispose();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.i = 0L;
        this.j = -1;
        this.k.LIZ();
        this.l.setValue(null);
        BaseCoreViewModel baseCoreViewModel = this.v;
        if (baseCoreViewModel != null) {
            baseCoreViewModel.M61(this.w);
        }
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> value = this.l.getValue();
        if (value != null && !value.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.l.getValue()).filter(new C0PTR(AFLambdaS365S0000000_12.get$arr$(61))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(62), 16)).filter(new C0PTR(new ALambdaS20S0000100_15(j, 10)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        C661500PqL.LIZIZ("RealTimeChorusMidiViewModel", "findMidiSegment midiData is null");
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0PSV] */
    /* JADX WARN: Type inference failed for: r0v25, types: [X.0PTS] */
    public RealTimeChorusMidiViewModel(KtvContext ktvContext) {
        Map<Integer, Float> value;
        InterfaceC1162204Zt<Map<Integer, Float>> interfaceC1162204ZtGl1;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        this.a = ktvContext;
        this.b = ktvContext.fl1().getValue();
        this.d = new CompositeDisposable();
        this.g = new double[13];
        this.j = -1;
        this.k = new C649630PTi();
        this.l = new MutableLiveData<>();
        this.f6802m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1162204ZtGl1 = c650040PUxLIZ.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        this.p = value;
        this.q = new InterfaceC271070Ad4() { // from class: X.0PSV
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel musicPanel) {
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel, int i, String str) {
                C0AZG.LIZ("RealTimeChorusMidiViewModel", "midiDownloadCallback onFailed");
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                boolean z;
                C0AZG.LIZ("RealTimeChorusMidiViewModel", "musicDownloadCallback onSuccess");
                if (musicPanel == null) {
                    return;
                }
                RealTimeChorusMidiViewModel realTimeChorusMidiViewModel = this.LIZ;
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                String midiLocalPath = musicPanel.getMidiLocalPath();
                String lrcLocalPath = musicPanel.getLrcLocalPath();
                if (musicPanel.getMusic().LJIILL() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                realTimeChorusMidiViewModel.Yk1(jLJIILIIL, midiLocalPath, lrcLocalPath, z);
            }
        };
        this.r = ((KtvMidiCalFactorConfig) KtvSettingHelper.LJJZZI.getValue()).getChorusFactor();
        this.s = KtvSettingHelper.LJIILJJIL();
        this.f6803t = new NextLiveData<>();
        this.u = new NextLiveData<>();
        this.w = new C649690PTo() { // from class: X.0PTS
            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LJ(long j) {
                BaseCoreViewModel baseCoreViewModel = this.LIZ.v;
                if ((baseCoreViewModel == null || baseCoreViewModel.Yk1() == null) && this.LIZ.a.ql1().getValue().LIZIZ() == null) {
                    return;
                }
                RealTimeChorusMidiViewModel realTimeChorusMidiViewModel = this.LIZ;
                Long lValueOf = Long.valueOf(j);
                realTimeChorusMidiViewModel.getClass();
                if (lValueOf != null) {
                    lValueOf.longValue();
                    UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS540S0200000_15(realTimeChorusMidiViewModel, lValueOf, 63));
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
                String idString3;
                InteractiveSongUserInfo interactiveSongUserInfo3;
                OrderInfo orderInfo;
                InteractiveSongUserInfo interactiveSongUserInfo4;
                MusicPanel musicPanelLIZIZ;
                Intrinsics.checkNotNullParameter(valid, "valid");
                RealTimeChorusMidiViewModel realTimeChorusMidiViewModel = this.LIZ;
                realTimeChorusMidiViewModel.getClass();
                C0PVZ c0pvz = (C0PVZ) valid.LIZJ;
                String idString4 = null;
                if (c0pvz instanceof C650160PVj) {
                    realTimeChorusMidiViewModel.u.setValue(valid);
                    C0PVZ c0pvz2 = (C0PVZ) valid.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onIdle: from is singing? : ");
                    boolean z = c0pvz2 instanceof C0PWA;
                    sb.append(z);
                    String strRelease = StringBuilderCache.release(sb);
                    String strLIZIZ = C269880Ab9.LIZIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("KtvStageViewModel");
                    sb2.append(" :");
                    sb2.append(strRelease);
                    sb2.append(", invoke class :");
                    sb2.append(RealTimeChorusMidiViewModel.class.getSimpleName());
                    ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
                    if (C270760AcZ.LJIIIIZZ()) {
                        C0PRG c0prg = C0PRG.LIZIZ;
                        if (c0pvz2 != null) {
                            musicPanelLIZIZ = c0pvz2.LIZIZ();
                        } else {
                            musicPanelLIZIZ = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Ktv  onIdle: from is singing? : ");
                        sb3.append(z);
                        String strRelease2 = StringBuilderCache.release(sb3);
                        c0prg.getClass();
                        C0PRG.LJJJIL(musicPanelLIZIZ, strRelease2);
                    }
                    if (z) {
                        C0PWA c0pwa = (C0PWA) c0pvz2;
                        MusicPanel musicPanelLIZJ = C269900AbB.LIZJ(c0pwa);
                        if (C270760AcZ.LJIIIIZZ()) {
                            C0PRG c0prg2 = C0PRG.LIZIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Ktv  onIdle: cur musicPanel singerId: ");
                            MusicPanel musicPanelLIZIZ2 = c0pwa.LIZIZ();
                            if (musicPanelLIZIZ2 != null && (orderInfo = musicPanelLIZIZ2.getOrderInfo()) != null && (interactiveSongUserInfo4 = orderInfo.topUser) != null) {
                                idString2 = interactiveSongUserInfo4.getIdString();
                            } else {
                                idString2 = null;
                            }
                            sb4.append(idString2);
                            sb4.append("   sei senderId: ");
                            C0PV8 c0pv8 = c0pwa.LIZJ;
                            if (c0pv8 != null) {
                                strLJJII = c0pv8.LJJII();
                            } else {
                                strLJJII = null;
                            }
                            sb4.append(strLJJII);
                            sb4.append("    getMidiScoreSeiRealMusicPanel musicSingerid: ");
                            OrderInfo orderInfo2 = musicPanelLIZJ.getOrderInfo();
                            if (orderInfo2 != null && (interactiveSongUserInfo3 = orderInfo2.topUser) != null) {
                                idString3 = interactiveSongUserInfo3.getIdString();
                            } else {
                                idString3 = null;
                            }
                            sb4.append(idString3);
                            String strRelease3 = StringBuilderCache.release(sb4);
                            c0prg2.getClass();
                            C0PRG.LJJJIL(musicPanelLIZJ, strRelease3);
                        }
                        boolean zLJJI = KtvUtilsKt.LJJI(musicPanelLIZJ.getMusic());
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("onSingFinish: musicPanel：");
                        sb5.append(musicPanelLIZJ);
                        C661500PqL.LIZIZ("RealTimeChorusMidiViewModel", StringBuilderCache.release(sb5));
                        if (zLJJI) {
                            Disposable disposable = realTimeChorusMidiViewModel.f;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            Disposable disposable2 = realTimeChorusMidiViewModel.e;
                            if (disposable2 != null) {
                                disposable2.dispose();
                            }
                            realTimeChorusMidiViewModel.i = 0L;
                        }
                        realTimeChorusMidiViewModel.l.setValue(null);
                        realTimeChorusMidiViewModel.j = -1;
                        realTimeChorusMidiViewModel.k.LIZ();
                        return;
                    }
                    return;
                }
                if (c0pvz instanceof C0PWE) {
                    realTimeChorusMidiViewModel.u.setValue(valid);
                    return;
                }
                if (c0pvz instanceof C0PWB) {
                    realTimeChorusMidiViewModel.u.setValue(valid);
                    Disposable disposable3 = realTimeChorusMidiViewModel.f;
                    if (disposable3 == null) {
                        return;
                    }
                    disposable3.dispose();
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
                    realTimeChorusMidiViewModel.u.setValue(valid);
                    return;
                }
                if (!(c0pvz instanceof C0PWC)) {
                    return;
                }
                realTimeChorusMidiViewModel.u.setValue(valid);
            }

            @Override // X.C649690PTo, X.InterfaceC650100PVd
            public final void LIZLLL(C0PVZ curstate, C0PVV ktvCoreDataModel) {
                MusicPanel musicPanel;
                Intrinsics.checkNotNullParameter(curstate, "curstate");
                Intrinsics.checkNotNullParameter(ktvCoreDataModel, "ktvCoreDataModel");
                RealTimeChorusMidiViewModel realTimeChorusMidiViewModel = this.LIZ;
                realTimeChorusMidiViewModel.getClass();
                if (curstate instanceof C0PWE) {
                    MusicPanel musicPanel2 = ktvCoreDataModel.LIZ;
                    if (musicPanel2 != null) {
                        Disposable disposable = realTimeChorusMidiViewModel.e;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        realTimeChorusMidiViewModel.l.setValue(null);
                        realTimeChorusMidiViewModel.al1(musicPanel2);
                        return;
                    }
                    return;
                }
                if (!(curstate instanceof C0PWA) || (musicPanel = ktvCoreDataModel.LIZ) == null) {
                    return;
                }
                realTimeChorusMidiViewModel.al1(musicPanel);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(com.bytedance.android.livesdk.message.model.MusicPanel r12) {
        /*
            r11 = this;
            r4 = r12
            if (r4 == 0) goto Lf1
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            java.lang.String r0 = r0.LJIJJLI()
            r6 = 0
            if (r0 == 0) goto Lf1
            int r0 = r0.length()
            if (r0 == 0) goto Lf1
            r5 = r11
            androidx.lifecycle.MutableLiveData<java.util.List<X.0PeC>> r0 = r5.l
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto Lf1
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIZ(r4)
            if (r0 == 0) goto L40
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIJZLJL(r4)
            if (r0 != 0) goto L40
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            java.lang.String r2 = r0.LJIJJLI()
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            long r0 = r0.LJIILIIL()
            java.lang.String r0 = X.C648540PPd.LJI(r0, r2)
            r4.setMidiLocalPath(r0)
        L40:
            java.lang.String r0 = r4.getLrcLocalPath()
            if (r0 == 0) goto L99
            int r0 = r0.length()
            if (r0 == 0) goto L99
            r0 = 0
        L4d:
            java.lang.String r3 = "RealTimeChorusMidiViewModel"
            if (r0 == 0) goto L7c
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIJ(r4)
            if (r0 == 0) goto L7c
            java.lang.String r0 = "tryInitMidiRes lyricPath fix"
            X.C0AZG.LIZ(r3, r0)
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            java.util.List r0 = r0.LJIILLIIL()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r2 = r0.get(r6)
            java.lang.String r2 = (java.lang.String) r2
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            long r0 = r0.LJIILIIL()
            java.lang.String r0 = X.C648540PPd.LJFF(r0, r2)
            r4.setLrcLocalPath(r0)
        L7c:
            java.lang.String r0 = "tryInitMidiRes"
            X.C0AZG.LIZ(r3, r0)
            java.io.File r1 = new java.io.File
            java.lang.String r0 = r4.getMidiLocalPath()
            r1.<init>(r0)
            boolean r0 = r1.exists()
            if (r0 != 0) goto La5
            com.bytedance.android.live.ktv.common.music.download.KtvMusicManager r3 = com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LIZ
            boolean r0 = com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LJII(r4)
            if (r0 == 0) goto L9b
            return
        L99:
            r0 = 1
            goto L4d
        L9b:
            X.0PSV r5 = r5.q
            r7 = 0
            r9 = 28
            r8 = r6
            com.bytedance.android.live.ktv.common.music.download.KtvMusicManager.LJ(r3, r4, r5, r6, r7, r8, r9)
            return
        La5:
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJI(r0)
            if (r0 != 0) goto Lba
            X.0PQa r0 = X.C311420C2n.c
            r0.getClass()
            boolean r0 = X.C648770PQa.LJIIIIZZ()
            if (r0 == 0) goto Lea
        Lba:
            androidx.lifecycle.MutableLiveData<java.util.List<X.0PeC>> r0 = r5.l
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto Lea
            boolean r0 = com.bytedance.android.live.ktv.common.util.KtvUtilsKt.LJJIIJZLJL(r4)
            if (r0 == 0) goto Lea
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            long r6 = r0.LJIILIIL()
            java.lang.String r8 = r4.getMidiLocalPath()
            java.lang.String r9 = r4.getLrcLocalPath()
            com.bytedance.android.livesdk.message.model.KtvMusic r0 = r4.getMusic()
            int r1 = r0.LJIILL()
            r0 = 2
            if (r1 != r0) goto Le8
            r10 = 1
        Le4:
            r5.Yk1(r6, r8, r9, r10)
            return
        Le8:
            r10 = 0
            goto Le4
        Lea:
            io.reactivex.disposables.Disposable r0 = r5.f
            if (r0 == 0) goto Lf1
            r0.dispose()
        Lf1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel.al1(com.bytedance.android.livesdk.message.model.MusicPanel):void");
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> value = this.l.getValue();
        if (value != null && !value.isEmpty()) {
            return Observable.just(this.l.getValue()).filter(new C0PTR(AFLambdaS365S0000000_12.get$arr$(63))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(64), 16)).filter(new C0PTR(new ALambdaS1S0000200_15(j2, j, 7))).toList();
        }
        C661500PqL.LIZIZ("RealTimeChorusMidiViewModel", "findMidiSegments midiData is null");
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> value = this.l.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = null;
        if (z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findMidiSegmentsNew midiData is null");
            sb.append(", invoke class :");
            sb.append(RealTimeChorusMidiViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        List<C653970PeC> value2 = this.l.getValue();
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

    public final void Yk1(long j, final String str, final String str2, boolean z) {
        boolean zIsEngineOn;
        boolean z2;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        C0CF1.LLLIIIIL.getClass();
        C0CF1 c0cf1LIZ = C0CC3.LIZ();
        if (c0cf1LIZ != null) {
            zIsEngineOn = c0cf1LIZ.isEngineOn();
        } else {
            zIsEngineOn = false;
        }
        if (!zIsEngineOn && !C270760AcZ.LJIIIIZZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        booleanRef.element = z2;
        if (!TextUtils.isEmpty(str) && !z) {
            Disposable disposable = this.e;
            if ((disposable == null || disposable.isDisposed()) && this.l.getValue() == null) {
                Single map = Single.create(new SingleOnSubscribe() { // from class: X.0PR9
                    /* JADX WARN: Removed duplicated region for block: B:12:0x0079  */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0091  */
                    @Override // io.reactivex.SingleOnSubscribe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void subscribe(io.reactivex.SingleEmitter<java.lang.Integer> r5) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "it"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel r0 = r4.LIZ
                            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.a
                            X.04Zy r0 = r0.nl1()
                            java.lang.Object r2 = r0.getValue()
                            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r2 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r2
                            java.lang.String r3 = "RealTimeChorusMidiViewModel"
                            if (r2 != 0) goto L68
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "initMidiRes coreController == null ;; KtvContext.getKtvContext() == "
                            r1.append(r0)
                            X.0PWP r0 = com.bytedance.android.livesdk.ktvimpl.base.KtvContext.L1
                            r0.getClass()
                            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = X.C0PWP.LJI()
                            int r0 = r0.hashCode()
                            r1.append(r0)
                            java.lang.String r0 = " ;; ktvContext == "
                            r1.append(r0)
                            com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel r0 = r4.LIZ
                            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.a
                            int r0 = r0.hashCode()
                            r1.append(r0)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            X.C0AZG.LIZ(r3, r0)
                            com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel r0 = r4.LIZ
                            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.a
                            X.04Zy r0 = r0.vl1()
                            java.lang.Object r0 = r0.getValue()
                            X.0PUb r0 = (X.InterfaceC649820PUb) r0
                            if (r0 == 0) goto L5a
                            r0.gm()
                        L5a:
                            com.bytedance.android.livesdk.ktvimpl.realtimechorus.midi.RealTimeChorusMidiViewModel r0 = r4.LIZ
                            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.a
                            X.04Zy r0 = r0.nl1()
                            java.lang.Object r2 = r0.getValue()
                            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r2 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r2
                        L68:
                            kotlin.jvm.internal.Ref$BooleanRef r0 = r2
                            boolean r0 = r0.element
                            if (r0 != 0) goto L79
                            X.0PQa r0 = X.C311420C2n.c
                            r0.getClass()
                            boolean r0 = X.C648770PQa.LJFF()
                            if (r0 == 0) goto L91
                        L79:
                            java.lang.String r1 = r3
                            if (r1 == 0) goto L91
                            if (r2 == 0) goto L8f
                            java.lang.String r0 = r4
                            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                            java.lang.Integer r2 = r2.LJIJI(r0, r1)
                        L88:
                            boolean r0 = r5.isDisposed()
                            if (r0 == 0) goto L97
                            return
                        L8f:
                            r2 = 0
                            goto L88
                        L91:
                            r0 = -2
                            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                            goto L88
                        L97:
                            if (r2 == 0) goto La3
                            int r0 = r2.intValue()
                            if (r0 != 0) goto La3
                            r5.onSuccess(r2)
                            return
                        La3:
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "initMidiRes fail result "
                            r1.append(r0)
                            r1.append(r2)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            X.C0AZG.LIZ(r3, r0)
                            java.lang.Exception r1 = new java.lang.Exception
                            java.lang.String r0 = "init midi error"
                            r1.<init>(r0)
                            r5.onError(r1)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0PR9.subscribe(io.reactivex.SingleEmitter):void");
                    }
                }).map(new AFunctionS448S0100000_15(new ALambdaS66S1000000_15(str, 10), 16));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.e = map.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 709), 306), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(j, this, 23), 306));
                return;
            }
            return;
        }
        C0AZG.LIZ("RealTimeChorusMidiViewModel", "initMidiRes fail, midiPath == null || isLrcLyric");
        this.n.setValue(Boolean.TRUE);
    }
}
