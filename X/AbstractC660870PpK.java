package X;

import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.ss.bytedance.ies.videoclip.api.player.IPlayer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC660870PpK implements InterfaceC661090Ppg {
    public final C660900PpN LIZ;
    public final long LIZIZ;
    public int LIZJ;
    public final Map<String, Float> LIZLLL;
    public final List<C652880PcR> LJ;
    public final List<C660990PpW> LJFF;
    public final C662550Ps2 LJI;
    public C660360PoV LJII;

    @Override // X.InterfaceC661090Ppg
    public void LIZJ(IPlayer.PlayerStatus playerStatus) {
    }

    public final long LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final C660360PoV LJIIIZ() {
        return this.LJII;
    }

    public final C662550Ps2 LJIIJJI() {
        return this.LJI;
    }

    public final List<C652880PcR> LJIIL() {
        return this.LJ;
    }

    public final List<C660990PpW> LJIILIIL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC661090Ppg
    public int getCurrentShowIndex() {
        return this.LIZJ;
    }

    public final long LJIIJ() {
        C652880PcR c652880PcR;
        int currentShowIndex = getCurrentShowIndex();
        List<C652880PcR> list = this.LIZ.LJI;
        if (list != null && (c652880PcR = (C652880PcR) CollectionsKt___CollectionsKt.getOrNull(list, currentShowIndex)) != null) {
            return c652880PcR.LIZIZ;
        }
        return 0L;
    }

    public final void LJIILL() {
        List<C652880PcR> list = this.LJ;
        if (((ArrayList) this.LJFF).isEmpty() && list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C652880PcR c652880PcR = (C652880PcR) obj;
                String str = c652880PcR.LIZLLL;
                if (str != null) {
                    C660900PpN c660900PpN = this.LIZ;
                    c660900PpN.getClass();
                    C661060Ppd c661060Ppd = (C661060Ppd) ((LinkedHashMap) c660900PpN.LIZ).get(str);
                    if (c661060Ppd != null) {
                        C660990PpW c660990PpW = new C660990PpW();
                        c660990PpW.LIZ = c661060Ppd;
                        c660990PpW.LIZIZ = i;
                        c660990PpW.LIZJ = c652880PcR;
                        ((ArrayList) this.LJFF).add(c660990PpW);
                    }
                }
                i = i2;
            }
        }
    }

    public final void LJIIZILJ(C660360PoV c660360PoV) {
        this.LJII = c660360PoV;
    }

    @Override // X.InterfaceC661090Ppg
    public void LIZ(C660360PoV context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJII = context;
    }

    public final C660990PpW LJIILJJIL(int i) {
        LJIILL();
        return (C660990PpW) CollectionsKt___CollectionsKt.getOrNull(this.LJFF, i);
    }

    public AbstractC660870PpK(C660900PpN lyricsFactory) {
        Intrinsics.checkNotNullParameter(lyricsFactory, "lyricsFactory");
        this.LIZ = lyricsFactory;
        this.LIZIZ = 250L;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = lyricsFactory.LJI;
        this.LJFF = new ArrayList();
        this.LJI = new C662550Ps2();
    }

    public final float LJIILLIIL(String str) {
        Float fValueOf;
        if (str != null) {
            if (((LinkedHashMap) this.LIZLLL).get(str) != null) {
                fValueOf = (Float) ((LinkedHashMap) this.LIZLLL).get(str);
            } else {
                float fMeasureText = this.LIZ.LIZJ.measureText(str);
                this.LIZLLL.put(str, Float.valueOf(fMeasureText));
                fValueOf = Float.valueOf(fMeasureText);
            }
            if (fValueOf != null) {
                return fValueOf.floatValue();
            }
            return 0.0f;
        }
        return 0.0f;
    }

    public final List<C660990PpW> LJFF(int i, int i2) {
        List<C652880PcR> list = this.LJ;
        if (list != null && !list.isEmpty() && i >= 0 && i2 > i) {
            LJIILL();
            if (i2 >= ((ArrayList) this.LJFF).size()) {
                i2 = ((ArrayList) this.LJFF).size();
            }
            if (i2 >= i) {
                return ((ArrayList) this.LJFF).subList(i, i2);
            }
        }
        return null;
    }

    public final float LJ(C652880PcR c652880PcR, long j) {
        String str;
        float fLJIILLIIL = 0.0f;
        if (c652880PcR == null) {
            return 0.0f;
        }
        float fLJIILLIIL2 = LJIILLIIL(c652880PcR.LIZLLL);
        long j2 = j - c652880PcR.LIZIZ;
        StringBuilder sb = new StringBuilder();
        int[] iArr = c652880PcR.LJI;
        if (iArr != null) {
            int length = iArr.length;
            long j3 = 0;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                int i2 = iArr[i];
                j3 += i2;
                String[] strArr = c652880PcR.LJFF;
                if (strArr == null || (str = strArr[i]) == null) {
                    str = "";
                }
                if (j2 < j3) {
                    if (i > 0) {
                        j2 -= j3 - i2;
                    }
                    fLJIILLIIL = (LJIILLIIL(str) / iArr[i]) * j2;
                } else {
                    sb.append(str);
                    i++;
                }
            }
        }
        return (fLJIILLIIL + LJIILLIIL(sb.toString())) / fLJIILLIIL2;
    }

    private final void LIZLLL(long j, List<C652880PcR> list) {
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).LIZ == 0) {
                if (j < list.get(0).LIZIZ) {
                    this.LIZJ = 0;
                    return;
                }
                if (j < list.get(i).LIZIZ && i > 0) {
                    int i2 = i - 1;
                    C652880PcR c652880PcR = (C652880PcR) KtvUtilsKt.LJJIJLIJ(i2, list);
                    if (c652880PcR != null && c652880PcR.LIZ == 0) {
                        this.LIZJ = i2;
                        return;
                    } else {
                        this.LIZJ = i;
                        return;
                    }
                }
                if (i == list.size() - 1 && j >= list.get(i).LIZIZ) {
                    this.LIZJ = list.size() - 1;
                    return;
                } else if (i < list.size() && j > list.get(i).LIZIZ && j < list.get(i).LIZJ) {
                    this.LIZJ = i;
                }
            }
        }
    }

    @Override // X.InterfaceC661090Ppg
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    public void LIZIZ(C661070Ppe subLayerCanvas, C660960PpT config, long j) {
        Intrinsics.checkNotNullParameter(subLayerCanvas, "subLayerCanvas");
        Intrinsics.checkNotNullParameter(config, "config");
        LIZLLL(j, this.LIZ.LJI);
    }

    public int LJII(int i, int i2, int i3, C660960PpT config) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        C660910PpO c660910PpOLIZJ = config.LIZJ();
        if (c660910PpOLIZJ != null) {
            numValueOf = Integer.valueOf(c660910PpOLIZJ.LIZ());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() == 1) {
            return 0;
        }
        if (numValueOf.intValue() == 3) {
            return i3 - i2;
        }
        if (numValueOf.intValue() != 2) {
            return 0;
        }
        return (i3 - i2) / 2;
    }
}
