package X;

import android.content.Context;
import com.bytedance.ies.xbridge.XBridgePlatformType;

/* renamed from: X.0p3A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1500850p3A extends AbstractC1500810p36 {
    @Override // X.AbstractC1500810p36
    public final void LIZ(C1500820p37 c1500820p37, C1500840p39 c1500840p39, XBridgePlatformType xBridgePlatformType) {
        String str = c1500820p37.LIZ;
        Integer num = c1500820p37.LIZIZ;
        Context contextLIZJ = C1513410pNQ.LIZJ(getContextProviderFactory());
        if (contextLIZJ == null) {
            c1500840p39.LIZ();
            return;
        }
        if (num != null) {
            num.intValue();
            C1543300q9d.LJ(contextLIZJ, str, 1);
        } else {
            C1543300q9d.LJ(contextLIZJ, str, 0);
        }
        c1500840p39.LIZIZ(new C1500860p3B(), "");
    }
}
