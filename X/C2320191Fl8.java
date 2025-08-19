package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.HashMap;

/* renamed from: X.1Fl8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320191Fl8 {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public String LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJ;
    public long LJIIJJI;
    public String LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public String LJIJ;

    public final String LIZJ() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        new StringBuilder();
        String str = "T";
        if (this.LIZ) {
            obj = "T";
        } else {
            obj = "F";
        }
        Long lValueOf = Long.valueOf(this.LIZIZ);
        Long lValueOf2 = Long.valueOf(this.LIZJ);
        if (this.LIZLLL) {
            obj2 = "T";
        } else {
            obj2 = "F";
        }
        Long lValueOf3 = Long.valueOf(this.LJ);
        Long lValueOf4 = Long.valueOf(this.LJFF);
        String str2 = this.LJI;
        if (this.LJII) {
            obj3 = "T";
        } else {
            obj3 = "F";
        }
        String str3 = this.LJIIIIZZ;
        if (this.LJIIIZ) {
            obj4 = "T";
        } else {
            obj4 = "F";
        }
        Integer numValueOf = Integer.valueOf(this.LJIIJ);
        Long lValueOf5 = Long.valueOf(this.LJIIJJI);
        String str4 = this.LJIIL;
        if (this.LJIILIIL) {
            obj5 = "T";
        } else {
            obj5 = "F";
        }
        Long lValueOf6 = Long.valueOf(this.LJIILJJIL);
        Long lValueOf7 = Long.valueOf(this.LJIILL);
        String str5 = this.LJIILLIIL;
        String str6 = this.LJIJ;
        if (!this.LJIIZILJ) {
            str = "F";
        }
        return O.C(obj, "#", lValueOf, "#", lValueOf2, "#", obj2, "#", lValueOf3, "#", lValueOf4, "#", str2, "#", obj3, "#", str3, "#", obj4, "#", numValueOf, "#", lValueOf5, "#", str4, "#", obj5, "#", lValueOf6, "#", lValueOf7, "#", str5, "#", str6, "#", str);
    }

    public C2320191Fl8(boolean z) {
        this.LJI = "";
        this.LJIIIIZZ = "";
        this.LJIIL = "";
        this.LJIILLIIL = "";
        this.LJIJ = "";
        this.LIZ = z;
        this.LIZIZ = System.currentTimeMillis();
    }

    public C2320191Fl8(String[] strArr) {
        this.LJI = "";
        this.LJIIIIZZ = "";
        this.LJIIL = "";
        this.LJIILLIIL = "";
        this.LJIJ = "";
        this.LIZ = TextUtils.equals("T", strArr[0]);
        this.LIZIZ = Long.parseLong(strArr[1]);
        this.LIZJ = Long.parseLong(strArr[2]);
        this.LIZLLL = TextUtils.equals("T", strArr[3]);
        this.LJ = Long.parseLong(strArr[4]);
        this.LJFF = Long.parseLong(strArr[5]);
        this.LJI = strArr[6];
        this.LJII = TextUtils.equals("T", strArr[7]);
        this.LJIIIIZZ = strArr[8];
        this.LJIIIZ = TextUtils.equals("T", strArr[9]);
        this.LJIIJ = Integer.parseInt(strArr[10]);
        this.LJIIJJI = Long.parseLong(strArr[11]);
        this.LJIIL = strArr[12];
        this.LJIILIIL = TextUtils.equals("T", strArr[13]);
        this.LJIILJJIL = Long.parseLong(strArr[14]);
        this.LJIILL = Long.parseLong(strArr[15]);
        this.LJIILLIIL = strArr[16];
        this.LJIJ = strArr[17];
        this.LJIIZILJ = TextUtils.equals("T", strArr[18]);
    }

    public final void LIZIZ(int i, String str) {
        String str2;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
        if (this.LIZ) {
            if (this.LIZLLL) {
                if (this.LJII) {
                    if (this.LJIIIZ) {
                        if (this.LJIIZILJ) {
                            str2 = "R14";
                        } else {
                            str2 = "R13";
                        }
                    } else if (this.LJIILIIL) {
                        if (this.LJIIZILJ) {
                            str2 = "R12";
                        } else {
                            str2 = "R11";
                        }
                    } else {
                        str2 = "R10";
                    }
                } else if (this.LJIILIIL) {
                    if (this.LJIIZILJ) {
                        str2 = "R9";
                    } else {
                        str2 = "R8";
                    }
                } else {
                    str2 = "R7";
                }
            } else if (this.LJIILIIL) {
                if (this.LJIIZILJ) {
                    str2 = "R6";
                } else {
                    str2 = "R5";
                }
            } else {
                str2 = "R4";
            }
        } else if (this.LJIILIIL) {
            if (this.LJIIZILJ) {
                str2 = "R3";
            } else {
                str2 = "R2";
            }
        } else {
            str2 = "R1";
        }
        HashMap map = new HashMap();
        map.put("pkg", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(i);
        map.put(MicroConstants.Key.VERSION, StringBuilderCache.release(sb));
        map.put("route", str2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(jCurrentTimeMillis);
        map.put("time", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(this.LJIIJ);
        map.put("alg", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("");
        sb4.append(this.LJ);
        map.put("time_down_patch", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("");
        sb5.append(this.LJIIJJI);
        map.put("time_apply", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("");
        sb6.append(this.LJIILJJIL);
        map.put("time_down_full", StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("");
        sb7.append(this.LJFF);
        map.put("length_patch", StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("");
        sb8.append(this.LJIILL);
        map.put("length_full", StringBuilderCache.release(sb8));
        map.put("fail_down_patch", this.LJI);
        map.put("fail_verify_patch", this.LJIIIIZZ);
        map.put("fail_apply", this.LJIIL);
        map.put("fail_down_full", this.LJIILLIIL);
        map.put("fail_verify_full", this.LJIJ);
        C2319901Fkf.LIZJ.onDownloadEvent("morpheus_download_process", map);
    }

    public final void LIZ(int i, int i2, long j, long j2, boolean z) {
        this.LJIIIZ = z;
        this.LJIIJ = i;
        this.LJIILL = j;
        this.LJIIJJI = j2;
        if (i2 > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i2);
            this.LJIIL = StringBuilderCache.release(sb);
        }
    }
}
