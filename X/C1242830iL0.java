package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.model.TMContentDetectionItem;
import com.bytedance.timon.network.trans.detect.config.TransDetectConfigManager;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iL0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242830iL0 {
    public static final Map<TMContentDetectionItem, C385301Uy> LIZ = new ConcurrentHashMap();
    public static final Map<TMContentDetectionItem, Integer> LIZIZ = new ConcurrentHashMap();
    public static final ArrayList<String> LIZJ = new ArrayList<>();

    public static void LIZ(JsonArray jsonArray) {
        try {
            ArrayList<String> arrayList = LIZJ;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(jsonArray, 10));
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement it2 = it.next();
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                arrayList2.add(it2.getAsString());
            }
            arrayList.addAll(arrayList2);
        } catch (UnsupportedOperationException e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.n.trans.detect.det19.HighFreqCacheManager", "in", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
        }
    }

    public static boolean LIZIZ(TMContentDetectionItem tMContentDetectionItem) {
        int iIntValue;
        if (TransDetectConfigManager.LJI.contains(tMContentDetectionItem.LIZ())) {
            return false;
        }
        Integer num = (Integer) ((ConcurrentHashMap) LIZIZ).get(tMContentDetectionItem);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue >= 100) {
            return false;
        }
        Iterator it = ((ConcurrentHashMap) LIZ).keySet().iterator();
        while (it.hasNext()) {
            if (((TMContentDetectionItem) it.next()).equals(tMContentDetectionItem)) {
                return true;
            }
        }
        return false;
    }
}
