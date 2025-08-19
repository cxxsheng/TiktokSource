package com.bytedance.android.live.soloktv.timeline.resource.midi.v2;

import X.C1621630sBy;
import X.C653980PeD;
import X.C656340Pi1;
import X.C660920PpP;
import X.C661130Ppk;
import X.InterfaceC656350Pi2;
import android.graphics.Paint;
import android.graphics.Path;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiResourceLinesLayerV2 {
    public final C660920PpP LIZ;
    public C656340Pi1 LIZIZ;
    public long LIZJ;
    public InterfaceC656350Pi2 LIZLLL;
    public int LJ;
    public final Lazy LJFF;
    public final Map<Path, Paint> LJI;
    public Disposable LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final C661130Ppk LJIIJ;
    public float LJIIJJI;
    public final Lazy LJIIL;

    public MidiResourceLinesLayerV2(C660920PpP helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.LIZ = helper;
        this.LJFF = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(115));
        this.LJI = new LinkedHashMap();
        int iLIZJ = C1621630sBy.LIZJ(7.0f);
        this.LJIIIIZZ = 1180L;
        this.LJIIIZ = 5900L;
        this.LJIIJ = new C661130Ppk();
        int iLJJI = C1621630sBy.LJJI();
        this.LJIIIIZZ = 1170L;
        this.LJIIIZ = 4800L;
        float f = iLJJI / 4800;
        this.LJIIJJI = f;
        this.LJ = (int) (iLIZJ / f);
        this.LJIIL = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS300S0000000_4.get$arr$(37));
    }

    public final void LIZ(C653980PeD c653980PeD, long j) {
        boolean z;
        int iLongValue;
        C661130Ppk c661130Ppk = this.LJIIJ;
        int iLongValue2 = 0;
        if (Long.valueOf(c653980PeD.LIZ - j).longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iLongValue = (int) (r3.longValue() * this.LJIIJJI);
        } else {
            iLongValue = 0;
        }
        c661130Ppk.LIZ = iLongValue;
        C661130Ppk c661130Ppk2 = this.LJIIJ;
        if (Long.valueOf(c653980PeD.LIZIZ - j).longValue() > 0) {
            iLongValue2 = (int) (r3.longValue() * this.LJIIJJI);
        }
        c661130Ppk2.LIZIZ = iLongValue2;
    }
}
