package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.C0PRG;
import X.C0PWP;
import X.C0PY2;
import X.C0PYK;
import X.C0PYL;
import X.C1631590sS2;
import X.C269880Ab9;
import X.C668970Q5s;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.lyricv2.KtvListenerLyricTimer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvListenerLyricPresenter extends KtvBaseLyricPresenter implements Observer<Long> {
    public Function1<? super Long, Unit> b;
    public boolean c;
    public boolean d;
    public long e;
    public Disposable f;
    public final long g;
    public final KtvListenerLyricTimer h;
    public final C0PY2 i;
    public boolean j;
    public long k;
    public final HashSet<Integer> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6698m;

    public final void LIZLLL() {
        this.l.clear();
        this.d = false;
        this.a.release();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        this.e = 0L;
        this.k = 0L;
        this.f6698m = true;
        KtvListenerLyricTimer ktvListenerLyricTimer = this.h;
        if (ktvListenerLyricTimer != null) {
            ktvListenerLyricTimer.LJ();
        }
    }

    public final void LJ() {
        Disposable disposable = this.f;
        if (disposable != null && !disposable.isDisposed()) {
            return;
        }
        ALogger.e("updateLyricProgress", "--start");
        this.f = C1631590sS2.LIZIZ(0L, 33L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 467), 196));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        KtvListenerLyricTimer ktvListenerLyricTimer = this.h;
        if (ktvListenerLyricTimer != null) {
            ktvListenerLyricTimer.LIZ(jLongValue);
        }
    }

    public final void LJFF(long j) {
        if (this.h != null) {
            return;
        }
        long j2 = this.k - j;
        if (j2 >= this.g) {
            C0PRG c0prg = C0PRG.LIZIZ;
            long jAbs = Math.abs(j2);
            c0prg.getClass();
            C0PRG.LJJIJLIJ(jAbs);
        }
        if (j < this.k && j2 < this.g) {
            return;
        }
        this.e = j;
        this.a.renderLyricsByPlayTime(j);
        this.k = j;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvBaseLyricPresenter
    public final void LIZ(C0PYK lyricsChangeEvent) {
        Intrinsics.checkNotNullParameter(lyricsChangeEvent, "lyricsChangeEvent");
        if (lyricsChangeEvent instanceof C0PYL) {
            this.f6698m = false;
            LIZIZ(3);
        }
        this.l.clear();
        super.LIZ(lyricsChangeEvent);
        this.d = !this.a.getCurrentLyrics().isEmpty();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listener-onLyricsChange,Lyrics added:");
        sb.append(this.d);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(KtvListenerLyricPresenter.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
    }

    public final void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCommand:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(KtvListenerLyricPresenter.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        KtvListenerLyricTimer ktvListenerLyricTimer = this.h;
        if (ktvListenerLyricTimer != null) {
            if (i != 4) {
                if (i != 5) {
                    if (i == 6) {
                        LIZLLL();
                        KtvListenerLyricTimer ktvListenerLyricTimer2 = this.h;
                        if (ktvListenerLyricTimer2 != null) {
                            ktvListenerLyricTimer2.LJ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.c = false;
                KtvListenerLyricTimer.LIZJ(ktvListenerLyricTimer);
                return;
            }
            this.c = true;
            KtvListenerLyricTimer.LIZIZ(ktvListenerLyricTimer);
            return;
        }
        if (i != 0) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            LIZLLL();
                            return;
                        }
                        return;
                    } else {
                        this.c = false;
                        LJ();
                        return;
                    }
                }
                this.c = true;
                Disposable disposable = this.f;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.f = null;
                return;
            }
            this.c = false;
            LJ();
            return;
        }
        if (this.c) {
            return;
        }
        LJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x004b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0022 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C0PV8 r13) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvListenerLyricPresenter.LIZJ(X.0PV8):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvListenerLyricPresenter(KtvSingAndListenerLyricViewV2 lyricView, Function1 function1) {
        super(lyricView);
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.b = function1;
        this.g = C668970Q5s.LJIJI();
        boolean zBooleanValue = ((Boolean) C668970Q5s.LLLZLZ.getValue(null, C668970Q5s.LIZ[217])).booleanValue();
        KtvContext.L1.getClass();
        C0PY2 c0py2 = C0PWP.LJI().f;
        this.i = c0py2;
        this.j = true;
        if (zBooleanValue) {
            KtvListenerLyricTimer ktvListenerLyricTimer = new KtvListenerLyricTimer();
            ktvListenerLyricTimer.LIZIZ = new ALambdaS488S0200000_15(lyricView, this, 84);
            this.h = ktvListenerLyricTimer;
        }
        c0py2.LJFF.observeForever(this);
        this.l = new HashSet<>();
        this.f6698m = true;
    }
}
