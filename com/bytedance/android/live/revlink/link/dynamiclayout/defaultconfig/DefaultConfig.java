package com.bytedance.android.live.revlink.link.dynamiclayout.defaultconfig;

import X.C170L;
import X.C17F6;
import X.C20956516sq;
import X.C20986716xi;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes39.dex */
public final class DefaultConfig {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$entrance$2(this));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$normalConfig$2(this));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$enlargeConfig$2(this));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new DefaultConfig$fullConfig$2(this));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$fullRecordConfig$2(this));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new DefaultConfig$fullRecordNormalConfig$2(this));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new DefaultConfig$pkConfig$2(this));
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(new DefaultConfig$pkGameConfig$2(this));
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$pkGameFullConfig$2(this));
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$pkAudience$2(this));
    public final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(new DefaultConfig$gameHorizontalConfig$2(this));
    public final Lazy LJIIJJI = LazyKt__LazyJVMKt.lazy(new DefaultConfig$gameLandscapeConfig$2(this));

    public final C17F6 LIZ() {
        return (C17F6) this.LIZIZ.getValue();
    }

    public static final List<C170L> LJ(int i, boolean z) {
        float f;
        if (C20956516sq.LIZ.LIZIZ() && z) {
            f = 8.5f;
        } else {
            f = 13.0f;
        }
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        c170l.LJIILJJIL(0.19f);
        c170l.LJIIL(0.5f);
        float f2 = f / 32.0f;
        c170l.LJIIIIZZ(f2);
        c170l.LJIIIZ(i);
        c170l.LJIJI();
        C170L c170l2 = new C170L();
        c170l2.LJIILIIL(0.5f);
        c170l2.LJIILJJIL(0.19f);
        c170l2.LJIIL(0.5f);
        c170l2.LJIIIIZZ(f2);
        c170l2.LJIIIZ(i + 1);
        c170l2.LJIJI();
        return CollectionsKt__CollectionsKt.listOf((Object[]) new C170L[]{c170l, c170l2});
    }

    public static final List<C170L> LIZIZ(int i, boolean z) {
        Number numberValueOf;
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        c170l.LJIILJJIL(0.0f);
        c170l.LJIIL(1.0f);
        c170l.LJIIIIZZ(1.0f);
        c170l.LJIIIZ(0);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange2 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeAllRoom;
        c170l.LJIJJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 7), TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 6)));
        c170l.LJIJ(MapsKt__MapsKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 6), TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 6)));
        ArrayList arrayList = new ArrayList();
        arrayList.add(c170l);
        if (z) {
            numberValueOf = Double.valueOf(0.09d);
        } else {
            numberValueOf = 0;
        }
        float fFloatValue = numberValueOf.floatValue();
        for (int i2 = 1; i2 < i; i2++) {
            C170L c170l2 = new C170L();
            c170l2.LJIILIIL(0.7222f);
            c170l2.LJIIL(0.25f);
            c170l2.LJIIIIZZ(0.2f);
            c170l2.LJIILJJIL(((float) ((1 - (i2 * c170l2.LIZ())) - 0.1d)) + fFloatValue);
            c170l2.LJIIIZ(i2);
            c170l2.LJIILL();
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange3 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
            c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange3.ordinal()), 7)));
            c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange3.ordinal()), 7)));
            arrayList.add(c170l2);
        }
        return arrayList;
    }

    public static List LIZJ(int i, int i2, boolean z) {
        Number numberValueOf;
        if ((i2 & 2) != 0) {
            z = false;
        }
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        c170l.LJIILJJIL(0.0f);
        c170l.LJIIL(1.0f);
        c170l.LJIIIIZZ(1.0f);
        c170l.LJIIIZ(0);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        c170l.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 7)));
        c170l.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 6)));
        c170l.LJIIJJI();
        ArrayList arrayList = new ArrayList();
        arrayList.add(c170l);
        if (z) {
            numberValueOf = Double.valueOf(0.09d);
        } else {
            numberValueOf = 0;
        }
        float fFloatValue = numberValueOf.floatValue();
        for (int i3 = 1; i3 < i; i3++) {
            C170L c170l2 = new C170L();
            c170l2.LJIILIIL(0.7222f);
            c170l2.LJIIL(0.25f);
            c170l2.LJIIIIZZ(0.2f);
            c170l2.LJIILJJIL(((float) ((1 - (i3 * c170l2.LIZ())) - 0.1d)) + fFloatValue);
            c170l2.LJIIIZ(i3);
            c170l2.LJIILL();
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange2 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
            c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 7)));
            c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 7)));
            arrayList.add(c170l2);
        }
        return arrayList;
    }

    public static List LIZLLL(int i, int i2, boolean z) {
        Number numberValueOf;
        double dDoubleValue;
        if ((i2 & 2) != 0) {
            z = false;
        }
        C170L c170l = new C170L();
        c170l.LJIILIIL(0.0f);
        c170l.LJIILJJIL(0.0f);
        c170l.LJIIL(1.0f);
        c170l.LJIIIIZZ(1.0f);
        c170l.LJIIIZ(0);
        IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
        c170l.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 7)));
        c170l.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange.ordinal()), 6)));
        c170l.LJIIJJI();
        ArrayList arrayList = new ArrayList();
        arrayList.add(c170l);
        if (z) {
            numberValueOf = Double.valueOf(0.09d);
        } else {
            numberValueOf = 0;
        }
        float fFloatValue = numberValueOf.floatValue();
        Pair<Integer, Integer> pairLIZLLL = C20986716xi.LIZLLL();
        if (pairLIZLLL != null && pairLIZLLL.getFirst().intValue() != 0 && pairLIZLLL.getSecond().intValue() != 0) {
            dDoubleValue = (((pairLIZLLL.getFirst().doubleValue() * 0.25d) * 13.0f) / 9) / pairLIZLLL.getSecond().doubleValue();
        } else {
            dDoubleValue = 0.2d;
        }
        for (int i3 = 1; i3 < i; i3++) {
            C170L c170l2 = new C170L();
            c170l2.LJIILIIL(0.7222f);
            c170l2.LJIIL(0.25f);
            c170l2.LJIIIIZZ((float) dDoubleValue);
            c170l2.LJIILJJIL(((float) ((1 - (i3 * c170l2.LIZ())) - 0.1d)) + fFloatValue);
            c170l2.LJIIIZ(i3);
            c170l2.LJIILL();
            IAnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange2 = IAnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
            c170l2.LJIJJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 7)));
            c170l2.LJIJ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Integer.valueOf(anchorLayoutRange2.ordinal()), 7)));
            arrayList.add(c170l2);
        }
        return arrayList;
    }
}
