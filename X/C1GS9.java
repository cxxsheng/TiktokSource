package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1GS9, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GS9 {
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
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        if (StringUtilsKt.isNonNullOrEmpty(this.LJ)) {
            try {
                Map mapLIZIZ = C600502Fs.LIZIZ(new JSONObject(this.LJ));
                Intrinsics.checkNotNull(mapLIZIZ, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                linkedHashMap = MapsKt__MapsKt.toMutableMap(mapLIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.man.cou21", "apqp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.LIZJ)) {
            linkedHashMap.put("filter_coupon_ids", this.LIZJ);
        }
        return linkedHashMap;
    }
}
