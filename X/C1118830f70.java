package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f70, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118830f70 {
    public static boolean LIZIZ;
    public static final C1118830f70 LIZ = new C1118830f70();
    public static final ConcurrentHashMap<String, AbstractC1118840f71> LIZJ = new ConcurrentHashMap<>();

    public final synchronized void LIZIZ() {
        if (LIZIZ) {
            return;
        }
        LIZJ.putAll(C1118530f6W.LIZ());
        ALog.i("DesktopSignalController", "DesktopSignalController finish init");
        LIZIZ = true;
    }

    public final List<DesktopSignal> LIZ(String str, String consumerScene) {
        List<DesktopSignal> listLIZ;
        Intrinsics.checkNotNullParameter(consumerScene, "consumerScene");
        LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Retrieving signal infos for consumerScene: ");
        sb.append(consumerScene);
        ALog.i("DesktopSignalController", StringBuilderCache.release(sb));
        AbstractC1118840f71 abstractC1118840f71 = LIZJ.get(consumerScene);
        if (abstractC1118840f71 == null || (listLIZ = abstractC1118840f71.LIZ(str, consumerScene)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZ;
    }

    public static void LIZJ(String str, List signal, String operationType) {
        C1118830f70 c1118830f70 = LIZ;
        Intrinsics.checkNotNullParameter(signal, "signal");
        Intrinsics.checkNotNullParameter(operationType, "operationType");
        c1118830f70.LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : signal) {
            String consumerScene = ((DesktopSignal) obj).getConsumerScene();
            Object arrayList = linkedHashMap.get(consumerScene);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(consumerScene, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            List list = (List) entry.getValue();
            AbstractC1118840f71 abstractC1118840f71 = LIZJ.get(str2);
            if (abstractC1118840f71 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Processing signals for consumerScene: ");
                sb.append(str2);
                ALog.i("DesktopSignalController", StringBuilderCache.release(sb));
                abstractC1118840f71.LIZIZ(str, operationType, list, true);
            }
        }
    }
}
