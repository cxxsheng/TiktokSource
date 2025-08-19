package X;

import com.ss.android.ugc.aweme.im.sdk.resource.ActionbarButtonConf;
import com.ss.android.ugc.aweme.im.sdk.resource.DynamicStrategyAcbResult;
import com.ss.android.ugc.aweme.im.sdk.resource.GetDynamicStrategyResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.0v0P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1729780v0P {
    public GetDynamicStrategyResponse LIZ;
    public Map<String, DynamicStrategyAcbResult> LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    public static void LIZ(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ActionbarButtonConf actionbarButtonConf = (ActionbarButtonConf) it.next();
            String strLIZLLL = actionbarButtonConf.LIZLLL();
            if (strLIZLLL == null || strLIZLLL.length() == 0) {
                arrayList.add(actionbarButtonConf);
            }
        }
        list.clear();
        list.addAll(arrayList);
    }
}
