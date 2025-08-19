package X;

import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigDeviceScore;
import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0Mw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588600Mw3 {
    public final List<ECPreloadConfigItemV3> LIZ = new ArrayList();
    public final List<ECPreloadConfigItemV3> LIZIZ = new ArrayList();
    public Double LIZJ;

    static {
        new Object() { // from class: X.0Mw4
        };
    }

    public final void LIZIZ(String schemaType) {
        Object next;
        Intrinsics.checkNotNullParameter(schemaType, "schemaType");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String schemaType2 = ((ECPreloadConfigItemV3) next).getSchemaType();
                if (schemaType2 != null && schemaType2.equals(schemaType)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TypeIntrinsics.asMutableCollection(this.LIZ).remove(next);
    }

    public final boolean LIZ(ECPreloadConfigItemV3 eCPreloadConfigItemV3) {
        Map<String, Integer> androidScoreMap;
        ECPreloadConfigDeviceScore deviceScore = eCPreloadConfigItemV3.getDeviceScore();
        if (deviceScore != null && (androidScoreMap = deviceScore.getAndroidScoreMap()) != null && this.LIZJ != null) {
            Integer num = androidScoreMap.get("min");
            Integer num2 = androidScoreMap.get("max");
            if (num != null) {
                Double d = this.LIZJ;
                Intrinsics.checkNotNull(d);
                if (d.doubleValue() < num.intValue()) {
                    return false;
                }
            }
            if (num2 != null) {
                Double d2 = this.LIZJ;
                Intrinsics.checkNotNull(d2);
                if (d2.doubleValue() >= num2.intValue()) {
                    return false;
                }
            }
        }
        if ((eCPreloadConfigItemV3.getSchema() == null && eCPreloadConfigItemV3.getItemType() == null) || eCPreloadConfigItemV3.getOs() == null) {
            return false;
        }
        List<Integer> os = eCPreloadConfigItemV3.getOs();
        Intrinsics.checkNotNull(os);
        if (!os.contains(1) || eCPreloadConfigItemV3.getPreloadNum() == null) {
            return false;
        }
        Integer preloadNum = eCPreloadConfigItemV3.getPreloadNum();
        Intrinsics.checkNotNull(preloadNum);
        if (preloadNum.intValue() <= 0 || Intrinsics.areEqual(eCPreloadConfigItemV3.getSchemaType(), "search")) {
            return false;
        }
        return true;
    }
}
