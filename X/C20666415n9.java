package X;

import com.ss.android.ugc.aweme.share.command.Schema;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20666415n9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(Map logParams) {
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        C1027220cjF.LIZIZ().getECShareMonitorService().endMetric("share_reflow_monitor", "dialog_duration");
        C1027220cjF.LIZIZ().getECShareMonitorService().LIZJ(logParams);
        C1027220cjF.LIZIZ().getECShareMonitorService().endMetric("share_reflow_monitor", "duration");
        C1027220cjF.LIZIZ().getECShareMonitorService().LIZIZ();
    }

    public static Map LIZ(Map map, Map dialogEventMap) {
        Set<Map.Entry> setEntrySet;
        Intrinsics.checkNotNullParameter(dialogEventMap, "dialogEventMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(dialogEventMap);
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static void LIZIZ(Schema schema, String type, String command, Map map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(command, "command");
        if (schema != null) {
            C1027220cjF.LIZIZ().getShareService().LJIILJJIL(schema, type, command, map);
        }
    }

    public static void LIZLLL(Schema schema, String type, String command, Map map) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(command, "command");
        if (schema != null) {
            C1027220cjF.LIZIZ().getShareService().LJIIZILJ(schema, type, command, map);
        }
    }
}
