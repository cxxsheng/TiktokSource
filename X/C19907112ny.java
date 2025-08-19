package X;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19907112ny {
    public final List<C19907012nx> LIZ;

    public C19907112ny(List<C19907012nx> timingInfoList) {
        Intrinsics.checkNotNullParameter(timingInfoList, "timingInfoList");
        this.LIZ = timingInfoList;
    }

    public final C19906912nw LIZ(String curTrigger, JSONObject metrics) {
        Intrinsics.checkNotNullParameter(curTrigger, "curTrigger");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Iterator<C19907012nx> it = this.LIZ.iterator();
        boolean z = false;
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().LIZIZ, curTrigger)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() == -1) {
            z = true;
        }
        if (!z) {
            C19907012nx c19907012nx = this.LIZ.get(numValueOf.intValue());
            long jOptLong = metrics.optLong(curTrigger) - metrics.optLong(c19907012nx.LIZ);
            if (jOptLong > 0) {
                return new C19906912nw(c19907012nx.LIZJ, jOptLong);
            }
        }
        return null;
    }
}
