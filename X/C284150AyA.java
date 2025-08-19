package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0AyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284150AyA {
    public static RevSeiFrame LIZ(String str, boolean z, int i) {
        boolean z2;
        Object obj;
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        if (str != null && str.length() != 0) {
            if (!z && Intrinsics.areEqual(new RevSeiFrame(str).LJIILIIL(), Boolean.TRUE) && !PadConfigUtils.LIZ()) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "app_data"));
                    jSONObject2.put("grids", jSONObject2.get("horizontal_grids"));
                    jSONObject.put("app_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.pl.ven.lin.RevSeiFrame$Companion", "obt", "java/lang/Exception", ProfileManager.VERSION);
                    String strLIZ = C284160AyB.LIZ(e);
                    if (strLIZ == null) {
                        strLIZ = "empty error msg";
                    }
                    ALogger.e("Change Grids Info Error", strLIZ);
                }
            }
            int iHashCode = str.hashCode();
            Map<Integer, RevSeiFrame> map = RevSeiFrame.LJJIIJZLJL;
            Integer numValueOf = Integer.valueOf(iHashCode);
            Intrinsics.checkNotNullParameter(map, "<this>");
            if (map.containsKey(numValueOf)) {
                obj = ((LinkedHashMap) map).get(numValueOf);
            } else {
                obj = null;
            }
            RevSeiFrame revSeiFrame = (RevSeiFrame) obj;
            if (revSeiFrame == null) {
                RevSeiFrame revSeiFrame2 = new RevSeiFrame(str);
                if (z2) {
                    List<RevSeiFrame> list = RevSeiFrame.LJJIIZ;
                    ArrayList arrayList = (ArrayList) list;
                    if (arrayList.size() > 5) {
                        map.remove(Integer.valueOf(((Number) ((RevSeiFrame) CollectionsKt__MutableCollectionsKt.removeFirst(list)).LIZIZ.getValue()).intValue()));
                    }
                    map.put(Integer.valueOf(((Number) revSeiFrame2.LIZIZ.getValue()).intValue()), revSeiFrame2);
                    arrayList.add(revSeiFrame2);
                    return revSeiFrame2;
                }
                return revSeiFrame2;
            }
            return revSeiFrame;
        }
        return RevSeiFrame.LJJIIJ.getValue();
    }
}
