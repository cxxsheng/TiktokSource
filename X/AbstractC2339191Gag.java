package X;

import com.bytedance.android.marketing.sdk.api.ServiceBuilder;
import com.bytedance.android.marketing.sdk.impl.data.ECMarketingDataCenter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2339191Gag {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Object LJ;
    public long LJFF;

    public abstract String LIZ();

    public void LIZIZ() {
        String strLJ;
        ServiceBuilder serviceBuilder = (ServiceBuilder) ((LinkedHashMap) ECMarketingDataCenter.LIZIZ).get(this.LIZJ);
        String str = this.LIZ;
        String str2 = this.LIZIZ;
        String strLIZ = LIZ();
        String strLIZIZ = null;
        if (serviceBuilder != null) {
            strLJ = C2339071GaU.LJ(serviceBuilder);
            strLIZIZ = C2339071GaU.LIZIZ(serviceBuilder);
        } else {
            strLJ = null;
        }
        C2339041GaR.LIZLLL(str, str2, strLIZ, strLJ, strLIZIZ);
    }

    public void LIZJ(Map<String, ? extends Object> map, InterfaceC618620O8b callback) {
        String string;
        String string2;
        String string3;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (map == null) {
            callback.onFailed("params 为空");
            return;
        }
        Object obj = map.get("rit");
        String string4 = null;
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        this.LIZ = string;
        Object obj2 = map.get("compName");
        if (obj2 != null) {
            string2 = obj2.toString();
        } else {
            string2 = null;
        }
        this.LIZIZ = string2;
        Object obj3 = map.get("pageId");
        if (obj3 != null) {
            string3 = obj3.toString();
        } else {
            string3 = null;
        }
        this.LIZJ = string3;
        this.LJ = map.get("data");
        Object obj4 = map.get("bizId");
        if (obj4 != null) {
            string4 = obj4.toString();
        }
        this.LIZLLL = string4;
        Object obj5 = map.get("timestamp");
        if (obj5 != null) {
            if (obj5 instanceof Long) {
                this.LJFF = ((Number) obj5).longValue();
            } else if (obj5 instanceof Integer) {
                this.LJFF = ((Number) obj5).intValue();
            }
        }
        LIZIZ();
    }
}
