package X;

import Y.AComparatorS90S0000000_40;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.lib.video.bitrate.regulator.BitrateNotMatchException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.13Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20043013Np implements InterfaceC20042713Nm {
    public InterfaceC20043313Ns LIZ;
    public final InterfaceC20043213Nr LIZIZ;

    @Override // X.InterfaceC20042713Nm
    public final void LIZ(InterfaceC20043313Ns interfaceC20043313Ns) {
        this.LIZ = interfaceC20043313Ns;
    }

    public C20043013Np(C13OK c13ok, C0AQK c0aqk) {
        this.LIZ = c13ok;
        this.LIZIZ = c0aqk;
    }

    @Override // X.InterfaceC20042713Nm
    public final C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
        int iIntValue;
        InterfaceC20043313Ns interfaceC20043313Ns;
        C13NP c13np = new C13NP();
        c13np.f = "DataSaver";
        Object obj = map.get("internet_speed");
        if (obj != null) {
            iIntValue = ((Integer) obj).intValue();
        } else {
            iIntValue = -1;
        }
        double d = iIntValue;
        if (d > 0.0d && (interfaceC20043313Ns = this.LIZ) != null) {
            double d2 = new C20042913No(Math.max((interfaceC20043313Ns.LIZJ() * d * d * d) + (this.LIZ.LIZLLL() * d * d) + (this.LIZ.LJ() * d) + this.LIZ.LIZIZ(), this.LIZ.getMinBitrate()), true).LIZ;
            c13np.d = d2;
            try {
                c13np.a = LIZJ(d2, list);
            } catch (BitrateNotMatchException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.lib1.vi.bit3.reg2.sel.dat46", "sel", "com/ss/android/ugc/lib/video/bitrate/regulator/BitrateNotMatchException", ProfileManager.VERSION);
                c13np.b = e;
            }
            c13np.f = this.LIZ.LIZ();
        }
        if (c13np.a == null) {
            if (list != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList(list);
                Collections.sort(arrayList, new AComparatorS90S0000000_40(14));
                c13np.a = (C13NO) arrayList.get(0);
            } else {
                c13np.b = new BitrateNotMatchException(0, "bitrate list is empty");
                return c13np;
            }
        }
        return c13np;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T extends C13NO> T LIZJ(double d, List<T> list) throws BitrateNotMatchException {
        boolean z;
        ArrayList arrayList = new ArrayList();
        T t2 = null;
        if (this.LIZIZ != null && !list.isEmpty()) {
            Pair<Double, Double> pairLIZJ = this.LIZIZ.LIZJ();
            Set<String> setLIZ = this.LIZIZ.LIZ();
            if (pairLIZJ != null && this.LIZIZ.getDefaultBitrate() > 0.0d) {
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
                        if (t4 == null || Math.abs(t5.getBitRate() - this.LIZIZ.getDefaultBitrate()) < Math.abs(t4.getBitRate() - this.LIZIZ.getDefaultBitrate())) {
                            t4 = t5;
                        }
                    }
                    arrayList.add(t4);
                } else {
                    arrayList.add(list.get(0));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C13NO c13no = (C13NO) it.next();
                if (t2 != null) {
                    if (t2.getBitRate() > d) {
                        if (c13no.getBitRate() < t2.getBitRate()) {
                        }
                    } else if (d < c13no.getBitRate() || c13no.getBitRate() < t2.getBitRate()) {
                    }
                }
                t2 = c13no;
            }
            return t2;
        }
        throw new BitrateNotMatchException(5, "Intersection bitrate list is empty.");
    }
}
