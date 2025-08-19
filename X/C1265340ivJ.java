package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1265340ivJ {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public boolean LJII;
    public final boolean LJIIIIZZ;
    public double LJIIIZ;
    public double LJIIJ;
    public double LJIIJJI;
    public double LJIIL;
    public double LJIILIIL;
    public double LJIILJJIL;
    public double LJIILLIIL;
    public double LJIIZILJ;
    public double LJIJ;
    public double LJIJI;
    public double LJIJJ;
    public final /* synthetic */ C1265260ivB LJIL;
    public final ArrayList<C1265940iwH> LJIILL = new ArrayList<>();
    public final ArrayList<Double> LJIJJLI = new ArrayList<>();

    public final C1265940iwH LIZ() {
        Iterator<C1265940iwH> it = this.LJIILL.iterator();
        while (it.hasNext()) {
            C1265940iwH next = it.next();
            if (next.LJI == this.LJIL.LIZLLL) {
                return next;
            }
        }
        return null;
    }

    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Iterator<C1265940iwH> it = this.LJIILL.iterator();
        while (it.hasNext()) {
            C1265940iwH next = it.next();
            String strValueOf = String.valueOf(next.LJI);
            JSONObject jSONObject2 = new JSONObject();
            C1265410ivQ.LJIIIZ(jSONObject2, "process_name", next.LIZ);
            C1265410ivQ.LJIIIZ(jSONObject2, "cpu", Double.valueOf(next.LIZIZ));
            C1265410ivQ.LJIIIZ(jSONObject, strValueOf, jSONObject2);
        }
        return jSONObject;
    }

    public final void LIZJ() {
        int iIndexOf;
        C1265940iwH c1265940iwHLIZLLL;
        int i = this.LIZIZ + 1;
        while (i < this.LIZJ && (iIndexOf = this.LIZ.indexOf("\n", i)) >= 0) {
            if (iIndexOf - i <= 4 || this.LIZ.charAt(i + 2) != ' ') {
                try {
                    c1265940iwHLIZLLL = LIZLLL(i, iIndexOf, this.LIZ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoParser$CpuUsage", "parseAllProcessLine", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (c1265940iwHLIZLLL == null) {
                    continue;
                } else if (c1265940iwHLIZLLL.LIZIZ >= 1.0d) {
                    this.LJIILL.add(c1265940iwHLIZLLL);
                } else {
                    return;
                }
            }
            i = iIndexOf + 1;
        }
    }

    public final void LJ() {
        Iterator<C1265940iwH> it = this.LJIILL.iterator();
        while (it.hasNext()) {
            C1265940iwH next = it.next();
            String str = next.LIZ;
            double d = next.LIZIZ;
            if (str.contains("kworker")) {
                this.LJIJ += d;
            } else if (str.contains("kswapd")) {
                this.LJIILLIIL += d;
            } else if (str.contains("mmcqd")) {
                this.LJIIZILJ += d;
            } else if (str.contains("system_server")) {
                this.LJIJI += d;
            } else if (str.contains("lmkd")) {
                this.LJIJJ += d;
            } else if (str.contains("dex2oat")) {
                this.LJIJJLI.add(Double.valueOf(d));
            }
        }
    }

    public final void LJI(JSONObject jSONObject) {
        try {
            jSONObject.put("kswapd", this.LJIILLIIL);
            jSONObject.put("mmcqd", this.LJIIZILJ);
            jSONObject.put("kwork", this.LJIJ);
            jSONObject.put("system_server", this.LJIJI);
            jSONObject.put("lmkd", this.LJIJJ);
            if (!this.LJIJJLI.isEmpty()) {
                JSONArray jSONArray = new JSONArray();
                Iterator<Double> it = this.LJIJJLI.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("dex2oat", jSONArray);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoParser$CpuUsage", "putSpecialProcessToAttribute", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJFF(JSONObject jSONObject, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (!z) {
            str = "user2";
        } else {
            str = "user";
        }
        try {
            jSONObject.put(str, this.LJIIJ);
            if (!z) {
                str2 = "sys2";
            } else {
                str2 = "sys";
            }
            jSONObject.put(str2, this.LJIIJJI);
            if (!z) {
                str3 = "iowait2";
            } else {
                str3 = "iowait";
            }
            jSONObject.put(str3, this.LJIIL);
            if (!z) {
                str4 = "irq2";
            } else {
                str4 = "irq";
            }
            jSONObject.put(str4, this.LJIILIIL);
            if (!z) {
                str5 = "softirq2";
            } else {
                str5 = "softirq";
            }
            jSONObject.put(str5, this.LJIILJJIL);
            C1265940iwH c1265940iwHLIZ = LIZ();
            if (c1265940iwHLIZ != null) {
                if (!z) {
                    str7 = "minor2";
                } else {
                    str7 = "minor";
                }
                jSONObject.put(str7, c1265940iwHLIZ.LJ);
                if (!z) {
                    str8 = "major2";
                } else {
                    str8 = "major";
                }
                jSONObject.put(str8, c1265940iwHLIZ.LJFF);
            }
            if (!z) {
                str6 = "after_cpu_list";
            } else {
                str6 = "before_cpu_list";
            }
            jSONObject.put(str6, LIZIZ());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoParser$CpuUsage", "putFooterToAttribute", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final C1265940iwH LIZLLL(int i, int i2, String str) throws NumberFormatException {
        int i3;
        int iIndexOf;
        int i4 = i + 2;
        int iIndexOf2 = str.indexOf(37, i4);
        C1265940iwH c1265940iwH = null;
        if (iIndexOf2 >= 0 && iIndexOf2 <= i2) {
            double d = Double.parseDouble(str.substring(i4, iIndexOf2));
            int i5 = iIndexOf2 + 2;
            int iIndexOf3 = str.indexOf(47, i5);
            if (iIndexOf3 >= 0 && iIndexOf3 <= i2) {
                int i6 = Integer.parseInt(str.substring(i5, iIndexOf3));
                int i7 = iIndexOf3 + 1;
                int iIndexOf4 = str.indexOf(": ", i7);
                if (iIndexOf4 >= 0 && iIndexOf4 <= i2) {
                    c1265940iwH = new C1265940iwH(i6, str.substring(i7, iIndexOf4), d);
                    if (i6 == this.LJIL.LIZLLL && (iIndexOf = str.indexOf("% user + ", (i3 = iIndexOf4 + 2))) >= 0 && iIndexOf <= i2) {
                        c1265940iwH.LIZJ = Double.parseDouble(str.substring(i3, iIndexOf));
                        int i8 = iIndexOf + 9;
                        int iIndexOf5 = str.indexOf("% kernel", i8);
                        if (iIndexOf5 >= 0 && iIndexOf5 <= i2) {
                            c1265940iwH.LIZLLL = Double.parseDouble(str.substring(i8, iIndexOf5));
                            int iIndexOf6 = str.indexOf("faults: ", iIndexOf5);
                            if (iIndexOf6 >= 0 && iIndexOf6 <= i2) {
                                int i9 = iIndexOf6 + 8;
                                int iIndexOf7 = str.indexOf(" minor", i9);
                                if (iIndexOf7 > 0 && iIndexOf7 < i2) {
                                    c1265940iwH.LJ = Long.parseLong(str.substring(i9, iIndexOf7));
                                    i9 = iIndexOf7 + 7;
                                }
                                int iIndexOf8 = str.indexOf(" major", i9);
                                if (iIndexOf8 > 0 && iIndexOf8 < i2) {
                                    c1265940iwH.LJFF = Long.parseLong(str.substring(i9, iIndexOf8));
                                }
                            }
                        }
                    }
                }
            }
        }
        return c1265940iwH;
    }

    public C1265340ivJ(C1265260ivB c1265260ivB, String str, int[] iArr) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        double d;
        double d2;
        double d3;
        double d4;
        this.LJIL = c1265260ivB;
        this.LIZ = str;
        boolean z = false;
        int i = iArr[0];
        int i2 = iArr[1];
        this.LIZIZ = i2;
        this.LIZJ = iArr[2];
        this.LIZLLL = iArr[3];
        C1266370iwy c1266370iwy = new C1266370iwy(str.substring(i, i2));
        String strLIZ4 = c1266370iwy.LIZ("CPU usage from ", "ms");
        if (strLIZ4 != null && (strLIZ = c1266370iwy.LIZ(" to ", "ms")) != null && (strLIZ2 = c1266370iwy.LIZ(" ", " ")) != null && (strLIZ3 = c1266370iwy.LIZ("(", " t")) != null && c1266370iwy.LIZ("o ", ")") != null) {
            try {
                this.LJ = Long.parseLong(strLIZ4);
                this.LJFF = Long.parseLong(strLIZ);
                this.LJII = "ago".equals(strLIZ2);
                this.LJI = strLIZ3;
                C1266370iwy c1266370iwy2 = new C1266370iwy(this.LIZ.substring(this.LIZJ, this.LIZLLL));
                String strLIZ5 = c1266370iwy2.LIZ(null, "% TOTAL:");
                if (strLIZ5 != null) {
                    String strLIZ6 = c1266370iwy2.LIZ(" ", "% user");
                    if (strLIZ6 != null) {
                        c1266370iwy2.LIZIZ += 2;
                    }
                    String strLIZ7 = c1266370iwy2.LIZ(" ", "% kernel");
                    if (strLIZ7 != null) {
                        c1266370iwy2.LIZIZ += 2;
                    }
                    String strLIZ8 = c1266370iwy2.LIZ(" ", "% iowait");
                    if (strLIZ8 != null) {
                        c1266370iwy2.LIZIZ += 2;
                    }
                    String strLIZ9 = c1266370iwy2.LIZ(" ", "% irq");
                    if (strLIZ9 != null) {
                        c1266370iwy2.LIZIZ += 2;
                    }
                    String strLIZ10 = c1266370iwy2.LIZ(" ", "% softirq");
                    try {
                        this.LJIIIZ = Double.parseDouble(strLIZ5);
                        if (strLIZ6 == null) {
                            d = 0.0d;
                        } else {
                            d = Double.parseDouble(strLIZ6);
                        }
                        this.LJIIJ = d;
                        if (strLIZ7 == null) {
                            d2 = 0.0d;
                        } else {
                            d2 = Double.parseDouble(strLIZ7);
                        }
                        this.LJIIJJI = d2;
                        if (strLIZ8 == null) {
                            d3 = 0.0d;
                        } else {
                            d3 = Double.parseDouble(strLIZ8);
                        }
                        this.LJIIL = d3;
                        if (strLIZ9 == null) {
                            d4 = 0.0d;
                        } else {
                            d4 = Double.parseDouble(strLIZ9);
                        }
                        this.LJIILIIL = d4;
                        this.LJIILJJIL = strLIZ10 != null ? Double.parseDouble(strLIZ10) : 0.0d;
                        z = true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.anr1.AnrInfoParser$CpuUsage", "parseFooterLine", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.anr1.AnrInfoParser$CpuUsage", "parseHeaderLine", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        this.LJIIIIZZ = z;
    }
}
