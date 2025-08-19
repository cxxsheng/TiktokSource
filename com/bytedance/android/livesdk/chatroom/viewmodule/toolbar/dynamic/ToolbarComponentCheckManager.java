package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.C0ZMV;
import X.C1623230sEY;
import X.C1888507Lc;
import X.InterfaceC1623330sEi;
import android.util.SparseArray;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarComponentCheckInterface;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes27.dex */
public final class ToolbarComponentCheckManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(467));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(466));
    public static final HashSet<Integer> LIZJ = new HashSet<>();
    public static final SparseArray<ToolbarComponentCheckInterface> LIZLLL = new SparseArray<>();
    public static final HashMap<NewToolbarButtonConstants, Runnable> LJ = new HashMap<>();
    public static final Map<DataCenter, C1623230sEY> LJFF = new LinkedHashMap();

    public static void LIZIZ(DataCenter dataCenter) {
        InterfaceC1623330sEi interfaceC1623330sEiLIZLLL = LIZLLL(dataCenter);
        if (interfaceC1623330sEiLIZLLL != null) {
            interfaceC1623330sEiLIZLLL.clear();
        }
        LJII(dataCenter, AFLambdaS330S0000000_32.get$arr$(70), new ALambdaS916S0100000_32(dataCenter, 201));
        if (dataCenter != null) {
            LJFF.remove(dataCenter);
        }
    }

    public static InterfaceC1623330sEi LIZLLL(DataCenter dataCenter) {
        if (dataCenter == null) {
            ALogger.e("NewToolbarLog", "dataCenter is null.");
        }
        if (!LiveInfraSettingKeys.LIVE_USE_ROOM_TOOLBAR_CHECK_MANAGER.getValue().booleanValue() && !LiveInfraSettingKeys.LIVE_DYNAMIC_TOOLBAR_MODIFY_PERMUTATION.getValue().booleanValue()) {
            return null;
        }
        InterfaceC1623330sEi.LIZ.getClass();
        InterfaceC1623330sEi interfaceC1623330sEiLIZ = C0ZMV.LIZ(dataCenter);
        if (interfaceC1623330sEiLIZ == null) {
            ALogger.e("NewToolbarLog", "NewCheckManager is null.");
        }
        return interfaceC1623330sEiLIZ;
    }

    public static void LIZJ(DataCenter dataCenter) {
        LJII(dataCenter, AFLambdaS330S0000000_32.get$arr$(71), AFLambdaS390S0000000_32.get$arr$(99));
        if (((Boolean) LIZIZ.getValue()).booleanValue()) {
            Map<DataCenter, C1623230sEY> map = LJFF;
            TypeIntrinsics.asMutableMap(map).remove(dataCenter);
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            while (it.hasNext()) {
                C1623230sEY c1623230sEY = (C1623230sEY) ((Map.Entry) it.next()).getValue();
                ALogger.i(c1623230sEY.LIZLLL, "CheckManager clear check list");
                c1623230sEY.LIZIZ.clear();
                c1623230sEY.LIZJ.clear();
            }
            ((LinkedHashMap) LJFF).clear();
        }
    }

    public static void LJFF(DataCenter dataCenter, NewToolbarButtonConstants model) {
        Intrinsics.checkNotNullParameter(model, "model");
        LJII(dataCenter, new ALambdaS863S0100000_32(model, 88), new ALambdaS916S0100000_32(model, 202));
    }

    public static void LJI(DataCenter dataCenter, NewToolbarButtonConstants toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        InterfaceC1623330sEi interfaceC1623330sEiLIZLLL = LIZLLL(dataCenter);
        if (interfaceC1623330sEiLIZLLL != null) {
            interfaceC1623330sEiLIZLLL.LIZJ(toolbarButton);
        }
        LJII(dataCenter, new ALambdaS863S0100000_32(toolbarButton, 90), new ALambdaS505S0200000_32(dataCenter, toolbarButton, 63));
    }

    public static void LJ(DataCenter dataCenter, NewToolbarButtonConstants toolbarButton, ToolbarComponentCheckInterface service) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        Intrinsics.checkNotNullParameter(service, "service");
        InterfaceC1623330sEi interfaceC1623330sEiLIZLLL = LIZLLL(dataCenter);
        if (interfaceC1623330sEiLIZLLL != null) {
            interfaceC1623330sEiLIZLLL.LIZ(toolbarButton, service);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register filter - ");
        sb.append(toolbarButton);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        LJII(dataCenter, new ALambdaS557S0200000_32(toolbarButton, service, 17), new ALambdaS255S0300000_32(dataCenter, toolbarButton, service, 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII(DataCenter dataCenter, Function0 function0, Function1 function1) {
        if (!((Boolean) LIZ.getValue()).booleanValue()) {
            function0.invoke();
            return;
        }
        if (dataCenter != null) {
            Map<DataCenter, C1623230sEY> map = LJFF;
            Object c1623230sEY = ((LinkedHashMap) map).get(dataCenter);
            if (c1623230sEY == null) {
                c1623230sEY = new C1623230sEY();
                map.put(dataCenter, c1623230sEY);
            }
            function1.invoke(c1623230sEY);
            return;
        }
        SafetyGuard.ensureNotReachHere("ToolbarComponentCheckManager with proxy fail, datacenter is null");
        ALogger.e("NewToolbarLog", "dataCenter is null.");
    }

    public static void LIZ(C1888507Lc c1888507Lc, Function0 function0, Function1 function1) {
        Boolean boolValueOf;
        ToolbarComponentCheckInterface toolbarComponentCheckInterface = LIZLLL.get(c1888507Lc.LIZ);
        if (toolbarComponentCheckInterface != null) {
            boolValueOf = Boolean.valueOf(toolbarComponentCheckInterface.LIZ(c1888507Lc, function0, function1));
        } else {
            boolValueOf = null;
        }
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolValueOf, bool)) {
            function0.invoke();
        }
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("component handle! - ");
            sb.append(c1888507Lc);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("component don't handle! - ");
            sb2.append(c1888507Lc);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb2));
            return;
        }
        if (boolValueOf == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("no component filter - ");
            sb3.append(c1888507Lc);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb3));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
