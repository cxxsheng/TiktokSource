package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ruler.bridge_checker.BridgeChecker;
import com.bytedance.ruler.bridge_checker.model.BridgeCallContext;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iWN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249880iWN {
    public static final AtomicLong LIZ = new AtomicLong(-1);
    public static final Gson LIZIZ = new Gson();

    public static final void LIZ() {
        List<String> listLIZIZ;
        List<String> listLIZ;
        List<String> listLIZIZ2;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1249890iWO c1249890iWO = C1249930iWS.LIZ;
        C1249890iWO c1249890iWO2 = (C1249890iWO) settingsManager.getValueSafely("privacy_bridge_config", C1249890iWO.class, c1249890iWO);
        if (c1249890iWO2 != null) {
            c1249890iWO = c1249890iWO2;
        }
        BridgeChecker bridgeChecker = BridgeChecker.LJFF;
        boolean zLIZIZ = c1249890iWO.LIZIZ();
        BridgeCallContext.ContainerType containerType = BridgeCallContext.ContainerType.Lynx;
        bridgeChecker.getClass();
        ConcurrentHashMap<BridgeCallContext.ContainerType, Boolean> concurrentHashMap = BridgeChecker.LIZ;
        concurrentHashMap.put(containerType, Boolean.valueOf(zLIZIZ));
        boolean zLJFF = c1249890iWO.LJFF();
        BridgeCallContext.ContainerType containerType2 = BridgeCallContext.ContainerType.WebView;
        concurrentHashMap.put(containerType2, Boolean.valueOf(zLJFF));
        boolean zLIZ = c1249890iWO.LIZ();
        BridgeCallContext.ContainerType containerType3 = BridgeCallContext.ContainerType.MiniGame;
        concurrentHashMap.put(containerType3, Boolean.valueOf(zLIZ));
        boolean zLJ = c1249890iWO.LJ();
        BridgeCallContext.ContainerType containerType4 = BridgeCallContext.ContainerType.MiniApp;
        concurrentHashMap.put(containerType4, Boolean.valueOf(zLJ));
        BridgeChecker.LIZJ = c1249890iWO.LIZLLL();
        boolean zLJI = c1249890iWO.LJI();
        ConcurrentHashMap<BridgeCallContext.ContainerType, Boolean> concurrentHashMap2 = BridgeChecker.LIZIZ;
        concurrentHashMap2.put(containerType2, Boolean.valueOf(zLJI));
        concurrentHashMap2.put(containerType, Boolean.valueOf(c1249890iWO.LIZJ()));
        BridgeChecker.LJ = String.valueOf(AppContextManager.INSTANCE.getAppId());
        SettingsManager settingsManager2 = SettingsManager.getInstance();
        C1249900iWP c1249900iWP = C1249910iWQ.LIZ;
        C1249900iWP c1249900iWP2 = (C1249900iWP) settingsManager2.getValueSafely("privacy_bridge_validate_config", C1249900iWP.class, c1249900iWP);
        if (c1249900iWP2 != null) {
            c1249900iWP = c1249900iWP2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSettingUpdate MiniApp validateList = ");
        C1249920iWR c1249920iWRLIZ = c1249900iWP.LIZ();
        List<String> listLIZ2 = null;
        if (c1249920iWRLIZ != null) {
            listLIZIZ = c1249920iWRLIZ.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        sb.append(listLIZIZ);
        sb.append(" freeList = ");
        C1249920iWR c1249920iWRLIZ2 = c1249900iWP.LIZ();
        if (c1249920iWRLIZ2 != null) {
            listLIZ = c1249920iWRLIZ2.LIZ();
        } else {
            listLIZ = null;
        }
        sb.append(listLIZ);
        ALog.d("lnn.970215", StringBuilderCache.release(sb));
        C1249920iWR c1249920iWRLIZ3 = c1249900iWP.LIZ();
        if (c1249920iWRLIZ3 != null) {
            if (c1249920iWRLIZ3.LIZIZ() != null) {
                C1249870iWM.LIZ.put(containerType4, c1249920iWRLIZ3.LIZIZ());
            }
            if (c1249920iWRLIZ3.LIZ() != null) {
                C1249870iWM.LIZIZ.put(containerType4, c1249920iWRLIZ3.LIZ());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSettingUpdate MiniGame validateList = ");
        C1249920iWR c1249920iWRLIZIZ = c1249900iWP.LIZIZ();
        if (c1249920iWRLIZIZ != null) {
            listLIZIZ2 = c1249920iWRLIZIZ.LIZIZ();
        } else {
            listLIZIZ2 = null;
        }
        sb2.append(listLIZIZ2);
        sb2.append(" freeList = ");
        C1249920iWR c1249920iWRLIZIZ2 = c1249900iWP.LIZIZ();
        if (c1249920iWRLIZIZ2 != null) {
            listLIZ2 = c1249920iWRLIZIZ2.LIZ();
        }
        sb2.append(listLIZ2);
        ALog.d("lnn.970215", StringBuilderCache.release(sb2));
        C1249920iWR c1249920iWRLIZIZ3 = c1249900iWP.LIZIZ();
        if (c1249920iWRLIZIZ3 != null) {
            if (c1249920iWRLIZIZ3.LIZIZ() != null) {
                C1249870iWM.LIZ.put(containerType3, c1249920iWRLIZIZ3.LIZIZ());
            }
            if (c1249920iWRLIZIZ3.LIZ() != null) {
                C1249870iWM.LIZIZ.put(containerType3, c1249920iWRLIZIZ3.LIZ());
            }
        }
    }

    public static final <T> List<T> LIZIZ(Gson gson, JsonArray array, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(gson, "<this>");
        Intrinsics.checkNotNullParameter(array, "array");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = array.iterator();
        while (it.hasNext()) {
            arrayList.add(GsonProtectorUtils.fromJson(gson, it.next(), (Class) clazz));
        }
        return arrayList;
    }
}
