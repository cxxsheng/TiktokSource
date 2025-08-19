package X;

import com.ss.android.ugc.lib.video.bitrate.regulator.BitrateNotMatchException;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import java.util.Map;

/* renamed from: X.13Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20042813Nn extends C20043113Nq {
    public InterfaceC20042713Nm LJFF;

    public C20042813Nn(InterfaceC20043213Nr interfaceC20043213Nr) {
        super(interfaceC20043213Nr);
    }

    @Override // X.C20043113Nq, X.InterfaceC20042713Nm
    public final C13NP LIZIZ(List<? extends C13NO> list, Map<String, Object> map) {
        Float value;
        C13NP c13np = new C13NP();
        if (list != null && !list.isEmpty()) {
            map.get("source_id");
            Object obj = map.get("KEY_AUTO_BITRATE_SET");
            if (obj instanceof InterfaceC20043313Ns) {
                this.LJFF.LIZ((InterfaceC20043313Ns) obj);
                return this.LJFF.LIZIZ(list, map);
            }
            SmartService service = SmartServiceManager.LIZJ().getService("smart_model_play_selection");
            if (service != null && service.enable()) {
                SmartInputData smartInputData = new SmartInputData();
                smartInputData.importantMap().putAll(map);
                SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                if (smartOutputDataRunSync != null && smartOutputDataRunSync.success() && (value = smartOutputDataRunSync.getValue()) != null) {
                    double dDoubleValue = value.doubleValue();
                    c13np.d = dDoubleValue;
                    LIZLLL(c13np, new C20042913No(dDoubleValue, true), list);
                    String.format("smart select success: calcBitRate:%s, finalBitRate:%s", Double.valueOf(c13np.d), c13np.a);
                    return c13np;
                }
            }
            return this.LJFF.LIZIZ(list, map);
        }
        c13np.b = new BitrateNotMatchException(0, "bitrate list is empty...");
        return c13np;
    }
}
