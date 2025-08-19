package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy;

/* renamed from: X.19WB, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19WB implements IPlayStrategy {
    public static volatile C19WB LIZIZ = null;
    public static volatile boolean LIZJ = true;
    public boolean LIZ;

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public boolean canHandle() {
        return NetworkStateManager.getInstance().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.freeflowcard.strategy.IPlayStrategy
    public boolean shouldPlay(boolean z) {
        if (ABManager.getInstance().getIntValue(false, "is_wifi_toast", 31744, 0) == 0 || C1786450wTo.LJ().LJFF()) {
            return true;
        }
        if (!LIZJ) {
            if (this.LIZ) {
                return true;
            }
            this.LIZ = true;
            return false;
        }
        return LIZJ;
    }
}
