package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor;
import com.bytedance.android.ec.yata.common.perf.YataPerfNode;
import com.bytedance.android.ec.yata.common.perf.YataUplinkPerfMonitor;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0E5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363210E5s {
    public static final C0E3E LIZIZ(IYaTaInstance iYaTaInstance, C0E62 c0e62) {
        C363240E5v c363240E5v;
        Map map;
        Map<String, Object> mapLJIIJJI;
        String str;
        String str2;
        Boolean boolLJIILLIIL;
        NodeData nodeDataLIZ;
        List<String> listLIZIZ;
        List<String> listLJIILJJIL;
        String str3;
        String str4;
        Map<String, NodeData> data;
        String str5 = null;
        if (c0e62 == null) {
            c363240E5v = null;
        } else {
            String strLJIJJ = c0e62.LJIJJ();
            String strLJIIZILJ = c0e62.LJIIZILJ();
            String strLJIJ = c0e62.LJIJ();
            if (strLJIIZILJ == null || StringsKt__StringsKt.isBlank(strLJIIZILJ)) {
                YataErrorManager yataErrorManagerLIZLLL = iYaTaInstance.LIZLLL();
                C363660E7l c363660E7lLIZLLL = C363640E7j.LIZLLL();
                c363660E7lLIZLLL.LIZ("uplink_mis_operator_type_without_gzip");
                C363340E6f.LIZ(c363660E7lLIZLLL, c0e62);
                c363660E7lLIZLLL.LJIIIZ = true;
                c363660E7lLIZLLL.LJIIJ = "uplink_mis_operator_type_without_gzip";
                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZLLL);
            }
            c363240E5v = new C363240E5v(strLJIJJ, strLJIIZILJ, strLJIJ);
        }
        C14SY c14sy = new C14SY(iYaTaInstance);
        YataProtocol yataProtocolLIZIZ = iYaTaInstance.LJIJJ().LIZIZ();
        if (yataProtocolLIZIZ == null || (data = yataProtocolLIZIZ.getData()) == null || (map = MapsKt__MapsKt.toMap(data)) == null) {
            map = new HashMap();
        }
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str6 = (String) entry.getKey();
            NodeData nodeData = (NodeData) entry.getValue();
            if (c363240E5v != null) {
                str2 = c363240E5v.LIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, str6)) {
                map2.put(str6, nodeData.LIZ());
            } else if (yataProtocolLIZIZ != null && (listLJIILJJIL = yataProtocolLIZIZ.LJIILJJIL()) != null && listLJIILJJIL.contains(str6)) {
                map2.put(str6, nodeData.LIZ());
                if (c14sy.LIZ.LJIIZILJ(str6) == null) {
                    YataErrorManager yataErrorManagerLIZLLL2 = c14sy.LIZ.LIZLLL();
                    C363660E7l c363660E7l = new C363660E7l(900007, "CUSTOM_NODE_PACK_BUT_NOT_IN_FACADE");
                    c363660E7l.LIZ("node_in_input_but_not_in_facade");
                    if (c363240E5v != null) {
                        str3 = c363240E5v.LIZ;
                    } else {
                        str3 = null;
                    }
                    c363660E7l.LJII(str3);
                    if (c363240E5v != null) {
                        str4 = c363240E5v.LIZJ;
                    } else {
                        str4 = null;
                    }
                    c363660E7l.LJIIJ(str4);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str6);
                    sb.append("在input配置内但是不在facade树内");
                    c363660E7l.LJIIIIZZ("error_msg", StringBuilderCache.release(sb));
                    yataErrorManagerLIZLLL2.LIZIZ(c363660E7l);
                }
            } else {
                C0E5Z c0e5zLJIIIIZZ = nodeData.LJIIIIZZ();
                if (c0e5zLJIIIIZZ != null) {
                    boolLJIILLIIL = c0e5zLJIIIIZZ.LJIILLIIL();
                } else {
                    boolLJIILLIIL = null;
                }
                if (Intrinsics.areEqual(boolLJIILLIIL, Boolean.TRUE)) {
                    IYaTaInstance iYaTaInstance2 = c14sy.LIZ;
                    if (iYaTaInstance2.LJIILJJIL.LIZ) {
                        C0E6O<String> c0e6o = iYaTaInstance2.LJIILL.LIZLLL;
                        c0e6o.LIZ.lock();
                        boolean zContains = c0e6o.LIZJ.contains(str6);
                        c0e6o.LIZ.unlock();
                        if (zContains && c14sy.LIZ.LJIIZILJ(str6) != null) {
                            C0E5Z c0e5zLJIIIIZZ2 = nodeData.LJIIIIZZ();
                            if (c0e5zLJIIIIZZ2 != null && (listLIZIZ = c0e5zLJIIIIZZ2.LIZIZ()) != null && !listLIZIZ.isEmpty()) {
                                Map<String, Object> fields = nodeData.getFields();
                                if (!(fields instanceof Map)) {
                                    fields = null;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                Iterator<T> it = listLIZIZ.iterator();
                                while (it.hasNext()) {
                                    C14SY.LIZ(0, StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"."}, false, 0, 6, (Object) null), fields, linkedHashMap);
                                }
                                nodeDataLIZ = nodeData.LIZIZ(linkedHashMap);
                            } else {
                                nodeDataLIZ = nodeData.LIZ();
                            }
                            map2.put(str6, nodeDataLIZ);
                        }
                    }
                }
            }
        }
        if (yataProtocolLIZIZ != null) {
            mapLJIIJJI = yataProtocolLIZIZ.LJIIJJI();
        } else {
            mapLJIIJJI = null;
        }
        if (c363240E5v != null) {
            str = c363240E5v.LIZ;
            str5 = c363240E5v.LIZIZ;
        } else {
            str = null;
        }
        return new C0E3E(map2, mapLJIIJJI, str5, str);
    }

    public static final String LIZ(C0E3E c0e3e, IYaTaInstance iYaTaInstance, C0E62 c0e62, YataUplinkPerfMonitor yataUplinkPerfMonitor) {
        if (yataUplinkPerfMonitor != null) {
            try {
                AbsPerfMonitor.recodeStart$default(yataUplinkPerfMonitor, YataPerfNode.LJIIIIZZ, 0L, 2, null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.ev.abi.upl3.req1.ComposeYataParamStepKt", "yataConvertWithGzipAndEncode", "java/lang/Exception", ProfileManager.VERSION);
                YataErrorManager yataErrorManagerLIZLLL = iYaTaInstance.LIZLLL();
                C363660E7l c363660E7lLJ = C363640E7j.LJ();
                c363660E7lLJ.LIZ("uplink_gzip_and_encode_error");
                C363340E6f.LIZ(c363660E7lLJ, c0e62);
                c363660E7lLJ.LJ(e);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                c363660E7lLJ.LJIIIIZZ("error_msg", message);
                c363660E7lLJ.LJIIIZ = true;
                c363660E7lLJ.LJIIJ = "uplink请求构建Request Crash";
                yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJ);
                return null;
            }
        }
        String jsonParams = C363130E5k.LIZ().toJson(c0e3e);
        if (yataUplinkPerfMonitor != null) {
            AbsPerfMonitor.recodeEnd$default(yataUplinkPerfMonitor, YataPerfNode.LJIIIIZZ, 0L, 2, null);
        }
        if (yataUplinkPerfMonitor != null) {
            AbsPerfMonitor.recodeStart$default(yataUplinkPerfMonitor, YataPerfNode.LJIIIZ, 0L, 2, null);
        }
        Intrinsics.checkExpressionValueIsNotNull(jsonParams, "jsonParams");
        String strLIZIZ = C444240HNj.LIZIZ(jsonParams);
        if (yataUplinkPerfMonitor != null) {
            AbsPerfMonitor.recodeEnd$default(yataUplinkPerfMonitor, YataPerfNode.LJIIIZ, 0L, 2, null);
            return strLIZIZ;
        }
        return strLIZIZ;
    }
}
