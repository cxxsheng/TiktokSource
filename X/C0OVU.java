package X;

import com.bytedance.android.ec.model.live.ECInteractionCheckParam;
import com.bytedance.android.ec.model.live.ECPromotionInterationData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OVU {
    public volatile boolean LIZ = true;
    public final List<ECPromotionInterationData> LIZIZ = new ArrayList();
    public List<ECPromotionInterationData> LIZJ;

    public final synchronized List<ECPromotionInterationData> LIZIZ() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        arrayList.addAll(this.LIZIZ);
        return arrayList;
    }

    public static boolean LIZ(List list, ECInteractionCheckParam eCInteractionCheckParam) {
        if (eCInteractionCheckParam == null) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0OP6 c0op6 = (C0OP6) it.next();
            if (Intrinsics.areEqual(c0op6.getProductId(), String.valueOf(eCInteractionCheckParam.getProductId()))) {
                if (eCInteractionCheckParam.getIndex() == c0op6.getIronIndex()) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
