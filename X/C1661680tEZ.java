package X;

import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0tEZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1661680tEZ {
    public InterfaceC1662260tFV LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public boolean LJFF;
    public final C1661890tEu LIZLLL = new C1661890tEu();
    public int LJ = -1;
    public final CopyOnWriteArrayList<InterfaceC20181113r4> LJI = new CopyOnWriteArrayList<>();

    public final void LIZJ(boolean z) {
        InterfaceC1664750tJW configSetter;
        InterfaceC1664750tJW configSetter2;
        this.LIZIZ = z;
        if (z) {
            InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
            if (interfaceC1662260tFV != null && (configSetter2 = interfaceC1662260tFV.getConfigSetter()) != null) {
                configSetter2.mute();
                return;
            }
            return;
        }
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.LIZ;
        if (interfaceC1662260tFV2 == null || (configSetter = interfaceC1662260tFV2.getConfigSetter()) == null) {
            return;
        }
        configSetter.unmute();
    }

    public final boolean LIZIZ(String str) {
        Object value;
        C1661690tEa<Boolean> c1661690tEa = this.LIZLLL.LIZ;
        c1661690tEa.LIZ(str);
        LiveData liveData = (LiveData) ((LinkedHashMap) c1661690tEa.LIZIZ).get(str);
        if (liveData == null || (value = liveData.getValue()) == null) {
            value = c1661690tEa.LIZ;
        }
        return ((Boolean) value).booleanValue();
    }

    public final void LIZ(InterfaceC20091213cZ interfaceC20091213cZ) {
        Integer numValueOf = null;
        if (interfaceC20091213cZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player");
            InterfaceC1662260tFV interfaceC1662260tFV = this.LIZ;
            if (interfaceC1662260tFV != null) {
                numValueOf = Integer.valueOf(interfaceC1662260tFV.hashCode());
            }
            sb.append(numValueOf);
            sb.append(" attachPlayerHost host is null return");
            ALog.i("slides_clip", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("player");
        InterfaceC1662260tFV interfaceC1662260tFV2 = this.LIZ;
        if (interfaceC1662260tFV2 != null) {
            numValueOf = Integer.valueOf(interfaceC1662260tFV2.hashCode());
        }
        sb2.append(numValueOf);
        sb2.append(" attachPlayerHost ");
        sb2.append(interfaceC20091213cZ.hashCode());
        ALog.i("slides_clip", StringBuilderCache.release(sb2));
        InterfaceC1662260tFV interfaceC1662260tFV3 = this.LIZ;
        if (interfaceC1662260tFV3 != null) {
            interfaceC1662260tFV3.LIZLLL(interfaceC20091213cZ);
        }
        this.LJ = interfaceC20091213cZ.hashCode();
    }
}
