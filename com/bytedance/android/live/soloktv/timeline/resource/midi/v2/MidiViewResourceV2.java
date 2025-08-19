package com.bytedance.android.live.soloktv.timeline.resource.midi.v2;

import X.C1621630sBy;
import X.C269880Ab9;
import X.C649630PTi;
import X.C653630Pde;
import X.C653970PeC;
import X.C653980PeD;
import X.C656280Phv;
import X.C656340Pi1;
import X.C660810PpE;
import X.C660820PpF;
import X.C660830PpG;
import X.C660920PpP;
import X.C661010PpY;
import X.C661130Ppk;
import X.C662020PrB;
import X.C668970Q5s;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import Y.AFunctionS448S0100000_15;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.soloktv.view.SegmentSelectResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytedance.ies.videoclip.api.resource.IResource;
import com.ss.bytedance.ies.videoclip.api.resource.ResourceBitmap;
import com.ss.bytedance.ies.videoclip.base.CGSize;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS0S0100506_15;
import kotlin.jvm.internal.ALambdaS1S0000200_15;
import kotlin.jvm.internal.ALambdaS20S0000100_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiViewResourceV2 implements IResource, InterfaceC656350Pi2 {
    public final List<C653970PeC> a;
    public final List<C653630Pde> b;
    public final float c;
    public final CGSize d;
    public final SegmentSelectResult e;
    public List<C653970PeC> f;
    public final float g;
    public int h;
    public final boolean i;
    public final C660920PpP j;
    public final C660830PpG k;
    public final MidiResourceLinesLayerV2 l;

    /* renamed from: m, reason: collision with root package name */
    public final MidiResourceToneLayerV2 f6196m;
    public final C649630PTi n;
    public final C660810PpE o;
    public boolean p;
    public Bitmap q;
    public int r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public final String f6197t;
    public int u;

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> dD0(long j, long j2) {
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final C653970PeC vL0(long j) {
        return null;
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final CMTimeRange getSourceTimeRange() {
        return IResource.DefaultImpls.getSourceTimeRange(this);
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final IResource clone() {
        return new MidiViewResourceV2(this.a, this.b, this.c, this.d, this.e);
    }

    public final void LIZJ() {
        int iMax;
        Disposable disposable;
        Disposable disposable2;
        this.f = new ArrayList();
        List<C653970PeC> list = this.a;
        if (list != null) {
            for (C653970PeC c653970PeC : list) {
                List<C653970PeC> list2 = this.f;
                if (list2 != null) {
                    ((ArrayList) list2).add(new C653970PeC(c653970PeC.LIZ, c653970PeC.LIZIZ, null));
                }
            }
        }
        List<C653970PeC> list3 = this.a;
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
        C660920PpP c660920PpP = this.j;
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        c660920PpP.LIZIZ = iIntValue;
        c660920PpP.LIZ = iIntValue2;
        c660920PpP.LIZJ = C660820PpF.LJ / (iIntValue2 - iIntValue);
        this.h = -1;
        this.r = 0;
        this.s = 0.0f;
        this.u = 0;
        MidiResourceLinesLayerV2 midiResourceLinesLayerV2 = this.l;
        midiResourceLinesLayerV2.LIZIZ = null;
        midiResourceLinesLayerV2.LIZJ = 0L;
        ((Path) midiResourceLinesLayerV2.LJFF.getValue()).reset();
        ((LinkedHashMap) midiResourceLinesLayerV2.LJI).clear();
        Disposable disposable3 = midiResourceLinesLayerV2.LJII;
        if (disposable3 != null) {
            disposable3.dispose();
        }
        MidiResourceToneLayerV2 midiResourceToneLayerV2 = this.f6196m;
        midiResourceToneLayerV2.LIZJ = null;
        midiResourceToneLayerV2.LJIILL = 0;
        midiResourceToneLayerV2.LJIILLIIL = 0;
        midiResourceToneLayerV2.LJIIZILJ = 0;
        midiResourceToneLayerV2.LJJLIIJ = -1;
        midiResourceToneLayerV2.LJJLIL = 0L;
        Disposable disposable4 = midiResourceToneLayerV2.LJLJL;
        if (disposable4 != null) {
            disposable4.dispose();
        }
        Iterator<C662020PrB> it = midiResourceToneLayerV2.LJLJJL.iterator();
        while (it.hasNext()) {
            Disposable disposable5 = it.next().LIZ;
            if (disposable5 != null) {
                disposable5.dispose();
            }
        }
        midiResourceToneLayerV2.LJLJJL.clear();
        Disposable disposable6 = midiResourceToneLayerV2.LJJIZ;
        if (disposable6 != null && !disposable6.isDisposed() && (disposable2 = midiResourceToneLayerV2.LJJIZ) != null) {
            disposable2.dispose();
        }
        Disposable disposable7 = midiResourceToneLayerV2.LJJIL;
        if (disposable7 != null && !disposable7.isDisposed() && (disposable = midiResourceToneLayerV2.LJJIL) != null) {
            disposable.dispose();
        }
        midiResourceToneLayerV2.LJJIJIL = 0.0f;
        this.k.getClass();
        this.n.LIZ();
        C660810PpE c660810PpE = this.o;
        c660810PpE.LIZLLL = -1.0f;
        c660810PpE.LIZJ = -1;
        c660810PpE.LJIILIIL = 1.0f;
        c660810PpE.LJIILJJIL = "评分";
        c660810PpE.LJIIL = c660810PpE.LJIIJ;
    }

    @Override // X.InterfaceC656350Pi2
    public final Observable<C653970PeC> bQ(long j) {
        List<C653970PeC> list = this.f;
        if (list != null && !list.isEmpty()) {
            Observable<C653970PeC> observableFilter = Observable.just(this.f).filter(new C661010PpY(AFLambdaS365S0000000_12.get$arr$(34))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(35), 8)).filter(new C661010PpY(new ALambdaS20S0000100_15(j, 5)));
            Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
            return observableFilter;
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegment midiData is null");
        sb.append(", invoke class :");
        sb.append(MidiViewResourceV2.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        Observable<C653970PeC> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    public final C656340Pi1 LIZIZ(long j) {
        C653630Pde c653630Pde;
        long jLIZIZ;
        double dLJ;
        double dLIZJ;
        double dLIZLLL;
        boolean z;
        List<C653630Pde> list = this.b;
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
        float f3 = ((float) d) * this.g;
        float f4 = 100.0f;
        if (f3 > 100.0f) {
            f3 = 100.0f;
        }
        if (C668970Q5s.LJJ()) {
            f3 = 90.0f;
            f = f2;
        }
        if (i3 > this.h) {
            z = true;
            int i4 = this.r + 1;
            this.r = i4;
            int i5 = this.u + ((int) f3);
            this.u = i5;
            float f5 = i5 / i4;
            if (f5 <= 100.0f) {
                f4 = f5;
            }
            this.s = f4;
            this.h = i3;
            iLIZIZ = this.n.LIZIZ(f3, i3, null);
        } else {
            z = false;
        }
        float f6 = this.s;
        if (i3 >= 0 && z) {
            iLIZ = C656280Phv.LIZ(f3, null);
        }
        return new C656340Pi1(f, f2, f3, f6, i3, Integer.valueOf(iLIZ), iLIZIZ, false, 128);
    }

    @Override // X.InterfaceC656350Pi2
    public final Single<List<C653970PeC>> BW(long j, long j2) {
        List<C653970PeC> list = this.f;
        if (list != null && !((ArrayList) list).isEmpty()) {
            return Observable.just(this.f).filter(new C661010PpY(AFLambdaS365S0000000_12.get$arr$(36))).flatMap(new AFunctionS448S0100000_15(AFLambdaS365S0000000_12.get$arr$(37), 8)).filter(new C661010PpY(new ALambdaS1S0000200_15(j2, j, 2))).toList();
        }
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("findMidiSegments midiData is null");
        sb.append(", invoke class :");
        sb.append(MidiViewResourceV2.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        return null;
    }

    @Override // X.InterfaceC656350Pi2
    public final List<C653970PeC> e81(long j, long j2) {
        boolean z;
        List<C653970PeC> list = this.f;
        if (list != null && !list.isEmpty()) {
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
            sb.append(MidiViewResourceV2.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        List<C653970PeC> list2 = this.f;
        if (list2 != null) {
            arrayList = new ArrayList();
            for (C653970PeC c653970PeC : list2) {
                C653980PeD c653980PeD = c653970PeC.LIZ;
                if (c653980PeD.LIZ < j2 && c653980PeD.LIZIZ > j) {
                    arrayList.add(c653970PeC);
                }
            }
        }
        return arrayList;
    }

    @Override // com.ss.bytedance.ies.videoclip.api.resource.IResource
    public final ResourceBitmap imageAtTime(CMTime cMTime, CGSize cGSize) {
        boolean z;
        float timeSeconds;
        if (cMTime == null) {
            String str = this.f6197t;
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" :");
            sb.append("imageAtTime time null");
            sb.append(", invoke class :");
            sb.append(MidiViewResourceV2.class.getSimpleName());
            ALogger.e(strLIZIZ, StringBuilderCache.release(sb));
            return null;
        }
        if (cGSize == null) {
            String str2 = this.f6197t;
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append(" :");
            sb2.append("imageAtTime render size null");
            sb2.append(", invoke class :");
            sb2.append(MidiViewResourceV2.class.getSimpleName());
            ALogger.e(strLIZIZ2, StringBuilderCache.release(sb2));
            return null;
        }
        try {
            if (this.q == null) {
                CGSize cGSize2 = this.d;
                this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap((int) cGSize2.width, (int) cGSize2.height, Bitmap.Config.ARGB_8888);
                z = false;
            } else {
                z = true;
            }
            Bitmap bitmap = this.q;
            Intrinsics.checkNotNull(bitmap);
            Canvas canvas = new Canvas(bitmap);
            if (z) {
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            }
            String str3 = this.f6197t;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("imageAtTime draw start hasNotMidi=");
            sb3.append(this.i);
            String strRelease = StringBuilderCache.release(sb3);
            String strLIZIZ3 = C269880Ab9.LIZIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str3);
            sb4.append(" :");
            sb4.append(strRelease);
            sb4.append(", invoke class :");
            sb4.append(MidiViewResourceV2.class.getSimpleName());
            ALogger.e(strLIZIZ3, StringBuilderCache.release(sb4));
            if (this.i) {
                this.k.LIZ(canvas, (int) this.d.width);
            } else {
                if (this.e == null) {
                    timeSeconds = cMTime.getTimeSeconds() * 1000;
                } else {
                    timeSeconds = (cMTime.getTimeSeconds() * 1000) + this.e.LIZLLL();
                }
                long j = (long) timeSeconds;
                C656340Pi1 c656340Pi1LIZIZ = LIZIZ(j);
                CGSize cGSize3 = this.d;
                LIZ(canvas, j, c656340Pi1LIZIZ, (int) cGSize3.width, (int) cGSize3.height);
            }
            return new ResourceBitmap(this.q, true, false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.ti.res2.mid1.v2.mid10", "imatti", "java/lang/Exception", ProfileManager.VERSION);
            String str4 = this.f6197t;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("imageAtTime draw  exception=");
            sb5.append(Log.getStackTraceString(e));
            String strRelease2 = StringBuilderCache.release(sb5);
            String strLIZIZ4 = C269880Ab9.LIZIZ();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(str4);
            sb6.append(" :");
            sb6.append(strRelease2);
            sb6.append(", invoke class :");
            sb6.append(MidiViewResourceV2.class.getSimpleName());
            ALogger.e(strLIZIZ4, StringBuilderCache.release(sb6));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public MidiViewResourceV2(List<C653970PeC> list, List<C653630Pde> list2, float f, CGSize size, SegmentSelectResult segmentSelectResult) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.a = list;
        this.b = list2;
        this.c = f;
        this.d = size;
        this.e = segmentSelectResult;
        this.g = C668970Q5s.LJJIII();
        this.h = -1;
        this.n = new C649630PTi();
        this.f6197t = "MidiViewResourceV2";
        C660920PpP c660920PpP = new C660920PpP();
        this.j = c660920PpP;
        this.k = new C660830PpG();
        MidiResourceLinesLayerV2 midiResourceLinesLayerV2 = new MidiResourceLinesLayerV2(c660920PpP);
        this.l = midiResourceLinesLayerV2;
        midiResourceLinesLayerV2.LIZLLL = this;
        this.f6196m = new MidiResourceToneLayerV2(c660920PpP);
        this.o = new C660810PpE();
        LIZJ();
        List<C653970PeC> list3 = this.f;
        boolean z = true;
        if (list3 != null && !((ArrayList) list3).isEmpty()) {
            z = false;
        }
        this.i = z;
    }

    public final void LIZ(Canvas canvas, long j, C656340Pi1 scoreInfo, int i, int i2) {
        List<C653980PeD> list;
        Disposable disposable;
        Disposable disposable2;
        this.k.LIZ(canvas, i);
        MidiResourceLinesLayerV2 midiResourceLinesLayerV2 = this.l;
        midiResourceLinesLayerV2.getClass();
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        midiResourceLinesLayerV2.LIZIZ = scoreInfo;
        this.l.LIZJ = j;
        MidiResourceToneLayerV2 midiResourceToneLayerV2 = this.f6196m;
        midiResourceToneLayerV2.getClass();
        midiResourceToneLayerV2.LIZJ = scoreInfo;
        C660810PpE c660810PpE = this.o;
        c660810PpE.getClass();
        int i3 = c660810PpE.LIZJ;
        int i4 = scoreInfo.LJ;
        if (i3 != i4 && scoreInfo.LIZJ >= 0.0f) {
            float f = scoreInfo.LIZLLL;
            if (f > 0.0f && i4 >= 0) {
                float f2 = c660810PpE.LIZLLL;
                if (f2 != f && f > 0.0f) {
                    float f3 = c660810PpE.LIZIZ;
                    if (f2 < f3 && f >= f3) {
                        c660810PpE.LJIIL = c660810PpE.LJIIJJI;
                    }
                    if (f2 >= f3 && f < f3) {
                        c660810PpE.LJIIL = c660810PpE.LJIIJ;
                    }
                    c660810PpE.LIZLLL = f;
                    Disposable disposable3 = c660810PpE.LJIIIZ;
                    if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = c660810PpE.LJIIIZ) != null) {
                        disposable2.dispose();
                    }
                    c660810PpE.LJIIIZ = Observable.interval(33L, TimeUnit.MILLISECONDS).doOnSubscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(c660810PpE, 349), 159)).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS0S0100506_15(600L, c660810PpE, 280L, 1.0f, 1.3f, 480L, 120L, 1.3f, 1.0f, 280L, f2, f, 1), 159));
                }
                c660810PpE.LIZJ = scoreInfo.LJ;
            }
        }
        MidiResourceLinesLayerV2 midiResourceLinesLayerV22 = this.l;
        boolean z = this.p;
        midiResourceLinesLayerV22.getClass();
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (z) {
            C656340Pi1 c656340Pi1 = midiResourceLinesLayerV22.LIZIZ;
            if (c656340Pi1 != null) {
                float f4 = c656340Pi1.LIZ;
                if (f4 > 0.0f) {
                    float f5 = c656340Pi1.LIZIZ;
                    if (f5 > 0.0f && Math.abs(f4 - f5) <= C660820PpF.LJII) {
                        Disposable disposable4 = midiResourceLinesLayerV22.LJII;
                        if (disposable4 != null && !disposable4.isDisposed() && (disposable = midiResourceLinesLayerV22.LJII) != null) {
                            disposable.dispose();
                        }
                        InterfaceC656350Pi2 interfaceC656350Pi2 = midiResourceLinesLayerV22.LIZLLL;
                        if (interfaceC656350Pi2 != null) {
                            midiResourceLinesLayerV22.LJII = interfaceC656350Pi2.bQ(midiResourceLinesLayerV22.LIZJ).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(midiResourceLinesLayerV22, 348), 157), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(108), 157));
                        }
                    }
                }
            }
            InterfaceC656350Pi2 interfaceC656350Pi22 = midiResourceLinesLayerV22.LIZLLL;
            if (interfaceC656350Pi22 != null) {
                long j2 = midiResourceLinesLayerV22.LIZJ;
                List<C653970PeC> listE81 = interfaceC656350Pi22.e81(j2 - 1170, j2 + 3630);
                if (listE81 != null) {
                    long j3 = midiResourceLinesLayerV22.LIZJ;
                    if (midiResourceLinesLayerV22.LJIIIZ > 0) {
                        long j4 = j3 - midiResourceLinesLayerV22.LJIIIIZZ;
                        ((Path) midiResourceLinesLayerV22.LJFF.getValue()).reset();
                        if (!((LinkedHashMap) midiResourceLinesLayerV22.LJI).keySet().isEmpty()) {
                            Iterator it = ((LinkedHashMap) midiResourceLinesLayerV22.LJI).keySet().iterator();
                            while (it.hasNext()) {
                                ((Path) it.next()).reset();
                            }
                            ((LinkedHashMap) midiResourceLinesLayerV22.LJI).clear();
                        }
                        for (C653970PeC c653970PeC : listE81) {
                            midiResourceLinesLayerV22.LIZ(c653970PeC.LIZ, j4);
                            int iLIZ = midiResourceLinesLayerV22.LIZ.LIZ(c653970PeC.LIZIZ) + C660820PpF.LIZIZ;
                            C661130Ppk c661130Ppk = midiResourceLinesLayerV22.LJIIJ;
                            if (c661130Ppk.LIZ < c661130Ppk.LIZIZ) {
                                float f6 = iLIZ;
                                ((Path) midiResourceLinesLayerV22.LJFF.getValue()).moveTo(midiResourceLinesLayerV22.LJIIJ.LIZ, f6);
                                ((Path) midiResourceLinesLayerV22.LJFF.getValue()).lineTo(midiResourceLinesLayerV22.LJIIJ.LIZIZ, f6);
                            }
                            if (c653970PeC.LIZ.LIZ <= j3 - midiResourceLinesLayerV22.LJ && (list = c653970PeC.LIZJ) != null) {
                                Path path = new Path();
                                Iterator<T> it2 = list.iterator();
                                float f7 = 0.0f;
                                float fMax = 0.0f;
                                while (it2.hasNext()) {
                                    midiResourceLinesLayerV22.LIZ((C653980PeD) it2.next(), j4);
                                    if (f7 == 0.0f) {
                                        f7 = midiResourceLinesLayerV22.LJIIJ.LIZ;
                                    }
                                    fMax = Math.max(midiResourceLinesLayerV22.LJIIJ.LIZIZ, fMax);
                                    C661130Ppk c661130Ppk2 = midiResourceLinesLayerV22.LJIIJ;
                                    int i5 = c661130Ppk2.LIZ;
                                    if (i5 < c661130Ppk2.LIZIZ) {
                                        float f8 = i5;
                                        float f9 = iLIZ;
                                        path.moveTo(f8, f9);
                                        path.lineTo(midiResourceLinesLayerV22.LJIIJ.LIZIZ, f9);
                                    }
                                }
                                Map<Path, Paint> map = midiResourceLinesLayerV22.LJI;
                                float f10 = iLIZ;
                                Paint paint = new Paint(1);
                                paint.setStyle(Paint.Style.STROKE);
                                paint.setStrokeCap(Paint.Cap.ROUND);
                                paint.setStrokeWidth(C1621630sBy.LIZJ(4.0f));
                                paint.setShader(new LinearGradient(f7, f10, fMax, f10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4BE8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF386B"), Shader.TileMode.CLAMP));
                                map.put(path, paint);
                            }
                        }
                    }
                    Rect rect = new Rect(0, 0, canvas.getWidth(), canvas.getHeight());
                    int iSave = canvas.save();
                    canvas.clipRect(rect);
                    canvas.drawPath((Path) midiResourceLinesLayerV22.LJFF.getValue(), (Paint) midiResourceLinesLayerV22.LJIIL.getValue());
                    if (!midiResourceLinesLayerV22.LJI.isEmpty()) {
                        for (Map.Entry entry : ((LinkedHashMap) midiResourceLinesLayerV22.LJI).entrySet()) {
                            canvas.drawPath((Path) entry.getKey(), (Paint) entry.getValue());
                        }
                    }
                    canvas.restoreToCount(iSave);
                }
            }
        }
        this.f6196m.LIZ(canvas, i, this.p);
        C660810PpE c660810PpE2 = this.o;
        c660810PpE2.getClass();
        Bitmap bitmap = c660810PpE2.LJIIL;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, c660810PpE2.LJI, c660810PpE2.LJ);
        }
        c660810PpE2.LJFF.setTextSize(c660810PpE2.LJIILL * c660810PpE2.LJIILIIL);
        c660810PpE2.LJIIIIZZ.reset();
        Matrix matrix = c660810PpE2.LJIIIIZZ;
        float f11 = c660810PpE2.LJIILIIL;
        matrix.setScale(f11, f11);
        c660810PpE2.LJIIIIZZ.mapRect(c660810PpE2.LJII, c660810PpE2.LJI);
        float fCenterX = c660810PpE2.LJII.centerX();
        Paint.FontMetrics fontMetrics = c660810PpE2.LJFF.getFontMetrics();
        RectF rectF = c660810PpE2.LJII;
        canvas.drawText(c660810PpE2.LJIILJJIL, fCenterX, ((rectF.top + (rectF.height() / 2.0f)) - (fontMetrics.top / 2.0f)) - (fontMetrics.bottom / 2.0f), c660810PpE2.LJFF);
    }
}
