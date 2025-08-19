package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GSS, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GSS {
    public String LIZJ;
    public String LJ;
    public boolean LJFF;
    public String LIZ = "icon";
    public Number LIZIZ = 1;
    public String LIZLLL = "life_icon_click";
    public int LJI = -1;

    public final boolean LIZIZ() {
        if (!Intrinsics.areEqual((Object) this.LIZIZ, (Object) 2) && !Intrinsics.areEqual((Object) this.LIZIZ, (Object) 3)) {
            return false;
        }
        return true;
    }

    public final Map<String, String> LIZ() {
        boolean z;
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        String str = this.LJ;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                Map mapLIZIZ = C600502Fs.LIZIZ(new JSONObject(this.LJ));
                Intrinsics.checkNotNull(mapLIZIZ, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.l.goo1.man.cou21", "apqp", "java/lang/Exception", ProfileManager.VERSION);
                if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                    LiveLifeSaaSUtil.LJ().e("CouponMigrationInfo", e);
                }
            }
        }
        String str2 = this.LIZJ;
        if (str2 == null || str2.length() == 0) {
            z2 = true;
        }
        if (!z2) {
            linkedHashMap.put("filter_coupon_ids", this.LIZJ);
        }
        return linkedHashMap;
    }
}
