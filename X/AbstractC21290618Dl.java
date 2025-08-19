package X;

import com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.AwemeToolFeedbackECode;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.strategy.AwemeToolFeedbackInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Dl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21290618Dl extends AbstractC21290718Dm {
    @Override // X.AbstractC21290718Dm
    public final long LIZLLL() {
        return TimeUnit.HOURS.toMillis(2L);
    }

    public final List<AwemeToolFeedbackInfo> LJ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZLLL();
        C21290918Do.LIZ.getClass();
        List listLIZIZ = C21290918Do.LIZIZ(jCurrentTimeMillis, "record_start");
        List listLIZIZ2 = C21290918Do.LIZIZ(jCurrentTimeMillis, "record_error");
        List listLIZIZ3 = C21290918Do.LIZIZ(jCurrentTimeMillis, "record_success");
        List listLIZIZ4 = C21290918Do.LIZIZ(jCurrentTimeMillis, "camera_start");
        List listLIZIZ5 = C21290918Do.LIZIZ(jCurrentTimeMillis, "camera_error");
        List listLIZIZ6 = C21290918Do.LIZIZ(jCurrentTimeMillis, "camera_success");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = listLIZIZ2.iterator();
        while (it.hasNext()) {
            arrayList2.add(new AwemeToolFeedbackECode(((C1786300wTZ) it.next()).LIZLLL, null));
        }
        arrayList.add(new AwemeToolFeedbackInfo("record", listLIZIZ.size(), listLIZIZ3.size(), 0, arrayList2));
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listLIZIZ5.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new AwemeToolFeedbackECode(((C1786300wTZ) it2.next()).LIZLLL, null));
        }
        arrayList.add(new AwemeToolFeedbackInfo("camera start", listLIZIZ4.size(), listLIZIZ6.size(), 0, arrayList3));
        return arrayList;
    }

    @Override // X.AbstractC21290718Dm
    public final boolean LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        switch (type.hashCode()) {
            case -2122358630:
                if (!type.equals("record_error")) {
                    return false;
                }
                return true;
            case -2109385996:
                if (!type.equals("record_start")) {
                    return false;
                }
                return true;
            case -785402647:
                if (!type.equals("camera_success")) {
                    return false;
                }
                return true;
            case -603764626:
                if (!type.equals("camera_error")) {
                    return false;
                }
                return true;
            case -590791992:
                if (!type.equals("camera_start")) {
                    return false;
                }
                return true;
            case 134640149:
                if (!type.equals("record_success")) {
                    return false;
                }
                return true;
            default:
                return false;
        }
    }
}
