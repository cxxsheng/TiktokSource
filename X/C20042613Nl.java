package X;

import com.ss.android.ugc.lib.video.bitrate.regulator.BitrateNotMatchException;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20042613Nl implements InterfaceC20042713Nm {
    @Override // X.InterfaceC20042713Nm
    public final void LIZ(InterfaceC20043313Ns interfaceC20043313Ns) {
    }

    @Override // X.InterfaceC20042713Nm
    public final C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
        C13NP c13np = new C13NP();
        c13np.f = "Lowest";
        if (list != null && !list.isEmpty()) {
            C13NO c13no = list.get(0);
            for (C13NO c13no2 : list) {
                if (c13no2.getBitRate() < c13no.getBitRate()) {
                    c13no = c13no2;
                }
            }
            c13np.d = c13no.getBitRate();
            c13np.a = c13no;
            c13np.c = 2;
            return c13np;
        }
        c13np.b = new BitrateNotMatchException(0, "bitrate list is empty...");
        return c13np;
    }
}
