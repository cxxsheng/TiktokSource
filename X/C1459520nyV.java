package X;

import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.HashMap;

/* renamed from: X.0nyV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1459520nyV {
    public final HashMap<String, HybridCard> LIZ = new HashMap<>();
    public final HashMap<String, Long> LIZIZ = new HashMap<>();
    public final HashMap<String, String> LIZJ = new HashMap<>();

    public final void LIZ(String str) {
        HybridCard hybridCard = this.LIZ.get(str);
        String str2 = this.LIZJ.get(str);
        Long l = this.LIZIZ.get(str);
        if (l == null || l.longValue() <= 0) {
            l = null;
        }
        if (hybridCard != null && str2 != null && l != null) {
            long jLongValue = l.longValue();
            String str3 = str2;
            HybridCard hybridCard2 = hybridCard;
            IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
            if (iBrowserService != null) {
                iBrowserService.stopLynxCast(hybridCard2, str3, jLongValue);
            }
        }
    }
}
