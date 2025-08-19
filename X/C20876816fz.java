package X;

import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.16fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20876816fz {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20876816fz.class, "missingFrameCheckTime", "getMissingFrameCheckTime()J", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20876816fz.class, "illegalFrameCheckTime", "getIllegalFrameCheckTime()J", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20876816fz.class, "waitingFrameCheckTime", "getWaitingFrameCheckTime()J", 0);
        Reflection.property1(propertyReference1Impl3);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public static void LIZ(int i, String str, String str2, JSONObject jSONObject) {
        String strLIZIZ;
        C20882316gs c20882316gsLLLLJ;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20882316gsLLLLJ = interfaceC20901816k1LJIIJ.LLLLJ()) != null) {
            strLIZIZ = c20882316gsLLLLJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C20881316gi.LIZLLL(jSONObject, "link_type", strLIZIZ);
        C20939316q4 c20939316q4LJJIIJZLJL = C20901916k2.LJJIIJZLJL();
        if (c20939316q4LJJIIJZLJL != null) {
            c20939316q4LJJIIJZLJL.LIZJ(jSONObject);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": ");
        sb.append(jSONObject);
        C21223317um.LIZJ(4, "ttlive_anchor_link_frame", StringBuilderCache.release(sb), null);
        HashMap map = new HashMap();
        map.put("business_api_name", str);
        map.put("android_event_key", str);
        InterfaceC20945216r1 interfaceC20945216r1LJJJLZIJ = C20901916k2.LJJJLZIJ();
        if (interfaceC20945216r1LJJJLZIJ != null) {
            interfaceC20945216r1LJJJLZIJ.LJ("ttlive_multilinker_business_api_call", LiveTracingMonitorKt.EventModule.MULTI_LINKER, i, str2, map, jSONObject);
        }
    }
}
