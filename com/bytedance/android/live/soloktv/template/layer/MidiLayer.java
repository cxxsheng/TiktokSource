package com.bytedance.android.live.soloktv.template.layer;

import X.AbstractC660370PoW;
import X.C1H1H;
import X.C2376241HtL;
import X.C269880Ab9;
import X.C649630PTi;
import X.C653470PdO;
import X.C653630Pde;
import X.C653890Pe4;
import X.C653900Pe5;
import X.C653970PeC;
import X.C653980PeD;
import X.C656280Phv;
import X.C656340Pi1;
import X.C660270PoM;
import X.C660360PoV;
import X.C660940PpR;
import X.C660950PpS;
import X.C661000PpX;
import X.C661070Ppe;
import X.C661150Ppm;
import X.C662110PrK;
import X.C668970Q5s;
import X.InterfaceC656350Pi2;
import Y.AFunctionS448S0100000_15;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.soloktv.template.midi.MidiLineRender;
import com.bytedance.android.live.soloktv.template.midi.MidiScoreTextRender;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiLayer extends AbstractC660370PoW<C661150Ppm> implements InterfaceC656350Pi2 {
    public final float b;
    public final float c;
    public final float d;
    public List<C653970PeC> e;
    public final float f;
    public int g;
    public int h;
    public float i;
    public List<C653970PeC> j;
    public List<C653630Pde> k;
    public SegmentSelectResult l;

    /* renamed from: m, reason: collision with root package name */
    public int f6194m;
    public final C660950PpS n;
    public C660360PoV o;
    public final RectF p;
    public final C660940PpR q;
    public final C660940PpR r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public int f6195t;
    public int u;
    public final C649630PTi v;
    public C662110PrK w;
    public MidiLineRender x;
    public MidiScoreTextRender y;
    public boolean z;

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    @Override // X.AbstractC660370PoW
    public final void LIZLLL() {
        LJII();
    }

    @Override // X.AbstractC660370PoW
    public final void LJ() {
        LJII();
    }

    public final void LJII() {
        int iMax;
        this.e = new ArrayList();
        List<C653970PeC> list = this.j;
        if (list != null) {
            for (C653970PeC c653970PeC : list) {
                List<C653970PeC> list2 = this.e;
                if (list2 != null) {
                    ((ArrayList) list2).add(new C653970PeC(c653970PeC.LIZ, c653970PeC.LIZIZ, null));
                }
            }
        }
        List<C653970PeC> list3 = this.j;
        int iMin = 100;
        if (list3 != null) {
            iMax = 0;
            for (C653970PeC c653970PeC2 : list3) {
                iMin = Math.min(iMin, c653970PeC2.LIZIZ);
                iMax = Math.max(iMax, c653970PeC2.LIZIZ);
            }
        } else {
            iMax = 0;
        }
        Pair pair = TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(iMax));
        this.u = ((Number) pair.getFirst()).intValue();
        this.f6195t = ((Number) pair.getSecond()).intValue();
        C660950PpS c660950PpS = this.n;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        c660950PpS.LIZIZ = iIntValue;
        c660950PpS.LIZ = iIntValue2;
        c660950PpS.LIZJ = c660950PpS.LIZLLL / (iIntValue2 - iIntValue);
        this.g = -1;
        this.h = 0;
        this.i = 0.0f;
        this.f6194m = 0;
        C662110PrK c662110PrK = this.w;
        if (c662110PrK != null) {
            c662110PrK.LJJII();
        }
        MidiLineRender midiLineRender = this.x;
        if (midiLineRender != null) {
            midiLineRender.LJIIJ();
        }
        MidiScoreTextRender midiScoreTextRender = this.y;
        if (midiScoreTextRender != null) {
            midiScoreTextRender.LJII();
        }
        this.v.LIZ();
    }

    @Override // X.AbstractC660370PoW
    public final void LIZJ(long j) {
        LJII();
        long j2 = 0;
        long progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0L, j, 30L);
        if (0 > progressionLastElement) {
            return;
        }
        while (true) {
            LJI(j2);
            if (j2 != progressionLastElement) {
                j2 += 30;
            } else {
                return;
            }
        }
    }

    @Override // X.AbstractC660370PoW
    public final void LJFF(IPlayer.PlayerStatus playerStatus) {
        if (playerStatus != null) {
            int i = C660270PoM.LIZ[playerStatus.ordinal()];
            if (i != 1 && i != 2) {
                return;
            }
            LJII();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MidiLayer(C661150Ppm model) {
        super(model);
        Intrinsics.checkNotNullParameter(model, "model");
        this.b = 0.2f;
        this.c = 0.261f;
        this.d = 2.5f;
        this.f = C668970Q5s.LJJIII();
        this.g = -1;
        this.n = new C660950PpS();
        this.p = new RectF();
        C660940PpR c660940PpR = new C660940PpR();
        c660940PpR.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000");
        this.q = c660940PpR;
        C660940PpR c660940PpR2 = new C660940PpR();
        c660940PpR2.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#64FFFFFF");
        c660940PpR2.LIZ = 2.5f;
        this.r = c660940PpR2;
        this.f6195t = 90;
        this.u = 58;
        this.v = new C649630PTi();
        LJII();
    }

    @Override // X.InterfaceC661080Ppf
    public final void LIZ(C660360PoV context) {
        List<C653970PeC> list;
        CopyOnWriteArrayList<C653630Pde> copyOnWriteArrayListLIZIZ;
        C653900Pe5 c653900Pe5;
        C653890Pe4 c653890Pe4LIZIZ;
        C653900Pe5 c653900Pe52;
        C653890Pe4 c653890Pe4LIZIZ2;
        C653470PdO c653470PdOLJFF;
        C653890Pe4 c653890Pe4LIZIZ3;
        C653470PdO c653470PdOLJFF2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = context;
        C653900Pe5 c653900Pe53 = context.LIZIZ;
        SegmentSelectResult segmentSelectResultLJII = null;
        if (c653900Pe53 != null && (c653890Pe4LIZIZ3 = c653900Pe53.LIZIZ()) != null && (c653470PdOLJFF2 = c653890Pe4LIZIZ3.LJFF()) != null) {
            list = c653470PdOLJFF2.LIZIZ;
        } else {
            list = null;
        }
        this.j = list;
        C660360PoV c660360PoV = this.o;
        if (c660360PoV != null && (c653900Pe52 = c660360PoV.LIZIZ) != null && (c653890Pe4LIZIZ2 = c653900Pe52.LIZIZ()) != null && (c653470PdOLJFF = c653890Pe4LIZIZ2.LJFF()) != null) {
            copyOnWriteArrayListLIZIZ = c653470PdOLJFF.LIZIZ();
        } else {
            copyOnWriteArrayListLIZIZ = null;
        }
        this.k = copyOnWriteArrayListLIZIZ;
        LJII();
        C660360PoV c660360PoV2 = this.o;
        if (c660360PoV2 != null && (c653900Pe5 = c660360PoV2.LIZIZ) != null && (c653890Pe4LIZIZ = c653900Pe5.LIZIZ()) != null) {
            segmentSelectResultLJII = c653890Pe4LIZIZ.LJII();
        }
        this.l = segmentSelectResultLJII;
        List<C653970PeC> list2 = this.e;
        boolean z = true;
        if (list2 != null && !((ArrayList) list2).isEmpty()) {
            z = false;
        }
        this.z = z;
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> list = this.e;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.e).filter(new C661000PpX(AFLambdaS365S0000000_12.get$arr$(30))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(31), 7)).filter(new C661000PpX(new ALambdaS20S0000100_15(j, 4)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegment midiData is null");
        sb.append(", invoke class :");
        sb.append(MidiLayer.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    public final C656340Pi1 LJI(long j) {
        C653630Pde c653630Pde;
        long jLIZIZ;
        double dLJ;
        double dLIZJ;
        double dLIZLLL;
        boolean z;
        List<C653630Pde> list = this.k;
        int iLIZ = -1;
        int iLIZIZ = 0;
        if (list == null) {
            c653630Pde = null;
        } else {
            Iterator<C653630Pde> it = list.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    C653630Pde next = it.next();
                    if (next.LIZIZ() > j && next.LIZIZ() - j <= 30) {
                        int i2 = i - 1;
                        if (i2 >= 0) {
                            c653630Pde = (C653630Pde) CollectionsKt___CollectionsKt.getOrNull(list, i2);
                            long jLIZIZ2 = 0;
                            if (c653630Pde != null) {
                                jLIZIZ = c653630Pde.LIZIZ();
                            } else {
                                jLIZIZ = 0;
                            }
                            C653630Pde c653630Pde2 = (C653630Pde) CollectionsKt___CollectionsKt.getOrNull(list, i);
                            if (c653630Pde2 != null) {
                                jLIZIZ2 = c653630Pde2.LIZIZ();
                            }
                            if (j >= (jLIZIZ2 - jLIZIZ) / 2) {
                                c653630Pde = c653630Pde2;
                            }
                        }
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            c653630Pde = (C653630Pde) CollectionsKt___CollectionsKt.getOrNull(list, i);
        }
        double d = -1.0d;
        if (c653630Pde != null) {
            dLJ = c653630Pde.LJ();
        } else {
            dLJ = -1.0d;
        }
        float f = (float) dLJ;
        if (c653630Pde != null) {
            dLIZJ = c653630Pde.LIZJ();
        } else {
            dLIZJ = -1.0d;
        }
        float f2 = (float) dLIZJ;
        if (c653630Pde != null) {
            dLIZLLL = c653630Pde.LIZLLL();
        } else {
            dLIZLLL = -1.0d;
        }
        int i3 = (int) dLIZLLL;
        if (c653630Pde != null) {
            d = c653630Pde.LIZ;
        }
        float f3 = ((float) d) * this.f;
        float f4 = 100.0f;
        if (f3 > 100.0f) {
            f3 = 100.0f;
        }
        if (C668970Q5s.LJJ()) {
            f3 = 90.0f;
            f = f2;
        }
        if (i3 > this.g) {
            z = true;
            int i4 = this.h + 1;
            this.h = i4;
            int i5 = this.f6194m + ((int) f3);
            this.f6194m = i5;
            float f5 = i5 / i4;
            if (f5 <= 100.0f) {
                f4 = f5;
            }
            this.i = f4;
            this.g = i3;
            iLIZIZ = this.v.LIZIZ(f3, i3, null);
        } else {
            z = false;
        }
        float f6 = this.i;
        if (i3 >= 0 && z) {
            iLIZ = C656280Phv.LIZ(f3, null);
        }
        return new C656340Pi1(f, f2, f3, f6, i3, Integer.valueOf(iLIZ), iLIZIZ, false, 128);
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> list = this.e;
        if (list != null && !((ArrayList) list).isEmpty()) {
            return Observable.just(this.e).filter(new C661000PpX(AFLambdaS365S0000000_12.get$arr$(32))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(33), 7)).filter(new C661000PpX(new ALambdaS1S0000200_15(j2, j, 1))).toList();
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegments midiData is null");
        sb.append(", invoke class :");
        sb.append(MidiLayer.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> list = this.e;
        if (list != null && !((ArrayList) list).isEmpty()) {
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
            sb.append(MidiLayer.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        List<C653970PeC> list2 = this.e;
        if (list2 != null) {
            arrayList = new ArrayList();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C653980PeD c653980PeD = ((C653970PeC) next).LIZ;
                if (c653980PeD.LIZ < j2 && c653980PeD.LIZIZ > j) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC661080Ppf
    public final void LIZIZ(C661070Ppe subLayerCanvas, long j) {
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
        if (this.z) {
            return;
        }
        try {
            C2376241HtL c2376241HtL = C2376241HtL.LIZLLL.get();
            if (c2376241HtL != null) {
                c2376241HtL.LIZ(1000000 * j);
            }
            if (this.p.isEmpty()) {
                float f = subLayerCanvas.LIZJ;
                this.p.set(0.0f, this.b * f, subLayerCanvas.LIZIZ, f);
                this.s = this.c * subLayerCanvas.LIZIZ;
                C660950PpS c660950PpS = this.n;
                int i = this.u;
                int i2 = this.f6195t;
                c660950PpS.LIZIZ = i;
                c660950PpS.LIZ = i2;
                c660950PpS.LIZJ = c660950PpS.LIZLLL / (i2 - i);
                RectF rectF = this.p;
                c660950PpS.LJ = rectF;
                if (rectF != null) {
                    float fHeight = rectF.height();
                    float f2 = 15;
                    float f3 = (fHeight - f2) - f2;
                    c660950PpS.LIZLLL = f3;
                    c660950PpS.LIZJ = f3 / (c660950PpS.LIZ - c660950PpS.LIZIZ);
                }
            }
            subLayerCanvas.LIZ.LJI(this.p, this.q);
            C1H1H c1h1h = subLayerCanvas.LIZ;
            RectF rectF2 = this.p;
            float f4 = rectF2.left;
            float f5 = (this.d / 2.0f) + rectF2.top;
            c1h1h.LJFF(f4, f5, rectF2.right, f5, this.r);
            C1H1H c1h1h2 = subLayerCanvas.LIZ;
            RectF rectF3 = this.p;
            float f6 = rectF3.left;
            float f7 = rectF3.bottom - (this.d / 2.0f);
            c1h1h2.LJFF(f6, f7, rectF3.right, f7, this.r);
            if (this.x == null) {
                MidiLineRender midiLineRender = new MidiLineRender(this.n);
                this.x = midiLineRender;
                midiLineRender.LIZIZ(this);
            }
            if (this.w == null) {
                this.w = new C662110PrK(this.p, this.s, this.n);
            }
            if (this.y == null) {
                this.y = new MidiScoreTextRender(this.p);
            }
            C660360PoV c660360PoV = this.o;
            if (c660360PoV != null) {
                MidiLineRender midiLineRender2 = this.x;
                if (midiLineRender2 != null) {
                    midiLineRender2.LIZ(c660360PoV);
                }
                C662110PrK c662110PrK = this.w;
                if (c662110PrK != null) {
                    c662110PrK.LIZ(c660360PoV);
                }
                MidiScoreTextRender midiScoreTextRender = this.y;
                if (midiScoreTextRender != null) {
                    midiScoreTextRender.LIZ(c660360PoV);
                }
            }
            SegmentSelectResult segmentSelectResult = this.l;
            if (segmentSelectResult == null) {
                jLIZLLL = j;
            } else {
                jLIZLLL = segmentSelectResult.LIZLLL() + j;
            }
            C656340Pi1 c656340Pi1LJI = LJI(jLIZLLL);
            C662110PrK c662110PrK2 = this.w;
            if (c662110PrK2 != null) {
                c662110PrK2.LJJIJLIJ(c656340Pi1LJI);
            }
            MidiLineRender midiLineRender3 = this.x;
            if (midiLineRender3 != null) {
                midiLineRender3.LJIIL(c656340Pi1LJI);
            }
            MidiScoreTextRender midiScoreTextRender2 = this.y;
            if (midiScoreTextRender2 != null) {
                midiScoreTextRender2.LJIIIZ(c656340Pi1LJI);
            }
            MidiLineRender midiLineRender4 = this.x;
            if (midiLineRender4 != null) {
                midiLineRender4.LJIILIIL(jLIZLLL);
            }
            C661150Ppm c661150Ppm = (C661150Ppm) this.a;
            if (c661150Ppm != null) {
                MidiLineRender midiLineRender5 = this.x;
                if (midiLineRender5 != null) {
                    midiLineRender5.LJFF(subLayerCanvas, c661150Ppm, j);
                }
                C662110PrK c662110PrK3 = this.w;
                if (c662110PrK3 != null) {
                    c662110PrK3.LJI(subLayerCanvas, c661150Ppm, j);
                }
                MidiScoreTextRender midiScoreTextRender3 = this.y;
                if (midiScoreTextRender3 != null) {
                    midiScoreTextRender3.LIZIZ(subLayerCanvas, c661150Ppm, j);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.tem.lay1.mid8", "dra", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
