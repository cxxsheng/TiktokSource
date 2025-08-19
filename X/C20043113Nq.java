package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.lib.video.bitrate.regulator.BitrateNotMatchException;
import com.ss.android.ugc.lib.video.bitrate.regulator.Shift;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.13Nq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20043113Nq extends AbstractC20043513Nu {
    public Shift[] LJ;

    public C20043113Nq(InterfaceC20043213Nr interfaceC20043213Nr) {
        super(interfaceC20043213Nr);
    }

    public final int LJ(Map<String, Object> map) {
        Object obj = map.get("internet_speed");
        if (obj != null) {
            return ((Integer) obj).intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC20042713Nm
    public C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
        Shift[] shiftArr;
        List<? extends InterfaceC20043413Nt> list2;
        InterfaceC20043413Nt next;
        InterfaceC20043313Ns interfaceC20043313Ns;
        Object obj;
        C13NP c13np = new C13NP();
        c13np.f = "Speed";
        if (list != null && !list.isEmpty()) {
            InterfaceC20043313Ns interfaceC20043313Ns2 = this.LIZLLL;
            C20042913No c20042913No = null;
            if (interfaceC20043313Ns2 != null) {
                int iLJ = LJ(map);
                double dFloatValue = (iLJ > 0 && (obj = map.get("bitrate_adjust_factor_speed")) != null) ? iLJ * ((Float) obj).floatValue() : iLJ;
                if (dFloatValue > 0.0d && (interfaceC20043313Ns = this.LIZLLL) != null) {
                    c20042913No = new C20042913No(Math.max((interfaceC20043313Ns.LIZJ() * dFloatValue * dFloatValue * dFloatValue) + (this.LIZLLL.LIZLLL() * dFloatValue * dFloatValue) + (this.LIZLLL.LJ() * dFloatValue) + this.LIZLLL.LIZIZ(), this.LIZLLL.getMinBitrate()), true);
                    double dFloatValue2 = c20042913No.LIZ;
                    if (map.get("bitrate_adjust_factor_calc") != null) {
                        dFloatValue2 *= ((Float) r0).floatValue();
                    }
                    c20042913No.LIZ = dFloatValue2;
                }
                c13np.e.append("autoBitrateSet ");
                c13np.f = interfaceC20043313Ns2.LIZ();
            } else if (this.LIZJ != null) {
                double dLJ = LJ(map);
                if (dLJ > 0.0d && (list2 = this.LIZJ) != null && list2.size() != 0) {
                    Iterator<? extends InterfaceC20043413Nt> it = this.LIZJ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next != null && dLJ <= next.getSpeed()) {
                                break;
                            }
                        } else {
                            List<? extends InterfaceC20043413Nt> list3 = this.LIZJ;
                            next = list3.get(list3.size() - 1);
                            if (next != null) {
                                break;
                            }
                        }
                    }
                    c20042913No = new C20042913No(next.getBitrate(), true);
                }
                c13np.e.append("bandwidthSets ");
            } else {
                double dLJ2 = LJ(map);
                if (dLJ2 > 0.0d && (shiftArr = this.LJ) != null) {
                    double d = Double.MAX_VALUE;
                    Shift shift = null;
                    for (Shift shift2 : shiftArr) {
                        double dAbs = Math.abs(shift2.getMedianThreshold() - dLJ2);
                        if (dAbs < d) {
                            shift = shift2;
                            d = dAbs;
                        }
                    }
                    if (shift != null) {
                        c20042913No = new C20042913No(shift.mRate, false);
                    }
                }
                c13np.e.append("gearSet ");
            }
            if (c20042913No != null) {
                c13np.d = c20042913No.LIZ;
            }
            LIZLLL(c13np, c20042913No, list);
            return c13np;
        }
        c13np.b = new BitrateNotMatchException(0, "bitrate list is empty...");
        c13np.e.append("bitrate list is empty");
        return c13np;
    }

    public final void LIZLLL(C13NP c13np, C20042913No c20042913No, List list) {
        try {
            c13np.a = LIZJ(c13np, c20042913No, list);
        } catch (BitrateNotMatchException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.lib1.vi.bit3.reg2.sel.spe22", "gfal2bacbit1", "com/ss/android/ugc/lib/video/bitrate/regulator/BitrateNotMatchException", ProfileManager.VERSION);
            c13np.b = e;
        }
        if (c13np.a == null) {
            c13np.a = (C13NO) list.get(0);
            c13np.e.append("fallback to index 0 ");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends C13NO> T LIZJ(C13NP c13np, C20042913No c20042913No, List<T> list) throws BitrateNotMatchException {
        boolean z;
        T next = null;
        if (c20042913No == null) {
            InterfaceC20043213Nr interfaceC20043213Nr = this.LIZ;
            if (interfaceC20043213Nr != null) {
                String strLIZIZ = interfaceC20043213Nr.LIZIZ();
                double defaultBitrate = this.LIZ.getDefaultBitrate();
                if (defaultBitrate <= 0.0d) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if (TextUtils.equals(next.getGearName(), strLIZIZ)) {
                            StringBuilder sb = c13np.e;
                            if (sb != null) {
                                sb.append("getDefaultBitrate <= 0 ");
                            }
                        }
                    }
                    StringBuilder sb2 = c13np.e;
                    if (sb2 != null) {
                        sb2.append("getDefaultBitrate null");
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("defaultGearName = ");
                    sb3.append(strLIZIZ);
                    sb3.append(" bitrates = ");
                    sb3.append(list.toString());
                    throw new BitrateNotMatchException(4, StringBuilderCache.release(sb3));
                }
                double d = Double.MAX_VALUE;
                for (T t2 : list) {
                    double dAbs = Math.abs(t2.getBitRate() - defaultBitrate);
                    if (d > dAbs) {
                        next = t2;
                        d = dAbs;
                    }
                }
                StringBuilder sb4 = c13np.e;
                if (sb4 != null) {
                    sb4.append("getDefaultBitrate > 0 ");
                    return next;
                }
                return next;
            }
            StringBuilder sb5 = c13np.e;
            if (sb5 != null) {
                sb5.append("bitrateInfo null gearConfig null ");
            }
            throw new BitrateNotMatchException(6, "gear config is null");
        }
        ArrayList arrayList = new ArrayList();
        if (this.LIZ != null && !list.isEmpty()) {
            Pair<Double, Double> pairLIZJ = this.LIZ.LIZJ();
            Set<String> setLIZ = this.LIZ.LIZ();
            if (pairLIZJ != null && this.LIZ.getDefaultBitrate() > 0.0d) {
                z = true;
            } else {
                z = false;
            }
            for (T t3 : list) {
                if (z) {
                    double bitRate = t3.getBitRate();
                    if (bitRate >= ((Double) pairLIZJ.first).doubleValue() && bitRate <= ((Double) pairLIZJ.second).doubleValue()) {
                        arrayList.add(t3);
                    }
                } else if (setLIZ != null && setLIZ.contains(t3.getGearName())) {
                    arrayList.add(t3);
                }
            }
            if (arrayList.isEmpty()) {
                if (z) {
                    T t4 = null;
                    for (T t5 : list) {
                        if (t4 == null || Math.abs(t5.getBitRate() - this.LIZ.getDefaultBitrate()) < Math.abs(t4.getBitRate() - this.LIZ.getDefaultBitrate())) {
                            t4 = t5;
                        }
                    }
                    arrayList.add(t4);
                } else {
                    arrayList.add(list.get(0));
                }
            }
        }
        if (arrayList.isEmpty()) {
            StringBuilder sb6 = c13np.e;
            if (sb6 != null) {
                sb6.append("bitrateInfo not null bitRates null ");
            }
            throw new BitrateNotMatchException(5, "Intersection bitrate list is empty.");
        }
        if (c20042913No.LIZIZ) {
            double d2 = c20042913No.LIZ;
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                C13NO c13no = (C13NO) it2.next();
                if (next != null) {
                    if (next.getBitRate() > d2) {
                        if (c13no.getBitRate() < next.getBitRate()) {
                        }
                    } else if (d2 < c13no.getBitRate() || c13no.getBitRate() < next.getBitRate()) {
                    }
                }
                next = c13no;
            }
            StringBuilder sb7 = c13np.e;
            if (sb7 != null) {
                sb7.append("findMaxBitrate ");
            }
        } else {
            double d3 = c20042913No.LIZ;
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C13NO c13no2 = (C13NO) it3.next();
                if (next == null || Math.abs(c13no2.getBitRate() - d3) < Math.abs(next.getBitRate() - d3)) {
                    next = c13no2;
                }
            }
            StringBuilder sb8 = c13np.e;
            if (sb8 != null) {
                sb8.append("findNearestBitrate ");
                return next;
            }
        }
        return next;
    }
}
