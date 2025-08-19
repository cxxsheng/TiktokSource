package com.bytedance.android.live.livelink.guestlink;

import X.AbstractC299860BiP;
import X.C299110BhC;
import X.C299350Bha;
import X.C299410Bhg;
import X.C299720BiB;
import X.InterfaceC299630Bi2;
import X.InterfaceC299640Bi3;
import X.InterfaceC299850BiO;
import X.InterfaceC299870BiQ;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestLinkService extends AbstractC299860BiP {
    public final boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final AtomicBoolean LJIIIIZZ;

    @Override // X.InterfaceC299080Bh9
    public final InterfaceC299630Bi2 LIZ() {
        return (InterfaceC299630Bi2) this.LJFF.getValue();
    }

    @Override // X.InterfaceC299080Bh9
    public final boolean LJIIIIZZ() {
        LJIIIZ();
        return LJIILL().LJIIIIZZ();
    }

    @Override // X.InterfaceC299080Bh9
    public final InterfaceC299640Bi3 LJIIJ() {
        return (InterfaceC299640Bi3) this.LIZJ.getValue();
    }

    public final InterfaceC299850BiO LJIILL() {
        return (InterfaceC299850BiO) this.LJII.getValue();
    }

    @Override // X.InterfaceC299080Bh9
    public final C299410Bhg LJIJJLI() {
        return LJIILL().LJIJJLI();
    }

    @Override // X.C0CA5
    public final void LIZIZ() {
        ALogger.i("GuestLinkService", "attach");
        LJII((InterfaceC299870BiQ) this.LIZJ.getValue());
        LJII((InterfaceC299870BiQ) this.LJ.getValue());
        LJII((InterfaceC299870BiQ) this.LIZLLL.getValue());
        LJII(LJIILL());
        LJII((InterfaceC299870BiQ) this.LJFF.getValue());
    }

    public final void LJIIIZ() {
        if (!this.LJIIIIZZ.get()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke init() first ");
            sb.append(Log.getStackTraceString(new Throwable()));
            LinkMonitor.LIZ("GuestLinkService", "GuestLinkService is not Init", StringBuilderCache.release(sb), null, null, false, 120);
        }
    }

    @Override // X.C0CA5
    public final void detach() {
        ALogger.i("GuestLinkService", "detach");
        Iterator<InterfaceC299870BiQ> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC299870BiQ next = it.next();
            Intrinsics.checkNotNull(next);
            next.detach();
        }
        this.LIZ.clear();
        this.LJIIIIZZ.set(false);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LIZJ(C299350Bha listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIILL().LIZJ(listener);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJIILIIL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LJIIIZ();
        LJIILL().LJIILIIL(source);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJ(int i, C299110BhC c299110BhC) {
        LJIILL().LJ(i, c299110BhC);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LIZLLL(C299350Bha listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIIIZ();
        LJIILL().LIZLLL(listener, z);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJIILJJIL(long j, String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LJIIIIZZ.set(true);
        LJIILL().LJIIZILJ(new C299720BiB(anchorId));
    }

    public GuestLinkService(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = z;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(161));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(164));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(163));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS531S0200000_6(context, this, 22));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(162));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS531S0200000_6(context, this, 23));
        this.LJIIIIZZ = new AtomicBoolean(false);
    }

    @Override // X.InterfaceC299080Bh9
    public final void enterChannel(long j, long j2, long j3, long j4) {
        LJIIIZ();
        LJIILL().enterChannel(j, j2, j3, j4);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJIIJJI(long j, long j2, String source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        LJIIIZ();
        LJIILL().LJIIJJI(j, j2, source, z);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJIIL(long j, long j2, String source, String requestSource) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        LJIILL().LJIIL(j, j2, source, requestSource);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJI(long j, long j2, String source, String requestSource, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(requestSource, "requestSource");
        LJIIIZ();
        LJIILL().LJI(j, j2, source, requestSource, z);
    }

    @Override // X.InterfaceC299080Bh9
    public final void LJFF(long j, long j2, int i, int i2, String rtcExtInfo, String str, long j3, boolean z) {
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        LJIIIZ();
        LJIILL().LJFF(j, j2, i, i2, rtcExtInfo, str, j3, z);
    }
}
