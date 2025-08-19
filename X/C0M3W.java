package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0M3W, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M3W extends AbstractC559790Lqg {
    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Map map;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof IMUser) {
            Object obj = this.LIZ;
            if (TypeIntrinsics.isMutableMap(obj) && (map = (Map) obj) != null && C1748690vUu.LIZ((String) map.get(item.getUidS()))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
