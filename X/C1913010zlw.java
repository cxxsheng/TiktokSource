package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zlw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913010zlw {
    public final String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public final List<C1913110zm6> LJFF;
    public final Paint LJI;
    public final Map<Integer, Paint> LJII;
    public final Map<String, Double> LJIIIIZZ;
    public boolean LJIIIZ;
    public InterfaceC1906030zag LJIIJ;

    public final int LIZLLL(String str) {
        Intrinsics.checkNotNull(str);
        return (int) C2333901GHh.LIZIZ(str, this.LJIIIIZZ);
    }

    public final void LIZJ(Canvas canvas) {
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            C1913110zm6 c1913110zm6 = (C1913110zm6) it.next();
            if (((ArrayList) c1913110zm6.LJFF).size() == 1) {
                this.LJI.setColor(((Number) ((ArrayList) c1913110zm6.LJFF).get(0)).intValue());
                c1913110zm6.LIZ(canvas, this.LJI);
            } else if (((ArrayList) c1913110zm6.LJFF).size() > 1) {
                Paint paint = (Paint) ((LinkedHashMap) this.LJII).get(Integer.valueOf(c1913110zm6.hashCode()));
                if (paint != null) {
                    c1913110zm6.LIZ(canvas, paint);
                }
            }
        }
    }

    public final void LJ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.LJIIIZ && this.LIZLLL > 0 && this.LJ > 0) {
            try {
                LIZJ(canvas);
                if (this.LIZJ == 0) {
                    this.LIZJ = System.currentTimeMillis();
                    InterfaceC1906030zag interfaceC1906030zag = this.LJIIJ;
                    if (interfaceC1906030zag != null) {
                        interfaceC1906030zag.LIZIZ((int) this.LIZIZ);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ly.ske.ske1", "odra", "java/lang/Exception", ProfileManager.VERSION);
                InterfaceC1906030zag interfaceC1906030zag2 = this.LJIIJ;
                if (interfaceC1906030zag2 != null) {
                    interfaceC1906030zag2.onFail("draw_error", e.getMessage());
                }
            }
        }
    }

    public C1913010zlw(Context context, String skeletonDsl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skeletonDsl, "skeletonDsl");
        this.LIZ = skeletonDsl;
        this.LJFF = new ArrayList();
        this.LJI = new Paint();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new LinkedHashMap();
        this.LJIIIZ = true;
    }

    public final void LJFF(int i, int i2) {
        if (i != this.LIZLLL || i2 != this.LJ) {
            this.LIZLLL = i;
            this.LJ = i2;
            if (this.LJIIIZ && i > 0 && i2 > 0) {
                ((ArrayList) this.LJFF).clear();
                ((LinkedHashMap) this.LJII).clear();
                try {
                    long jNanoTime = System.nanoTime();
                    LIZIZ(this.LIZLLL, this.LJ, this.LIZ);
                    this.LIZIZ = System.nanoTime() - jNanoTime;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.com.ly.ske.ske1", "budraiteifdsandsival", "java/lang/Exception", ProfileManager.VERSION);
                    this.LJIIIZ = false;
                    InterfaceC1906030zag interfaceC1906030zag = this.LJIIJ;
                    if (interfaceC1906030zag != null) {
                        interfaceC1906030zag.onFail("expression_error", e.getMessage());
                    }
                }
            }
        }
    }

    public final void LIZIZ(int i, int i2, String str) {
        InterfaceC1906030zag interfaceC1906030zag;
        InterfaceC1906030zag interfaceC1906030zag2;
        C1913090zm4 c1913090zm4 = (C1913090zm4) GsonProtectorUtils.fromJson(new Gson(), str, C1913090zm4.class);
        Map<String, Double> map = this.LJIIIIZZ;
        boolean z = C1910470zhq.LIZ;
        map.put("SW", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(C1910470zhq.LJII()))));
        this.LJIIIIZZ.put("SH", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(C1910470zhq.LJI(null)))));
        this.LJIIIIZZ.put("CW", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i))));
        this.LJIIIIZZ.put("CH", Double.valueOf(C1906080zal.LIZLLL(Integer.valueOf(i2 - c1913090zm4.LJFF()))));
        int iLIZIZ = c1913090zm4.LIZIZ();
        List<String> listLIZJ = c1913090zm4.LIZJ();
        if (listLIZJ != null && listLIZJ.size() > 0) {
            LIZ(LIZLLL("0"), LIZLLL("0"), LIZLLL(String.valueOf(i)), LIZLLL(String.valueOf(i2)), 0.0f, c1913090zm4.LIZLLL(), listLIZJ, 0, CollectionsKt__CollectionsKt.emptyList(), 0);
        }
        if ((c1913090zm4.LJ() == null || c1913090zm4.LJ().isEmpty()) && (interfaceC1906030zag = this.LJIIJ) != null) {
            interfaceC1906030zag.onFail("empty_items", null);
        }
        List<C1913060zm1> listLJ = c1913090zm4.LJ();
        if (listLJ == null) {
            listLJ = CollectionsKt__CollectionsKt.emptyList();
        }
        for (C1913060zm1 c1913060zm1 : listLJ) {
            if (c1913060zm1.LJ() == null && c1913060zm1.LJFF() == null) {
                int iLIZLLL = LIZLLL(c1913060zm1.LJIIIZ());
                int iLJFF = c1913090zm4.LJFF() + LIZLLL(c1913060zm1.LJIIJ());
                int iLIZLLL2 = LIZLLL(c1913060zm1.LJIIIIZZ());
                int iLIZLLL3 = LIZLLL(c1913060zm1.LIZIZ());
                float fLJII = c1913060zm1.LJII();
                int iLIZLLL4 = c1913060zm1.LIZLLL();
                List<String> listLIZJ2 = c1913060zm1.LIZJ();
                if (listLIZJ2 == null) {
                    listLIZJ2 = CollectionsKt__CollectionsKt.emptyList();
                }
                List<String> listLIZ = c1913090zm4.LIZ();
                if (listLIZ == null) {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                LIZ(iLIZLLL, iLJFF, iLIZLLL2, iLIZLLL3, fLJII, iLIZLLL4, listLIZJ2, iLIZIZ, listLIZ, c1913060zm1.LIZ());
                if (c1913060zm1.LJI() > 0 && (interfaceC1906030zag2 = this.LJIIJ) != null) {
                    interfaceC1906030zag2.onFail("error_repeat", null);
                }
            } else if (c1913060zm1.LJ() != null) {
                int iLIZLLL5 = C1906080zal.LIZLLL(Integer.valueOf(i));
                int iLIZLLL6 = LIZLLL(c1913060zm1.LJ());
                for (int iLIZLLL7 = LIZLLL(c1913060zm1.LJIIIZ()); iLIZLLL7 < iLIZLLL5; iLIZLLL7 += iLIZLLL6) {
                    int iLIZLLL8 = LIZLLL(c1913060zm1.LJIIJ()) + c1913090zm4.LJFF();
                    int iLIZLLL9 = LIZLLL(c1913060zm1.LJIIIIZZ());
                    int iLIZLLL10 = LIZLLL(c1913060zm1.LIZIZ());
                    float fLJII2 = c1913060zm1.LJII();
                    int iLIZLLL11 = c1913060zm1.LIZLLL();
                    List<String> listLIZJ3 = c1913060zm1.LIZJ();
                    if (listLIZJ3 == null) {
                        listLIZJ3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listLIZ2 = c1913090zm4.LIZ();
                    if (listLIZ2 == null) {
                        listLIZ2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    LIZ(iLIZLLL7, iLIZLLL8, iLIZLLL9, iLIZLLL10, fLJII2, iLIZLLL11, listLIZJ3, iLIZIZ, listLIZ2, c1913060zm1.LIZ());
                }
            } else if (c1913060zm1.LJFF() != null) {
                int iLIZLLL12 = C1906080zal.LIZLLL(Integer.valueOf(i2));
                int iLIZLLL13 = LIZLLL(c1913060zm1.LJFF());
                for (int iLIZLLL14 = LIZLLL(c1913060zm1.LJIIJ()) + c1913090zm4.LJFF(); iLIZLLL14 < iLIZLLL12; iLIZLLL14 += iLIZLLL13) {
                    int iLIZLLL15 = LIZLLL(c1913060zm1.LJIIIZ());
                    int iLIZLLL16 = LIZLLL(c1913060zm1.LJIIIIZZ());
                    int iLIZLLL17 = LIZLLL(c1913060zm1.LIZIZ());
                    float fLJII3 = c1913060zm1.LJII();
                    int iLIZLLL18 = c1913060zm1.LIZLLL();
                    List<String> listLIZJ4 = c1913060zm1.LIZJ();
                    if (listLIZJ4 == null) {
                        listLIZJ4 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    List<String> listLIZ3 = c1913090zm4.LIZ();
                    if (listLIZ3 == null) {
                        listLIZ3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    LIZ(iLIZLLL15, iLIZLLL14, iLIZLLL16, iLIZLLL17, fLJII3, iLIZLLL18, listLIZJ4, iLIZIZ, listLIZ3, c1913060zm1.LIZ());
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
        C1913110zm6 c1913110zm6 = new C1913110zm6();
        c1913110zm6.LIZ = C1906080zal.LIZJ(Integer.valueOf(i));
        c1913110zm6.LIZIZ = C1906080zal.LIZJ(Integer.valueOf(i2));
        if (i3 > 0 && i4 > 0) {
            c1913110zm6.LIZJ = C1906080zal.LIZJ(Integer.valueOf(i3));
            c1913110zm6.LIZLLL = C1906080zal.LIZJ(Integer.valueOf(i4));
        } else if (f > 0.0f) {
            if (i4 == 0) {
                c1913110zm6.LIZJ = C1906080zal.LIZJ(Integer.valueOf(i3));
                c1913110zm6.LIZLLL = C1906080zal.LIZJ(Float.valueOf(i3 / f));
            } else if (i3 == 0) {
                c1913110zm6.LIZJ = C1906080zal.LIZJ(Float.valueOf(i4 * f));
                c1913110zm6.LIZLLL = C1906080zal.LIZJ(Integer.valueOf(i4));
            }
        }
        c1913110zm6.LJ = C1906080zal.LIZJ(Integer.valueOf(i5));
        for (String str : list) {
            List<Integer> list3 = c1913110zm6.LJFF;
            Integer numLJFF = C1910470zhq.LJFF(str);
            if (numLJFF != null) {
                iIntValue = numLJFF.intValue();
            } else {
                iIntValue = -1;
            }
            ((ArrayList) list3).add(Integer.valueOf(iIntValue));
        }
        if (((ArrayList) c1913110zm6.LJFF).size() > 1) {
            Paint paint = new Paint();
            int[] iArr = new int[((ArrayList) c1913110zm6.LJFF).size()];
            float[] fArr = new float[((ArrayList) c1913110zm6.LJFF).size()];
            int size = ((ArrayList) c1913110zm6.LJFF).size();
            for (int i8 = 0; i8 < size; i8++) {
                iArr[i8] = ((Number) ((ArrayList) c1913110zm6.LJFF).get(i8)).intValue();
                fArr[i8] = (1.0f / (((ArrayList) c1913110zm6.LJFF).size() - 1)) * i8;
            }
            int i9 = c1913110zm6.LIZ;
            int i10 = c1913110zm6.LIZIZ;
            int i11 = c1913110zm6.LIZJ + i9;
            int i12 = c1913110zm6.LIZLLL + i10;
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
            this.LJII.put(Integer.valueOf(c1913110zm6.hashCode()), paint);
        }
        ((ArrayList) this.LJFF).add(c1913110zm6);
    }
}
