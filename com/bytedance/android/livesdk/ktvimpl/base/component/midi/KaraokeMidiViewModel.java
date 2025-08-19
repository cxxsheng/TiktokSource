package com.bytedance.android.livesdk.ktvimpl.base.component.midi;

import X.C0PBJ;
import X.C0PCZ;
import X.C0PRG;
import X.C0PSU;
import X.C0PTD;
import X.C0PTQ;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C644940PBh;
import X.C648540PPd;
import X.C649630PTi;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C945080aal;
import X.InterfaceC271070Ad4;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import Y.AObserverS245S0100000_15;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.ktv.common.music.download.KtvMusicManager;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.config.KtvMidiCalFactorConfig;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS43S0100100_15;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KaraokeMidiViewModel extends ViewModel implements InterfaceC656350Pi2 {
    public static final long r = ((Number) KtvSettingHelper.LJJIL.getValue()).longValue();
    public final C0PTD a;
    public boolean b;
    public final float c;
    public final long d;
    public final CompositeDisposable e;
    public Disposable f;
    public Disposable g;
    public final double[] h;
    public float i;
    public long j;
    public int k;
    public final C649630PTi l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<List<C653970PeC>> f6681m;
    public final MutableLiveData<MidiConfig> n;
    public final MutableLiveData<Pair<Long, C656340Pi1>> o;
    public final AObserverS245S0100000_15 p;
    public final C0PSU q;

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.e.clear();
        this.f6681m.removeObserver(this.p);
        Yk1(this.g);
        Yk1(this.f);
        this.f6681m.setValue(null);
        this.j = 0L;
        this.k = -1;
        this.l.LIZ();
    }

    public static void Yk1(Disposable disposable) {
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0PSU] */
    public KaraokeMidiViewModel(C0PTD midiRunContext) {
        Intrinsics.checkNotNullParameter(midiRunContext, "midiRunContext");
        this.a = midiRunContext;
        this.c = ((KtvMidiCalFactorConfig) KtvSettingHelper.LJJZZI.getValue()).getChorusFactor();
        this.d = KtvSettingHelper.LJIILJJIL();
        this.e = new CompositeDisposable();
        this.h = new double[13];
        this.k = -1;
        this.l = new C649630PTi();
        this.f6681m = new MutableLiveData<>();
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new AObserverS245S0100000_15(this, 5);
        this.q = new InterfaceC271070Ad4() { // from class: X.0PSU
            @Override // X.InterfaceC271070Ad4
            public final void LIZJ(int i, MusicPanel musicPanel) {
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZ(MusicPanel musicPanel, int i, String str) {
                C644940PBh.LIZ("KaraokeMidiViewModel", "midiDownloadCallback onFailed");
            }

            @Override // X.InterfaceC271070Ad4
            public final void LIZIZ(MusicPanel musicPanel, String str, String str2) {
                boolean z;
                C644940PBh.LIZ("KaraokeMidiViewModel", "musicDownloadCallback onSuccess");
                if (musicPanel == null) {
                    return;
                }
                KaraokeMidiViewModel karaokeMidiViewModel = this.LIZ;
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                String midiLocalPath = musicPanel.getMidiLocalPath();
                String lrcLocalPath = musicPanel.getLrcLocalPath();
                if (musicPanel.getMusic().LJIILL() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                karaokeMidiViewModel.Zk1(jLJIILIIL, midiLocalPath, lrcLocalPath, z);
            }
        };
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> value = this.f6681m.getValue();
        if (value != null && !value.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.f6681m.getValue()).filter(new C0PTQ(AFLambdaS365S0000000_12.get$arr$(44))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(45), 9)).filter(new C0PTQ(new ALambdaS20S0000100_15(j, 6)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        C644940PBh.LIZ("KaraokeMidiViewModel", "findMidiSegment midiData is null");
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    public final void al1(MusicPanel musicPanel) {
        boolean z;
        if (musicPanel != null && KtvUtilsKt.LJJIIZ(musicPanel) && this.f6681m.getValue() == null) {
            if (KtvUtilsKt.LJJIIZ(musicPanel) && !KtvUtilsKt.LJJIIJZLJL(musicPanel)) {
                musicPanel.setMidiLocalPath(C648540PPd.LJI(musicPanel.getMusic().LJIILIIL(), musicPanel.getMusic().LJIJJLI()));
            }
            if (KtvUtilsKt.LJJIIJ(musicPanel) && !(!TextUtils.isEmpty(musicPanel.getLrcLocalPath()))) {
                List<String> listLJIILLIIL = musicPanel.getMusic().LJIILLIIL();
                Intrinsics.checkNotNull(listLJIILLIIL);
                musicPanel.setLrcLocalPath(C648540PPd.LJFF(musicPanel.getMusic().LJIILIIL(), listLJIILLIIL.get(0)));
            }
            if (!KtvUtilsKt.LJIIJJI(musicPanel.getMidiLocalPath())) {
                KtvMusicManager ktvMusicManager = KtvMusicManager.LIZ;
                if (KtvMusicManager.LJII(musicPanel)) {
                    return;
                }
                KtvMusicManager.LJ(ktvMusicManager, musicPanel, this.q, false, null, false, 28);
                return;
            }
            if (this.f6681m.getValue() == null && KtvUtilsKt.LJJIIJZLJL(musicPanel)) {
                long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
                String midiLocalPath = musicPanel.getMidiLocalPath();
                String lrcLocalPath = musicPanel.getLrcLocalPath();
                if (musicPanel.getMusic().LJIILL() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                Zk1(jLJIILIIL, midiLocalPath, lrcLocalPath, z);
            }
        }
    }

    public final void bl1(Long l) {
        C0PBJ musicPlayer;
        List<C653970PeC> value = this.f6681m.getValue();
        if (value != null && !value.isEmpty()) {
            if (l != null) {
                this.j = l.longValue();
            }
            Disposable disposable = this.g;
            if ((disposable == null || disposable.isDisposed()) && l != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryStartGetScoreInfoTimer, progress = ");
                sb.append(l);
                C644940PBh.LIZ("KaraokeMidiViewModel", StringBuilderCache.release(sb));
                if (l.longValue() > r) {
                    long jLongValue = l.longValue();
                    C0PCZ c0pczLIZJ = this.a.LIZJ();
                    if (c0pczLIZJ != null && (musicPlayer = c0pczLIZJ.getMusicPlayer()) != null) {
                        musicPlayer.LIZJ(jLongValue);
                    }
                }
                this.g = C1631590sS2.LIZLLL(this.d, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 417), 179));
                return;
            }
            return;
        }
        al1(this.a.LIZIZ());
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> value = this.f6681m.getValue();
        if (value != null && !value.isEmpty()) {
            return Observable.just(this.f6681m.getValue()).filter(new C0PTQ(AFLambdaS365S0000000_12.get$arr$(46))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(47), 9)).filter(new C0PTQ(new ALambdaS1S0000200_15(j2, j, 3))).toList();
        }
        C644940PBh.LIZ("KaraokeMidiViewModel", "findMidiSegments midiData is null");
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> value = this.f6681m.getValue();
        if (value != null && !value.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = null;
        if (z) {
            C644940PBh.LIZ("KaraokeMidiViewModel", "findMidiSegmentsNew midiData is null");
            return null;
        }
        List<C653970PeC> value2 = this.f6681m.getValue();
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

    public final void Zk1(long j, final String str, final String str2, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !z) {
            if (this.f6681m.getValue() != null) {
                C644940PBh.LIZ("KaraokeMidiViewModel", "initMidiRes skip, midiData already exists");
                return;
            }
            Disposable disposable = this.f;
            if (disposable == null || disposable.isDisposed()) {
                this.b = false;
            }
            if (this.b) {
                C644940PBh.LIZ("KaraokeMidiViewModel", "initMidiRes skip, isInitMidiRes is true");
                return;
            }
            Yk1(this.f);
            this.b = true;
            try {
                Single map = Single.create(new SingleOnSubscribe() { // from class: X.0PRF
                    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
                    @Override // io.reactivex.SingleOnSubscribe
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void subscribe(io.reactivex.SingleEmitter<java.lang.Integer> r5) {
                        /*
                            r4 = this;
                            java.lang.String r0 = "emitter"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                            java.lang.String r3 = r1
                            if (r3 == 0) goto L39
                            com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel r2 = r2
                            java.lang.String r1 = r3
                            r2.getClass()
                            java.lang.String r0 = "midiPath"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            X.0PTD r0 = r2.a
                            X.0PCZ r0 = r0.LIZJ()
                            if (r0 == 0) goto L39
                            X.0PBJ r0 = r0.getMusicPlayer()
                            if (r0 == 0) goto L39
                            java.lang.Integer r0 = r0.LJ(r1, r3)
                            if (r0 == 0) goto L39
                            int r3 = r0.intValue()
                        L2d:
                            boolean r0 = r5.isDisposed()
                            if (r0 == 0) goto L3b
                            com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel r1 = r2
                            r0 = 0
                            r1.b = r0
                            return
                        L39:
                            r3 = -1
                            goto L2d
                        L3b:
                            if (r3 == 0) goto L6b
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "initMidiRes fail result "
                            r1.append(r0)
                            r1.append(r3)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "KaraokeMidiViewModel"
                            X.C644940PBh.LIZ(r0, r1)
                            java.lang.Exception r2 = new java.lang.Exception
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "init midi error: "
                            r1.append(r0)
                            r1.append(r3)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            r2.<init>(r0)
                            r5.tryOnError(r2)
                            return
                        L6b:
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                            r5.onSuccess(r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C0PRF.subscribe(io.reactivex.SingleEmitter):void");
                    }
                }).map(new AFunctionS448S0100000_15(new ALambdaS66S1000000_15(str, 4), 9));
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.f = map.compose(new C945080aal()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 416), 179), new AConsumerS102S0100000_15((Function1) new ALambdaS43S0100100_15(j, this, 12), 179));
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.com3.mid1.KaraokeMidiViewModel", "initMidiRes", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initMidiRes fail, exception: ");
                sb.append(e.getMessage());
                C644940PBh.LIZ("KaraokeMidiViewModel", StringBuilderCache.release(sb));
                C0PRG.LIZIZ.LJJIZ(j);
                this.b = false;
                return;
            }
        }
        C644940PBh.LIZ("KaraokeMidiViewModel", "initMidiRes fail, invalid parameters");
    }
}
