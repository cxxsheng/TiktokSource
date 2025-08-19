package X;

import android.text.TextUtils;
import android.util.Pair;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13TA, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13TA {
    public Pair<Integer, Integer> LIZ;
    public final List<SimVideoUrlModel> LIZIZ = new CopyOnWriteArrayList();
    public final Map<String, SimVideoUrlModel> LIZJ = new ConcurrentHashMap();
    public final Map<String, SimVideoUrlModel> LIZLLL = new ConcurrentHashMap();
    public List<SimVideoUrlModel> LJ = null;

    static {
        new C13TA();
    }

    public final void LIZ(SimVideoUrlModel simVideoUrlModel) {
        if (!TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
            ((ConcurrentHashMap) this.LIZJ).put(simVideoUrlModel.getSourceId(), simVideoUrlModel);
        }
        if (simVideoUrlModel.hasValidDash()) {
            String strLJII = SessionManager.LJJIIZ.LJII(simVideoUrlModel.getSourceId());
            if (TextUtils.isEmpty(strLJII)) {
                strLJII = simVideoUrlModel.getOriginUri();
            }
            if (!TextUtils.isEmpty(strLJII)) {
                ((ConcurrentHashMap) this.LIZJ).put(strLJII, simVideoUrlModel);
            }
        }
        if (!TextUtils.isEmpty(simVideoUrlModel.getOriginUri())) {
            ((ConcurrentHashMap) this.LIZLLL).put(simVideoUrlModel.getOriginUri(), simVideoUrlModel);
        }
    }

    public final void LIZIZ(int i, int i2) {
        if (i >= 0 && i <= i2) {
            this.LIZ = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }
}
