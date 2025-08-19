package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067440dm7 {
    public static final C1067440dm7 LIZ = new C1067440dm7();

    @JvmStatic
    public static final String LJFF(InterfaceC1067450dm8 trackNode) {
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        C03B7 c03b7 = new C03B7();
        LIZ(trackNode, c03b7);
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), c03b7.LIZ);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    @JvmStatic
    public static final void LIZ(InterfaceC1067450dm8 trackNode, C03B7 trackParams) {
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        do {
            trackNode.w9(trackParams);
            InterfaceC1067450dm8 interfaceC1067450dm8ReferrerTrackNode = trackNode.referrerTrackNode();
            if (interfaceC1067450dm8ReferrerTrackNode != null) {
                interfaceC1067450dm8ReferrerTrackNode.w9(trackParams);
            }
            trackNode = trackNode.parentTrackNode();
        } while (trackNode != null);
    }

    @JvmStatic
    public static final Map<String, Object> LIZIZ(InterfaceC1067450dm8 trackNode, List<String> groups) {
        Intrinsics.checkNotNullParameter(trackNode, "trackNode");
        Intrinsics.checkNotNullParameter(groups, "groups");
        C03B7 c03b7 = new C03B7();
        LIZ(trackNode, c03b7);
        return LIZJ(c03b7, groups);
    }

    @JvmStatic
    public static final Map<String, Object> LIZJ(C03B7 trackParams, List<String> groups) {
        Intrinsics.checkNotNullParameter(trackParams, "trackParams");
        Intrinsics.checkNotNullParameter(groups, "groups");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map map = (Map) ((LinkedHashMap) trackParams.LIZ).get("default");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        if (!groups.isEmpty()) {
            Map<String, Map<String, Object>> map2 = trackParams.LIZ;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : ((LinkedHashMap) map2).entrySet()) {
                if (groups.contains(entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            Iterator it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                for (Map.Entry entry3 : ((Map) ((Map.Entry) it.next()).getValue()).entrySet()) {
                    linkedHashMap.put(entry3.getKey(), entry3.getValue());
                }
            }
        }
        return linkedHashMap;
    }
}
