package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerGrayALogExperiment;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.client.DVideoClient;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerClientRecyclerExperiment;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1684210tou {
    public static final HashMap<String, InterfaceC1684230tow> LIZ = new HashMap<>();
    public static final C1684240tox LIZIZ = new C1684240tox();
    public static boolean LIZJ;

    public static InterfaceC1684230tow LJ(QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        String key = String.valueOf(System.identityHashCode(uiManager));
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ.get(key);
    }

    public static InterfaceC1684230tow LIZ(DClientConfig dClientConfig) {
        InterfaceC1684230tow interfaceC1684230tow;
        C969860bEj c969860bEj = DPlayerClientRecyclerExperiment.LIZ;
        if (DPlayerClientRecyclerExperiment.LIZIZ(dClientConfig.LIZ)) {
            C1684240tox c1684240tox = LIZIZ;
            c1684240tox.getClass();
            if (DPlayerClientRecyclerExperiment.LIZIZ(dClientConfig.LIZ)) {
                LinkedList linkedList = (LinkedList) ((LinkedHashMap) c1684240tox.LIZ).get(dClientConfig.LIZIZ());
                if (linkedList != null && (interfaceC1684230tow = (InterfaceC1684230tow) linkedList.poll()) != null) {
                    interfaceC1684230tow.LIZIZ(dClientConfig);
                    return interfaceC1684230tow;
                }
            }
            return new DVideoClient(dClientConfig);
        }
        return new DVideoClient(dClientConfig);
    }

    public static InterfaceC1684230tow LIZLLL(DClientConfig config) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1684230tow interfaceC1684230towLIZ = LIZ(config);
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("desc = ");
        String str = config.LJIIJ.LJIIIIZZ;
        if (str != null) {
            strLIZ = StringExtKt.LIZ(6, str);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        DPlayerLogger.LJIIJ(config, "DVideoClientManager", "createClientNoCache", StringBuilderCache.release(sb), null, 48);
        return interfaceC1684230towLIZ;
    }

    public static void LJFF(String key) {
        int size;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap<String, InterfaceC1684230tow> map = LIZ;
        InterfaceC1684230tow interfaceC1684230towRemove = map.remove(key);
        if (interfaceC1684230towRemove == null) {
            return;
        }
        DClientConfig dClientConfigLJJIII = interfaceC1684230towRemove.LJJIII();
        C969860bEj c969860bEj = DPlayerClientRecyclerExperiment.LIZ;
        if (DPlayerClientRecyclerExperiment.LIZIZ(dClientConfigLJJIII.LIZ)) {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key:");
            sb.append(key);
            sb.append(", cache size = ");
            sb.append(map.size());
            sb.append(" , recycle pool size = ");
            C1684240tox c1684240tox = LIZIZ;
            String type = dClientConfigLJJIII.LIZIZ();
            c1684240tox.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            LinkedList linkedList = (LinkedList) ((LinkedHashMap) c1684240tox.LIZ).get(type);
            if (linkedList != null) {
                size = linkedList.size();
            } else {
                size = 0;
            }
            sb.append(size);
            DPlayerLogger.LJIIJ(dClientConfigLJJIII, "DVideoClientManager", "recycleClientToPool", StringBuilderCache.release(sb), null, 48);
            if (!DPlayerClientRecyclerExperiment.LIZIZ(dClientConfigLJJIII.LIZ)) {
                interfaceC1684230towRemove.release();
                return;
            }
            String strLIZIZ = dClientConfigLJJIII.LIZIZ();
            LinkedList<InterfaceC1684230tow> linkedList2 = (LinkedList) ((LinkedHashMap) c1684240tox.LIZ).get(strLIZIZ);
            if (linkedList2 == null) {
                if (c1684240tox.LIZ.size() > DPlayerClientRecyclerExperiment.LIZ().LIZIZ()) {
                    interfaceC1684230towRemove.release();
                    return;
                } else {
                    linkedList2 = new LinkedList<>();
                    c1684240tox.LIZ.put(strLIZIZ, linkedList2);
                }
            }
            if (Intrinsics.areEqual(strLIZIZ, "client_config_default")) {
                iLIZLLL = DPlayerClientRecyclerExperiment.LIZ().LIZJ();
            } else {
                iLIZLLL = DPlayerClientRecyclerExperiment.LIZ().LIZLLL();
            }
            if (linkedList2.size() > iLIZLLL) {
                interfaceC1684230towRemove.release();
                return;
            } else {
                interfaceC1684230towRemove.LJ();
                linkedList2.offer(interfaceC1684230towRemove);
                return;
            }
        }
        DPlayerLogger dPlayerLogger2 = DPlayerLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key:");
        sb2.append(key);
        sb2.append(", cache size = ");
        sb2.append(map.size());
        DPlayerLogger.LJIIJ(dClientConfigLJJIII, "DVideoClientManager", "releaseClient", StringBuilderCache.release(sb2), null, 48);
        interfaceC1684230towRemove.release();
    }

    public static C1684220tov LIZJ(ViewGroup container, DClientConfig config) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        QUIManager qUIManager = new QUIManager();
        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(config, -1, null);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(dVideoContainerModule, context);
        container.addView(qUIManager.rootView());
        InterfaceC1684230tow interfaceC1684230towLJ = LJ(qUIManager);
        Intrinsics.checkNotNull(interfaceC1684230towLJ);
        return new C1684220tov(qUIManager, interfaceC1684230towLJ);
    }

    public static InterfaceC1684230tow LIZIZ(String key, DClientConfig config) {
        String strLIZ;
        int size;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        if (((Boolean) DPlayerGrayALogExperiment.LIZ.getValue()).booleanValue() && !LIZJ) {
            HashMap<String, InterfaceC1684230tow> map = LIZ;
            if (map.size() > 20) {
                LIZJ = true;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                int i = 1;
                for (Map.Entry<String, InterfaceC1684230tow> entry : map.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('s');
                    sb.append(i);
                    linkedHashMap.put(StringBuilderCache.release(sb), entry.getValue().LJJIII().LIZ.getValue());
                    i++;
                }
                DPlayerLogger.LIZJ(DPlayerLogger.LIZ, "client cache err", null, linkedHashMap, true, 2);
            }
        }
        InterfaceC1684230tow interfaceC1684230towLIZ = LIZ(config);
        HashMap<String, InterfaceC1684230tow> map2 = LIZ;
        map2.put(key, interfaceC1684230towLIZ);
        DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key:");
        sb2.append(key);
        sb2.append(", desc = ");
        String str = config.LJIIJ.LJIIIIZZ;
        if (str != null) {
            strLIZ = StringExtKt.LIZ(6, str);
        } else {
            strLIZ = null;
        }
        sb2.append(strLIZ);
        sb2.append(", cache size = ");
        sb2.append(map2.size());
        sb2.append(" , recycle pool size = ");
        C1684240tox c1684240tox = LIZIZ;
        String type = config.LIZIZ();
        c1684240tox.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        LinkedList linkedList = (LinkedList) ((LinkedHashMap) c1684240tox.LIZ).get(type);
        if (linkedList != null) {
            size = linkedList.size();
        } else {
            size = 0;
        }
        sb2.append(size);
        DPlayerLogger.LJIIJ(config, "DVideoClientManager", "createClient", StringBuilderCache.release(sb2), null, 48);
        return interfaceC1684230towLIZ;
    }
}
