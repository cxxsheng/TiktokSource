package X;

import android.app.ActivityManager;
import android.os.Debug;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.performance.IPerformanceCacheData;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aKR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934960aKR implements IPerformanceCacheData {
    public static final /* synthetic */ int LLIIJLIL = 0;
    public boolean LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJI;
    public int LJIIJ;
    public boolean LJJIL;
    public int LJJIZ;
    public boolean LJJJI;
    public Map<String, String> LJJJJZI;
    public boolean LJJL;
    public boolean LJLJJI;
    public List<Long> LJLJL;
    public int LJZ;
    public ActivityManager LJZI;
    public boolean LLIIJI;
    public String LJFF = "";
    public long LJII = -1;
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;
    public volatile AtomicLong LJIIJJI = new AtomicLong(0);
    public double LJIIL = -1.0d;
    public double LJIILIIL = -1.0d;
    public double LJIILJJIL = -1.0d;
    public double LJIILL = -1.0d;
    public final HashMap<String, Double> LJIILLIIL = new HashMap<>();
    public double LJIIZILJ = -1.0d;
    public long LJIJ = -1;
    public long LJIJI = -1;
    public long LJIJJ = -1;
    public long LJIJJLI = -1;
    public long LJIL = -1;
    public long LJJ = -1;
    public long LJJI = -1;
    public long LJJIFFI = -1;
    public long LJJII = -1;
    public long LJJIII = -1;
    public long LJJIIJ = -1;
    public long LJJIIJZLJL = -1;
    public long LJJIIZ = -1;
    public long LJJIIZI = -1;
    public long LJJIJ = -1;
    public long LJJIJIIJI = -1;
    public long LJJIJIIJIL = -1;
    public long LJJIJIL = -1;
    public long LJJIJL = -1;
    public long LJJIJLIJ = -1;
    public float LJJJ = -1.0f;
    public double LJJJIL = -1.0d;
    public double LJJJJ = -1.0d;
    public String LJJJJI = "";
    public String LJJJJIZL = "";
    public String LJJJJJ = "";
    public int LJJJJJL = -1;
    public int LJJJJL = -1;
    public double LJJJJLI = -1.0d;
    public double LJJJJLL = -1.0d;
    public final HashMap<String, String> LJJJJZ = new HashMap<>();
    public int LJJJLIIL = -1;
    public int LJJJLL = -1;
    public int LJJJLZIJ = -1;
    public int LJJJZ = -1;
    public int LJJLI = -1;
    public int LJJLIIIIJ = -1;
    public double LJJLIIIJ = -1.0d;
    public double LJJLIIIJILLIZJL = -1.0d;
    public double LJJLIIIJJI = -1.0d;
    public float LJJLIIIJJIZ = -1.0f;
    public int LJJLIIIJL = -1;
    public float LJJLIIIJLJLI = -1.0f;
    public float LJJLIIIJLLLLLLLZ = -1.0f;
    public float LJJLIIJ = -1.0f;
    public final List<Float> LJJLIL = new ArrayList();
    public float LJJLJ = 60.0f;
    public float LJJLJLI = -1.0f;
    public float LJJLL = -1.0f;
    public float LJJZ = -1.0f;
    public float LJJZZI = -1.0f;
    public float LJJZZIII = -1.0f;
    public float LJL = -1.0f;
    public float LJLI = -1.0f;
    public float LJLIIIL = -1.0f;
    public float LJLIIL = -1.0f;
    public float LJLIL = -1.0f;
    public float LJLILLLLZI = -1.0f;
    public float LJLJI = -1.0f;
    public String LJLJJL = "";
    public long LJLJJLL = -1;
    public float LJLJLJ = -1.0f;
    public long LJLJLLL = -1;
    public float LJLL = -1.0f;
    public long LJLLI = -1;
    public float LJLLILLLL = -1.0f;
    public double LJLLJ = -1.0d;
    public double LJLLL = -1.0d;
    public double LJLLLL = -1.0d;
    public double LJLLLLLL = -1.0d;
    public String LJLZ = "";
    public final ActivityManager.MemoryInfo LJZL = new ActivityManager.MemoryInfo();
    public long LL = -1;
    public long LLD = -1;
    public long LLF = -1;
    public long LLFF = -1;
    public int LLFFF = -1;
    public float LLFII = -1.0f;
    public float LLFZ = -1.0f;
    public float LLI = -1.0f;
    public float LLIFFJFJJ = -1.0f;
    public float LLII = -1.0f;
    public float LLIIII = -1.0f;
    public float LLIIIILZ = -1.0f;
    public float LLIIIJ = -1.0f;
    public float LLIIIL = -1.0f;
    public final float LLIIIZ = -1.0f;

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceCacheData
    public final long getRoomId() {
        return this.LJII;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceCacheData
    public final void resetStreamType() {
        this.LJFF = "";
    }

    public final void LIZJ() {
        C935220aKr c935220aKr = C639660OwD.LIZ;
        this.LJJJLIIL = c935220aKr.LJ;
        this.LJJJLL = c935220aKr.LJIIJ;
        this.LJJJLZIJ = c935220aKr.LJFF;
        this.LJJJZ = c935220aKr.LJII;
        this.LJJL = c935220aKr.LJIIIIZZ;
        this.LJJLI = c935220aKr.LJI;
        this.LJJLIIIIJ = c935220aKr.LJIIIZ;
        this.LJJLIIIJ = C935850aLs.LJII(C1621630sBy.LJI());
        this.LJJLIIIJILLIZJL = C935850aLs.LJI(C1621630sBy.LJI());
        this.LJJLIIIJJI = C935850aLs.LJFF(C1621630sBy.LJI());
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceCacheData
    public final boolean isDataValid() {
        float f = this.LJJLIIJ;
        long j = this.LJLLI;
        long j2 = this.LJLJLLL + j;
        float f2 = this.LJLLILLLL;
        float f3 = this.LJLJLJ + f2;
        float f4 = this.LJJLL;
        float f5 = this.LJJLJLI;
        float f6 = 0;
        if (Float.compare(f, f6) <= 0 || j2 < 0 || Float.compare(f3, f6) < 0 || j < 0 || Float.compare(f2, f6) < 0) {
            return false;
        }
        float f7 = 1;
        if (Float.compare(f4, f7) >= 0 || Float.compare(f5, f7) >= 0) {
            return false;
        }
        return true;
    }

    public final void LIZ(boolean z) {
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C930600aDP c930600aDPM6;
        this.LIZ = z;
        if (z) {
            C04QB hostService = TTLiveSDKContext.getHostService();
            boolean z2 = false;
            if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (c930600aDPM6 = interfaceC1485280oe3LJIIIIZZ.m6()) != null && c930600aDPM6.LIZ) {
                z2 = true;
            }
            this.LIZLLL = z2;
        }
    }

    public final void LIZLLL(Map<String, Double> map) {
        double dDoubleValue;
        Double d;
        Double d2;
        double dDoubleValue2 = -1.0d;
        if (map != null && (d2 = map.get("cpu_rate")) != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = -1.0d;
        }
        this.LJIIL = dDoubleValue;
        if (map != null && (d = map.get("cpu_speed")) != null) {
            dDoubleValue2 = d.doubleValue();
        }
        this.LJIILIIL = dDoubleValue2;
        C935140aKj.LIZ().getClass();
    }

    public final void LJFF(int i) {
        ActivityManager activityManager;
        this.LJJIZ = i;
        if (this.LJZI == null) {
            Object systemService = C1621630sBy.LJI().getSystemService("activity");
            if (systemService instanceof ActivityManager) {
                activityManager = (ActivityManager) systemService;
            } else {
                activityManager = null;
            }
            this.LJZI = activityManager;
        }
        ActivityManager activityManager2 = this.LJZI;
        if (activityManager2 != null) {
            activityManager2.getMemoryInfo(this.LJZL);
            ActivityManager.MemoryInfo memoryInfo = this.LJZL;
            this.LJJIJIL = memoryInfo.totalMem;
            this.LJJIJL = memoryInfo.availMem;
            this.LJJIJLIJ = memoryInfo.threshold;
            this.LJJIL = memoryInfo.lowMemory;
        }
    }

    public final void LJII(long j) {
        boolean z;
        float f = this.LJLLILLLL;
        float f2 = this.LJLJLJ;
        float f3 = j;
        float f4 = (f + f2) / f3;
        this.LJJLJLI = f4;
        this.LJJLL = f2 / f3;
        this.LJJZ = this.LJLL / f3;
        this.LJJZZI = f / f3;
        this.LJJZZIII = this.LJL / f3;
        this.LJLI = this.LJLIIIL / f3;
        this.LJLIIL = this.LJLIL / f3;
        this.LJLILLLLZI = this.LJLJI / f3;
        if (f4 > 0.0f) {
            z = true;
        } else {
            z = false;
        }
        this.LJLJJI = z;
        this.LJLJJLL = j;
    }

    public final void LJI(Map<String, Long> map) {
        long jLongValue;
        float fLongValue;
        Long l;
        Long l2;
        if (map != null && (l2 = map.get("video_render_stall_count")) != null) {
            jLongValue = l2.longValue();
        } else {
            jLongValue = -1;
        }
        this.LJLLI = jLongValue;
        if (map != null && (l = map.get("video_render_stall_duration")) != null) {
            fLongValue = l.longValue();
        } else {
            fLongValue = -1.0f;
        }
        this.LJLLILLLL = fLongValue;
        if (map != null) {
            Long l3 = map.get("net_stall_count");
            if (l3 != null) {
                l3.longValue();
            }
            Long l4 = map.get("net_stall_duration");
            if (l4 != null) {
                l4.longValue();
            }
            Long l5 = map.get("audio_stall_count");
            if (l5 != null) {
                l5.longValue();
            }
            Long l6 = map.get("audio_stall_duration");
            if (l6 != null) {
                l6.longValue();
            }
        }
    }

    public final void LIZIZ(Map<String, Long> map) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        long jLongValue7;
        long jLongValue8;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        Long l7;
        Long l8;
        Long l9;
        long jLongValue9 = -1;
        if (map != null && (l9 = map.get("mem_pss_total")) != null) {
            jLongValue = l9.longValue();
        } else {
            jLongValue = -1;
        }
        this.LJIJ = jLongValue;
        if (map != null && (l8 = map.get("mem_pss_dalvik")) != null) {
            jLongValue2 = l8.longValue();
        } else {
            jLongValue2 = -1;
        }
        this.LJIJI = jLongValue2;
        if (map != null && (l7 = map.get("mem_pss_native")) != null) {
            jLongValue3 = l7.longValue();
        } else {
            jLongValue3 = -1;
        }
        this.LJIJJ = jLongValue3;
        if (map != null && (l6 = map.get("mem_vmsize")) != null) {
            jLongValue4 = l6.longValue();
        } else {
            jLongValue4 = -1;
        }
        this.LJIJJLI = jLongValue4;
        if (map != null && (l5 = map.get("mem_java_total")) != null) {
            jLongValue5 = l5.longValue();
        } else {
            jLongValue5 = -1;
        }
        this.LJIL = jLongValue5;
        if (map != null && (l4 = map.get("mem_java_free")) != null) {
            jLongValue6 = l4.longValue();
        } else {
            jLongValue6 = -1;
        }
        this.LJJ = jLongValue6;
        if (map != null && (l3 = map.get("mem_java_used")) != null) {
            jLongValue7 = l3.longValue();
        } else {
            jLongValue7 = -1;
        }
        this.LJJI = jLongValue7;
        if (map != null && (l2 = map.get("mem_graphics")) != null) {
            jLongValue8 = l2.longValue();
        } else {
            jLongValue8 = -1;
        }
        this.LJJIIZ = jLongValue8;
        if (map != null && (l = map.get("mem_java_max")) != null) {
            jLongValue9 = l.longValue();
        }
        this.LJJIFFI = jLongValue9;
        this.LJJII = (jLongValue9 - this.LJIL) + this.LJJ;
        this.LJJIII = Debug.getNativeHeapFreeSize();
        C935140aKj.LIZ().getClass();
    }

    public final void LJ(Map<String, Long> map) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        Long l;
        Long l2;
        Long l3;
        Long l4;
        Long l5;
        Long l6;
        long jLongValue6 = -1;
        if (map != null && (l6 = map.get("mem_summary_java_heap")) != null) {
            jLongValue = l6.longValue();
        } else {
            jLongValue = -1;
        }
        this.LJJIIJ = jLongValue;
        if (map != null && (l5 = map.get("mem_summary_native_heap")) != null) {
            jLongValue2 = l5.longValue();
        } else {
            jLongValue2 = -1;
        }
        this.LJJIIJZLJL = jLongValue2;
        if (map != null && (l4 = map.get("mem_summary_code")) != null) {
            jLongValue3 = l4.longValue();
        } else {
            jLongValue3 = -1;
        }
        this.LJJIIZI = jLongValue3;
        if (map != null && (l3 = map.get("mem_summary_stack")) != null) {
            jLongValue4 = l3.longValue();
        } else {
            jLongValue4 = -1;
        }
        this.LJJIJ = jLongValue4;
        if (map != null && (l2 = map.get("mem_summary_system")) != null) {
            jLongValue5 = l2.longValue();
        } else {
            jLongValue5 = -1;
        }
        this.LJJIJIIJI = jLongValue5;
        if (map != null && (l = map.get("mem_summary_private_other")) != null) {
            jLongValue6 = l.longValue();
        }
        this.LJJIJIIJIL = jLongValue6;
        C935140aKj.LIZ().getClass();
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceCacheData
    public final void setupReportParams(Map<String, String> reportParams) {
        String str;
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        long j = this.LJLLI + this.LJLJLLL;
        float f = this.LJLLILLLL + this.LJLJLJ;
        if (this.LJIIJJI.get() <= 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        reportParams.put("is_first_start", str);
        reportParams.put("avg_fps", String.valueOf(this.LJJLIIJ));
        reportParams.put("video_stall_count", String.valueOf(this.LJLLI));
        reportParams.put("video_stall_duration", String.valueOf(this.LJLLILLLL));
        reportParams.put("ui_stall_count", String.valueOf(this.LJLJLLL));
        reportParams.put("ui_stall_duration", String.valueOf(this.LJLJLJ));
        reportParams.put("video_ui_total_stall_rate", String.valueOf(this.LJJLJLI));
        reportParams.put("ui_total_stall_rate", String.valueOf(this.LJJLL));
        reportParams.put("video_total_stall_rate", String.valueOf(this.LJJZZI));
        reportParams.put("ui_slight_stall_rate", String.valueOf(this.LJLI));
        reportParams.put("ui_moderate_stall_rate", String.valueOf(this.LJLIIL));
        reportParams.put("ui_serious_stall_rate", String.valueOf(this.LJLILLLLZI));
        reportParams.put("ui_stall_duration_sum", String.valueOf(f));
        reportParams.put("ui_stall_count_sum", String.valueOf(j));
        reportParams.put("room_id", String.valueOf(this.LJII));
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceCacheData
    public final void setupPrefDataForStart(long j, boolean z) {
        LIZ(z);
        this.LJIIJJI.getAndIncrement();
        this.LJII = j;
    }

    public final void LJIIIIZZ(double d, JSONObject jSONObject) throws NumberFormatException {
        float f;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        float f2;
        float f3;
        long j;
        long j2;
        long j3;
        float f4;
        int size;
        float f5 = (float) d;
        this.LJJLIIJ = f5;
        synchronized (this) {
            if (((ArrayList) this.LJJLIL).size() >= 4 && (size = ((ArrayList) this.LJJLIL).size() - 4) >= 0) {
                int i = 0;
                while (true) {
                    ((ArrayList) this.LJJLIL).remove(0);
                    if (i == size) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            ((ArrayList) this.LJJLIL).add(Float.valueOf(f5));
            f = 0.0f;
            if (((ArrayList) this.LJJLIL).size() == 4) {
                Iterator it = ((ArrayList) this.LJJLIL).iterator();
                float fFloatValue = 0.0f;
                while (it.hasNext()) {
                    fFloatValue += ((Number) it.next()).floatValue();
                }
                this.LJJLJ = fFloatValue / 4;
            }
        }
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        this.LJLJJL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            float fLIZ = C0BSE.LIZ();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNull(itKeys);
            f3 = 0.0f;
            j = 0;
            j2 = 0;
            j3 = 0;
            float f6 = 0.0f;
            f4 = 0.0f;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Intrinsics.checkNotNull(next);
                int i2 = Integer.parseInt(next);
                int iOptInt = jSONObject.optInt(next);
                if (1 <= i2) {
                    if (i2 < 3) {
                        f6 += i2 * iOptInt * fLIZ;
                    } else if (3 <= i2) {
                        if (i2 < 7) {
                            j2 += iOptInt;
                            f4 += i2 * iOptInt * fLIZ;
                        } else if (7 <= i2) {
                            if (i2 < 14) {
                                j3 += iOptInt;
                                f3 += i2 * iOptInt * fLIZ;
                            } else {
                                j += iOptInt;
                                f += i2 * iOptInt * fLIZ;
                            }
                        }
                    }
                }
            }
            f2 = f;
            f = f6;
        } else {
            f2 = 0.0f;
            f3 = 0.0f;
            j = 0;
            j2 = 0;
            j3 = 0;
            f4 = 0.0f;
        }
        this.LJL = f;
        this.LJLIIIL = f4;
        this.LJLIL = f3;
        this.LJLJI = f2;
        this.LJLJLLL = j2 + j3 + j;
        this.LJLJLJ = f4 + f3 + f2;
        this.LJLL = f + f4 + f3 + f2;
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPerformanceCacheData
    public final void setupPrefDataForStop(double d, JSONObject jSONObject, Map<String, Long> map, long j) throws NumberFormatException {
        LJIIIIZZ(d, jSONObject);
        LJI(map);
        if (j > 0) {
            LJII(j);
        }
    }
}
