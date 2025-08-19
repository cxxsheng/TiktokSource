package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.15ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20639015ij {
    public static boolean LIZ() {
        Long lLJFF = FamiliarTabService.INSTANCE.getFamiliarTabStatics().LJFF();
        if (lLJFF != null) {
            if (SystemClock.elapsedRealtime() - lLJFF.longValue() > PageSessionHandleDelay.DEFAULT) {
                return true;
            }
            return false;
        }
        return false;
    }
}
