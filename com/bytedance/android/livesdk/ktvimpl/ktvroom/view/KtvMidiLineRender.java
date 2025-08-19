package com.bytedance.android.livesdk.ktvimpl.ktvroom.view;

import X.AbstractC657220PjR;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C657190PjO;
import X.C657200PjP;
import X.C657210PjQ;
import X.InterfaceC656350Pi2;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.midi.KSongToneLinesView;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdkapi.depend.message.BackgroundMaterial;
import com.bytedance.android.livesdkapi.depend.message.KtvDressDataKt;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinMaterial;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvMidiLineRender extends AbstractC657220PjR {
    public final Lazy LJIIJ = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(180));
    public final Paint LJIIJJI;
    public final ConcurrentHashMap<Path, C657200PjP> LJIIL;
    public final C657190PjO LJIILIIL;
    public final long LJIILJJIL;
    public Pair<Integer, Integer> LJIILL;
    public final Lazy LJIILLIIL;

    @Override // X.AbstractC657220PjR
    public final void LJ() {
        super.LJ();
    }

    @Override // X.AbstractC657220PjR
    public final void LJFF() {
        ((Path) this.LJIIJ.getValue()).reset();
        LJIIIIZZ();
    }

    public final void LJIIIIZZ() {
        Intrinsics.checkNotNullExpressionValue(this.LJIIL.keySet(), "<get-keys>(...)");
        if (!r1.isEmpty()) {
            for (Path path : this.LJIIL.keySet()) {
                Intrinsics.checkNotNullExpressionValue(path, "next(...)");
                path.reset();
            }
            this.LJIIL.clear();
        }
    }

    public KtvMidiLineRender() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        int i = KSongToneLinesView.r;
        paint.setStrokeWidth(KSongToneLinesView.f5812t);
        this.LJIIJJI = paint;
        this.LJIIL = new ConcurrentHashMap<>();
        this.LJIILIIL = new C657190PjO();
        Lazy lazy = KtvSettingHelper.LIZ;
        this.LJIILJJIL = ((Number) KtvSettingHelper.LJL.getValue()).longValue();
        this.LJIILL = new Pair<>(Integer.valueOf(KSongToneLinesView.r), Integer.valueOf(KSongToneLinesView.s));
        this.LJIILLIIL = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(179));
    }

    @Override // X.AbstractC657220PjR
    public final void LIZLLL(InterfaceC656350Pi2 model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LJ = model;
    }

    @Override // X.AbstractC657220PjR
    public final void LJII(MidiSkinDressInfo midiSkinDressInfo) {
        String toneLineStart;
        BackgroundMaterial bg;
        BackgroundMaterial bg2;
        this.LJI = midiSkinDressInfo;
        String toneLineEnd = null;
        if (midiSkinDressInfo != null && KtvDressDataKt.isAvailableMidiSkin(midiSkinDressInfo)) {
            MidiSkinMaterial material = midiSkinDressInfo.getMaterial();
            if (material != null && (bg2 = material.getBg()) != null) {
                toneLineStart = bg2.getToneLineStart();
            } else {
                toneLineStart = null;
            }
            MidiSkinMaterial material2 = midiSkinDressInfo.getMaterial();
            if (material2 != null && (bg = material2.getBg()) != null) {
                toneLineEnd = bg.getToneLineEnd();
            }
            LJIIJ(TuplesKt.to(toneLineStart, toneLineEnd));
            return;
        }
        LJIIJ(null);
    }

    public final void LJIIJ(Pair<String, String> pair) {
        if (pair != null) {
            this.LJIILL = new Pair<>(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(pair.getFirst())), Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(pair.getSecond())));
        } else {
            int i = KSongToneLinesView.r;
            this.LJIILL = new Pair<>(Integer.valueOf(KSongToneLinesView.r), Integer.valueOf(KSongToneLinesView.s));
        }
    }

    @Override // X.InterfaceC657240PjT
    public final synchronized void LIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.drawPath((Path) this.LJIIJ.getValue(), (Paint) this.LJIILLIIL.getValue());
        if (!this.LJIIL.isEmpty()) {
            for (Map.Entry<Path, C657200PjP> entry : this.LJIIL.entrySet()) {
                Path key = entry.getKey();
                C657200PjP value = entry.getValue();
                float f = value.LIZ;
                float f2 = value.LIZJ;
                this.LJIIJJI.setShader(new LinearGradient(f, f2, value.LIZIZ, f2, this.LJIILL.getFirst().intValue(), this.LJIILL.getSecond().intValue(), Shader.TileMode.CLAMP));
                canvas.drawPath(key, this.LJIIJJI);
            }
        }
    }

    @Override // X.AbstractC657220PjR
    public final void LJI(long j) {
        InterfaceC656350Pi2 interfaceC656350Pi2;
        List<C653970PeC> listDD0;
        List<C653980PeD> list;
        this.LJII = j;
        C657210PjQ c657210PjQ = this.LJFF;
        if (c657210PjQ != null && (interfaceC656350Pi2 = this.LJ) != null && (listDD0 = interfaceC656350Pi2.dD0(j - c657210PjQ.LJIIIZ, c657210PjQ.LJIIJ + j)) != null) {
            synchronized (this) {
                C657210PjQ c657210PjQ2 = this.LJFF;
                if (c657210PjQ2 != null) {
                    if (c657210PjQ2.LJIIJJI <= 0) {
                        return;
                    }
                    long j2 = j - c657210PjQ2.LJIIIZ;
                    ((Path) this.LJIIJ.getValue()).reset();
                    LJIIIIZZ();
                    float f = c657210PjQ2.LJIIIZ * c657210PjQ2.LJIIL;
                    float f2 = c657210PjQ2.LIZIZ;
                    int i = (int) ((f - f2) + f2);
                    for (C653970PeC c653970PeC : listDD0) {
                        LJIIIZ(c653970PeC.LIZ, j2, c657210PjQ2.LJIIL);
                        C657210PjQ c657210PjQ3 = this.LJFF;
                        if (c657210PjQ3 != null) {
                            int iLIZ = c657210PjQ3.LIZ(this.LIZ, c653970PeC.LIZIZ);
                            C657190PjO c657190PjO = this.LJIILIIL;
                            if (c657190PjO.LIZ < c657190PjO.LIZIZ) {
                                float f3 = iLIZ;
                                ((Path) this.LJIIJ.getValue()).moveTo(this.LJIILIIL.LIZ, f3);
                                ((Path) this.LJIIJ.getValue()).lineTo(this.LJIILIIL.LIZIZ, f3);
                            }
                            if (c653970PeC.LIZ.LIZ <= j - c657210PjQ2.LJIILIIL && (list = c653970PeC.LIZJ) != null) {
                                Path path = new Path();
                                float f4 = 0.0f;
                                float fMax = 0.0f;
                                int i2 = 0;
                                for (Object obj : list) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    LJIIIZ((C653980PeD) obj, j2, c657210PjQ2.LJIIL);
                                    if (f4 == 0.0f) {
                                        f4 = this.LJIILIIL.LIZ;
                                    }
                                    fMax = Math.max(this.LJIILIIL.LIZIZ, fMax);
                                    C657190PjO c657190PjO2 = this.LJIILIIL;
                                    int i4 = c657190PjO2.LIZ;
                                    if (i4 < c657190PjO2.LIZIZ) {
                                        float f5 = i4;
                                        float f6 = iLIZ;
                                        path.moveTo(f5, f6);
                                        int i5 = this.LJIILIIL.LIZIZ;
                                        if (i5 > i) {
                                            path.lineTo(i, f6);
                                        } else {
                                            path.lineTo(i5, f6);
                                        }
                                    }
                                    i2 = i3;
                                }
                                ConcurrentHashMap<Path, C657200PjP> concurrentHashMap = this.LJIIL;
                                C657200PjP c657200PjP = new C657200PjP();
                                c657200PjP.LIZ = f4;
                                c657200PjP.LIZIZ = fMax;
                                c657200PjP.LIZJ = iLIZ;
                                concurrentHashMap.put(path, c657200PjP);
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void LJIIIZ(C653980PeD c653980PeD, long j, float f) {
        boolean z;
        int iLongValue;
        C657190PjO c657190PjO = this.LJIILIIL;
        int iLongValue2 = 0;
        if (Long.valueOf(c653980PeD.LIZ - j).longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iLongValue = (int) (r3.longValue() * f);
        } else {
            iLongValue = 0;
        }
        c657190PjO.LIZ = iLongValue;
        C657190PjO c657190PjO2 = this.LJIILIIL;
        if (Long.valueOf(c653980PeD.LIZIZ - j).longValue() > 0) {
            int i = KSongToneLinesView.r;
            iLongValue2 = ((int) (r2.longValue() * f)) - (((int) KSongToneLinesView.f5812t) * 2);
        }
        c657190PjO2.LIZIZ = iLongValue2;
    }

    @Override // X.AbstractC657220PjR
    public final void LIZIZ(C656340Pi1 scoreInfo, Long l, boolean z) {
        InterfaceC656350Pi2 interfaceC656350Pi2;
        C653970PeC c653970PeCVL0;
        C653980PeD c653980PeD;
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        super.LIZIZ(scoreInfo, l, z);
        if (LIZJ(scoreInfo) && (interfaceC656350Pi2 = this.LJ) != null && (c653970PeCVL0 = interfaceC656350Pi2.vL0(this.LJII)) != null) {
            List<C653980PeD> copyOnWriteArrayList = c653970PeCVL0.LIZJ;
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            long j = this.LJII;
            copyOnWriteArrayList.add(new C653980PeD(j, Math.min(j, c653970PeCVL0.LIZ.LIZIZ)));
            if (copyOnWriteArrayList.size() > 1) {
                CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                long j2 = copyOnWriteArrayList.get(0).LIZ;
                long jMax = copyOnWriteArrayList.get(0).LIZIZ;
                C653980PeD c653980PeD2 = new C653980PeD(j2, jMax);
                copyOnWriteArrayList2.add(c653980PeD2);
                int size = copyOnWriteArrayList.size();
                for (int i = 1; i < size; i++) {
                    C653980PeD c653980PeD3 = copyOnWriteArrayList.get(i);
                    long j3 = c653980PeD3.LIZ;
                    if (j3 <= (this.LJIILJJIL * 2) + jMax) {
                        jMax = Math.max(c653980PeD3.LIZIZ, jMax);
                        c653980PeD2.LIZIZ = jMax;
                    } else {
                        jMax = c653980PeD3.LIZIZ;
                        c653980PeD2 = new C653980PeD(j3, jMax);
                        copyOnWriteArrayList2.add(c653980PeD2);
                    }
                }
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
            c653970PeCVL0.LIZJ = copyOnWriteArrayList;
            C653980PeD c653980PeD4 = (C653980PeD) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList);
            if (c653980PeD4 != null && c653980PeD4.LIZ - c653970PeCVL0.LIZ.LIZ <= KtvSettingHelper.LJIILJJIL()) {
                c653980PeD4.LIZ = c653970PeCVL0.LIZ.LIZ;
            }
            List<C653980PeD> list = c653970PeCVL0.LIZJ;
            if (list != null && (c653980PeD = (C653980PeD) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null && c653970PeCVL0.LIZ.LIZIZ - c653980PeD.LIZIZ <= KtvSettingHelper.LJIILJJIL()) {
                c653980PeD.LIZIZ = c653970PeCVL0.LIZ.LIZIZ;
            }
        }
    }
}
