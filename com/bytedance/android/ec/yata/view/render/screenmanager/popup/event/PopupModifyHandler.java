package com.bytedance.android.ec.yata.view.render.screenmanager.popup.event;

import X.C0E62;
import X.C0E6A;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class PopupModifyHandler {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(YaTaInstance yaTaInstance, String str, String str2, C0E62 c0e62, Function0 function0, Function1 function1) {
        NodeData nodeData;
        NodeData nodeDataLIZJ;
        String strLJIJ;
        String strLJJIII;
        String strLJII;
        YataProtocol yataProtocolLIZIZ = yaTaInstance.LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ == null) {
            YataErrorManager yataErrorManagerLIZLLL = yaTaInstance.LIZLLL();
            C363660E7l c363660E7lLJFF = C363640E7j.LJFF();
            c363660E7lLJFF.LIZ("protocol_is_null");
            C363340E6f.LIZ(c363660E7lLJFF, c0e62);
            c363660E7lLJFF.LJII(str);
            c363660E7lLJFF.LJIIIZ = true;
            c363660E7lLJFF.LJIIJ = "本地没有协议，所以无法打开或者关闭Popup";
            c363660E7lLJFF.LIZJ();
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJFF);
            function1.invoke("currentProtocol is null");
            return;
        }
        Map<String, NodeData> data = yataProtocolLIZIZ.getData();
        String strLJFF = null;
        if (data != null && (nodeData = data.get(str)) != null && (nodeDataLIZJ = nodeData.LIZJ(2)) != null) {
            nodeDataLIZJ.LJIILLIIL(str2);
            Map<String, NodeData> data2 = yataProtocolLIZIZ.getData();
            if (data2 != null) {
                data2.put(str, nodeDataLIZJ);
            }
            Strategy.Adjust adjust = Strategy.Adjust.INSTANCE;
            YataStoreData.StoreType storeType = YataStoreData.StoreType.MERGE;
            if (c0e62 != null) {
                strLJIJ = c0e62.LJIJ();
                strLJJIII = c0e62.LJJIII();
            } else {
                strLJIJ = null;
                strLJJIII = null;
            }
            if (c0e62 != null) {
                strLJII = c0e62.LJII();
                strLJFF = c0e62.LJFF();
            } else {
                strLJII = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("biz_popup_event_");
            sb.append(str2);
            yaTaInstance.LIZJ(new YataStoreData(yaTaInstance, yataProtocolLIZIZ, adjust, storeType, strLJIJ, strLJJIII, null, new C0E6A(strLJII, strLJFF, StringBuilderCache.release(sb), "popup"), new ALambdaS838S0100000_7(function0, 115), null, 512));
            return;
        }
        YataErrorManager yataErrorManagerLIZLLL2 = yaTaInstance.LIZLLL();
        C363660E7l c363660E7lLJFF2 = C363640E7j.LJFF();
        c363660E7lLJFF2.LIZ("can_not_find_target_node_key");
        if (c0e62 != null) {
            C363340E6f.LIZ(c363660E7lLJFF2, c0e62);
        }
        c363660E7lLJFF2.LJII(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("节点数据找不到，所以无法打开或者关闭Popup");
        String strRelease = StringBuilderCache.release(sb2);
        c363660E7lLJFF2.LJIIIZ = true;
        c363660E7lLJFF2.LJIIJ = strRelease;
        yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLJFF2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("节点数据找不到，所以无法打开或者关闭Popup");
        function1.invoke(StringBuilderCache.release(sb3));
    }

    public static void LIZ(YaTaInstance yaTaInstance, String str, String str2, C0E62 c0e62, String str3, Function0 function0, Function1 function1) {
        PopupScreenManager popupScreenManager;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LIZIZ(yaTaInstance, str, "close", c0e62, function0, function1);
            return;
        }
        if (str2 != null && (popupScreenManager = yaTaInstance.LJIJJ) != null && popupScreenManager.LIZJ.contains(str2)) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(229);
            yaTaLog.getClass();
            YaTaLog.LIZJ("PopupModifyHandler", aFLambdaS303S0000000_7);
        } else if (!yaTaInstance.LJJIIJ().isEmpty()) {
            YataErrorManager yataErrorManagerLIZLLL = yaTaInstance.LIZLLL();
            C363660E7l c363660E7lLJFF = C363640E7j.LJFF();
            c363660E7lLJFF.LIZ("closePopup_popupTreeRootKey_is_empty");
            if (c0e62 != null) {
                C363340E6f.LIZ(c363660E7lLJFF, c0e62);
            }
            c363660E7lLJFF.LJIIIIZZ("sourceTag", str3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popPopup ");
            sb.append(str2);
            sb.append(" Popup没有打开，所以无法关闭");
            String strRelease = StringBuilderCache.release(sb);
            c363660E7lLJFF.LJIIIZ = true;
            c363660E7lLJFF.LJIIJ = strRelease;
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJFF);
        }
        function1.invoke("closePopup_popupTreeRootKey_is_empty");
    }
}
