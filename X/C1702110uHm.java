package X;

import android.util.LruCache;
import com.bytedance.apm.ApmAgent;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImFluencyCheckerExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0uHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702110uHm {
    public static final C1703230uJa LIZ;
    public static final boolean LIZIZ;
    public static final long LIZJ;
    public static final int LIZLLL;
    public static final long LJ;
    public static final LruCache<Long, C1702140uHp> LJFF;
    public static final LruCache<Long, Long> LJI;
    public static final C1702800uIt LJII;
    public static InterfaceC1702230uHy LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0uHy, X.0uIt] */
    static {
        boolean zLIZ;
        long jLongValue;
        int iLIZIZ;
        long jLongValue2;
        Long lLIZLLL;
        Long lLIZJ;
        ImFluencyCheckerExperiment.LIZ.getClass();
        C1703230uJa c1703230uJa = (C1703230uJa) ImFluencyCheckerExperiment.LIZJ.getValue();
        LIZ = c1703230uJa;
        if (c1703230uJa != null) {
            zLIZ = c1703230uJa.LIZ();
        } else {
            zLIZ = false;
        }
        LIZIZ = zLIZ;
        if (c1703230uJa != null && (lLIZJ = c1703230uJa.LIZJ()) != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 3;
        }
        LIZJ = jLongValue;
        if (c1703230uJa != null) {
            iLIZIZ = c1703230uJa.LIZIZ();
        } else {
            iLIZIZ = 3;
        }
        LIZLLL = iLIZIZ;
        if (c1703230uJa != null && (lLIZLLL = c1703230uJa.LIZLLL()) != null) {
            jLongValue2 = lLIZLLL.longValue();
        } else {
            jLongValue2 = 10;
        }
        LJ = jLongValue2;
        LJFF = new LruCache<>(10);
        LJI = new LruCache<>(10);
        if (c1703230uJa != null && C568800MCl.LJFF() && zLIZ) {
            ?? r0 = new InterfaceC1702230uHy() { // from class: X.0uIt
                @Override // X.InterfaceC1702230uHy
                public final void LIZ(Message message, int i) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("conversationType", String.valueOf(message.getConversationType()));
                    linkedHashMap.put("refreshCount", String.valueOf(i));
                    Map<String, String> map = C2033707rA.LIZ;
                    ApmAgent.monitorEvent("Fluency_Check", null, new JSONObject(MapsKt__MapsKt.plus(map, linkedHashMap)), null);
                    Map mapAsMutableMap = TypeIntrinsics.asMutableMap(map);
                    if (mapAsMutableMap != null) {
                        mapAsMutableMap.clear();
                    }
                    C1703230uJa c1703230uJa2 = C1702110uHm.LIZ;
                }
            };
            LJIIIIZZ = r0;
            LJII = r0;
        }
    }
}
