package com.bytedance.android.live.soloktv.template.midi;

import X.C1621630sBy;
import X.C653970PeC;
import X.C653980PeD;
import X.C656340Pi1;
import X.C660360PoV;
import X.C660820PpF;
import X.C660940PpR;
import X.C660950PpS;
import X.C661070Ppe;
import X.C661130Ppk;
import X.C661150Ppm;
import X.InterfaceC656350Pi2;
import Y.AConsumerS102S0100000_15;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.RectF;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MidiLineRender {
    public final C660950PpS LIZ;
    public C656340Pi1 LIZIZ;
    public long LIZJ;
    public InterfaceC656350Pi2 LIZLLL;
    public int LJ;
    public final List<RectF> LJFF;
    public final List<RectF> LJI;
    public Disposable LJII;
    public final C660940PpR LJIIIIZZ;
    public float LJIIIZ;
    public final C660940PpR LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public final C661130Ppk LJIILL;
    public float LJIILLIIL;

    public void LJIIIIZZ(IPlayer.PlayerStatus playerStatus) {
    }

    private final void LIZLLL() {
        ((ArrayList) this.LJI).clear();
    }

    public final void LIZJ() {
        ((ArrayList) this.LJFF).clear();
        LIZLLL();
    }

    public final void LJIIJ() {
        this.LIZIZ = null;
        this.LIZJ = 0L;
        ((ArrayList) this.LJI).clear();
        ((ArrayList) this.LJFF).clear();
        Disposable disposable = this.LJII;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void LJIILIIL(long j) {
        this.LIZJ = j;
    }

    public final void LIZIZ(InterfaceC656350Pi2 holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZLLL = holder;
    }

    public final void LJIIL(C656340Pi1 scoreInfo) {
        Intrinsics.checkNotNullParameter(scoreInfo, "scoreInfo");
        this.LIZIZ = scoreInfo;
    }

    public void LIZ(C660360PoV context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIZ = context.LIZLLL / 1920.0f;
        this.LJIIJJI = context.LIZJ;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086de5, options);
        this.LJIIL = options.outWidth;
        LJIIJJI(1360L, 3470L);
    }

    public MidiLineRender(C660950PpS viewMapHelper) {
        Intrinsics.checkNotNullParameter(viewMapHelper, "viewMapHelper");
        this.LIZ = viewMapHelper;
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
        C660940PpR c660940PpR = new C660940PpR();
        c660940PpR.LIZIZ = C1621630sBy.LJ(R.color.__res_0x7f062296);
        c660940PpR.LIZJ = Paint.Style.FILL;
        this.LJIIIIZZ = c660940PpR;
        this.LJIIIZ = 1.0f;
        C660940PpR c660940PpR2 = new C660940PpR();
        c660940PpR2.LIZLLL = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF4BE8"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF386B")};
        c660940PpR2.LIZJ = Paint.Style.FILL;
        this.LJIIJ = c660940PpR2;
        this.LJIILIIL = 1180L;
        this.LJIILJJIL = 5900L;
        this.LJIILL = new C661130Ppk();
    }

    public final List<C653980PeD> LJII(List<C653980PeD> list) {
        if (list.size() <= 1) {
            return list;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        long j = list.get(0).LIZ;
        long jMax = list.get(0).LIZIZ;
        C653980PeD c653980PeD = new C653980PeD(j, jMax);
        copyOnWriteArrayList.add(c653980PeD);
        int size = list.size();
        for (int i = 1; i < size; i++) {
            C653980PeD c653980PeD2 = list.get(i);
            long j2 = c653980PeD2.LIZ;
            int i2 = C660820PpF.LIZ;
            if (j2 <= (C660820PpF.LJIIIIZZ * 2) + jMax) {
                jMax = Math.max(c653980PeD2.LIZIZ, jMax);
                c653980PeD.LIZIZ = jMax;
            } else {
                jMax = c653980PeD2.LIZIZ;
                c653980PeD = new C653980PeD(j2, jMax);
                copyOnWriteArrayList.add(c653980PeD);
            }
        }
        return copyOnWriteArrayList;
    }

    private final void LJIIJJI(long j, long j2) {
        this.LJIILIIL = j;
        long j3 = j + j2;
        this.LJIILJJIL = j3;
        float f = this.LJIIJJI / j3;
        this.LJIILLIIL = f;
        this.LJ = (int) (this.LJIIL / f);
    }

    private final void LJIIIZ(C653980PeD c653980PeD, long j) {
        boolean z;
        int iLongValue;
        C661130Ppk c661130Ppk = this.LJIILL;
        int iLongValue2 = 0;
        if (Long.valueOf(c653980PeD.LIZ - j).longValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            iLongValue = (int) (r3.longValue() * this.LJIILLIIL);
        } else {
            iLongValue = 0;
        }
        c661130Ppk.LIZ = iLongValue;
        C661130Ppk c661130Ppk2 = this.LJIILL;
        if (Long.valueOf(c653980PeD.LIZIZ - j).longValue() > 0) {
            iLongValue2 = (int) (r3.longValue() * this.LJIILLIIL);
        }
        c661130Ppk2.LIZIZ = iLongValue2;
    }

    private final void LJ(long j, List<C653970PeC> list) {
        float f;
        List<C653980PeD> list2;
        if (this.LJIILJJIL <= 0) {
            return;
        }
        long j2 = j - this.LJIILIIL;
        ((ArrayList) this.LJFF).clear();
        ((ArrayList) this.LJI).clear();
        float f2 = this.LJIIIZ * 12.0f;
        for (C653970PeC c653970PeC : list) {
            LJIIIZ(c653970PeC.LIZ, j2);
            C660950PpS c660950PpS = this.LIZ;
            RectF rectF = c660950PpS.LJ;
            if (rectF != null) {
                f = rectF.top;
            } else {
                f = 0.0f;
            }
            int iLIZ = c660950PpS.LIZ(c653970PeC.LIZIZ);
            C661130Ppk c661130Ppk = this.LJIILL;
            if (c661130Ppk.LIZ < c661130Ppk.LIZIZ) {
                RectF rectF2 = new RectF();
                C661130Ppk c661130Ppk2 = this.LJIILL;
                rectF2.left = c661130Ppk2.LIZ;
                float f3 = (iLIZ + f) - (f2 / 2.0f);
                rectF2.top = f3;
                rectF2.right = c661130Ppk2.LIZIZ;
                rectF2.bottom = f3 + f2;
                ((ArrayList) this.LJFF).add(rectF2);
            }
            if (c653970PeC.LIZ.LIZ <= j - this.LJ && (list2 = c653970PeC.LIZJ) != null) {
                Iterator<T> it = list2.iterator();
                float f4 = 0.0f;
                float fMax = 0.0f;
                while (it.hasNext()) {
                    LJIIIZ((C653980PeD) it.next(), j2);
                    if (f4 == 0.0f) {
                        f4 = this.LJIILL.LIZ;
                    }
                    fMax = Math.max(this.LJIILL.LIZIZ, fMax);
                    C661130Ppk c661130Ppk3 = this.LJIILL;
                    if (c661130Ppk3.LIZ < c661130Ppk3.LIZIZ) {
                        RectF rectF3 = new RectF();
                        C661130Ppk c661130Ppk4 = this.LJIILL;
                        rectF3.left = c661130Ppk4.LIZ;
                        float f5 = (iLIZ + f) - (f2 / 2.0f);
                        rectF3.top = f5;
                        rectF3.right = c661130Ppk4.LIZIZ;
                        rectF3.bottom = f5 + f2;
                        ((ArrayList) this.LJI).add(rectF3);
                    }
                }
            }
        }
    }

    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public void LJFF(C661070Ppe subLayerCanvas, C661150Ppm config, long j) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
        Intrinsics.checkNotNullParameter(config, "config");
        C656340Pi1 c656340Pi1 = this.LIZIZ;
        if (c656340Pi1 != null) {
            float f = c656340Pi1.LIZ;
            if (f > 0.0f) {
                float f2 = c656340Pi1.LIZIZ;
                if (f2 > 0.0f) {
                    float fAbs = Math.abs(f - f2);
                    int i = C660820PpF.LIZ;
                    if (fAbs <= C660820PpF.LJII) {
                        Disposable disposable2 = this.LJII;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJII) != null) {
                            disposable.dispose();
                        }
                        InterfaceC656350Pi2 interfaceC656350Pi2 = this.LIZLLL;
                        if (interfaceC656350Pi2 != null) {
                            this.LJII = interfaceC656350Pi2.bQ(this.LIZJ).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 346), 154), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(104), 154));
                        }
                    }
                }
            }
        }
        InterfaceC656350Pi2 interfaceC656350Pi22 = this.LIZLLL;
        if (interfaceC656350Pi22 != null) {
            long j2 = this.LIZJ;
            List<C653970PeC> listE81 = interfaceC656350Pi22.e81(j2 - 1360, j2 + 3470);
            if (listE81 == null) {
                return;
            }
            LJ(this.LIZJ, listE81);
            Iterator it = ((ArrayList) this.LJFF).iterator();
            while (it.hasNext()) {
                subLayerCanvas.LIZ.LJI((RectF) it.next(), this.LJIIIIZZ);
            }
            Iterator it2 = ((ArrayList) this.LJI).iterator();
            while (it2.hasNext()) {
                subLayerCanvas.LIZ.LJI((RectF) it2.next(), this.LJIIJ);
            }
        }
    }
}
