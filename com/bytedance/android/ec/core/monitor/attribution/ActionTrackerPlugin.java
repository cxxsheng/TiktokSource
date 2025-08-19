package com.bytedance.android.ec.core.monitor.attribution;

import X.AbstractC347600DdD;
import X.AbstractC347610DdE;
import X.C0CSI;
import X.C0CSJ;
import X.C347590DdC;
import X.C620102Ng;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.apt.ActionType;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ActionTrackerPlugin implements C0CSJ {
    public static final Companion Companion = new Companion();
    public static final ActionTrackerPlugin LIZIZ = new ActionTrackerPlugin();
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final Map<String, C347590DdC> LIZ = new LinkedHashMap();

    public static final class Companion {
        public final ActionTrackerPlugin getINSTANCE() {
            return ActionTrackerPlugin.LIZIZ;
        }
    }

    public final JSONObject getBtmChain() {
        return BtmUtilsKt.LJFF(BtmSDK.INSTANCE.getBcmChainByToken((String) null, 20, false));
    }

    @Override // X.C0CSJ
    public final void LIZ(C0CSI actionNode) {
        Intrinsics.checkNotNullParameter(actionNode, "actionNode");
        if (actionNode instanceof AbstractC347600DdD) {
            Map<String, C347590DdC> map = this.LIZ;
            AbstractC347600DdD abstractC347600DdD = (AbstractC347600DdD) actionNode;
            String strLIZ = abstractC347600DdD.LIZ();
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object c347590DdC = linkedHashMap.get(strLIZ);
            if (c347590DdC == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ec_action_tracker_plugin__");
                String strLIZ2 = abstractC347600DdD.LIZ();
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                sb.append(strLIZ2);
                c347590DdC = new C347590DdC(StringBuilderCache.release(sb));
                linkedHashMap.put(strLIZ, c347590DdC);
            }
            C347590DdC c347590DdC2 = (C347590DdC) c347590DdC;
            List<String> list = c347590DdC2.LIZ;
            String strLIZIZ = abstractC347600DdD.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            ((ArrayList) list).add(strLIZIZ);
            if (((ArrayList) c347590DdC2.LIZ).size() > 1000) {
                ((ArrayList) c347590DdC2.LIZ).remove(0);
            }
            if (actionNode instanceof AbstractC347610DdE) {
                C620102Ng<String> c620102Ng = c347590DdC2.LIZJ;
                String strLIZIZ2 = ((AbstractC347600DdD) actionNode).LIZIZ();
                if (strLIZIZ2 != null) {
                    str = strLIZIZ2;
                }
                c620102Ng.put(str, actionNode);
                return;
            }
            C620102Ng<ActionType> c620102Ng2 = c347590DdC2.LIZIZ;
            ActionType actionTypeLIZJ = abstractC347600DdD.LIZJ();
            if (actionTypeLIZJ == null) {
                actionTypeLIZJ = ActionType.Empty;
            }
            c620102Ng2.put(actionTypeLIZJ, actionNode);
        }
    }
}
