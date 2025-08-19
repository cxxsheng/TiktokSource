package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.AbstractC1443570nYm;
import X.C0PVZ;
import X.C0PWA;
import X.C0PYK;
import X.C0PYN;
import X.C0PYO;
import X.C0PYP;
import X.C1631590sS2;
import X.C269880Ab9;
import X.C652880PcR;
import X.C668970Q5s;
import X.InterfaceC1162704Zy;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMvLyricPresenter extends KtvBaseLyricPresenter {
    public final C0PYP b;
    public final Function1<? super Long, Unit> c;
    public long d;
    public C0PYK e;
    public boolean f;
    public boolean g;
    public long h;
    public long i;
    public Disposable j;
    public final CompositeDisposable k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f6699m;
    public KtvListenerLyricTimer n;
    public Function1<? super Integer, Unit> o;
    public C0PYN p;
    public C0PVZ q;
    public C0PYK r;
    public final HashSet<Integer> s;

    public final void LIZIZ() {
        if (this.f6699m) {
            KtvListenerLyricTimer ktvListenerLyricTimer = new KtvListenerLyricTimer();
            ktvListenerLyricTimer.LJI = "KtvMvLyricPresenter";
            ktvListenerLyricTimer.LIZIZ = new ALambdaS488S0200000_15(this, ktvListenerLyricTimer, 85);
            this.n = ktvListenerLyricTimer;
        }
    }

    public final void LJ() {
        this.s.clear();
        this.g = false;
        this.a.release();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Function1<? super Integer, Unit> function1 = this.o;
        if (function1 != null) {
            function1.invoke(null);
        }
        this.j = null;
        this.h = 0L;
        KtvListenerLyricTimer ktvListenerLyricTimer = this.n;
        if (ktvListenerLyricTimer != null) {
            ktvListenerLyricTimer.LJ();
        }
        this.r = null;
        LJFF(null);
    }

    public final void LJI() {
        Disposable disposable = this.j;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C269880Ab9.LIZIZ());
        sb.append("-lyric-");
        sb.append("updateLyricProgress");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("--start");
        sb2.append(", invoke class :");
        sb2.append(KtvMvLyricPresenter.class.getSimpleName());
        ALogger.i(strRelease, StringBuilderCache.release(sb2));
        this.j = C1631590sS2.LIZIZ(0L, 33L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 473), 197));
    }

    public final void LJFF(C0PVZ c0pvz) {
        this.q = c0pvz;
        if (KtvSettingHelper.LJIJ()) {
            C0PYK c0pyk = this.e;
            if (c0pyk != null && c0pvz != null) {
                LIZJ(c0pyk);
                this.e = null;
            }
            this.a.updateCurrentState(c0pvz);
        }
    }

    public final void LJII(String str) {
        LyricsDisplayConfig displayConfig;
        if (str != null && str.length() != 0) {
            C0PYO c0pyo = this.a;
            if ((c0pyo instanceof C0PYO) && c0pyo != null && (displayConfig = c0pyo.getDisplayConfig()) != null) {
                displayConfig.LJI(str, "");
            }
            C0PYO c0pyo2 = this.a;
            if ((c0pyo2 instanceof C0PYO) && c0pyo2 != null) {
                c0pyo2.updateDynamicPaintColor();
            }
        }
    }

    public final void LJIIIIZZ(long j) {
        if (j - this.h < ((Number) KtvSettingHelper.LJIILL.getValue()).intValue()) {
            return;
        }
        long j2 = this.h;
        if (j < j2 && j2 - j < this.l) {
            return;
        }
        this.h = j;
        C0PYN c0pyn = this.p;
        if (c0pyn != null) {
            c0pyn.LIZ(j);
        }
        this.a.renderLyricsByPlayTime(j);
    }

    public final void LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCommand:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(KtvMvLyricPresenter.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        KtvListenerLyricTimer ktvListenerLyricTimer = this.n;
        if (ktvListenerLyricTimer != null) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        LJ();
                        KtvListenerLyricTimer ktvListenerLyricTimer2 = this.n;
                        if (ktvListenerLyricTimer2 != null) {
                            ktvListenerLyricTimer2.LJ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.f = false;
                KtvListenerLyricTimer.LIZJ(ktvListenerLyricTimer);
                return;
            }
            this.f = true;
            KtvListenerLyricTimer.LIZIZ(ktvListenerLyricTimer);
            return;
        }
        if (i != 0) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            LJ();
                            return;
                        }
                        return;
                    } else {
                        this.f = false;
                        LJI();
                        return;
                    }
                }
                this.f = true;
                Disposable disposable = this.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.j = null;
                return;
            }
            this.f = false;
            LJI();
            return;
        }
        if (this.f) {
            return;
        }
        LJI();
    }

    public final void LIZJ(C0PYK lyricsChangeEvent) {
        C0PWA c0pwa;
        C0PYK c0pyk;
        C0PYK c0pyk2;
        List<C652880PcR> listLIZ;
        Intrinsics.checkNotNullParameter(lyricsChangeEvent, "lyricsChangeEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNewLyricEventChange:添加歌词");
        sb.append(lyricsChangeEvent.LIZ);
        sb.append(",currentState:");
        sb.append(this.q);
        sb.append(" ;; ");
        sb.append(lyricsChangeEvent);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric-");
        sb2.append("mv_lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(KtvMvLyricPresenter.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        if (KtvSettingHelper.LJIJ() && this.q == null && (listLIZ = lyricsChangeEvent.LIZ()) != null && (!listLIZ.isEmpty())) {
            this.e = lyricsChangeEvent;
        }
        if (KtvSettingHelper.LJIJ() && (!this.a.getCurrentLyrics().isEmpty()) && (c0pyk2 = this.r) != null && c0pyk2.LIZIZ(lyricsChangeEvent)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(C269880Ab9.LIZIZ());
            sb4.append("-lyric-");
            sb4.append("mv_lyric");
            String strRelease3 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("onNewLyricEventChange: has add lyric");
            sb5.append(", invoke class :");
            sb5.append(KtvMvLyricPresenter.class.getSimpleName());
            ALogger.i(strRelease3, StringBuilderCache.release(sb5));
            return;
        }
        if (KtvSettingHelper.LJIJJLI() && this.q == null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(C269880Ab9.LIZIZ());
            sb6.append("-lyric-");
            sb6.append("mv_lyric");
            String strRelease4 = StringBuilderCache.release(sb6);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("onNewLyricEventChange: currentState is null");
            sb7.append(", invoke class :");
            sb7.append(KtvMvLyricPresenter.class.getSimpleName());
            ALogger.i(strRelease4, StringBuilderCache.release(sb7));
            return;
        }
        C0PVZ c0pvz = this.q;
        if (c0pvz instanceof C0PWA) {
            c0pwa = (C0PWA) c0pvz;
            if (c0pwa != null) {
                long jLJIILIIL = c0pwa.LIZIZ.getMusic().LJIILIIL();
                if (jLJIILIIL > 0 && jLJIILIIL != lyricsChangeEvent.LIZ) {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("mid no match, cur:");
                    sb8.append(jLJIILIIL);
                    sb8.append(",parse result is :lyricsChangeEvent.mId");
                    String strRelease5 = StringBuilderCache.release(sb8);
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(C269880Ab9.LIZIZ());
                    sb9.append("-lyric-");
                    sb9.append("mv_lyric");
                    String strRelease6 = StringBuilderCache.release(sb9);
                    StringBuilder sb10 = StringBuilderCache.get();
                    sb10.append(strRelease5);
                    sb10.append(", invoke class :");
                    sb10.append(KtvMvLyricPresenter.class.getSimpleName());
                    ALogger.i(strRelease6, StringBuilderCache.release(sb10));
                    return;
                }
            }
        } else {
            c0pwa = null;
        }
        if (KtvSettingHelper.LJIJ() && (c0pyk = this.r) != null && c0pyk.LIZIZ(lyricsChangeEvent)) {
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append(C269880Ab9.LIZIZ());
            sb11.append("-lyric-");
            sb11.append("mv_lyric");
            String strRelease7 = StringBuilderCache.release(sb11);
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("onNewLyricEventChange:  isSameParseSucceedEvent");
            sb12.append(", invoke class :");
            sb12.append(KtvMvLyricPresenter.class.getSimpleName());
            ALogger.i(strRelease7, StringBuilderCache.release(sb12));
            return;
        }
        this.r = lyricsChangeEvent;
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new ALambdaS289S0300000_15(lyricsChangeEvent, this, c0pwa, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvMvLyricPresenter(C0PYO lyricView, C0PYP c0pyp, Function1<? super Long, Unit> function1) {
        InterfaceC1162704Zy<MidiSkinDressInfo> interfaceC1162704ZyXl1;
        Observable<AbstractC1443570nYm<MidiSkinDressInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        super(lyricView);
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.b = c0pyp;
        this.c = function1;
        this.d = -1L;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.k = compositeDisposable;
        this.l = C668970Q5s.LJIJI();
        this.f6699m = ((Boolean) C668970Q5s.LLLZLZ.getValue(null, C668970Q5s.LIZ[217])).booleanValue();
        ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(this, 470);
        LyricsDisplayConfig displayConfig = lyricView.getDisplayConfig();
        if (displayConfig != null) {
            aLambdaS899S0100000_15.invoke(displayConfig);
            lyricView.onConfigComplete();
        }
        KtvContext ktvContextLIZ = c0pyp.LIZ();
        if (ktvContextLIZ != null && (interfaceC1162704ZyXl1 = ktvContextLIZ.xl1()) != null && (observableOnValueChanged = interfaceC1162704ZyXl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 468), 197))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
        }
        this.s = new HashSet<>();
    }
}
