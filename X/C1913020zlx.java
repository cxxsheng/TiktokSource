package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bytedance.ies.ugc.aweme.dito.utils.ApplicationUtil;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913020zlx {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public final List<C1913100zm5> LJFF;
    public final Paint LJI;
    public final Map<Integer, Paint> LJII;
    public final Map<String, Double> LJIIIIZZ;
    public boolean LJIIIZ;
    public InterfaceC1913140zm9 LJIIJ;

    public final int LIZLLL(String str) {
        Intrinsics.checkNotNull(str);
        return (int) C2333891GHg.LIZIZ(str, this.LJIIIIZZ);
    }

    public final void LIZJ(Canvas canvas) {
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            C1913100zm5 c1913100zm5 = (C1913100zm5) it.next();
            if (((ArrayList) c1913100zm5.LJFF).size() == 1) {
                this.LJI.setColor(((Number) ((ArrayList) c1913100zm5.LJFF).get(0)).intValue());
                c1913100zm5.LIZ(canvas, this.LJI);
            } else if (((ArrayList) c1913100zm5.LJFF).size() > 1) {
                Paint paint = (Paint) ((LinkedHashMap) this.LJII).get(Integer.valueOf(c1913100zm5.hashCode()));
                if (paint != null) {
                    c1913100zm5.LIZ(canvas, paint);
                }
            }
        }
    }

    public C1913020zlx(Context context, String skeletonDsl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skeletonDsl, "skeletonDsl");
        this.LIZ = skeletonDsl;
        this.LJFF = new ArrayList();
        this.LJI = new Paint();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = true;
    }

    public final void LIZIZ(int i, int i2, String str) {
        InterfaceC1913140zm9 interfaceC1913140zm9;
        InterfaceC1913140zm9 interfaceC1913140zm92;
        C1913080zm3 c1913080zm3 = (C1913080zm3) GsonProtectorUtils.fromJson(new Gson(), str, C1913080zm3.class);
        Map<String, Double> map = this.LJIIIIZZ;
        DitoUIUtils.INSTANCE.getClass();
        map.put("SW", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(ApplicationUtil.LIZ().getResources().getDisplayMetrics().widthPixels))));
        this.LJIIIIZZ.put("SH", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(DitoUIUtils.LJFF(null)))));
        this.LJIIIIZZ.put("CW", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i))));
        this.LJIIIIZZ.put("CH", Double.valueOf(DimensUtilKt.getPx2Dp(Integer.valueOf(i2 - c1913080zm3.LJFF()))));
        int iLIZIZ = c1913080zm3.LIZIZ();
        List<String> listLIZJ = c1913080zm3.LIZJ();
        if (listLIZJ != null && listLIZJ.size() > 0) {
            LIZ(LIZLLL("0"), LIZLLL("0"), LIZLLL(String.valueOf(i)), LIZLLL(String.valueOf(i2)), 0.0f, c1913080zm3.LIZLLL(), listLIZJ, 0, CollectionsKt__CollectionsKt.emptyList(), 0);
        }
        if ((c1913080zm3.LJ() == null || c1913080zm3.LJ().isEmpty()) && (interfaceC1913140zm9 = this.LJIIJ) != null) {
            interfaceC1913140zm9.onFail("empty_items", null);
        }
        List<C1913050zm0> listLJ = c1913080zm3.LJ();
        if (listLJ == null) {
            listLJ = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C1913050zm0 c1913050zm0 : listLJ) {
            if (c1913050zm0.LJ() == null && c1913050zm0.LJFF() == null) {
                int iLIZLLL = LIZLLL(c1913050zm0.LJIIIZ());
                int iLJFF = c1913080zm3.LJFF() + LIZLLL(c1913050zm0.LJIIJ());
                int iLIZLLL2 = LIZLLL(c1913050zm0.LJIIIIZZ());
                int iLIZLLL3 = LIZLLL(c1913050zm0.LIZIZ());
                float fLJII = c1913050zm0.LJII();
                int iLIZLLL4 = c1913050zm0.LIZLLL();
                List<String> listLIZJ2 = c1913050zm0.LIZJ();
                if (listLIZJ2 == null) {
                    listLIZJ2 = CollectionsKt__CollectionsKt.emptyList();
                }
                List<String> listLIZ = c1913080zm3.LIZ();
                if (listLIZ == null) {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                LIZ(iLIZLLL, iLJFF, iLIZLLL2, iLIZLLL3, fLJII, iLIZLLL4, listLIZJ2, iLIZIZ, listLIZ, c1913050zm0.LIZ());
                if (c1913050zm0.LJI() > 0 && (interfaceC1913140zm92 = this.LJIIJ) != null) {
                    interfaceC1913140zm92.onFail("error_repeat", null);
                }
            } else if (c1913050zm0.LJ() != null) {
                int px2Dp = DimensUtilKt.getPx2Dp(Integer.valueOf(i));
                int iLIZLLL5 = LIZLLL(c1913050zm0.LJ());
                for (int iLIZLLL6 = LIZLLL(c1913050zm0.LJIIIZ()); iLIZLLL6 < px2Dp; iLIZLLL6 += iLIZLLL5) {
                    int iLIZLLL7 = LIZLLL(c1913050zm0.LJIIJ()) + c1913080zm3.LJFF();
                    int iLIZLLL8 = LIZLLL(c1913050zm0.LJIIIIZZ());
                    int iLIZLLL9 = LIZLLL(c1913050zm0.LIZIZ());
                    float fLJII2 = c1913050zm0.LJII();
                    int iLIZLLL10 = c1913050zm0.LIZLLL();
                    List<String> listLIZJ3 = c1913050zm0.LIZJ();
                    if (listLIZJ3 == null) {
                        listLIZJ3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listLIZ2 = c1913080zm3.LIZ();
                    if (listLIZ2 == null) {
                        listLIZ2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    LIZ(iLIZLLL6, iLIZLLL7, iLIZLLL8, iLIZLLL9, fLJII2, iLIZLLL10, listLIZJ3, iLIZIZ, listLIZ2, c1913050zm0.LIZ());
                }
            } else if (c1913050zm0.LJFF() != null) {
                int px2Dp2 = DimensUtilKt.getPx2Dp(Integer.valueOf(i2));
                int iLIZLLL11 = LIZLLL(c1913050zm0.LJFF());
                for (int iLIZLLL12 = LIZLLL(c1913050zm0.LJIIJ()) + c1913080zm3.LJFF(); iLIZLLL12 < px2Dp2; iLIZLLL12 += iLIZLLL11) {
                    int iLIZLLL13 = LIZLLL(c1913050zm0.LJIIIZ());
                    int iLIZLLL14 = LIZLLL(c1913050zm0.LJIIIIZZ());
                    int iLIZLLL15 = LIZLLL(c1913050zm0.LIZIZ());
                    float fLJII3 = c1913050zm0.LJII();
                    int iLIZLLL16 = c1913050zm0.LIZLLL();
                    List<String> listLIZJ4 = c1913050zm0.LIZJ();
                    if (listLIZJ4 == null) {
                        listLIZJ4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listLIZ3 = c1913080zm3.LIZ();
                    if (listLIZ3 == null) {
                        listLIZ3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    LIZ(iLIZLLL13, iLIZLLL12, iLIZLLL14, iLIZLLL15, fLJII3, iLIZLLL16, listLIZJ4, iLIZIZ, listLIZ3, c1913050zm0.LIZ());
                }
            }
        }
    }

    public final void LIZ(int i, int i2, int i3, int i4, float f, int i5, List<String> list, int i6, List<String> list2, int i7) {
        Integer[] numArr;
        int iIntValue;
        if (i5 <= 0) {
            i5 = i6;
        }
        if (list.size() <= 0) {
            list = list2;
        }
        if (list.isEmpty()) {
            return;
        }
        C1913100zm5 c1913100zm5 = new C1913100zm5();
        c1913100zm5.LIZ = DimensUtilKt.LIZIZ(Integer.valueOf(i));
        c1913100zm5.LIZIZ = DimensUtilKt.LIZIZ(Integer.valueOf(i2));
        if (i3 > 0 && i4 > 0) {
            c1913100zm5.LIZJ = DimensUtilKt.LIZIZ(Integer.valueOf(i3));
            c1913100zm5.LIZLLL = DimensUtilKt.LIZIZ(Integer.valueOf(i4));
        } else if (f > 0.0f) {
            if (i4 == 0) {
                c1913100zm5.LIZJ = DimensUtilKt.LIZIZ(Integer.valueOf(i3));
                c1913100zm5.LIZLLL = DimensUtilKt.LIZIZ(Float.valueOf(i3 / f));
            } else if (i3 == 0) {
                c1913100zm5.LIZJ = DimensUtilKt.LIZIZ(Float.valueOf(i4 * f));
                c1913100zm5.LIZLLL = DimensUtilKt.LIZIZ(Integer.valueOf(i4));
            }
        }
        c1913100zm5.LJ = DimensUtilKt.LIZIZ(Integer.valueOf(i5));
        for (String str : list) {
            List<Integer> list3 = c1913100zm5.LJFF;
            Integer numLJ = DitoUIUtils.LJ(DitoUIUtils.INSTANCE, str);
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = -1;
            }
            ((ArrayList) list3).add(Integer.valueOf(iIntValue));
        }
        if (((ArrayList) c1913100zm5.LJFF).size() > 1) {
            Paint paint = new Paint();
            int[] iArr = new int[((ArrayList) c1913100zm5.LJFF).size()];
            float[] fArr = new float[((ArrayList) c1913100zm5.LJFF).size()];
            int size = ((ArrayList) c1913100zm5.LJFF).size();
            for (int i8 = 0; i8 < size; i8++) {
                iArr[i8] = ((Number) ((ArrayList) c1913100zm5.LJFF).get(i8)).intValue();
                fArr[i8] = (1.0f / (((ArrayList) c1913100zm5.LJFF).size() - 1)) * i8;
            }
            int i9 = c1913100zm5.LIZ;
            int i10 = c1913100zm5.LIZIZ;
            int i11 = c1913100zm5.LIZJ + i9;
            int i12 = c1913100zm5.LIZLLL + i10;
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        numArr = new Integer[]{Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i9), Integer.valueOf(i10)};
                    } else {
                        int i13 = (i10 + i12) / 2;
                        numArr = new Integer[]{Integer.valueOf(i11), Integer.valueOf(i13), Integer.valueOf(i9), Integer.valueOf(i13)};
                    }
                } else {
                    numArr = new Integer[]{Integer.valueOf(i11), Integer.valueOf(i10), Integer.valueOf(i9), Integer.valueOf(i12)};
                }
            } else {
                int i14 = (i9 + i11) / 2;
                numArr = new Integer[]{Integer.valueOf(i14), Integer.valueOf(i10), Integer.valueOf(i14), Integer.valueOf(i12)};
            }
            paint.setShader(new LinearGradient(numArr[0].intValue(), numArr[1].intValue(), numArr[2].intValue(), numArr[3].intValue(), iArr, fArr, Shader.TileMode.CLAMP));
            this.LJII.put(Integer.valueOf(c1913100zm5.hashCode()), paint);
        }
        ((ArrayList) this.LJFF).add(c1913100zm5);
    }
}
