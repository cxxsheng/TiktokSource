package X;

import Y.AComparatorS64S0000000_10;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HWu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446690HWu {
    public String LIZ;
    public String LIZLLL;
    public long LJFF;
    public List<C446660HWr> LJII;
    public List<C0HXH> LJIIIIZZ;
    public List<C0HXN> LJIIIZ;
    public List<C446680HWt> LJIIJ;
    public List<C0HX2> LJIIJJI;
    public int LJIILJJIL;
    public boolean LJIILL;
    public String LIZIZ = "source_app_package";
    public String LIZJ = "source_app_name";
    public long LJ = C446700HWv.LJIIJJI;
    public int LJI = 2;
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILLIIL = "";

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        String str = this.LIZ;
        int iHashCode12 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str3 = this.LIZJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str4 = this.LIZLLL;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        long j = this.LJ;
        int i4 = (((((i3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJI) * 31;
        List<C446660HWr> list = this.LJII;
        if (list != null) {
            iHashCode5 = ((ArrayList) list).hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        List<C0HXH> list2 = this.LJIIIIZZ;
        if (list2 != null) {
            iHashCode6 = ((ArrayList) list2).hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (i5 + iHashCode6) * 31;
        List<C0HXN> list3 = this.LJIIIZ;
        if (list3 != null) {
            iHashCode7 = ((ArrayList) list3).hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        List<C446680HWt> list4 = this.LJIIJ;
        if (list4 != null) {
            iHashCode8 = ((ArrayList) list4).hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        List<C0HX2> list5 = this.LJIIJJI;
        if (list5 != null) {
            iHashCode9 = ((ArrayList) list5).hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        String str5 = this.LJIIL;
        if (str5 != null) {
            iHashCode10 = str5.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i10 = (i9 + iHashCode10) * 31;
        String str6 = this.LJIILIIL;
        if (str6 != null) {
            iHashCode11 = str6.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i11 = (i10 + iHashCode11) * 31;
        String str7 = this.LJIILLIIL;
        if (str7 != null) {
            iHashCode12 = str7.hashCode();
        }
        return ((i11 + iHashCode12) * 31) + this.LJIILJJIL;
    }

    public final JSONObject LIZJ() {
        String str;
        String str2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package", this.LIZ);
            jSONObject.put("strategy", this.LJI);
            jSONObject.put("source_app_package_key", this.LIZIZ);
            jSONObject.put("source_app_name_key", this.LIZJ);
            jSONObject.put("partner_name", this.LIZLLL);
            jSONObject.put("radical_wakeup_interval_in_second", this.LJ);
            jSONObject.put("last_wake_up_time_in_millisecond", this.LJFF);
            List<C446660HWr> list = this.LJII;
            if (list != null && !((ArrayList) list).isEmpty()) {
                try {
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = ((ArrayList) this.LJII).iterator();
                    while (it.hasNext()) {
                        C446660HWr c446660HWr = (C446660HWr) it.next();
                        if (c446660HWr != null) {
                            jSONArray.put(c446660HWr.LIZIZ());
                        }
                    }
                    jSONObject.put("services", jSONArray);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.all.be.Partner", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            List<C0HXH> list2 = this.LJIIIIZZ;
            if (list2 != null && !((ArrayList) list2).isEmpty()) {
                try {
                    JSONArray jSONArray2 = new JSONArray();
                    Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
                    while (it2.hasNext()) {
                        C0HXH c0hxh = (C0HXH) it2.next();
                        if (c0hxh != null) {
                            jSONArray2.put(c0hxh.LIZIZ());
                        }
                    }
                    jSONObject.put("activities", jSONArray2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.all.be.Partner", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
            List<C0HXN> list3 = this.LJIIIZ;
            if (list3 != null && !((ArrayList) list3).isEmpty()) {
                try {
                    JSONArray jSONArray3 = new JSONArray();
                    Iterator it3 = ((ArrayList) this.LJIIIZ).iterator();
                    while (it3.hasNext()) {
                        C0HXN c0hxn = (C0HXN) it3.next();
                        if (c0hxn != null) {
                            jSONArray3.put(c0hxn.LIZIZ());
                        }
                    }
                    jSONObject.put("providers", jSONArray3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.all.be.Partner", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                }
            }
            List<C446680HWt> list4 = this.LJIIJ;
            if (list4 != null && !((ArrayList) list4).isEmpty()) {
                try {
                    JSONArray jSONArray4 = new JSONArray();
                    Iterator it4 = ((ArrayList) this.LJIIJ).iterator();
                    while (it4.hasNext()) {
                        C446680HWt c446680HWt = (C446680HWt) it4.next();
                        if (c446680HWt != null) {
                            jSONArray4.put(c446680HWt.LIZIZ());
                        }
                    }
                    jSONObject.put("receivers", jSONArray4);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.all.be.Partner", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                }
            }
            List<C0HX2> list5 = this.LJIIJJI;
            if (list5 != null && !((ArrayList) list5).isEmpty()) {
                try {
                    JSONArray jSONArray5 = new JSONArray();
                    Iterator it5 = ((ArrayList) this.LJIIJJI).iterator();
                    while (it5.hasNext()) {
                        C0HX2 c0hx2 = (C0HX2) it5.next();
                        if (c0hx2 != null) {
                            jSONArray5.put(c0hx2.LIZIZ());
                        }
                    }
                    jSONObject.put("components", jSONArray5);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.all.be.Partner", "tj", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
                }
            }
            String str3 = "";
            if (TextUtils.isEmpty(this.LJIIL)) {
                str = "";
            } else {
                str = this.LJIIL;
            }
            jSONObject.put("compose_data_sign", str);
            if (TextUtils.isEmpty(this.LJIILIIL)) {
                str2 = "";
            } else {
                str2 = this.LJIILIIL;
            }
            jSONObject.put("compose_data", str2);
            if (!TextUtils.isEmpty(this.LJIILLIIL)) {
                str3 = this.LJIILLIIL;
            }
            jSONObject.put("pass_through_data", str3);
            jSONObject.put("use_compose_data", this.LJIILJJIL);
            return jSONObject;
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.all.be.Partner", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th6);
            return jSONObject;
        }
    }

    public final boolean LIZ(Context context) {
        if (!this.LJIILL) {
            String str = this.LIZ;
            if (context == null || TextUtils.isEmpty(str) || TextUtils.equals(context.getPackageName(), str)) {
                return false;
            }
        }
        if (this.LJ > 0 && !TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZLLL)) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(JSONObject jSONObject) {
        C0HX2 c0hx2LIZ;
        if (jSONObject == null) {
            return;
        }
        try {
            this.LIZ = jSONObject.optString("package", this.LIZ);
            this.LJI = jSONObject.optInt("strategy", 2);
            this.LIZIZ = jSONObject.optString("source_app_package_key", this.LIZIZ);
            this.LIZJ = jSONObject.optString("source_app_name_key", this.LIZJ);
            this.LIZLLL = jSONObject.optString("partner_name", this.LIZLLL);
            long jOptLong = jSONObject.optLong("radical_wakeup_interval_in_second", this.LJ);
            this.LJ = jOptLong;
            if (!C0HZA.LIZ && jOptLong <= 0) {
                this.LJ = C446700HWv.LJIIJJI;
            }
            long jOptLong2 = jSONObject.optLong("last_wake_up_time_in_millisecond", this.LJFF);
            this.LJFF = jOptLong2;
            if (jOptLong2 < 0) {
                this.LJFF = 0L;
            }
            this.LJII = C446660HWr.LIZ(jSONObject.optJSONArray("services"));
            this.LJIIIIZZ = C0HXH.LIZ(jSONObject.optJSONArray("activities"));
            this.LJIIIZ = C0HXN.LIZ(this.LIZ, jSONObject.optJSONArray("providers"));
            this.LJIIJ = C446680HWt.LIZ(jSONObject.optJSONArray("receivers"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("components");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null && (c0hx2LIZ = C0HX2.LIZ(jSONObjectOptJSONObject)) != null) {
                        arrayList.add(c0hx2LIZ);
                    }
                }
            }
            Collections.sort(arrayList, new AComparatorS64S0000000_10(0));
            this.LJIIJJI = arrayList;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                int i2 = ((C0HX2) it.next()).LIZ;
                if (128 == (i2 & 128) || 256 == (i2 & 256)) {
                    this.LJIILL = true;
                    break;
                }
            }
            this.LJIIL = jSONObject.optString("compose_data_sign", "");
            this.LJIILIIL = jSONObject.optString("compose_data", "");
            this.LJIILLIIL = jSONObject.optString("pass_through_data", "");
            this.LJIILJJIL = jSONObject.optInt("use_compose_data", 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.be.Partner", "paj", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C446690HWu)) {
            return false;
        }
        C446690HWu c446690HWu = (C446690HWu) obj;
        if (this.LJ != c446690HWu.LJ || this.LJI != c446690HWu.LJI) {
            return false;
        }
        String str = this.LIZ;
        if (str != null) {
            if (!str.equals(c446690HWu.LIZ)) {
                return false;
            }
        } else if (c446690HWu.LIZ != null) {
            return false;
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            if (!str2.equals(c446690HWu.LIZIZ)) {
                return false;
            }
        } else if (c446690HWu.LIZIZ != null) {
            return false;
        }
        String str3 = this.LIZJ;
        if (str3 != null) {
            if (!str3.equals(c446690HWu.LIZJ)) {
                return false;
            }
        } else if (c446690HWu.LIZJ != null) {
            return false;
        }
        String str4 = this.LIZLLL;
        if (str4 != null) {
            if (!str4.equals(c446690HWu.LIZLLL)) {
                return false;
            }
        } else if (c446690HWu.LIZLLL != null) {
            return false;
        }
        List<C446660HWr> list = this.LJII;
        if (list != null) {
            if (!((ArrayList) list).equals(c446690HWu.LJII)) {
                return false;
            }
        } else if (c446690HWu.LJII != null) {
            return false;
        }
        List<C0HXH> list2 = this.LJIIIIZZ;
        if (list2 != null) {
            if (!((ArrayList) list2).equals(c446690HWu.LJIIIIZZ)) {
                return false;
            }
        } else if (c446690HWu.LJIIIIZZ != null) {
            return false;
        }
        List<C0HXN> list3 = this.LJIIIZ;
        if (list3 != null) {
            if (!((ArrayList) list3).equals(c446690HWu.LJIIIZ)) {
                return false;
            }
        } else if (c446690HWu.LJIIIZ != null) {
            return false;
        }
        List<C446680HWt> list4 = this.LJIIJ;
        if (list4 != null) {
            if (!((ArrayList) list4).equals(c446690HWu.LJIIJ)) {
                return false;
            }
        } else if (c446690HWu.LJIIJ != null) {
            return false;
        }
        List<C0HX2> list5 = this.LJIIJJI;
        if (list5 != null) {
            if (((ArrayList) list5).equals(c446690HWu.LJIIJJI)) {
                return false;
            }
        } else if (c446690HWu.LJIIJJI != null) {
            return false;
        }
        String str5 = this.LJIIL;
        if (str5 != null) {
            if (!str5.equals(c446690HWu.LJIIL)) {
                return false;
            }
        } else if (c446690HWu.LJIIL != null) {
            return false;
        }
        String str6 = this.LJIILIIL;
        if (str6 != null) {
            if (!str6.equals(c446690HWu.LJIILIIL)) {
                return false;
            }
        } else if (c446690HWu.LJIILIIL != null) {
            return false;
        }
        String str7 = this.LJIILLIIL;
        if (str7 != null) {
            if (!str7.equals(c446690HWu.LJIILLIIL)) {
                return false;
            }
        } else if (c446690HWu.LJIILLIIL != null) {
            return false;
        }
        if (this.LJIILJJIL == c446690HWu.LJIILJJIL) {
            return true;
        }
        return false;
    }
}
