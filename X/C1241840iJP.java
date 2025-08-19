package X;

import android.net.Uri;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.ies.security.logbook.SecLogbookBooster;
import com.bytedance.ies.security.network.ISecNetTrafficComplianceBooster;
import com.bytedance.ies.security.network.NetTrafficReceiver;
import com.bytedance.ies.security.network.SecTrafficDetectCompliance;
import com.bytedance.ies.security.network.SecTrafficProtectCompliance;
import com.bytedance.ies.security.settings.NetTrafficEnable;
import com.bytedance.ies.security.settings.NetTrafficFuseEnable;
import com.bytedance.ies.security.settings.NetTrafficFuseStrategy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.network.config.NetRuleHolder;
import com.bytedance.squirtle.security.network.workflow.InspectorHolder;
import com.bytedance.timon.network.api.INetworkComplianceApi;
import com.bytedance.timon.network.api.NetworkComplianceBusinessService;
import com.bytedance.timon_monitor_api.IMonitorBusinessService;
import com.bytedance.timon_monitor_impl.MonitorBusinessServiceImpl;
import com.bytedance.timonkit.Timon;
import com.google.gson.Gson;
import java.io.File;
import java.lang.reflect.Type;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iJP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1241840iJP implements ISecNetTrafficComplianceBooster {
    public static final C1241840iJP LIZ = new C1241840iJP();
    public static boolean LIZIZ;
    public static boolean LIZJ;

    @Override // com.bytedance.ies.security.network.ISecNetTrafficComplianceBooster
    public final void allowBoostDetector() {
        LIZIZ = true;
    }

    public static void LIZ() throws Throwable {
        File fileLIZ = C1237280iC3.LIZ("protect_net_rule.json");
        if (fileLIZ != null) {
            NetTrafficReceiver netTrafficReceiver = NetTrafficReceiver.LIZ;
            NetTrafficReceiver.LIZJ();
            if (NetTrafficReceiver.LIZIZ) {
                synchronized (InspectorHolder.LJ) {
                    if (!InspectorHolder.LIZLLL) {
                        Map<String, C1242290iK8> map = NetRuleHolder.LIZ;
                        String strLIZIZ = C1241080iIB.LIZIZ(fileLIZ);
                        Gson gson = C1242220iK1.LIZ;
                        Map<String, C1242290iK8> map2 = (Map) C1242220iK1.LIZIZ(strLIZIZ, (Type) NetRuleHolder.LIZLLL.getValue());
                        NetRuleHolder.LIZIZ = map2;
                        if (map2 == null) {
                            map2 = NetRuleHolder.LIZJ;
                        }
                        InspectorHolder.LIZIZ = InspectorHolder.LIZ("protection", map2);
                        InspectorHolder.LIZLLL = true;
                    }
                }
                NetTrafficReceiver.LIZLLL = true;
            }
            boolean z = Timon.LIZ;
            ((NetworkComplianceBusinessService) Timon.LIZJ(NetworkComplianceBusinessService.class)).LJJIJIL(new SecTrafficProtectCompliance());
        }
    }

    @Override // com.bytedance.ies.security.network.ISecNetTrafficComplianceBooster
    public final void boostDetector() throws Throwable {
        if (((Boolean) NetTrafficEnable.LIZ.getValue()).booleanValue() && LIZIZ) {
            if (LIZJ) {
                LIZ();
            }
            File fileLIZ = C1237280iC3.LIZ("detect_net_rule.json");
            if (fileLIZ != null) {
                NetTrafficReceiver netTrafficReceiver = NetTrafficReceiver.LIZ;
                NetTrafficReceiver.LIZJ();
                if (NetTrafficReceiver.LIZIZ) {
                    synchronized (InspectorHolder.LJ) {
                        if (!InspectorHolder.LIZJ) {
                            Map<String, C1242290iK8> map = NetRuleHolder.LIZ;
                            String strLIZIZ = C1241080iIB.LIZIZ(fileLIZ);
                            Gson gson = C1242220iK1.LIZ;
                            Map<String, C1242290iK8> map2 = (Map) C1242220iK1.LIZIZ(strLIZIZ, (Type) NetRuleHolder.LIZLLL.getValue());
                            NetRuleHolder.LIZ = map2;
                            if (map2 == null) {
                                map2 = NetRuleHolder.LIZJ;
                            }
                            InspectorHolder.LIZ = InspectorHolder.LIZ("detection", map2);
                            InspectorHolder.LIZJ = true;
                        }
                    }
                    NetTrafficReceiver.LIZJ = true;
                }
                boolean z = Timon.LIZ;
                ((NetworkComplianceBusinessService) Timon.LIZJ(NetworkComplianceBusinessService.class)).LJJIJIL(new SecTrafficDetectCompliance());
            }
        }
    }

    @Override // com.bytedance.ies.security.network.ISecNetTrafficComplianceBooster
    public final void boostProtector() {
        boolean z = Timon.LIZ;
        ((NetworkComplianceBusinessService) Timon.LIZJ(NetworkComplianceBusinessService.class)).LJJIJIL(new INetworkComplianceApi() { // from class: X.0iLN
            public final IMonitorBusinessService LIZ = MonitorBusinessServiceImpl.LIZ();
            public final SecureRandom LIZIZ = new SecureRandom();

            @Override // com.bytedance.timon.network.api.INetworkComplianceApi
            public final String name() {
                return "user_token_chaser";
            }

            @Override // com.bytedance.timon.network.api.INetworkComplianceApi
            public final INetworkComplianceApi.Type LIZ() {
                return INetworkComplianceApi.Type.REQUEST_GUARD;
            }

            @Override // com.bytedance.timon.network.api.INetworkComplianceApi
            public final INetworkComplianceApi.Priority priority() {
                return INetworkComplianceApi.Priority.MIDDLE;
            }

            @Override // com.bytedance.timon.network.api.INetworkComplianceApi
            public final C1243010iLI LIZIZ(C1242280iK7 networkOriginInfo) {
                Function0<Map<String, List<String>>> function0;
                Map<String, List<String>> mapInvoke;
                boolean z2;
                Map<String, Object> map;
                Object obj;
                Intrinsics.checkNotNullParameter(networkOriginInfo, "networkOriginInfo");
                if (!C962710b3C.LIZ().LIZ() || !StringsKt__StringsJVMKt.startsWith$default(networkOriginInfo.LIZLLL, "/passport/", false, 2, null) || (function0 = networkOriginInfo.LJFF) == null || (mapInvoke = function0.invoke()) == null) {
                    return null;
                }
                Iterator<Map.Entry<String, List<String>>> it = mapInvoke.entrySet().iterator();
                boolean z3 = false;
                while (true) {
                    z2 = true;
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsJVMKt.equals(it.next().getKey(), "Passport-Sdk-Version", true)) {
                        z3 = true;
                    }
                }
                if (z3 || this.LIZIZ.nextInt(C962710b3C.LIZ().LIZJ()) != 0) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(networkOriginInfo.LIZLLL);
                String str = networkOriginInfo.LIZ;
                if (str == null || !StringsKt__StringsJVMKt.startsWith(str, "webview", true)) {
                    z2 = false;
                }
                if (z2 && (map = networkOriginInfo.LJIIJ) != null && (obj = map.get("webview_url")) != null && (obj instanceof String)) {
                    Uri uri = Uri.parse((String) obj);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(uri.getHost());
                    sb.append(uri.getPath());
                    arrayList.add(StringBuilderCache.release(sb));
                } else {
                    arrayList.add("");
                }
                new HeliosApiHook().preInvoke(8510001, "UserTokenFetcher", "fetch", Reflection.getOrCreateKotlinClass(String.class), arrayList.toArray(new Object[0]), "Void", null);
                return null;
            }
        });
        if (((Boolean) NetTrafficEnable.LIZ.getValue()).booleanValue() && ((Boolean) NetTrafficFuseEnable.LIZ.getValue()).booleanValue()) {
            if (((Number) NetTrafficFuseStrategy.LIZ.getValue()).intValue() == 1) {
                LIZJ = true;
            } else {
                SecLogbookBooster.LIZ.LIZ();
                LIZ();
            }
        }
    }
}
